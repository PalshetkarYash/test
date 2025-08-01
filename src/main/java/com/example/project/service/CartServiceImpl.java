//package com.example.project.service;
//
//import com.example.project.model.CartDetails;
//import com.example.project.model.CartMaster;
//import com.example.project.model.Product;
//import com.example.project.repository.CartMasterRepository;
//import com.example.project.repository.ProductRepository;
//
//import jakarta.persistence.EntityNotFoundException;
//
//import org.springframework.beans.factory.annotation.Autowired;
//import org.springframework.stereotype.Service;
//import org.springframework.transaction.annotation.Transactional;
//
//import java.math.BigDecimal;
//import java.time.LocalDate;
//import java.util.Optional;
//
//@Service
//public class CartServiceImpl implements CartService {
//
//    @Autowired
//    private CartMasterRepository cartMasterRepository;
//    private ProductRepository productRepository;
//
//    @Override
//    public CartMaster createNewCart(Integer userId) {
//        CartMaster cart = new CartMaster();
//        cart.setUserId(userId);
//        cart.setCartDt(LocalDate.now());
//        // Initialize amounts to zero
//        cart.setCartTAmt(BigDecimal.ZERO);
//        cart.setTax(BigDecimal.ZERO);
//        cart.setPayableAmt(BigDecimal.ZERO);
//        
//        return cartMasterRepository.save(cart);
//    }
//
//    @Override
//    public Optional<CartMaster> getCartById(Integer cartId) {
//        return cartMasterRepository.findById(cartId);
//    }
//    
//
//@Override
//@Transactional
//public CartMaster addProductToCart(Integer cartId, Integer productId, int quantity) {
//    // 1. Find the cart and product
//    CartMaster cart = cartMasterRepository.findById(cartId)
//            .orElseThrow(() -> new EntityNotFoundException("Cart not found with id: " + cartId));
//    Product product = productRepository.findById(productId)
//            .orElseThrow(() -> new EntityNotFoundException("Product not found with id: " + productId));
//
//    // 2. Check if the product is already in the cart
//    Optional<CartDetails> existingItem = cart.getCartDetails().stream()
//            .filter(detail -> detail.getProduct().getProductId().equals(productId))
//            .findFirst();
//
//    if (existingItem.isPresent()) {
//        // If yes, update the quantity
//        CartDetails item = existingItem.get();
//        item.setQuantity(item.getQuantity() + quantity);
//    } else {
//        // If no, create a new cart detail item
//        CartDetails newItem = new CartDetails();
//        newItem.setCartMaster(cart);
//        newItem.setProduct(product);
//        newItem.setQuantity(quantity);
//        newItem.setMrp(product.getMrpPrice());
//        newItem.setLoyalPrice(Optional.ofNullable(product.getLoyalPrice()).orElse(product.getMrpPrice()));
//        newItem.setLoyaltyPoints(Optional.ofNullable(product.getLoyaltyPoints()).orElse(BigDecimal.ZERO).intValue());
//        cart.getCartDetails().add(newItem);
//    }
//
//    // 3. Recalculate totals and save
//    recalculateCartTotals(cart);
//    return cartMasterRepository.save(cart);
//}
//
//@Override
//@Transactional
//public void removeProductFromCart(Integer cartId, Integer productId) {
//    CartMaster cart = cartMasterRepository.findById(cartId)
//            .orElseThrow(() -> new EntityNotFoundException("Cart not found with id: " + cartId));
//
//    // Use removeIf to safely find and remove the item from the list
//    cart.getCartDetails().removeIf(detail -> detail.getProduct().getProductId().equals(productId));
//    
//    // Recalculate totals and save the updated cart
//    recalculateCartTotals(cart);
//    cartMasterRepository.save(cart);
//}
//    
//    private void recalculateCartTotals(CartMaster cart) {
//        BigDecimal subtotal = BigDecimal.ZERO;
//        for (CartDetails item : cart.getCartDetails()) {
//            BigDecimal lineTotal = item.getLoyalPrice().multiply(BigDecimal.valueOf(item.getQuantity()));
//            subtotal = subtotal.add(lineTotal);
//        }
//        cart.setCartTAmt(subtotal);
//        // Example: 18% tax
//        BigDecimal tax = subtotal.multiply(new BigDecimal("0.18"));
//        cart.setTax(tax);
//        cart.setPayableAmt(subtotal.add(tax));
//    }
//}