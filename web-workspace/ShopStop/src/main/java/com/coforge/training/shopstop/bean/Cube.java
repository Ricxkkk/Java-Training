package com.coforge.training.shopstop.bean;

/**
*Author   :Rishabh.Porwal
*Date     :Sep 22, 2025
*Time     :11:47:27 AM
*Project  :ShopStop
*/

public class Cube {

	private int num;

	//generate constructors with no arguments
	public Cube(int num) {
		
	}

	public int getNum() {
		return num*num*num;
	}

	public void setNum(int num) {
		this.num = num;
	}
	
	
}
