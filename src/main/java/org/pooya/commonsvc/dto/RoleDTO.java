package org.pooya.commonsvc.dto;


import com.fasterxml.jackson.annotation.JsonFormat;
import jakarta.persistence.Temporal;
import jakarta.persistence.TemporalType;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Size;
import java.io.Serializable;
import java.util.Date;

public class RoleDTO implements Serializable {
    private Long id;
    private @NotNull(
            message = "invalid name"
    ) @Size(
            max = 50
    ) String name;
    private String enKey;
    private @NotNull(
            message = "invalid code"
    ) @Size(
            max = 20
    ) String code;
    @Temporal(TemporalType.TIMESTAMP)
    @JsonFormat(
            pattern = "yyyy-MM-dd'T'HH:mm:ss"
    )
    private @NotNull(
            message = "invalid date time"
    ) Date createdAt;
    private @NotNull Long createdBy;
    @Temporal(TemporalType.TIMESTAMP)
    @JsonFormat(
            pattern = "yyyy-MM-dd'T'HH:mm:ss"
    )
    private Date modifiedAt;
    private Long modifiedBy;
    private Boolean isDefault = false;

    public boolean equals(Object obj) {
        if (obj == null) {
            return false;
        } else if (obj.getClass() != this.getClass()) {
            return false;
        } else {
            RoleDTO other = (RoleDTO)obj;
            if (this.getId() == null) {
                if (other.getId() != null) {
                    return false;
                }
            } else if (!this.getId().equals(other.getId())) {
                return false;
            }

            return true;
        }
    }

    public int hashCode() {
        int hash = 3;
        hash = 53 * hash + (this.getId() != null ? this.getId().hashCode() : 0);
        return hash;
    }

    public RoleDTO() {
    }

    public Long getId() {
        return this.id;
    }

    public String getName() {
        return this.name;
    }

    public String getEnKey() {
        return this.enKey;
    }

    public String getCode() {
        return this.code;
    }

    public Date getCreatedAt() {
        return this.createdAt;
    }

    public Long getCreatedBy() {
        return this.createdBy;
    }

    public Date getModifiedAt() {
        return this.modifiedAt;
    }

    public Long getModifiedBy() {
        return this.modifiedBy;
    }

    public Boolean getIsDefault() {
        return this.isDefault;
    }

    public void setId(final Long id) {
        this.id = id;
    }

    public void setName(final String name) {
        this.name = name;
    }

    public void setEnKey(final String enKey) {
        this.enKey = enKey;
    }

    public void setCode(final String code) {
        this.code = code;
    }

    @JsonFormat(
            pattern = "yyyy-MM-dd'T'HH:mm:ss"
    )
    public void setCreatedAt(final Date createdAt) {
        this.createdAt = createdAt;
    }

    public void setCreatedBy(final Long createdBy) {
        this.createdBy = createdBy;
    }

    @JsonFormat(
            pattern = "yyyy-MM-dd'T'HH:mm:ss"
    )
    public void setModifiedAt(final Date modifiedAt) {
        this.modifiedAt = modifiedAt;
    }

    public void setModifiedBy(final Long modifiedBy) {
        this.modifiedBy = modifiedBy;
    }

    public void setIsDefault(final Boolean isDefault) {
        this.isDefault = isDefault;
    }

    public String toString() {
        Long var10000 = this.getId();
        return "RoleDTO(id=" + var10000 + ", name=" + this.getName() + ", enKey=" + this.getEnKey() + ", code=" + this.getCode() + ", createdAt=" + this.getCreatedAt() + ", createdBy=" + this.getCreatedBy() + ", modifiedAt=" + this.getModifiedAt() + ", modifiedBy=" + this.getModifiedBy() + ", isDefault=" + this.getIsDefault() + ")";
    }
}
