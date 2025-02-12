package com.tka.jan28;

public class TestProduct {
	
	public static void main(String[] args) {
		
		//call addProduct method
		ProductOperation operation = new ProductOperation();
		
		Product product = ProductUtility.prepareProduct();    //alt+shift+L
		
		String msg = operation.addProduct(product);
		
		System.out.println(msg);
	}

}
