package org.pooya.commonsvc.model.entity;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.Table;
import jakarta.persistence.Temporal;
import jakarta.persistence.TemporalType;
import java.io.Serializable;
import java.util.Date;

@Entity
@Table(
        name = "USERS"
)
public class User implements Serializable {
    @Id
    @GeneratedValue(
            strategy = GenerationType.IDENTITY
    )
    private Long id;
    @Column(
            name = "channeltype"
    )
    private Long channelType;
    @Column(
            name = "provider"
    )
    private Long provider;
    @Column(
            name = "username"
    )
    private String username;
    @Column(
            name = "password"
    )
    private String password;
    @Column(
            name = "isactive"
    )
    private Boolean isActive;
    @Column(
            name = "expiredate"
    )
    @Temporal(TemporalType.TIMESTAMP)
    private Date expireDate;
    @Column(
            name = "lastactivejwttoken"
    )
    private String lastActiveJwtToken;
    @Column(
            name = "supportmobilenumber"
    )
    private String supportMobileNumber;
    @Column(
            name = "SECRETKEY"
    )
    private String secretKey;
    @Column(
            name = "faillogincount"
    )
    private Integer failLoginCount;
    @Column(
            name = "createdate"
    )
    private Date createdDate;
    @Column(
            name = "ISPLAIN"
    )
    private Boolean isPlain;

    public Long getId() {
        return this.id;
    }

    public Long getChannelType() {
        return this.channelType;
    }

    public Long getProvider() {
        return this.provider;
    }

    public String getUsername() {
        return this.username;
    }

    public String getPassword() {
        return this.password;
    }

    public Boolean getIsActive() {
        return this.isActive;
    }

    public Date getExpireDate() {
        return this.expireDate;
    }

    public String getLastActiveJwtToken() {
        return this.lastActiveJwtToken;
    }

    public String getSupportMobileNumber() {
        return this.supportMobileNumber;
    }

    public String getSecretKey() {
        return this.secretKey;
    }

    public Integer getFailLoginCount() {
        return this.failLoginCount;
    }

    public Date getCreatedDate() {
        return this.createdDate;
    }

    public Boolean getIsPlain() {
        return this.isPlain;
    }

    public void setId(final Long id) {
        this.id = id;
    }

    public void setChannelType(final Long channelType) {
        this.channelType = channelType;
    }

    public void setProvider(final Long provider) {
        this.provider = provider;
    }

    public void setUsername(final String username) {
        this.username = username;
    }

    public void setPassword(final String password) {
        this.password = password;
    }

    public void setIsActive(final Boolean isActive) {
        this.isActive = isActive;
    }

    public void setExpireDate(final Date expireDate) {
        this.expireDate = expireDate;
    }

    public void setLastActiveJwtToken(final String lastActiveJwtToken) {
        this.lastActiveJwtToken = lastActiveJwtToken;
    }

    public void setSupportMobileNumber(final String supportMobileNumber) {
        this.supportMobileNumber = supportMobileNumber;
    }

    public void setSecretKey(final String secretKey) {
        this.secretKey = secretKey;
    }

    public void setFailLoginCount(final Integer failLoginCount) {
        this.failLoginCount = failLoginCount;
    }

    public void setCreatedDate(final Date createdDate) {
        this.createdDate = createdDate;
    }

    public void setIsPlain(final Boolean isPlain) {
        this.isPlain = isPlain;
    }

    public boolean equals(final Object o) {
        if (o == this) {
            return true;
        } else if (!(o instanceof User)) {
            return false;
        } else {
            User other = (User)o;
            if (!other.canEqual(this)) {
                return false;
            } else {
                Object this$id = this.getId();
                Object other$id = other.getId();
                if (this$id == null) {
                    if (other$id != null) {
                        return false;
                    }
                } else if (!this$id.equals(other$id)) {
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

                Object this$provider = this.getProvider();
                Object other$provider = other.getProvider();
                if (this$provider == null) {
                    if (other$provider != null) {
                        return false;
                    }
                } else if (!this$provider.equals(other$provider)) {
                    return false;
                }

                Object this$isActive = this.getIsActive();
                Object other$isActive = other.getIsActive();
                if (this$isActive == null) {
                    if (other$isActive != null) {
                        return false;
                    }
                } else if (!this$isActive.equals(other$isActive)) {
                    return false;
                }

                Object this$failLoginCount = this.getFailLoginCount();
                Object other$failLoginCount = other.getFailLoginCount();
                if (this$failLoginCount == null) {
                    if (other$failLoginCount != null) {
                        return false;
                    }
                } else if (!this$failLoginCount.equals(other$failLoginCount)) {
                    return false;
                }

                Object this$isPlain = this.getIsPlain();
                Object other$isPlain = other.getIsPlain();
                if (this$isPlain == null) {
                    if (other$isPlain != null) {
                        return false;
                    }
                } else if (!this$isPlain.equals(other$isPlain)) {
                    return false;
                }

                Object this$username = this.getUsername();
                Object other$username = other.getUsername();
                if (this$username == null) {
                    if (other$username != null) {
                        return false;
                    }
                } else if (!this$username.equals(other$username)) {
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

                Object this$expireDate = this.getExpireDate();
                Object other$expireDate = other.getExpireDate();
                if (this$expireDate == null) {
                    if (other$expireDate != null) {
                        return false;
                    }
                } else if (!this$expireDate.equals(other$expireDate)) {
                    return false;
                }

                Object this$lastActiveJwtToken = this.getLastActiveJwtToken();
                Object other$lastActiveJwtToken = other.getLastActiveJwtToken();
                if (this$lastActiveJwtToken == null) {
                    if (other$lastActiveJwtToken != null) {
                        return false;
                    }
                } else if (!this$lastActiveJwtToken.equals(other$lastActiveJwtToken)) {
                    return false;
                }

                Object this$supportMobileNumber = this.getSupportMobileNumber();
                Object other$supportMobileNumber = other.getSupportMobileNumber();
                if (this$supportMobileNumber == null) {
                    if (other$supportMobileNumber != null) {
                        return false;
                    }
                } else if (!this$supportMobileNumber.equals(other$supportMobileNumber)) {
                    return false;
                }

                Object this$secretKey = this.getSecretKey();
                Object other$secretKey = other.getSecretKey();
                if (this$secretKey == null) {
                    if (other$secretKey != null) {
                        return false;
                    }
                } else if (!this$secretKey.equals(other$secretKey)) {
                    return false;
                }

                Object this$createdDate = this.getCreatedDate();
                Object other$createdDate = other.getCreatedDate();
                if (this$createdDate == null) {
                    if (other$createdDate != null) {
                        return false;
                    }
                } else if (!this$createdDate.equals(other$createdDate)) {
                    return false;
                }

                return true;
            }
        }
    }

    protected boolean canEqual(final Object other) {
        return other instanceof User;
    }

    public int hashCode() {
        int PRIME = 59;
        int result = 1;
        Object $id = this.getId();
        result = result * 59 + ($id == null ? 43 : $id.hashCode());
        Object $channelType = this.getChannelType();
        result = result * 59 + ($channelType == null ? 43 : $channelType.hashCode());
        Object $provider = this.getProvider();
        result = result * 59 + ($provider == null ? 43 : $provider.hashCode());
        Object $isActive = this.getIsActive();
        result = result * 59 + ($isActive == null ? 43 : $isActive.hashCode());
        Object $failLoginCount = this.getFailLoginCount();
        result = result * 59 + ($failLoginCount == null ? 43 : $failLoginCount.hashCode());
        Object $isPlain = this.getIsPlain();
        result = result * 59 + ($isPlain == null ? 43 : $isPlain.hashCode());
        Object $username = this.getUsername();
        result = result * 59 + ($username == null ? 43 : $username.hashCode());
        Object $password = this.getPassword();
        result = result * 59 + ($password == null ? 43 : $password.hashCode());
        Object $expireDate = this.getExpireDate();
        result = result * 59 + ($expireDate == null ? 43 : $expireDate.hashCode());
        Object $lastActiveJwtToken = this.getLastActiveJwtToken();
        result = result * 59 + ($lastActiveJwtToken == null ? 43 : $lastActiveJwtToken.hashCode());
        Object $supportMobileNumber = this.getSupportMobileNumber();
        result = result * 59 + ($supportMobileNumber == null ? 43 : $supportMobileNumber.hashCode());
        Object $secretKey = this.getSecretKey();
        result = result * 59 + ($secretKey == null ? 43 : $secretKey.hashCode());
        Object $createdDate = this.getCreatedDate();
        result = result * 59 + ($createdDate == null ? 43 : $createdDate.hashCode());
        return result;
    }

    public String toString() {
        Long var10000 = this.getId();
        return "User(id=" + var10000 + ", channelType=" + this.getChannelType() + ", provider=" + this.getProvider() + ", username=" + this.getUsername() + ", password=" + this.getPassword() + ", isActive=" + this.getIsActive() + ", expireDate=" + this.getExpireDate() + ", lastActiveJwtToken=" + this.getLastActiveJwtToken() + ", supportMobileNumber=" + this.getSupportMobileNumber() + ", secretKey=" + this.getSecretKey() + ", failLoginCount=" + this.getFailLoginCount() + ", createdDate=" + this.getCreatedDate() + ", isPlain=" + this.getIsPlain() + ")";
    }

    public User() {
    }

    public User(final Long id, final Long channelType, final Long provider, final String username, final String password, final Boolean isActive, final Date expireDate, final String lastActiveJwtToken, final String supportMobileNumber, final String secretKey, final Integer failLoginCount, final Date createdDate, final Boolean isPlain) {
        this.id = id;
        this.channelType = channelType;
        this.provider = provider;
        this.username = username;
        this.password = password;
        this.isActive = isActive;
        this.expireDate = expireDate;
        this.lastActiveJwtToken = lastActiveJwtToken;
        this.supportMobileNumber = supportMobileNumber;
        this.secretKey = secretKey;
        this.failLoginCount = failLoginCount;
        this.createdDate = createdDate;
        this.isPlain = isPlain;
    }
}
