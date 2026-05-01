package org.pooya.commonsvc.model.entity;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.Temporal;
import jakarta.persistence.TemporalType;
import java.io.Serializable;
import java.util.Date;

@Entity(
        name = "PROVIDERS"
)
public class Provider implements Serializable {
    private static final long serialVersionUID = 1L;
    @Id
    @GeneratedValue(
            strategy = GenerationType.IDENTITY
    )
    private Long id;
    @Column(
            name = "firstname"
    )
    private String firstname;
    @Column(
            name = "lastname"
    )
    private String lastname;
    @Column(
            name = "organization"
    )
    private String organization;
    @Column(
            name = "isactive"
    )
    private Boolean isActive;
    @Column(
            name = "code"
    )
    private String code;
    @Column(
            name = "description"
    )
    private String description;
    @Column(
            name = "ACTIVEFROM"
    )
    @Temporal(TemporalType.TIMESTAMP)
    private Date activeFrom;
    @Column(
            name = "ACTIVETO"
    )
    @Temporal(TemporalType.TIMESTAMP)
    private Date activeTO;
    private Integer finalizeTimeLimit;

    public Provider() {
    }

    public Long getId() {
        return this.id;
    }

    public String getFirstname() {
        return this.firstname;
    }

    public String getLastname() {
        return this.lastname;
    }

    public String getOrganization() {
        return this.organization;
    }

    public Boolean getIsActive() {
        return this.isActive;
    }

    public String getCode() {
        return this.code;
    }

    public String getDescription() {
        return this.description;
    }

    public Date getActiveFrom() {
        return this.activeFrom;
    }

    public Date getActiveTO() {
        return this.activeTO;
    }

    public Integer getFinalizeTimeLimit() {
        return this.finalizeTimeLimit;
    }

    public void setId(final Long id) {
        this.id = id;
    }

    public void setFirstname(final String firstname) {
        this.firstname = firstname;
    }

    public void setLastname(final String lastname) {
        this.lastname = lastname;
    }

    public void setOrganization(final String organization) {
        this.organization = organization;
    }

    public void setIsActive(final Boolean isActive) {
        this.isActive = isActive;
    }

    public void setCode(final String code) {
        this.code = code;
    }

    public void setDescription(final String description) {
        this.description = description;
    }

    public void setActiveFrom(final Date activeFrom) {
        this.activeFrom = activeFrom;
    }

    public void setActiveTO(final Date activeTO) {
        this.activeTO = activeTO;
    }

    public void setFinalizeTimeLimit(final Integer finalizeTimeLimit) {
        this.finalizeTimeLimit = finalizeTimeLimit;
    }

    public boolean equals(final Object o) {
        if (o == this) {
            return true;
        } else if (!(o instanceof Provider)) {
            return false;
        } else {
            Provider other = (Provider)o;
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

                Object this$isActive = this.getIsActive();
                Object other$isActive = other.getIsActive();
                if (this$isActive == null) {
                    if (other$isActive != null) {
                        return false;
                    }
                } else if (!this$isActive.equals(other$isActive)) {
                    return false;
                }

                Object this$finalizeTimeLimit = this.getFinalizeTimeLimit();
                Object other$finalizeTimeLimit = other.getFinalizeTimeLimit();
                if (this$finalizeTimeLimit == null) {
                    if (other$finalizeTimeLimit != null) {
                        return false;
                    }
                } else if (!this$finalizeTimeLimit.equals(other$finalizeTimeLimit)) {
                    return false;
                }

                Object this$firstname = this.getFirstname();
                Object other$firstname = other.getFirstname();
                if (this$firstname == null) {
                    if (other$firstname != null) {
                        return false;
                    }
                } else if (!this$firstname.equals(other$firstname)) {
                    return false;
                }

                Object this$lastname = this.getLastname();
                Object other$lastname = other.getLastname();
                if (this$lastname == null) {
                    if (other$lastname != null) {
                        return false;
                    }
                } else if (!this$lastname.equals(other$lastname)) {
                    return false;
                }

                Object this$organization = this.getOrganization();
                Object other$organization = other.getOrganization();
                if (this$organization == null) {
                    if (other$organization != null) {
                        return false;
                    }
                } else if (!this$organization.equals(other$organization)) {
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

                Object this$description = this.getDescription();
                Object other$description = other.getDescription();
                if (this$description == null) {
                    if (other$description != null) {
                        return false;
                    }
                } else if (!this$description.equals(other$description)) {
                    return false;
                }

                Object this$activeFrom = this.getActiveFrom();
                Object other$activeFrom = other.getActiveFrom();
                if (this$activeFrom == null) {
                    if (other$activeFrom != null) {
                        return false;
                    }
                } else if (!this$activeFrom.equals(other$activeFrom)) {
                    return false;
                }

                Object this$activeTO = this.getActiveTO();
                Object other$activeTO = other.getActiveTO();
                if (this$activeTO == null) {
                    if (other$activeTO != null) {
                        return false;
                    }
                } else if (!this$activeTO.equals(other$activeTO)) {
                    return false;
                }

                return true;
            }
        }
    }

    protected boolean canEqual(final Object other) {
        return other instanceof Provider;
    }

    public int hashCode() {
        int PRIME = 59;
        int result = 1;
        Object $id = this.getId();
        result = result * 59 + ($id == null ? 43 : $id.hashCode());
        Object $isActive = this.getIsActive();
        result = result * 59 + ($isActive == null ? 43 : $isActive.hashCode());
        Object $finalizeTimeLimit = this.getFinalizeTimeLimit();
        result = result * 59 + ($finalizeTimeLimit == null ? 43 : $finalizeTimeLimit.hashCode());
        Object $firstname = this.getFirstname();
        result = result * 59 + ($firstname == null ? 43 : $firstname.hashCode());
        Object $lastname = this.getLastname();
        result = result * 59 + ($lastname == null ? 43 : $lastname.hashCode());
        Object $organization = this.getOrganization();
        result = result * 59 + ($organization == null ? 43 : $organization.hashCode());
        Object $code = this.getCode();
        result = result * 59 + ($code == null ? 43 : $code.hashCode());
        Object $description = this.getDescription();
        result = result * 59 + ($description == null ? 43 : $description.hashCode());
        Object $activeFrom = this.getActiveFrom();
        result = result * 59 + ($activeFrom == null ? 43 : $activeFrom.hashCode());
        Object $activeTO = this.getActiveTO();
        result = result * 59 + ($activeTO == null ? 43 : $activeTO.hashCode());
        return result;
    }

    public String toString() {
        Long var10000 = this.getId();
        return "Provider(id=" + var10000 + ", firstname=" + this.getFirstname() + ", lastname=" + this.getLastname() + ", organization=" + this.getOrganization() + ", isActive=" + this.getIsActive() + ", code=" + this.getCode() + ", description=" + this.getDescription() + ", activeFrom=" + this.getActiveFrom() + ", activeTO=" + this.getActiveTO() + ", finalizeTimeLimit=" + this.getFinalizeTimeLimit() + ")";
    }
}

