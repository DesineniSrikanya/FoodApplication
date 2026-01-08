package com.tap.model;


public class OrderItem {
	
	 private int orderItemId;
	    private int orderId;
	    private int menuId;
	    private double totalAmount;
	    private int quantity;
	    
	    
	    public OrderItem() {
	    	
	    }


		public OrderItem(int orderItemId, int orderId, int menuId, double totalAmount, int quantity) {
			super();
			this.orderItemId = orderItemId;
			this.orderId = orderId;
			this.menuId = menuId;
			this.totalAmount = totalAmount;
			this.quantity = quantity;
		}


		public int getOrderItemId() {
			return orderItemId;
		}


		public void setOrderItemId(int orderItemId) {
			this.orderItemId = orderItemId;
		}


		public int getOrderId() {
			return orderId;
		}


		public void setOrderId(int orderId) {
			this.orderId = orderId;
		}


		public int getMenuId() {
			return menuId;
		}


		public void setMenuId(int menuId) {
			this.menuId = menuId;
		}


		public double getTotalAmount() {
			return totalAmount;
		}


		public void setTotalAmount(double totalAmount) {
			this.totalAmount = totalAmount;
		}


		public int getQuantity() {
			return quantity;
		}


		public void setQuantity(int quantity) {
			this.quantity = quantity;
		}


		@Override
		public String toString() {
			return "OrderItem [orderItemId=" + orderItemId + ", orderId=" + orderId + ", menuId=" + menuId
					+ ", totalAmount=" + totalAmount + ", quantity=" + quantity + "]";
		}
	   

}
