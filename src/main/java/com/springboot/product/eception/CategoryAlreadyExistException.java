package com.springboot.product.eception;

import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.ResponseStatus;
//custom exception

@ResponseStatus(value = HttpStatus.CONFLICT)
public class CategoryAlreadyExistException extends RuntimeException{

    public CategoryAlreadyExistException(String msg){
        super(msg);
    }
}
