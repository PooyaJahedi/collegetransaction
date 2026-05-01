package org.pooya.commonsvc.dto;


import java.io.Serializable;
import java.util.Objects;

public class OrderItemDTO implements Serializable {
    private String commodityCode;
    private String unitCode;
    private Long quantity;
    private Long amount;
    private Long assignedCredit;
    private Long cashAmount;
    private boolean isAssigned = false;
    private Long credit;
    private Boolean isCreditDetail;
    private Long discount;
    private Long vat;

    public void setCashAmount(Long cashAmount) {
        this.cashAmount = (Long)Objects.requireNonNullElse(cashAmount, 0L);
    }

    public Long getCashAmount() {
        return this.cashAmount == null ? 0L : this.cashAmount;
    }

    public void setAmount(Long amount) {
        this.amount = (Long)Objects.requireNonNullElse(amount, 0L);
    }

    public Long getAmount() {
        return this.amount == null ? 0L : this.amount;
    }

    public OrderItemDTO() {
    }

    public String getCommodityCode() {
        return this.commodityCode;
    }

    public String getUnitCode() {
        return this.unitCode;
    }

    public Long getQuantity() {
        return this.quantity;
    }

    public Long getAssignedCredit() {
        return this.assignedCredit;
    }

    public boolean isAssigned() {
        return this.isAssigned;
    }

    public Long getCredit() {
        return this.credit;
    }

    public Boolean getIsCreditDetail() {
        return this.isCreditDetail;
    }

    public Long getDiscount() {
        return this.discount;
    }

    public Long getVat() {
        return this.vat;
    }

    public void setCommodityCode(final String commodityCode) {
        this.commodityCode = commodityCode;
    }

    public void setUnitCode(final String unitCode) {
        this.unitCode = unitCode;
    }

    public void setQuantity(final Long quantity) {
        this.quantity = quantity;
    }

    public void setAssignedCredit(final Long assignedCredit) {
        this.assignedCredit = assignedCredit;
    }

    public void setAssigned(final boolean isAssigned) {
        this.isAssigned = isAssigned;
    }

    public void setCredit(final Long credit) {
        this.credit = credit;
    }

    public void setIsCreditDetail(final Boolean isCreditDetail) {
        this.isCreditDetail = isCreditDetail;
    }

    public void setDiscount(final Long discount) {
        this.discount = discount;
    }

    public void setVat(final Long vat) {
        this.vat = vat;
    }

    public boolean equals(final Object o) {
        if (o == this) {
            return true;
        } else if (!(o instanceof OrderItemDTO)) {
            return false;
        } else {
            OrderItemDTO other = (OrderItemDTO)o;
            if (!other.canEqual(this)) {
                return false;
            } else if (this.isAssigned() != other.isAssigned()) {
                return false;
            } else {
                Object this$quantity = this.getQuantity();
                Object other$quantity = other.getQuantity();
                if (this$quantity == null) {
                    if (other$quantity != null) {
                        return false;
                    }
                } else if (!this$quantity.equals(other$quantity)) {
                    return false;
                }

                Object this$amount = this.getAmount();
                Object other$amount = other.getAmount();
                if (this$amount == null) {
                    if (other$amount != null) {
                        return false;
                    }
                } else if (!this$amount.equals(other$amount)) {
                    return false;
                }

                Object this$assignedCredit = this.getAssignedCredit();
                Object other$assignedCredit = other.getAssignedCredit();
                if (this$assignedCredit == null) {
                    if (other$assignedCredit != null) {
                        return false;
                    }
                } else if (!this$assignedCredit.equals(other$assignedCredit)) {
                    return false;
                }

                Object this$cashAmount = this.getCashAmount();
                Object other$cashAmount = other.getCashAmount();
                if (this$cashAmount == null) {
                    if (other$cashAmount != null) {
                        return false;
                    }
                } else if (!this$cashAmount.equals(other$cashAmount)) {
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

                Object this$isCreditDetail = this.getIsCreditDetail();
                Object other$isCreditDetail = other.getIsCreditDetail();
                if (this$isCreditDetail == null) {
                    if (other$isCreditDetail != null) {
                        return false;
                    }
                } else if (!this$isCreditDetail.equals(other$isCreditDetail)) {
                    return false;
                }

                Object this$discount = this.getDiscount();
                Object other$discount = other.getDiscount();
                if (this$discount == null) {
                    if (other$discount != null) {
                        return false;
                    }
                } else if (!this$discount.equals(other$discount)) {
                    return false;
                }

                Object this$vat = this.getVat();
                Object other$vat = other.getVat();
                if (this$vat == null) {
                    if (other$vat != null) {
                        return false;
                    }
                } else if (!this$vat.equals(other$vat)) {
                    return false;
                }

                Object this$commodityCode = this.getCommodityCode();
                Object other$commodityCode = other.getCommodityCode();
                if (this$commodityCode == null) {
                    if (other$commodityCode != null) {
                        return false;
                    }
                } else if (!this$commodityCode.equals(other$commodityCode)) {
                    return false;
                }

                Object this$unitCode = this.getUnitCode();
                Object other$unitCode = other.getUnitCode();
                if (this$unitCode == null) {
                    if (other$unitCode != null) {
                        return false;
                    }
                } else if (!this$unitCode.equals(other$unitCode)) {
                    return false;
                }

                return true;
            }
        }
    }

    protected boolean canEqual(final Object other) {
        return other instanceof OrderItemDTO;
    }

    public int hashCode() {
        int PRIME = 59;
        int result = 1;
        result = result * 59 + (this.isAssigned() ? 79 : 97);
        Object $quantity = this.getQuantity();
        result = result * 59 + ($quantity == null ? 43 : $quantity.hashCode());
        Object $amount = this.getAmount();
        result = result * 59 + ($amount == null ? 43 : $amount.hashCode());
        Object $assignedCredit = this.getAssignedCredit();
        result = result * 59 + ($assignedCredit == null ? 43 : $assignedCredit.hashCode());
        Object $cashAmount = this.getCashAmount();
        result = result * 59 + ($cashAmount == null ? 43 : $cashAmount.hashCode());
        Object $credit = this.getCredit();
        result = result * 59 + ($credit == null ? 43 : $credit.hashCode());
        Object $isCreditDetail = this.getIsCreditDetail();
        result = result * 59 + ($isCreditDetail == null ? 43 : $isCreditDetail.hashCode());
        Object $discount = this.getDiscount();
        result = result * 59 + ($discount == null ? 43 : $discount.hashCode());
        Object $vat = this.getVat();
        result = result * 59 + ($vat == null ? 43 : $vat.hashCode());
        Object $commodityCode = this.getCommodityCode();
        result = result * 59 + ($commodityCode == null ? 43 : $commodityCode.hashCode());
        Object $unitCode = this.getUnitCode();
        result = result * 59 + ($unitCode == null ? 43 : $unitCode.hashCode());
        return result;
    }

    public String toString() {
        String var10000 = this.getCommodityCode();
        return "OrderItemDTO(commodityCode=" + var10000 + ", unitCode=" + this.getUnitCode() + ", quantity=" + this.getQuantity() + ", amount=" + this.getAmount() + ", assignedCredit=" + this.getAssignedCredit() + ", cashAmount=" + this.getCashAmount() + ", isAssigned=" + this.isAssigned() + ", credit=" + this.getCredit() + ", isCreditDetail=" + this.getIsCreditDetail() + ", discount=" + this.getDiscount() + ", vat=" + this.getVat() + ")";
    }
}

