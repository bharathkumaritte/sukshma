package com.sukshma.verify.config;

import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.ControllerAdvice;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.servlet.ModelAndView;
import java.util.NoSuchElementException;

@ControllerAdvice(basePackages = "com.sukshma.verify.controller")
public class GlobalExceptionHandler {

    @ExceptionHandler({IllegalArgumentException.class, IllegalStateException.class})
    public ModelAndView handleBusinessRule(RuntimeException ex) {
        ModelAndView mv = new ModelAndView("error/general");
        mv.setStatus(HttpStatus.BAD_REQUEST);
        mv.addObject("message", ex.getMessage());
        return mv;
    }

    @ExceptionHandler(NoSuchElementException.class)
    public ModelAndView handleNotFound(NoSuchElementException ex) {
        ModelAndView mv = new ModelAndView("error/general");
        mv.setStatus(HttpStatus.NOT_FOUND);
        mv.addObject("message", "The requested record was not found.");
        return mv;
    }
}
