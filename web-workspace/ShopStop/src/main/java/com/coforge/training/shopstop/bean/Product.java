package com.coforge.training.shopstop.bean;

/**
*Author   :Rishabh.Porwal
*Date     :Sep 22, 2025
*Time     :12:23:11 PM
*Project  :ShopStop
*/

public class Product {

	//Properties
		private int pId;
		private String pName;
		private double price;
		
		public Product() {
			
		}

		public int getpId() {
			return pId;
		}

		public void setpId(int pId) {
			this.pId = pId;
		}

		public String getpName() {
			return pName;
		}

		public void setpName(String pName) {
			this.pName = pName;
		}

		public double getPrice() {
			return price;
		}

		public void setPrice(double price) {
			this.price = price;
		}
		
		
}
