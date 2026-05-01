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
import jakarta.validation.constraints.Size;
import java.io.Serializable;
import java.util.Date;

@Table(
        name = "ROLE"
)
@Entity
public class Role implements Serializable {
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
            name = "NAME"
    )
    private @NotNull(
            message = "invalid name"
    ) @Size(
            max = 50
    ) String name;
    @Column(
            name = "ENKEY"
    )
    private @NotNull(
            message = "invalid enKey"
    ) @Size(
            max = 50
    ) String enKey;
    @Column(
            name = "CODE"
    )
    private @NotNull(
            message = "invalid code"
    ) @Size(
            max = 20
    ) String code;
    @Column(
            name = "CREATEDAT"
    )
    @Temporal(TemporalType.TIMESTAMP)
    private Date createdAt;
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

    public Role() {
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
        } else if (!(o instanceof Role)) {
            return false;
        } else {
            Role other = (Role)o;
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

                Object this$name = this.getName();
                Object other$name = other.getName();
                if (this$name == null) {
                    if (other$name != null) {
                        return false;
                    }
                } else if (!this$name.equals(other$name)) {
                    return false;
                }

                Object this$enKey = this.getEnKey();
                Object other$enKey = other.getEnKey();
                if (this$enKey == null) {
                    if (other$enKey != null) {
                        return false;
                    }
                } else if (!this$enKey.equals(other$enKey)) {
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
        return other instanceof Role;
    }

    public int hashCode() {
        int PRIME = 59;
        int result = 1;
        Object $id = this.getId();
        result = result * 59 + ($id == null ? 43 : $id.hashCode());
        Object $createdBy = this.getCreatedBy();
        result = result * 59 + ($createdBy == null ? 43 : $createdBy.hashCode());
        Object $modifiedBy = this.getModifiedBy();
        result = result * 59 + ($modifiedBy == null ? 43 : $modifiedBy.hashCode());
        Object $name = this.getName();
        result = result * 59 + ($name == null ? 43 : $name.hashCode());
        Object $enKey = this.getEnKey();
        result = result * 59 + ($enKey == null ? 43 : $enKey.hashCode());
        Object $code = this.getCode();
        result = result * 59 + ($code == null ? 43 : $code.hashCode());
        Object $createdAt = this.getCreatedAt();
        result = result * 59 + ($createdAt == null ? 43 : $createdAt.hashCode());
        Object $modifiedAt = this.getModifiedAt();
        result = result * 59 + ($modifiedAt == null ? 43 : $modifiedAt.hashCode());
        return result;
    }

    public String toString() {
        Long var10000 = this.getId();
        return "Role(id=" + var10000 + ", name=" + this.getName() + ", enKey=" + this.getEnKey() + ", code=" + this.getCode() + ", createdAt=" + this.getCreatedAt() + ", createdBy=" + this.getCreatedBy() + ", modifiedAt=" + this.getModifiedAt() + ", modifiedBy=" + this.getModifiedBy() + ")";
    }
}
