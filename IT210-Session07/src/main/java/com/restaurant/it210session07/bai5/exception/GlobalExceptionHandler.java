package com.restaurant.it210session07.bai5.exception;

import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;

@ControllerAdvice
public class GlobalExceptionHandler {

    @ExceptionHandler(IllegalStateException.class)
    public String handleFileSize(IllegalStateException ex, Model model) {

        if (ex.getMessage() != null && ex.getMessage().contains("exceeds maximum size")) {
            model.addAttribute("error", "🔥 File quá lớn! Tối đa 10MB");
            return "error";
        }

        return "error";
    }
}