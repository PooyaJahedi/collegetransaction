package org.pooya.commonsvc.dto;


public class OtpRequestDTO {
    private String nationalCode;
    private String mobileNumber;

    public OtpRequestDTO() {
    }

    public String getNationalCode() {
        return this.nationalCode;
    }

    public String getMobileNumber() {
        return this.mobileNumber;
    }

    public void setNationalCode(final String nationalCode) {
        this.nationalCode = nationalCode;
    }

    public void setMobileNumber(final String mobileNumber) {
        this.mobileNumber = mobileNumber;
    }

    public boolean equals(final Object o) {
        if (o == this) {
            return true;
        } else if (!(o instanceof OtpRequestDTO)) {
            return false;
        } else {
            OtpRequestDTO other = (OtpRequestDTO)o;
            if (!other.canEqual(this)) {
                return false;
            } else {
                Object this$nationalCode = this.getNationalCode();
                Object other$nationalCode = other.getNationalCode();
                if (this$nationalCode == null) {
                    if (other$nationalCode != null) {
                        return false;
                    }
                } else if (!this$nationalCode.equals(other$nationalCode)) {
                    return false;
                }

                Object this$mobileNumber = this.getMobileNumber();
                Object other$mobileNumber = other.getMobileNumber();
                if (this$mobileNumber == null) {
                    if (other$mobileNumber != null) {
                        return false;
                    }
                } else if (!this$mobileNumber.equals(other$mobileNumber)) {
                    return false;
                }

                return true;
            }
        }
    }

    protected boolean canEqual(final Object other) {
        return other instanceof OtpRequestDTO;
    }

    public int hashCode() {
        int PRIME = 59;
        int result = 1;
        Object $nationalCode = this.getNationalCode();
        result = result * 59 + ($nationalCode == null ? 43 : $nationalCode.hashCode());
        Object $mobileNumber = this.getMobileNumber();
        result = result * 59 + ($mobileNumber == null ? 43 : $mobileNumber.hashCode());
        return result;
    }

    public String toString() {
        String var10000 = this.getNationalCode();
        return "OtpRequestDTO(nationalCode=" + var10000 + ", mobileNumber=" + this.getMobileNumber() + ")";
    }
}

