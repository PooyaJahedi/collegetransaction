package org.pooya.commonsvc.dto;


import com.fasterxml.jackson.annotation.JsonProperty;

public class RestResponseDTO<T> {
    private String message;
    @JsonProperty("isError")
    private boolean isError;
    private int statusCode;
    private T result;

    public RestResponseDTO(boolean isError, int statusCode, String message, T result) {
        this.isError = isError;
        this.statusCode = statusCode;
        this.message = message;
        this.result = result;
    }

    public static <T> RestResponseDTO<T> generate(boolean isError, int code, T data) {
        return new RestResponseDTO<T>(isError, code, "POST Request successful.", data);
    }

    public String getMessage() {
        return this.message;
    }

    public boolean isError() {
        return this.isError;
    }

    public int getStatusCode() {
        return this.statusCode;
    }

    public T getResult() {
        return this.result;
    }

    public void setMessage(final String message) {
        this.message = message;
    }

    @JsonProperty("isError")
    public void setError(final boolean isError) {
        this.isError = isError;
    }

    public void setStatusCode(final int statusCode) {
        this.statusCode = statusCode;
    }

    public void setResult(final T result) {
        this.result = result;
    }

    public boolean equals(final Object o) {
        if (o == this) {
            return true;
        } else if (!(o instanceof RestResponseDTO)) {
            return false;
        } else {
            RestResponseDTO<?> other = (RestResponseDTO)o;
            if (!other.canEqual(this)) {
                return false;
            } else if (this.isError() != other.isError()) {
                return false;
            } else if (this.getStatusCode() != other.getStatusCode()) {
                return false;
            } else {
                Object this$message = this.getMessage();
                Object other$message = other.getMessage();
                if (this$message == null) {
                    if (other$message != null) {
                        return false;
                    }
                } else if (!this$message.equals(other$message)) {
                    return false;
                }

                Object this$result = this.getResult();
                Object other$result = other.getResult();
                if (this$result == null) {
                    if (other$result != null) {
                        return false;
                    }
                } else if (!this$result.equals(other$result)) {
                    return false;
                }

                return true;
            }
        }
    }

    protected boolean canEqual(final Object other) {
        return other instanceof RestResponseDTO;
    }

    public int hashCode() {
        int PRIME = 59;
        int result = 1;
        result = result * 59 + (this.isError() ? 79 : 97);
        result = result * 59 + this.getStatusCode();
        Object $message = this.getMessage();
        result = result * 59 + ($message == null ? 43 : $message.hashCode());
        Object $result = this.getResult();
        result = result * 59 + ($result == null ? 43 : $result.hashCode());
        return result;
    }

    public String toString() {
        String var10000 = this.getMessage();
        return "RestResponseDTO(message=" + var10000 + ", isError=" + this.isError() + ", statusCode=" + this.getStatusCode() + ", result=" + this.getResult() + ")";
    }

    public RestResponseDTO() {
    }
}

