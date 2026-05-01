package org.pooya.commonsvc.dto;


public class OtpResponseDTO {
    private String otp_main;
    private String otp_second;
    private String description;
    private int currentChannelTypeID;

    public OtpResponseDTO() {
    }

    public String getOtp_main() {
        return this.otp_main;
    }

    public String getOtp_second() {
        return this.otp_second;
    }

    public String getDescription() {
        return this.description;
    }

    public int getCurrentChannelTypeID() {
        return this.currentChannelTypeID;
    }

    public void setOtp_main(final String otp_main) {
        this.otp_main = otp_main;
    }

    public void setOtp_second(final String otp_second) {
        this.otp_second = otp_second;
    }

    public void setDescription(final String description) {
        this.description = description;
    }

    public void setCurrentChannelTypeID(final int currentChannelTypeID) {
        this.currentChannelTypeID = currentChannelTypeID;
    }

    public boolean equals(final Object o) {
        if (o == this) {
            return true;
        } else if (!(o instanceof OtpResponseDTO)) {
            return false;
        } else {
            OtpResponseDTO other = (OtpResponseDTO)o;
            if (!other.canEqual(this)) {
                return false;
            } else if (this.getCurrentChannelTypeID() != other.getCurrentChannelTypeID()) {
                return false;
            } else {
                Object this$otp_main = this.getOtp_main();
                Object other$otp_main = other.getOtp_main();
                if (this$otp_main == null) {
                    if (other$otp_main != null) {
                        return false;
                    }
                } else if (!this$otp_main.equals(other$otp_main)) {
                    return false;
                }

                Object this$otp_second = this.getOtp_second();
                Object other$otp_second = other.getOtp_second();
                if (this$otp_second == null) {
                    if (other$otp_second != null) {
                        return false;
                    }
                } else if (!this$otp_second.equals(other$otp_second)) {
                    return false;
                }

                Object this$description = this.getDescription();
                Object other$description = other.getDescription();
                if (this$description == null) {
                    if (other$description != null) {
                        return false;
                    }
                } else if (!this$description.equals(other$description)) {
                    return false;
                }

                return true;
            }
        }
    }

    protected boolean canEqual(final Object other) {
        return other instanceof OtpResponseDTO;
    }

    public int hashCode() {
        int PRIME = 59;
        int result = 1;
        result = result * 59 + this.getCurrentChannelTypeID();
        Object $otp_main = this.getOtp_main();
        result = result * 59 + ($otp_main == null ? 43 : $otp_main.hashCode());
        Object $otp_second = this.getOtp_second();
        result = result * 59 + ($otp_second == null ? 43 : $otp_second.hashCode());
        Object $description = this.getDescription();
        result = result * 59 + ($description == null ? 43 : $description.hashCode());
        return result;
    }

    public String toString() {
        String var10000 = this.getOtp_main();
        return "OtpResponseDTO(otp_main=" + var10000 + ", otp_second=" + this.getOtp_second() + ", description=" + this.getDescription() + ", currentChannelTypeID=" + this.getCurrentChannelTypeID() + ")";
    }
}

