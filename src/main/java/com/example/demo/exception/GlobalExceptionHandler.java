package com.example.demo.exception;

import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.ControllerAdvice;
import org.springframework.web.bind.annotation.ExceptionHandler;

@ControllerAdvice
public class GlobalExceptionHandler {
    @ExceptionHandler(ShopException.class)
    public String handleShopException(ShopException ex, Model model) {
        model.addAttribute("message", ex.getMessage());
        return "error";
    }
}