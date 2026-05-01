package org.pooya.commonsvc.model.redis;

import org.springframework.data.annotation.Id;
import org.springframework.data.redis.core.RedisHash;
import org.springframework.data.redis.core.index.Indexed;

@RedisHash(
        value = "OtpRequestRedisDTO",
        timeToLive = 900L
)
public class OtpRequestRedisDTO {
    @Id
    private String code;
    @Indexed
    private String nationalCode;
    private Long otpType;
    private String password;
    private String rrn;
    private String orderTrace;
    private String stan;

    public static OtpRequestRedisDTOBuilder builder() {
        return new OtpRequestRedisDTOBuilder();
    }

    public String getCode() {
        return this.code;
    }

    public String getNationalCode() {
        return this.nationalCode;
    }

    public Long getOtpType() {
        return this.otpType;
    }

    public String getPassword() {
        return this.password;
    }

    public String getRrn() {
        return this.rrn;
    }

    public String getOrderTrace() {
        return this.orderTrace;
    }

    public String getStan() {
        return this.stan;
    }

    public void setCode(final String code) {
        this.code = code;
    }

    public void setNationalCode(final String nationalCode) {
        this.nationalCode = nationalCode;
    }

    public void setOtpType(final Long otpType) {
        this.otpType = otpType;
    }

    public void setPassword(final String password) {
        this.password = password;
    }

    public void setRrn(final String rrn) {
        this.rrn = rrn;
    }

    public void setOrderTrace(final String orderTrace) {
        this.orderTrace = orderTrace;
    }

    public void setStan(final String stan) {
        this.stan = stan;
    }

    public boolean equals(final Object o) {
        if (o == this) {
            return true;
        } else if (!(o instanceof OtpRequestRedisDTO)) {
            return false;
        } else {
            OtpRequestRedisDTO other = (OtpRequestRedisDTO)o;
            if (!other.canEqual(this)) {
                return false;
            } else {
                Object this$otpType = this.getOtpType();
                Object other$otpType = other.getOtpType();
                if (this$otpType == null) {
                    if (other$otpType != null) {
                        return false;
                    }
                } else if (!this$otpType.equals(other$otpType)) {
                    return false;
                }

                Object this$code = this.getCode();
                Object other$code = other.getCode();
                if (this$code == null) {
                    if (other$code != null) {
                        return false;
                    }
                } else if (!this$code.equals(other$code)) {
                    return false;
                }

                Object this$nationalCode = this.getNationalCode();
                Object other$nationalCode = other.getNationalCode();
                if (this$nationalCode == null) {
                    if (other$nationalCode != null) {
                        return false;
                    }
                } else if (!this$nationalCode.equals(other$nationalCode)) {
                    return false;
                }

                Object this$password = this.getPassword();
                Object other$password = other.getPassword();
                if (this$password == null) {
                    if (other$password != null) {
                        return false;
                    }
                } else if (!this$password.equals(other$password)) {
                    return false;
                }

                Object this$rrn = this.getRrn();
                Object other$rrn = other.getRrn();
                if (this$rrn == null) {
                    if (other$rrn != null) {
                        return false;
                    }
                } else if (!this$rrn.equals(other$rrn)) {
                    return false;
                }

                Object this$orderTrace = this.getOrderTrace();
                Object other$orderTrace = other.getOrderTrace();
                if (this$orderTrace == null) {
                    if (other$orderTrace != null) {
                        return false;
                    }
                } else if (!this$orderTrace.equals(other$orderTrace)) {
                    return false;
                }

                Object this$stan = this.getStan();
                Object other$stan = other.getStan();
                if (this$stan == null) {
                    if (other$stan != null) {
                        return false;
                    }
                } else if (!this$stan.equals(other$stan)) {
                    return false;
                }

                return true;
            }
        }
    }

    protected boolean canEqual(final Object other) {
        return other instanceof OtpRequestRedisDTO;
    }

    public int hashCode() {
        int PRIME = 59;
        int result = 1;
        Object $otpType = this.getOtpType();
        result = result * 59 + ($otpType == null ? 43 : $otpType.hashCode());
        Object $code = this.getCode();
        result = result * 59 + ($code == null ? 43 : $code.hashCode());
        Object $nationalCode = this.getNationalCode();
        result = result * 59 + ($nationalCode == null ? 43 : $nationalCode.hashCode());
        Object $password = this.getPassword();
        result = result * 59 + ($password == null ? 43 : $password.hashCode());
        Object $rrn = this.getRrn();
        result = result * 59 + ($rrn == null ? 43 : $rrn.hashCode());
        Object $orderTrace = this.getOrderTrace();
        result = result * 59 + ($orderTrace == null ? 43 : $orderTrace.hashCode());
        Object $stan = this.getStan();
        result = result * 59 + ($stan == null ? 43 : $stan.hashCode());
        return result;
    }

    public String toString() {
        String var10000 = this.getCode();
        return "OtpRequestRedisDTO(code=" + var10000 + ", nationalCode=" + this.getNationalCode() + ", otpType=" + this.getOtpType() + ", password=" + this.getPassword() + ", rrn=" + this.getRrn() + ", orderTrace=" + this.getOrderTrace() + ", stan=" + this.getStan() + ")";
    }

    public OtpRequestRedisDTO(final String code, final String nationalCode, final Long otpType, final String password, final String rrn, final String orderTrace, final String stan) {
        this.code = code;
        this.nationalCode = nationalCode;
        this.otpType = otpType;
        this.password = password;
        this.rrn = rrn;
        this.orderTrace = orderTrace;
        this.stan = stan;
    }

    public OtpRequestRedisDTO() {
    }

    public static class OtpRequestRedisDTOBuilder {
        private String code;
        private String nationalCode;
        private Long otpType;
        private String password;
        private String rrn;
        private String orderTrace;
        private String stan;

        OtpRequestRedisDTOBuilder() {
        }

        public OtpRequestRedisDTOBuilder code(final String code) {
            this.code = code;
            return this;
        }

        public OtpRequestRedisDTOBuilder nationalCode(final String nationalCode) {
            this.nationalCode = nationalCode;
            return this;
        }

        public OtpRequestRedisDTOBuilder otpType(final Long otpType) {
            this.otpType = otpType;
            return this;
        }

        public OtpRequestRedisDTOBuilder password(final String password) {
            this.password = password;
            return this;
        }

        public OtpRequestRedisDTOBuilder rrn(final String rrn) {
            this.rrn = rrn;
            return this;
        }

        public OtpRequestRedisDTOBuilder orderTrace(final String orderTrace) {
            this.orderTrace = orderTrace;
            return this;
        }

        public OtpRequestRedisDTOBuilder stan(final String stan) {
            this.stan = stan;
            return this;
        }

        public OtpRequestRedisDTO build() {
            return new OtpRequestRedisDTO(this.code, this.nationalCode, this.otpType, this.password, this.rrn, this.orderTrace, this.stan);
        }

        public String toString() {
            return "OtpRequestRedisDTO.OtpRequestRedisDTOBuilder(code=" + this.code + ", nationalCode=" + this.nationalCode + ", otpType=" + this.otpType + ", password=" + this.password + ", rrn=" + this.rrn + ", orderTrace=" + this.orderTrace + ", stan=" + this.stan + ")";
        }
    }
}
