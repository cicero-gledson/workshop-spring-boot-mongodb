package com.gledson.cicero.workshopmongo.services.exception;

import java.io.Serial;
import java.net.PortUnreachableException;

public class ObjectNotFoundException extends RuntimeException{
    @Serial
    private static final long serialVersionUID = 1L;

    public ObjectNotFoundException(String msg){
        super(msg);
    }

}
