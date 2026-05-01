package org.pooya.commonsvc.model.entity;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.Table;
import jakarta.persistence.Version;
import java.util.Date;

@Entity
@Table(
        name = "creditdetails"
)
public class CreditDetail {
    private static final long serialVersionUID = 1L;
    @Id
    @GeneratedValue(
            strategy = GenerationType.IDENTITY
    )
    private Long id;
    @Column(
            name = "credit"
    )
    private Long credit;
    @Column(
            name = "subcredit"
    )
    private Long subCredit;
    @Column(
            name = "latestsubcredit"
    )
    private Long latestSubCredit;
    @Column(
            name = "goodcategory"
    )
    private Long goodCategory;
    @Column(
            name = "PARENTNATIONALCODE"
    )
    private String parentNationalCode;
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

    public CreditDetail() {
    }

    public Long getId() {
        return this.id;
    }

    public Long getCredit() {
        return this.credit;
    }

    public Long getSubCredit() {
        return this.subCredit;
    }

    public Long getLatestSubCredit() {
        return this.latestSubCredit;
    }

    public Long getGoodCategory() {
        return this.goodCategory;
    }

    public String getParentNationalCode() {
        return this.parentNationalCode;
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

    public void setCredit(final Long credit) {
        this.credit = credit;
    }

    public void setSubCredit(final Long subCredit) {
        this.subCredit = subCredit;
    }

    public void setLatestSubCredit(final Long latestSubCredit) {
        this.latestSubCredit = latestSubCredit;
    }

    public void setGoodCategory(final Long goodCategory) {
        this.goodCategory = goodCategory;
    }

    public void setParentNationalCode(final String parentNationalCode) {
        this.parentNationalCode = parentNationalCode;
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
        } else if (!(o instanceof CreditDetail)) {
            return false;
        } else {
            CreditDetail other = (CreditDetail)o;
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

                Object this$credit = this.getCredit();
                Object other$credit = other.getCredit();
                if (this$credit == null) {
                    if (other$credit != null) {
                        return false;
                    }
                } else if (!this$credit.equals(other$credit)) {
                    return false;
                }

                Object this$subCredit = this.getSubCredit();
                Object other$subCredit = other.getSubCredit();
                if (this$subCredit == null) {
                    if (other$subCredit != null) {
                        return false;
                    }
                } else if (!this$subCredit.equals(other$subCredit)) {
                    return false;
                }

                Object this$latestSubCredit = this.getLatestSubCredit();
                Object other$latestSubCredit = other.getLatestSubCredit();
                if (this$latestSubCredit == null) {
                    if (other$latestSubCredit != null) {
                        return false;
                    }
                } else if (!this$latestSubCredit.equals(other$latestSubCredit)) {
                    return false;
                }

                Object this$goodCategory = this.getGoodCategory();
                Object other$goodCategory = other.getGoodCategory();
                if (this$goodCategory == null) {
                    if (other$goodCategory != null) {
                        return false;
                    }
                } else if (!this$goodCategory.equals(other$goodCategory)) {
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
        return other instanceof CreditDetail;
    }

    public int hashCode() {
        int PRIME = 59;
        int result = 1;
        Object $id = this.getId();
        result = result * 59 + ($id == null ? 43 : $id.hashCode());
        Object $credit = this.getCredit();
        result = result * 59 + ($credit == null ? 43 : $credit.hashCode());
        Object $subCredit = this.getSubCredit();
        result = result * 59 + ($subCredit == null ? 43 : $subCredit.hashCode());
        Object $latestSubCredit = this.getLatestSubCredit();
        result = result * 59 + ($latestSubCredit == null ? 43 : $latestSubCredit.hashCode());
        Object $goodCategory = this.getGoodCategory();
        result = result * 59 + ($goodCategory == null ? 43 : $goodCategory.hashCode());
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
        Object $modifiedDate = this.getModifiedDate();
        result = result * 59 + ($modifiedDate == null ? 43 : $modifiedDate.hashCode());
        return result;
    }

    public String toString() {
        Long var10000 = this.getId();
        return "CreditDetail(id=" + var10000 + ", credit=" + this.getCredit() + ", subCredit=" + this.getSubCredit() + ", latestSubCredit=" + this.getLatestSubCredit() + ", goodCategory=" + this.getGoodCategory() + ", parentNationalCode=" + this.getParentNationalCode() + ", isActive=" + this.getIsActive() + ", lastOrderId=" + this.getLastOrderId() + ", lastAssignedAmount=" + this.getLastAssignedAmount() + ", modifiedDate=" + this.getModifiedDate() + ", version=" + this.getVersion() + ")";
    }
}

