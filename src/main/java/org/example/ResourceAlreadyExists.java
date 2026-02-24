package org.example;

public class ResourceAlreadyExists extends RuntimeException{
    public ResourceAlreadyExists(String message){
        super(message);
    }
}
