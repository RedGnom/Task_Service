package com.test.test.exception;

public class TaskNotFoundException extends RuntimeException{
    public TaskNotFoundException(Long id){
        super("Зачача с id: " + id + " не найдена");
    }
}
