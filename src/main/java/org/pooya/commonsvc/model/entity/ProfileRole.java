package org.pooya.commonsvc.model.entity;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.Table;
import jakarta.persistence.Temporal;
import jakarta.persistence.TemporalType;
import jakarta.validation.constraints.NotNull;
import java.io.Serializable;
import java.util.Date;

@Table(
        name = "PROFILEROLE"
)
@Entity
public class ProfileRole implements Serializable {
    private static final long serialVersionUID = 1L;
    @Id
    @GeneratedValue(
            strategy = GenerationType.IDENTITY
    )
    @Column(
            name = "id",
            nullable = false
    )
    private Long id;
    @Column(
            name = "ROLE"
    )
    private @NotNull(
            message = "invalid role"
    ) Long role;
    @Column(
            name = "PROFILE"
    )
    private @NotNull(
            message = "invalid profile"
    ) Long profile;
    @Column(
            name = "ISACTIVE"
    )
    private @NotNull(
            message = "invalid is active"
    ) Boolean isActive;
    @Column(
            name = "CREATEDAT"
    )
    @Temporal(TemporalType.TIMESTAMP)
    private @NotNull(
            message = "invalid date time"
    ) Date createdAt;
    @Column(
            name = "CREATEDBY"
    )
    private Long createdBy;
    @Column(
            name = "MODIFIEDAT"
    )
    @Temporal(TemporalType.TIMESTAMP)
    private Date modifiedAt;
    @Column(
            name = "MODIFIEDBY"
    )
    private Long modifiedBy;

    public ProfileRole() {
    }

    public Long getId() {
        return this.id;
    }

    public Long getRole() {
        return this.role;
    }

    public Long getProfile() {
        return this.profile;
    }

    public Boolean getIsActive() {
        return this.isActive;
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

    public void setId(final Long id) {
        this.id = id;
    }

    public void setRole(final Long role) {
        this.role = role;
    }

    public void setProfile(final Long profile) {
        this.profile = profile;
    }

    public void setIsActive(final Boolean isActive) {
        this.isActive = isActive;
    }

    public void setCreatedAt(final Date createdAt) {
        this.createdAt = createdAt;
    }

    public void setCreatedBy(final Long createdBy) {
        this.createdBy = createdBy;
    }

    public void setModifiedAt(final Date modifiedAt) {
        this.modifiedAt = modifiedAt;
    }

    public void setModifiedBy(final Long modifiedBy) {
        this.modifiedBy = modifiedBy;
    }

    public boolean equals(final Object o) {
        if (o == this) {
            return true;
        } else if (!(o instanceof ProfileRole)) {
            return false;
        } else {
            ProfileRole other = (ProfileRole)o;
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

                Object this$role = this.getRole();
                Object other$role = other.getRole();
                if (this$role == null) {
                    if (other$role != null) {
                        return false;
                    }
                } else if (!this$role.equals(other$role)) {
                    return false;
                }

                Object this$profile = this.getProfile();
                Object other$profile = other.getProfile();
                if (this$profile == null) {
                    if (other$profile != null) {
                        return false;
                    }
                } else if (!this$profile.equals(other$profile)) {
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

                Object this$createdBy = this.getCreatedBy();
                Object other$createdBy = other.getCreatedBy();
                if (this$createdBy == null) {
                    if (other$createdBy != null) {
                        return false;
                    }
                } else if (!this$createdBy.equals(other$createdBy)) {
                    return false;
                }

                Object this$modifiedBy = this.getModifiedBy();
                Object other$modifiedBy = other.getModifiedBy();
                if (this$modifiedBy == null) {
                    if (other$modifiedBy != null) {
                        return false;
                    }
                } else if (!this$modifiedBy.equals(other$modifiedBy)) {
                    return false;
                }

                Object this$createdAt = this.getCreatedAt();
                Object other$createdAt = other.getCreatedAt();
                if (this$createdAt == null) {
                    if (other$createdAt != null) {
                        return false;
                    }
                } else if (!this$createdAt.equals(other$createdAt)) {
                    return false;
                }

                Object this$modifiedAt = this.getModifiedAt();
                Object other$modifiedAt = other.getModifiedAt();
                if (this$modifiedAt == null) {
                    if (other$modifiedAt != null) {
                        return false;
                    }
                } else if (!this$modifiedAt.equals(other$modifiedAt)) {
                    return false;
                }

                return true;
            }
        }
    }

    protected boolean canEqual(final Object other) {
        return other instanceof ProfileRole;
    }

    public int hashCode() {
        int PRIME = 59;
        int result = 1;
        Object $id = this.getId();
        result = result * 59 + ($id == null ? 43 : $id.hashCode());
        Object $role = this.getRole();
        result = result * 59 + ($role == null ? 43 : $role.hashCode());
        Object $profile = this.getProfile();
        result = result * 59 + ($profile == null ? 43 : $profile.hashCode());
        Object $isActive = this.getIsActive();
        result = result * 59 + ($isActive == null ? 43 : $isActive.hashCode());
        Object $createdBy = this.getCreatedBy();
        result = result * 59 + ($createdBy == null ? 43 : $createdBy.hashCode());
        Object $modifiedBy = this.getModifiedBy();
        result = result * 59 + ($modifiedBy == null ? 43 : $modifiedBy.hashCode());
        Object $createdAt = this.getCreatedAt();
        result = result * 59 + ($createdAt == null ? 43 : $createdAt.hashCode());
        Object $modifiedAt = this.getModifiedAt();
        result = result * 59 + ($modifiedAt == null ? 43 : $modifiedAt.hashCode());
        return result;
    }

    public String toString() {
        Long var10000 = this.getId();
        return "ProfileRole(id=" + var10000 + ", role=" + this.getRole() + ", profile=" + this.getProfile() + ", isActive=" + this.getIsActive() + ", createdAt=" + this.getCreatedAt() + ", createdBy=" + this.getCreatedBy() + ", modifiedAt=" + this.getModifiedAt() + ", modifiedBy=" + this.getModifiedBy() + ")";
    }
}

