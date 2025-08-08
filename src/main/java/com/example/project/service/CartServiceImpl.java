package com.example.project.service;

import com.example.project.dto.*;
import com.example.project.model.*;
import com.example.project.repository.*;
import jakarta.persistence.EntityNotFoundException;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import java.math.BigDecimal;
import java.sql.Timestamp;
import java.time.LocalDate;
import java.util.List;
import java.util.Optional;
import java.util.stream.Collectors;

@Service
public class CartServiceImpl implements CartService {

    @Autowired private CartMasterRepository cartMasterRepository;
    @Autowired private ProductRepository productRepository;
    @Autowired private UserRepository userRepository;
    @Autowired private OrderRepository orderRepository;
    @Autowired private InvoiceService invoiceService;

    @Override
    @Transactional
    public CartDTO addItemToCart(Integer userId, AddItemToCartRequest request) {
        CartMaster cart = getOrCreateCartForUser(userId);
        Product product = productRepository.findById(request.productId())
                .orElseThrow(() -> new EntityNotFoundException("Product not found"));

        Optional<CartDetails> existingItem = cart.getCartDetails().stream()
                .filter(item -> item.getProduct().getProductId().equals(request.productId()))
                .findFirst();

        if (existingItem.isPresent()) {
            CartDetails item = existingItem.get();
            item.setQuantity(item.getQuantity() + request.quantity());
        } else {
            CartDetails newItem = new CartDetails();
            newItem.setProduct(product);
            newItem.setQuantity(request.quantity());
            newItem.setMrp(product.getMrpPrice());
            newItem.setLoyalPrice(Optional.ofNullable(product.getLoyalPrice()).orElse(product.getMrpPrice()));
            newItem.setLoyaltyPoints(Optional.ofNullable(product.getLoyaltyPoints()).orElse(BigDecimal.ZERO).intValue());
            newItem.setCartMaster(cart);
            cart.getCartDetails().add(newItem);
        }

        recalculateCart(cart);
        return convertToDTO(cartMasterRepository.save(cart));
    }

    @Override
    @Transactional
    public CartDTO updateItemQuantity(Integer userId, Integer productId, UpdateQuantityRequest request) {
        CartMaster cart = cartMasterRepository.findByUser_UserId(userId)
                .orElseThrow(() -> new EntityNotFoundException("Cart not found for user"));
        
        CartDetails itemToUpdate = cart.getCartDetails().stream()
                .filter(item -> item.getProduct().getProductId().equals(productId))
                .findFirst()
                .orElseThrow(() -> new EntityNotFoundException("Product not in cart"));
        
        itemToUpdate.setQuantity(request.quantity());
        
        recalculateCart(cart);
        return convertToDTO(cartMasterRepository.save(cart));
    }

    @Override
    @Transactional
    public CartDTO removeItemFromCart(Integer userId, Integer productId) {
        CartMaster cart = cartMasterRepository.findByUser_UserId(userId)
                .orElseThrow(() -> new EntityNotFoundException("Cart not found for user"));
        
        cart.getCartDetails().removeIf(item -> item.getProduct().getProductId().equals(productId));
        
        recalculateCart(cart);
        return convertToDTO(cartMasterRepository.save(cart));
    }

    @Override
    @Transactional(readOnly = true)
    public CartDTO getCartForUser(Integer userId) {
        return convertToDTO(getOrCreateCartForUser(userId));
    }

    @Override
    @Transactional
    public Order checkout(Integer userId, CheckoutRequest request) {
        // 1. Find the user's cart and validate it's not empty
        CartMaster cart = cartMasterRepository.findByUser_UserId(userId)
                .orElseThrow(() -> new EntityNotFoundException("Cart not found for user"));

        if (cart.getCartDetails().isEmpty()) {
            throw new IllegalStateException("Cannot checkout with an empty cart.");
        }

        // 2. Create a new Order object from the cart data
        Order order = createOrderFromCart(cart, request.shippingAddress());

        // 3. Save the new order (this also saves the order details due to cascading)
        Order savedOrder = orderRepository.save(order);

        // 4. Generate the corresponding invoice
        invoiceService.generateInvoiceForOrder(savedOrder);
        
        // 5. Delete the cart now that the checkout is complete
        cartMasterRepository.delete(cart);

        return savedOrder;
    }

    /**
     * Helper method to build a new Order entity from a CartMaster.
     */
    private Order createOrderFromCart(CartMaster cart, String shippingAddress) {
        Order order = new Order();
        order.setUser(cart.getUser());
        order.setOrderDate(new Timestamp(System.currentTimeMillis()));
        order.setOrderStatus(OrderStatus.Placed);
        order.setShippingAddress(shippingAddress);
        order.setTotalAmount(cart.getPayableAmt());

        // Use a stream to convert cart details to order details
        List<OrderDetail> orderDetails = cart.getCartDetails().stream()
                .map(cartItem -> buildOrderDetail(cartItem, order))
                .collect(Collectors.toList());
                
        order.setDetails(orderDetails);
        return order;
    }

    /**
     * Helper method to map a single CartDetails item to an OrderDetail item.
     */
    private OrderDetail buildOrderDetail(CartDetails cartItem, Order order) {
        OrderDetail orderDetail = new OrderDetail();
        orderDetail.setOrder(order);
        orderDetail.setProduct(cartItem.getProduct());
        orderDetail.setQuantity(cartItem.getQuantity());
        orderDetail.setMrpPrice(cartItem.getMrp().intValue());
        orderDetail.setLoyalPrice(cartItem.getLoyalPrice().intValue());
        
        int finalPrice = cartItem.getLoyalPrice()
                .multiply(BigDecimal.valueOf(cartItem.getQuantity()))
                .intValue();
        orderDetail.setFinalPrice(finalPrice);
        
        int pointsEarned = cartItem.getLoyaltyPoints() * cartItem.getQuantity();
        orderDetail.setPointsEarned(pointsEarned);
        
        return orderDetail;
    }

    private CartMaster getOrCreateCartForUser(Integer userId) {
        return cartMasterRepository.findByUser_UserId(userId).orElseGet(() -> {
            User user = userRepository.findById(userId).orElseThrow(() -> new EntityNotFoundException("User not found"));
            CartMaster newCart = new CartMaster();
            newCart.setUser(user);
            newCart.setCartDt(LocalDate.now());
            newCart.setCartTAmt(BigDecimal.ZERO);
            newCart.setTax(BigDecimal.ZERO);
            newCart.setPayableAmt(BigDecimal.ZERO);
            return cartMasterRepository.save(newCart);
        });
    }

    private void recalculateCart(CartMaster cart) {
        BigDecimal subtotal = BigDecimal.ZERO;
        for (CartDetails item : cart.getCartDetails()) {
            BigDecimal lineTotal = item.getLoyalPrice().multiply(BigDecimal.valueOf(item.getQuantity()));
            subtotal = subtotal.add(lineTotal);
        }
        cart.setCartTAmt(subtotal);
        BigDecimal tax = subtotal.multiply(new BigDecimal("0.18"));
        cart.setTax(tax);
        cart.setPayableAmt(subtotal.add(tax));
    }
    
    private CartDTO convertToDTO(CartMaster cart) {
        List<CartDTO.CartItemDTO> itemDTOs = cart.getCartDetails().stream().map(item -> new CartDTO.CartItemDTO(
            item.getProduct().getProductId(),
            item.getProduct().getProdName(),
            item.getQuantity(),
            item.getLoyalPrice(),
            item.getLoyalPrice().multiply(BigDecimal.valueOf(item.getQuantity()))
        )).collect(Collectors.toList());
        
        return new CartDTO(
            cart.getCartId(),
            cart.getUser().getUserId(),
            itemDTOs,
            cart.getCartTAmt(),
            cart.getTax(),
            cart.getPayableAmt()
        );
    }
}