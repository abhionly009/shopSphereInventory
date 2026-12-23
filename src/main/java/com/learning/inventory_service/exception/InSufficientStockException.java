package com.learning.inventory_service.exception;

public class InSufficientStockException extends RuntimeException{

    public InSufficientStockException(String message){
        super(message);
    }

}
