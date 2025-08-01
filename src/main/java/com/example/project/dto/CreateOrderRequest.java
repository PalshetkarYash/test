//package com.example.project.dto;
//
//import java.util.List;
//
//public class CreateOrderRequest {
//    private Integer userId;
//    private String shippingAddress;
//    private List<ItemRequest> items;
//
//    // Getters and Setters
//    
//    public static class ItemRequest {
//        private Integer productId;
//        private int quantity;
//		public Integer getProductId() {
//			return productId;
//		}
//		public void setProductId(Integer productId) {
//			this.productId = productId;
//		}
//		public int getQuantity() {
//			return quantity;
//		}
//		public void setQuantity(int quantity) {
//			this.quantity = quantity;
//		}
//        
//        // Getters and Setters
//    }
//
//	public Integer getUserId() {
//		return userId;
//	}
//
//	public void setUserId(Integer userId) {
//		this.userId = userId;
//	}
//
//	public String getShippingAddress() {
//		return shippingAddress;
//	}
//
//	public void setShippingAddress(String shippingAddress) {
//		this.shippingAddress = shippingAddress;
//	}
//
//	public List<ItemRequest> getItems() {
//		return items;
//	}
//
//	public void setItems(List<ItemRequest> items) {
//		this.items = items;
//	}
//}