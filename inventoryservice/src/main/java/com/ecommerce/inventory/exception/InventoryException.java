package com.ecommerce.inventory.exception;

/**Inventory Service Customized exception
 * 
 *
 *
 */
@SuppressWarnings("serial")
public class InventoryException extends Exception{

	public InventoryException(){
		super();
	}
	public InventoryException(String message){
		super(message);
	}
}
