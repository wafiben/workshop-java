package com.example.demo.classes;

public class RestResponse<T> {
    private String error;
    private String status;
    private String message;
    private T value;

    public RestResponse(String error, String status, String message, T value) {
        this.error = error;
        this.status = status;
        this.message = message;
        this.value = value;
    }

    public T getValue() {
        return value;
    }

    public void setValue(T value) {
        this.value = value;
    }

    public String getError() {
        return error;
    }

    public void setError(String error) {
        this.error = error;
    }

    public String getStatus() {
        return status;
    }

    public void setStatus(String status) {
        this.status = status;
    }

    public String getMessage() {
        return message;
    }

    public void setMessage(String message) {
        this.message = message;
    }
}
