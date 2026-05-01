package org.pooya.commonsvc.dto;


public class ResultDTO {
    private Boolean status;
    private Integer responseCode;
    private Object data;

    public Boolean getStatus() {
        return this.status;
    }

    public Integer getResponseCode() {
        return this.responseCode;
    }

    public Object getData() {
        return this.data;
    }

    public void setStatus(final Boolean status) {
        this.status = status;
    }

    public void setResponseCode(final Integer responseCode) {
        this.responseCode = responseCode;
    }

    public void setData(final Object data) {
        this.data = data;
    }

    public boolean equals(final Object o) {
        if (o == this) {
            return true;
        } else if (!(o instanceof ResultDTO)) {
            return false;
        } else {
            ResultDTO other = (ResultDTO)o;
            if (!other.canEqual(this)) {
                return false;
            } else {
                Object this$status = this.getStatus();
                Object other$status = other.getStatus();
                if (this$status == null) {
                    if (other$status != null) {
                        return false;
                    }
                } else if (!this$status.equals(other$status)) {
                    return false;
                }

                Object this$responseCode = this.getResponseCode();
                Object other$responseCode = other.getResponseCode();
                if (this$responseCode == null) {
                    if (other$responseCode != null) {
                        return false;
                    }
                } else if (!this$responseCode.equals(other$responseCode)) {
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
        return other instanceof ResultDTO;
    }

    public int hashCode() {
        int PRIME = 59;
        int result = 1;
        Object $status = this.getStatus();
        result = result * 59 + ($status == null ? 43 : $status.hashCode());
        Object $responseCode = this.getResponseCode();
        result = result * 59 + ($responseCode == null ? 43 : $responseCode.hashCode());
        Object $data = this.getData();
        result = result * 59 + ($data == null ? 43 : $data.hashCode());
        return result;
    }

    public String toString() {
        Boolean var10000 = this.getStatus();
        return "ResultDTO(status=" + var10000 + ", responseCode=" + this.getResponseCode() + ", data=" + this.getData() + ")";
    }

    public ResultDTO(final Boolean status, final Integer responseCode, final Object data) {
        this.status = status;
        this.responseCode = responseCode;
        this.data = data;
    }

    public ResultDTO() {
    }
}
