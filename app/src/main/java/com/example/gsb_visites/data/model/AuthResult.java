package com.example.gsb_visites.data.model;

public class AuthResult {
    private final boolean success;
    private final String errorMessage;

    private AuthResult(boolean success, String errorMessage) {
        this.success = success;
        this.errorMessage = errorMessage;
    }

    public static AuthResult success() {
        return new AuthResult(true, null);
    }

    public static AuthResult failure(String errorMessage) {
        return new AuthResult(false, errorMessage);
    }

    public boolean isSuccess() { return success; }
    public String getErrorMessage() { return errorMessage; }
}
