package org.pooya.commonsvc.dto;


import java.io.Serializable;

public class TokenObj implements Serializable {
    private String id;
    private String token;
    private String nationalCode;
    private String mobileNumber;
    private long expireTime;
    private String terminalNumber;
    private long terminalId;
    private String channelType;
    private Long provider;
    private String iin;
    private String user;

    public String getId() {
        return this.id;
    }

    public String getToken() {
        return this.token;
    }

    public String getNationalCode() {
        return this.nationalCode;
    }

    public String getMobileNumber() {
        return this.mobileNumber;
    }

    public long getExpireTime() {
        return this.expireTime;
    }

    public String getTerminalNumber() {
        return this.terminalNumber;
    }

    public long getTerminalId() {
        return this.terminalId;
    }

    public String getChannelType() {
        return this.channelType;
    }

    public Long getProvider() {
        return this.provider;
    }

    public String getIin() {
        return this.iin;
    }

    public String getUser() {
        return this.user;
    }

    public void setId(final String id) {
        this.id = id;
    }

    public void setToken(final String token) {
        this.token = token;
    }

    public void setNationalCode(final String nationalCode) {
        this.nationalCode = nationalCode;
    }

    public void setMobileNumber(final String mobileNumber) {
        this.mobileNumber = mobileNumber;
    }

    public void setExpireTime(final long expireTime) {
        this.expireTime = expireTime;
    }

    public void setTerminalNumber(final String terminalNumber) {
        this.terminalNumber = terminalNumber;
    }

    public void setTerminalId(final long terminalId) {
        this.terminalId = terminalId;
    }

    public void setChannelType(final String channelType) {
        this.channelType = channelType;
    }

    public void setProvider(final Long provider) {
        this.provider = provider;
    }

    public void setIin(final String iin) {
        this.iin = iin;
    }

    public void setUser(final String user) {
        this.user = user;
    }

    public boolean equals(final Object o) {
        if (o == this) {
            return true;
        } else if (!(o instanceof TokenObj)) {
            return false;
        } else {
            TokenObj other = (TokenObj)o;
            if (!other.canEqual(this)) {
                return false;
            } else if (this.getExpireTime() != other.getExpireTime()) {
                return false;
            } else if (this.getTerminalId() != other.getTerminalId()) {
                return false;
            } else {
                Object this$provider = this.getProvider();
                Object other$provider = other.getProvider();
                if (this$provider == null) {
                    if (other$provider != null) {
                        return false;
                    }
                } else if (!this$provider.equals(other$provider)) {
                    return false;
                }

                Object this$id = this.getId();
                Object other$id = other.getId();
                if (this$id == null) {
                    if (other$id != null) {
                        return false;
                    }
                } else if (!this$id.equals(other$id)) {
                    return false;
                }

                Object this$token = this.getToken();
                Object other$token = other.getToken();
                if (this$token == null) {
                    if (other$token != null) {
                        return false;
                    }
                } else if (!this$token.equals(other$token)) {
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

                Object this$mobileNumber = this.getMobileNumber();
                Object other$mobileNumber = other.getMobileNumber();
                if (this$mobileNumber == null) {
                    if (other$mobileNumber != null) {
                        return false;
                    }
                } else if (!this$mobileNumber.equals(other$mobileNumber)) {
                    return false;
                }

                Object this$terminalNumber = this.getTerminalNumber();
                Object other$terminalNumber = other.getTerminalNumber();
                if (this$terminalNumber == null) {
                    if (other$terminalNumber != null) {
                        return false;
                    }
                } else if (!this$terminalNumber.equals(other$terminalNumber)) {
                    return false;
                }

                Object this$channelType = this.getChannelType();
                Object other$channelType = other.getChannelType();
                if (this$channelType == null) {
                    if (other$channelType != null) {
                        return false;
                    }
                } else if (!this$channelType.equals(other$channelType)) {
                    return false;
                }

                Object this$iin = this.getIin();
                Object other$iin = other.getIin();
                if (this$iin == null) {
                    if (other$iin != null) {
                        return false;
                    }
                } else if (!this$iin.equals(other$iin)) {
                    return false;
                }

                Object this$user = this.getUser();
                Object other$user = other.getUser();
                if (this$user == null) {
                    if (other$user != null) {
                        return false;
                    }
                } else if (!this$user.equals(other$user)) {
                    return false;
                }

                return true;
            }
        }
    }

    protected boolean canEqual(final Object other) {
        return other instanceof TokenObj;
    }

    public int hashCode() {
        int PRIME = 59;
        int result = 1;
        long $expireTime = this.getExpireTime();
        result = result * 59 + (int)($expireTime >>> 32 ^ $expireTime);
        long $terminalId = this.getTerminalId();
        result = result * 59 + (int)($terminalId >>> 32 ^ $terminalId);
        Object $provider = this.getProvider();
        result = result * 59 + ($provider == null ? 43 : $provider.hashCode());
        Object $id = this.getId();
        result = result * 59 + ($id == null ? 43 : $id.hashCode());
        Object $token = this.getToken();
        result = result * 59 + ($token == null ? 43 : $token.hashCode());
        Object $nationalCode = this.getNationalCode();
        result = result * 59 + ($nationalCode == null ? 43 : $nationalCode.hashCode());
        Object $mobileNumber = this.getMobileNumber();
        result = result * 59 + ($mobileNumber == null ? 43 : $mobileNumber.hashCode());
        Object $terminalNumber = this.getTerminalNumber();
        result = result * 59 + ($terminalNumber == null ? 43 : $terminalNumber.hashCode());
        Object $channelType = this.getChannelType();
        result = result * 59 + ($channelType == null ? 43 : $channelType.hashCode());
        Object $iin = this.getIin();
        result = result * 59 + ($iin == null ? 43 : $iin.hashCode());
        Object $user = this.getUser();
        result = result * 59 + ($user == null ? 43 : $user.hashCode());
        return result;
    }

    public String toString() {
        String var10000 = this.getId();
        return "TokenObj(id=" + var10000 + ", token=" + this.getToken() + ", nationalCode=" + this.getNationalCode() + ", mobileNumber=" + this.getMobileNumber() + ", expireTime=" + this.getExpireTime() + ", terminalNumber=" + this.getTerminalNumber() + ", terminalId=" + this.getTerminalId() + ", channelType=" + this.getChannelType() + ", provider=" + this.getProvider() + ", iin=" + this.getIin() + ", user=" + this.getUser() + ")";
    }

    public TokenObj(final String id, final String token, final String nationalCode, final String mobileNumber, final long expireTime, final String terminalNumber, final long terminalId, final String channelType, final Long provider, final String iin, final String user) {
        this.id = id;
        this.token = token;
        this.nationalCode = nationalCode;
        this.mobileNumber = mobileNumber;
        this.expireTime = expireTime;
        this.terminalNumber = terminalNumber;
        this.terminalId = terminalId;
        this.channelType = channelType;
        this.provider = provider;
        this.iin = iin;
        this.user = user;
    }

    public TokenObj() {
    }
}

