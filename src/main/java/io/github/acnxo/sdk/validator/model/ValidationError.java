package io.github.acnxo.sdk.validator.model;

/**
 * ValidationError
 *
 * @author CNXNC
 * @since 20261208
 */
public class ValidationError {
    private final String path;
    private final String message;

    public ValidationError(String path, String message) {
        this.path = path;
        this.message = message;
    }

    public String getPath() { return path; }
    public String getMessage() { return message; }

    @Override
    public String toString() {
        return "ValidationError{" +
                "path='" + path + '\'' +
                ", message='" + message + '\'' +
                '}';
    }
}
