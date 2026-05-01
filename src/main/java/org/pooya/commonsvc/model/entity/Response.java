package org.pooya.commonsvc.model.entity;

public class Response<DATA_TYPE> {
    private String message;
    private int code;
    private DATA_TYPE data;

    public static Response success() {
        return builder().code(0).build();
    }

    public static Response success(Object data) {
        return builder().code(0).data(data).build();
    }

    public static Response success(Object data, String message) {
        return builder().code(0).data(data).message(message).build();
    }

    public static Response success(String message) {
        return builder().code(0).message(message).build();
    }

    public static Response error() {
        return builder().code(500).build();
    }

    public static Response error(Object data) {
        return builder().code(500).data(data).build();
    }

    public static Response error(Object data, String message) {
        return builder().code(500).data(data).message(message).build();
    }

    public static Response error(String message) {
        return builder().code(500).message(message).build();
    }

    public static Response businessError() {
        return builder().code(500).build();
    }

    public static Response businessError(Object data) {
        return builder().code(501).data(data).build();
    }

    public static Response businessError(Object data, String message) {
        return builder().code(501).data(data).message(message).build();
    }

    public static Response businessError(String message) {
        return builder().code(501).message(message).build();
    }

    Response(final String message, final int code, final DATA_TYPE data) {
        this.message = message;
        this.code = code;
        this.data = data;
    }

    public static <DATA_TYPE> ResponseBuilder<DATA_TYPE> builder() {
        return new ResponseBuilder<DATA_TYPE>();
    }

    public String getMessage() {
        return this.message;
    }

    public int getCode() {
        return this.code;
    }

    public DATA_TYPE getData() {
        return this.data;
    }

    public void setMessage(final String message) {
        this.message = message;
    }

    public void setCode(final int code) {
        this.code = code;
    }

    public void setData(final DATA_TYPE data) {
        this.data = data;
    }

    public boolean equals(final Object o) {
        if (o == this) {
            return true;
        } else if (!(o instanceof Response)) {
            return false;
        } else {
            Response<?> other = (Response)o;
            if (!other.canEqual(this)) {
                return false;
            } else if (this.getCode() != other.getCode()) {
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

                Object this$data = this.getData();
                Object other$data = other.getData();
                if (this$data == null) {
                    if (other$data != null) {
                        return false;
                    }
                } else if (!this$data.equals(other$data)) {
                    return false;
                }

                return true;
            }
        }
    }

    protected boolean canEqual(final Object other) {
        return other instanceof Response;
    }

    public int hashCode() {
        int PRIME = 59;
        int result = 1;
        result = result * 59 + this.getCode();
        Object $message = this.getMessage();
        result = result * 59 + ($message == null ? 43 : $message.hashCode());
        Object $data = this.getData();
        result = result * 59 + ($data == null ? 43 : $data.hashCode());
        return result;
    }

    public String toString() {
        String var10000 = this.getMessage();
        return "Response(message=" + var10000 + ", code=" + this.getCode() + ", data=" + this.getData() + ")";
    }

    public static class ResponseBuilder<DATA_TYPE> {
        private String message;
        private int code;
        private DATA_TYPE data;

        ResponseBuilder() {
        }

        public ResponseBuilder<DATA_TYPE> message(final String message) {
            this.message = message;
            return this;
        }

        public ResponseBuilder<DATA_TYPE> code(final int code) {
            this.code = code;
            return this;
        }

        public ResponseBuilder<DATA_TYPE> data(final DATA_TYPE data) {
            this.data = data;
            return this;
        }

        public Response<DATA_TYPE> build() {
            return new Response<DATA_TYPE>(this.message, this.code, this.data);
        }

        public String toString() {
            return "Response.ResponseBuilder(message=" + this.message + ", code=" + this.code + ", data=" + this.data + ")";
        }
    }
}

