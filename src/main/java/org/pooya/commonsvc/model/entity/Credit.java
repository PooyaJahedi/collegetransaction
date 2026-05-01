package org.pooya.commonsvc.model.entity;


import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.ManyToOne;
import jakarta.persistence.Table;
import jakarta.persistence.Version;
import java.io.Serializable;
import java.util.Date;

@Entity
@Table(
        name = "credits"
)
public class Credit implements Serializable {
    private static final long serialVersionUID = 1L;
    @Id
    @GeneratedValue(
            strategy = GenerationType.IDENTITY
    )
    private Long id;
    @Column(
            name = "PARENTNATIONALCODE"
    )
    private String parentNationalCode;
    @Column(
            name = "FAMILYSIZE"
    )
    private Long familySize;
    @Column(
            name = "TOTALCREDIT"
    )
    private Long totalCredit;
    @Column(
            name = "LATESTTOTALCREDIT"
    )
    private Long latestTotalCredit;
    @ManyToOne
    @JoinColumn(
            name = "CREDITTYPE"
    )
    private SaleType creditType;
    @Column(
            name = "ISACTIVE"
    )
    private Boolean isActive;
    @Column(
            name = "LASTORDERID"
    )
    private Long lastOrderId;
    @Column(
            name = "LASTASSIGNEDAMOUNT"
    )
    private Long lastAssignedAmount;
    @Column(
            name = "MODIFIEDDATE"
    )
    private Date modifiedDate;
    @Version
    private Long version;

    public Credit() {
    }

    public Long getId() {
        return this.id;
    }

    public String getParentNationalCode() {
        return this.parentNationalCode;
    }

    public Long getFamilySize() {
        return this.familySize;
    }

    public Long getTotalCredit() {
        return this.totalCredit;
    }

    public Long getLatestTotalCredit() {
        return this.latestTotalCredit;
    }

    public SaleType getCreditType() {
        return this.creditType;
    }

    public Boolean getIsActive() {
        return this.isActive;
    }

    public Long getLastOrderId() {
        return this.lastOrderId;
    }

    public Long getLastAssignedAmount() {
        return this.lastAssignedAmount;
    }

    public Date getModifiedDate() {
        return this.modifiedDate;
    }

    public Long getVersion() {
        return this.version;
    }

    public void setId(final Long id) {
        this.id = id;
    }

    public void setParentNationalCode(final String parentNationalCode) {
        this.parentNationalCode = parentNationalCode;
    }

    public void setFamilySize(final Long familySize) {
        this.familySize = familySize;
    }

    public void setTotalCredit(final Long totalCredit) {
        this.totalCredit = totalCredit;
    }

    public void setLatestTotalCredit(final Long latestTotalCredit) {
        this.latestTotalCredit = latestTotalCredit;
    }

    public void setCreditType(final SaleType creditType) {
        this.creditType = creditType;
    }

    public void setIsActive(final Boolean isActive) {
        this.isActive = isActive;
    }

    public void setLastOrderId(final Long lastOrderId) {
        this.lastOrderId = lastOrderId;
    }

    public void setLastAssignedAmount(final Long lastAssignedAmount) {
        this.lastAssignedAmount = lastAssignedAmount;
    }

    public void setModifiedDate(final Date modifiedDate) {
        this.modifiedDate = modifiedDate;
    }

    public void setVersion(final Long version) {
        this.version = version;
    }

    public boolean equals(final Object o) {
        if (o == this) {
            return true;
        } else if (!(o instanceof Credit)) {
            return false;
        } else {
            Credit other = (Credit)o;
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

                Object this$familySize = this.getFamilySize();
                Object other$familySize = other.getFamilySize();
                if (this$familySize == null) {
                    if (other$familySize != null) {
                        return false;
                    }
                } else if (!this$familySize.equals(other$familySize)) {
                    return false;
                }

                Object this$totalCredit = this.getTotalCredit();
                Object other$totalCredit = other.getTotalCredit();
                if (this$totalCredit == null) {
                    if (other$totalCredit != null) {
                        return false;
                    }
                } else if (!this$totalCredit.equals(other$totalCredit)) {
                    return false;
                }

                Object this$latestTotalCredit = this.getLatestTotalCredit();
                Object other$latestTotalCredit = other.getLatestTotalCredit();
                if (this$latestTotalCredit == null) {
                    if (other$latestTotalCredit != null) {
                        return false;
                    }
                } else if (!this$latestTotalCredit.equals(other$latestTotalCredit)) {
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

                Object this$lastOrderId = this.getLastOrderId();
                Object other$lastOrderId = other.getLastOrderId();
                if (this$lastOrderId == null) {
                    if (other$lastOrderId != null) {
                        return false;
                    }
                } else if (!this$lastOrderId.equals(other$lastOrderId)) {
                    return false;
                }

                Object this$lastAssignedAmount = this.getLastAssignedAmount();
                Object other$lastAssignedAmount = other.getLastAssignedAmount();
                if (this$lastAssignedAmount == null) {
                    if (other$lastAssignedAmount != null) {
                        return false;
                    }
                } else if (!this$lastAssignedAmount.equals(other$lastAssignedAmount)) {
                    return false;
                }

                Object this$version = this.getVersion();
                Object other$version = other.getVersion();
                if (this$version == null) {
                    if (other$version != null) {
                        return false;
                    }
                } else if (!this$version.equals(other$version)) {
                    return false;
                }

                Object this$parentNationalCode = this.getParentNationalCode();
                Object other$parentNationalCode = other.getParentNationalCode();
                if (this$parentNationalCode == null) {
                    if (other$parentNationalCode != null) {
                        return false;
                    }
                } else if (!this$parentNationalCode.equals(other$parentNationalCode)) {
                    return false;
                }

                Object this$creditType = this.getCreditType();
                Object other$creditType = other.getCreditType();
                if (this$creditType == null) {
                    if (other$creditType != null) {
                        return false;
                    }
                } else if (!this$creditType.equals(other$creditType)) {
                    return false;
                }

                Object this$modifiedDate = this.getModifiedDate();
                Object other$modifiedDate = other.getModifiedDate();
                if (this$modifiedDate == null) {
                    if (other$modifiedDate != null) {
                        return false;
                    }
                } else if (!this$modifiedDate.equals(other$modifiedDate)) {
                    return false;
                }

                return true;
            }
        }
    }

    protected boolean canEqual(final Object other) {
        return other instanceof Credit;
    }

    public int hashCode() {
        int PRIME = 59;
        int result = 1;
        Object $id = this.getId();
        result = result * 59 + ($id == null ? 43 : $id.hashCode());
        Object $familySize = this.getFamilySize();
        result = result * 59 + ($familySize == null ? 43 : $familySize.hashCode());
        Object $totalCredit = this.getTotalCredit();
        result = result * 59 + ($totalCredit == null ? 43 : $totalCredit.hashCode());
        Object $latestTotalCredit = this.getLatestTotalCredit();
        result = result * 59 + ($latestTotalCredit == null ? 43 : $latestTotalCredit.hashCode());
        Object $isActive = this.getIsActive();
        result = result * 59 + ($isActive == null ? 43 : $isActive.hashCode());
        Object $lastOrderId = this.getLastOrderId();
        result = result * 59 + ($lastOrderId == null ? 43 : $lastOrderId.hashCode());
        Object $lastAssignedAmount = this.getLastAssignedAmount();
        result = result * 59 + ($lastAssignedAmount == null ? 43 : $lastAssignedAmount.hashCode());
        Object $version = this.getVersion();
        result = result * 59 + ($version == null ? 43 : $version.hashCode());
        Object $parentNationalCode = this.getParentNationalCode();
        result = result * 59 + ($parentNationalCode == null ? 43 : $parentNationalCode.hashCode());
        Object $creditType = this.getCreditType();
        result = result * 59 + ($creditType == null ? 43 : $creditType.hashCode());
        Object $modifiedDate = this.getModifiedDate();
        result = result * 59 + ($modifiedDate == null ? 43 : $modifiedDate.hashCode());
        return result;
    }

    public String toString() {
        Long var10000 = this.getId();
        return "Credit(id=" + var10000 + ", parentNationalCode=" + this.getParentNationalCode() + ", familySize=" + this.getFamilySize() + ", totalCredit=" + this.getTotalCredit() + ", latestTotalCredit=" + this.getLatestTotalCredit() + ", creditType=" + this.getCreditType() + ", isActive=" + this.getIsActive() + ", lastOrderId=" + this.getLastOrderId() + ", lastAssignedAmount=" + this.getLastAssignedAmount() + ", modifiedDate=" + this.getModifiedDate() + ", version=" + this.getVersion() + ")";
    }
}

