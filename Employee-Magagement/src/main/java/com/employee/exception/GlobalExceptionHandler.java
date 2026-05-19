package com.employee.exception;

import com.employee.common.CommonResponseBean;
import org.springframework.http.HttpStatus;
import org.springframework.http.converter.HttpMessageNotReadableException;
import org.springframework.security.authentication.BadCredentialsException;
import org.springframework.web.bind.MethodArgumentNotValidException;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.RestControllerAdvice;

import java.util.Comparator;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

@RestControllerAdvice
public class GlobalExceptionHandler {

    /*
     * Resource Not Found Exception
     */
    @ExceptionHandler(ResourceNotFoundException.class)
    public CommonResponseBean handleResourceNotFound(ResourceNotFoundException ex) {
        return new CommonResponseBean(false, HttpStatus.NOT_FOUND.value(), ex.getMessage(), "");
    }

    /*
     * Bad Request Exception
     */
    @ExceptionHandler(BadRequestException.class)
    public CommonResponseBean handleBadRequest(BadRequestException ex) {
        return new CommonResponseBean(false, HttpStatus.BAD_REQUEST.value(), ex.getMessage(), "");
    }

    /*
     * Unauthorized Exception
     */
    @ExceptionHandler(UnauthorizedException.class)
    public CommonResponseBean handleUnauthorized(UnauthorizedException ex) {
        return new CommonResponseBean(false, HttpStatus.UNAUTHORIZED.value(), ex.getMessage(), "");
    }

    /*
     * Invalid Username / Password
     */
    @ExceptionHandler(BadCredentialsException.class)
    public CommonResponseBean handleBadCredentials(BadCredentialsException ex) {
        return new CommonResponseBean(false, HttpStatus.UNAUTHORIZED.value(), "Invalid Email or Password", "");
    }

    /*
     * Validation Exception
     *//*
    @ExceptionHandler(MethodArgumentNotValidException.class)
    public CommonResponseBean handleValidationException(MethodArgumentNotValidException ex) {

        String errorMessage = ex.getBindingResult()
                .getFieldErrors()
//                .get(0)
                .getFirst()
                .getDefaultMessage();

        return new CommonResponseBean(false, HttpStatus.BAD_REQUEST.value(), errorMessage, "");
    }*/

    @ExceptionHandler(MethodArgumentNotValidException.class)
    public CommonResponseBean handleValidationException(MethodArgumentNotValidException ex) {

        // Define field order
        List<String> fieldOrder = List.of("name", "email", "password", "role");

        String errorMessage = ex.getBindingResult()
                .getFieldErrors()
                .stream()
                .sorted(Comparator.comparingInt(
                        error -> fieldOrder.indexOf(error.getField())
                ))
                .map(fieldError -> fieldError.getDefaultMessage())
                .findFirst()
                .orElse("Validation Error");

        return new CommonResponseBean(false, HttpStatus.BAD_REQUEST.value(), errorMessage, "");
    }

    /*
     * Generic Exception
     */
    @ExceptionHandler(Exception.class)
    public CommonResponseBean handleException(Exception ex) {
        return new CommonResponseBean(false, HttpStatus.INTERNAL_SERVER_ERROR.value(), ex.getMessage(), "");
    }

//    @ExceptionHandler(HttpMessageNotReadableException.class)
//    public CommonResponseBean handleHttpMessageNotReadable(HttpMessageNotReadableException ex) {
//        return new CommonResponseBean(false, HttpStatus.BAD_REQUEST.value(), "Invalid Role Value", "");
//    }
}