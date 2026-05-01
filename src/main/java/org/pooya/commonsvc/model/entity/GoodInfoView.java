package org.pooya.commonsvc.model.entity;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.Id;
import jakarta.persistence.Transient;
import java.io.Serializable;

@Entity(
        name = "VW_GOODS_GOODSALES_SALETYPES_GOODCATEGORIES_UNITS"
)
public class GoodInfoView implements Serializable {
    @Column(
            name = "gd_category"
    )
    private Long category;
    @Column(
            name = "gd_name"
    )
    private String name;
    @Column(
            name = "gd_unit"
    )
    private Long unit;
    @Column(
            name = "gd_barcode"
    )
    private String barcode;
    @Column(
            name = "gd_weight"
    )
    private Long weight;
    @Column(
            name = "gd_isbalancemarket"
    )
    private Boolean isBalanceMarket;
    @Column(
            name = "gs_saletype"
    )
    private Long saleType;
    @Column(
            name = "gs_unitamount"
    )
    private Long unitAmount;
    @Column(
            name = "gs_isactive"
    )
    private Boolean isActive;
    @Column(
            name = "gs_limtedcount"
    )
    private Long limtedCount;
    @Column(
            name = "st_hastimelimitation"
    )
    private Boolean hasTimeLimitation;
    @Column(
            name = "gc_name"
    )
    private String gc_name;
    @Column(
            name = "un_name"
    )
    private String un_name;
    @Column(
            name = "un_code"
    )
    private String un_code;
    @Column(
            name = "GC_UNITAMOUNT"
    )
    private Long creditUnitAmount;
    @Id
    @Column(
            name = "GS_ID"
    )
    private Long goodSaleId;
    @Column(
            name = "gc_saletype"
    )
    private Long gcSaleType;
    @Column(
            name = "GC_ISCREDITDETAIL"
    )
    private Boolean gc_isCreditDetail;
    @Transient
    private Long assignedCredit;
    @Transient
    private Long baseAssignedCredit;
    @Transient
    private Long quantity;
    @Transient
    private Long inAmount;
    @Column(
            name = "GC_MINIMUMAMOUNT"
    )
    private Long minAmount;
    @Column(
            name = "GC_MAXIMUMAMOUNT"
    )
    private Long maxAmount;
    @Column(
            name = "GD_BR_MINIMUMAMOUNT"
    )
    private Long barcodeMinAmount;
    @Column(
            name = "GD_BR_MAXIMUMAMOUNT"
    )
    private Long barcodeMaxAmount;

    public GoodInfoView() {
    }

    public Long getCategory() {
        return this.category;
    }

    public String getName() {
        return this.name;
    }

    public Long getUnit() {
        return this.unit;
    }

    public String getBarcode() {
        return this.barcode;
    }

    public Long getWeight() {
        return this.weight;
    }

    public Boolean getIsBalanceMarket() {
        return this.isBalanceMarket;
    }

    public Long getSaleType() {
        return this.saleType;
    }

    public Long getUnitAmount() {
        return this.unitAmount;
    }

    public Boolean getIsActive() {
        return this.isActive;
    }

    public Long getLimtedCount() {
        return this.limtedCount;
    }

    public Boolean getHasTimeLimitation() {
        return this.hasTimeLimitation;
    }

    public String getGc_name() {
        return this.gc_name;
    }

    public String getUn_name() {
        return this.un_name;
    }

    public String getUn_code() {
        return this.un_code;
    }

    public Long getCreditUnitAmount() {
        return this.creditUnitAmount;
    }

    public Long getGoodSaleId() {
        return this.goodSaleId;
    }

    public Long getGcSaleType() {
        return this.gcSaleType;
    }

    public Boolean getGc_isCreditDetail() {
        return this.gc_isCreditDetail;
    }

    public Long getAssignedCredit() {
        return this.assignedCredit;
    }

    public Long getBaseAssignedCredit() {
        return this.baseAssignedCredit;
    }

    public Long getQuantity() {
        return this.quantity;
    }

    public Long getInAmount() {
        return this.inAmount;
    }

    public Long getMinAmount() {
        return this.minAmount;
    }

    public Long getMaxAmount() {
        return this.maxAmount;
    }

    public Long getBarcodeMinAmount() {
        return this.barcodeMinAmount;
    }

    public Long getBarcodeMaxAmount() {
        return this.barcodeMaxAmount;
    }

    public void setCategory(final Long category) {
        this.category = category;
    }

    public void setName(final String name) {
        this.name = name;
    }

    public void setUnit(final Long unit) {
        this.unit = unit;
    }

    public void setBarcode(final String barcode) {
        this.barcode = barcode;
    }

    public void setWeight(final Long weight) {
        this.weight = weight;
    }

    public void setIsBalanceMarket(final Boolean isBalanceMarket) {
        this.isBalanceMarket = isBalanceMarket;
    }

    public void setSaleType(final Long saleType) {
        this.saleType = saleType;
    }

    public void setUnitAmount(final Long unitAmount) {
        this.unitAmount = unitAmount;
    }

    public void setIsActive(final Boolean isActive) {
        this.isActive = isActive;
    }

    public void setLimtedCount(final Long limtedCount) {
        this.limtedCount = limtedCount;
    }

    public void setHasTimeLimitation(final Boolean hasTimeLimitation) {
        this.hasTimeLimitation = hasTimeLimitation;
    }

    public void setGc_name(final String gc_name) {
        this.gc_name = gc_name;
    }

    public void setUn_name(final String un_name) {
        this.un_name = un_name;
    }

    public void setUn_code(final String un_code) {
        this.un_code = un_code;
    }

    public void setCreditUnitAmount(final Long creditUnitAmount) {
        this.creditUnitAmount = creditUnitAmount;
    }

    public void setGoodSaleId(final Long goodSaleId) {
        this.goodSaleId = goodSaleId;
    }

    public void setGcSaleType(final Long gcSaleType) {
        this.gcSaleType = gcSaleType;
    }

    public void setGc_isCreditDetail(final Boolean gc_isCreditDetail) {
        this.gc_isCreditDetail = gc_isCreditDetail;
    }

    public void setAssignedCredit(final Long assignedCredit) {
        this.assignedCredit = assignedCredit;
    }

    public void setBaseAssignedCredit(final Long baseAssignedCredit) {
        this.baseAssignedCredit = baseAssignedCredit;
    }

    public void setQuantity(final Long quantity) {
        this.quantity = quantity;
    }

    public void setInAmount(final Long inAmount) {
        this.inAmount = inAmount;
    }

    public void setMinAmount(final Long minAmount) {
        this.minAmount = minAmount;
    }

    public void setMaxAmount(final Long maxAmount) {
        this.maxAmount = maxAmount;
    }

    public void setBarcodeMinAmount(final Long barcodeMinAmount) {
        this.barcodeMinAmount = barcodeMinAmount;
    }

    public void setBarcodeMaxAmount(final Long barcodeMaxAmount) {
        this.barcodeMaxAmount = barcodeMaxAmount;
    }

    public boolean equals(final Object o) {
        if (o == this) {
            return true;
        } else if (!(o instanceof GoodInfoView)) {
            return false;
        } else {
            GoodInfoView other = (GoodInfoView)o;
            if (!other.canEqual(this)) {
                return false;
            } else {
                Object this$category = this.getCategory();
                Object other$category = other.getCategory();
                if (this$category == null) {
                    if (other$category != null) {
                        return false;
                    }
                } else if (!this$category.equals(other$category)) {
                    return false;
                }

                Object this$unit = this.getUnit();
                Object other$unit = other.getUnit();
                if (this$unit == null) {
                    if (other$unit != null) {
                        return false;
                    }
                } else if (!this$unit.equals(other$unit)) {
                    return false;
                }

                Object this$weight = this.getWeight();
                Object other$weight = other.getWeight();
                if (this$weight == null) {
                    if (other$weight != null) {
                        return false;
                    }
                } else if (!this$weight.equals(other$weight)) {
                    return false;
                }

                Object this$isBalanceMarket = this.getIsBalanceMarket();
                Object other$isBalanceMarket = other.getIsBalanceMarket();
                if (this$isBalanceMarket == null) {
                    if (other$isBalanceMarket != null) {
                        return false;
                    }
                } else if (!this$isBalanceMarket.equals(other$isBalanceMarket)) {
                    return false;
                }

                Object this$saleType = this.getSaleType();
                Object other$saleType = other.getSaleType();
                if (this$saleType == null) {
                    if (other$saleType != null) {
                        return false;
                    }
                } else if (!this$saleType.equals(other$saleType)) {
                    return false;
                }

                Object this$unitAmount = this.getUnitAmount();
                Object other$unitAmount = other.getUnitAmount();
                if (this$unitAmount == null) {
                    if (other$unitAmount != null) {
                        return false;
                    }
                } else if (!this$unitAmount.equals(other$unitAmount)) {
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

                Object this$limtedCount = this.getLimtedCount();
                Object other$limtedCount = other.getLimtedCount();
                if (this$limtedCount == null) {
                    if (other$limtedCount != null) {
                        return false;
                    }
                } else if (!this$limtedCount.equals(other$limtedCount)) {
                    return false;
                }

                Object this$hasTimeLimitation = this.getHasTimeLimitation();
                Object other$hasTimeLimitation = other.getHasTimeLimitation();
                if (this$hasTimeLimitation == null) {
                    if (other$hasTimeLimitation != null) {
                        return false;
                    }
                } else if (!this$hasTimeLimitation.equals(other$hasTimeLimitation)) {
                    return false;
                }

                Object this$creditUnitAmount = this.getCreditUnitAmount();
                Object other$creditUnitAmount = other.getCreditUnitAmount();
                if (this$creditUnitAmount == null) {
                    if (other$creditUnitAmount != null) {
                        return false;
                    }
                } else if (!this$creditUnitAmount.equals(other$creditUnitAmount)) {
                    return false;
                }

                Object this$goodSaleId = this.getGoodSaleId();
                Object other$goodSaleId = other.getGoodSaleId();
                if (this$goodSaleId == null) {
                    if (other$goodSaleId != null) {
                        return false;
                    }
                } else if (!this$goodSaleId.equals(other$goodSaleId)) {
                    return false;
                }

                Object this$gcSaleType = this.getGcSaleType();
                Object other$gcSaleType = other.getGcSaleType();
                if (this$gcSaleType == null) {
                    if (other$gcSaleType != null) {
                        return false;
                    }
                } else if (!this$gcSaleType.equals(other$gcSaleType)) {
                    return false;
                }

                Object this$gc_isCreditDetail = this.getGc_isCreditDetail();
                Object other$gc_isCreditDetail = other.getGc_isCreditDetail();
                if (this$gc_isCreditDetail == null) {
                    if (other$gc_isCreditDetail != null) {
                        return false;
                    }
                } else if (!this$gc_isCreditDetail.equals(other$gc_isCreditDetail)) {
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

                Object this$baseAssignedCredit = this.getBaseAssignedCredit();
                Object other$baseAssignedCredit = other.getBaseAssignedCredit();
                if (this$baseAssignedCredit == null) {
                    if (other$baseAssignedCredit != null) {
                        return false;
                    }
                } else if (!this$baseAssignedCredit.equals(other$baseAssignedCredit)) {
                    return false;
                }

                Object this$quantity = this.getQuantity();
                Object other$quantity = other.getQuantity();
                if (this$quantity == null) {
                    if (other$quantity != null) {
                        return false;
                    }
                } else if (!this$quantity.equals(other$quantity)) {
                    return false;
                }

                Object this$inAmount = this.getInAmount();
                Object other$inAmount = other.getInAmount();
                if (this$inAmount == null) {
                    if (other$inAmount != null) {
                        return false;
                    }
                } else if (!this$inAmount.equals(other$inAmount)) {
                    return false;
                }

                Object this$minAmount = this.getMinAmount();
                Object other$minAmount = other.getMinAmount();
                if (this$minAmount == null) {
                    if (other$minAmount != null) {
                        return false;
                    }
                } else if (!this$minAmount.equals(other$minAmount)) {
                    return false;
                }

                Object this$maxAmount = this.getMaxAmount();
                Object other$maxAmount = other.getMaxAmount();
                if (this$maxAmount == null) {
                    if (other$maxAmount != null) {
                        return false;
                    }
                } else if (!this$maxAmount.equals(other$maxAmount)) {
                    return false;
                }

                Object this$barcodeMinAmount = this.getBarcodeMinAmount();
                Object other$barcodeMinAmount = other.getBarcodeMinAmount();
                if (this$barcodeMinAmount == null) {
                    if (other$barcodeMinAmount != null) {
                        return false;
                    }
                } else if (!this$barcodeMinAmount.equals(other$barcodeMinAmount)) {
                    return false;
                }

                Object this$barcodeMaxAmount = this.getBarcodeMaxAmount();
                Object other$barcodeMaxAmount = other.getBarcodeMaxAmount();
                if (this$barcodeMaxAmount == null) {
                    if (other$barcodeMaxAmount != null) {
                        return false;
                    }
                } else if (!this$barcodeMaxAmount.equals(other$barcodeMaxAmount)) {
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

                Object this$barcode = this.getBarcode();
                Object other$barcode = other.getBarcode();
                if (this$barcode == null) {
                    if (other$barcode != null) {
                        return false;
                    }
                } else if (!this$barcode.equals(other$barcode)) {
                    return false;
                }

                Object this$gc_name = this.getGc_name();
                Object other$gc_name = other.getGc_name();
                if (this$gc_name == null) {
                    if (other$gc_name != null) {
                        return false;
                    }
                } else if (!this$gc_name.equals(other$gc_name)) {
                    return false;
                }

                Object this$un_name = this.getUn_name();
                Object other$un_name = other.getUn_name();
                if (this$un_name == null) {
                    if (other$un_name != null) {
                        return false;
                    }
                } else if (!this$un_name.equals(other$un_name)) {
                    return false;
                }

                Object this$un_code = this.getUn_code();
                Object other$un_code = other.getUn_code();
                if (this$un_code == null) {
                    if (other$un_code != null) {
                        return false;
                    }
                } else if (!this$un_code.equals(other$un_code)) {
                    return false;
                }

                return true;
            }
        }
    }

    protected boolean canEqual(final Object other) {
        return other instanceof GoodInfoView;
    }

    public int hashCode() {
        int PRIME = 59;
        int result = 1;
        Object $category = this.getCategory();
        result = result * 59 + ($category == null ? 43 : $category.hashCode());
        Object $unit = this.getUnit();
        result = result * 59 + ($unit == null ? 43 : $unit.hashCode());
        Object $weight = this.getWeight();
        result = result * 59 + ($weight == null ? 43 : $weight.hashCode());
        Object $isBalanceMarket = this.getIsBalanceMarket();
        result = result * 59 + ($isBalanceMarket == null ? 43 : $isBalanceMarket.hashCode());
        Object $saleType = this.getSaleType();
        result = result * 59 + ($saleType == null ? 43 : $saleType.hashCode());
        Object $unitAmount = this.getUnitAmount();
        result = result * 59 + ($unitAmount == null ? 43 : $unitAmount.hashCode());
        Object $isActive = this.getIsActive();
        result = result * 59 + ($isActive == null ? 43 : $isActive.hashCode());
        Object $limtedCount = this.getLimtedCount();
        result = result * 59 + ($limtedCount == null ? 43 : $limtedCount.hashCode());
        Object $hasTimeLimitation = this.getHasTimeLimitation();
        result = result * 59 + ($hasTimeLimitation == null ? 43 : $hasTimeLimitation.hashCode());
        Object $creditUnitAmount = this.getCreditUnitAmount();
        result = result * 59 + ($creditUnitAmount == null ? 43 : $creditUnitAmount.hashCode());
        Object $goodSaleId = this.getGoodSaleId();
        result = result * 59 + ($goodSaleId == null ? 43 : $goodSaleId.hashCode());
        Object $gcSaleType = this.getGcSaleType();
        result = result * 59 + ($gcSaleType == null ? 43 : $gcSaleType.hashCode());
        Object $gc_isCreditDetail = this.getGc_isCreditDetail();
        result = result * 59 + ($gc_isCreditDetail == null ? 43 : $gc_isCreditDetail.hashCode());
        Object $assignedCredit = this.getAssignedCredit();
        result = result * 59 + ($assignedCredit == null ? 43 : $assignedCredit.hashCode());
        Object $baseAssignedCredit = this.getBaseAssignedCredit();
        result = result * 59 + ($baseAssignedCredit == null ? 43 : $baseAssignedCredit.hashCode());
        Object $quantity = this.getQuantity();
        result = result * 59 + ($quantity == null ? 43 : $quantity.hashCode());
        Object $inAmount = this.getInAmount();
        result = result * 59 + ($inAmount == null ? 43 : $inAmount.hashCode());
        Object $minAmount = this.getMinAmount();
        result = result * 59 + ($minAmount == null ? 43 : $minAmount.hashCode());
        Object $maxAmount = this.getMaxAmount();
        result = result * 59 + ($maxAmount == null ? 43 : $maxAmount.hashCode());
        Object $barcodeMinAmount = this.getBarcodeMinAmount();
        result = result * 59 + ($barcodeMinAmount == null ? 43 : $barcodeMinAmount.hashCode());
        Object $barcodeMaxAmount = this.getBarcodeMaxAmount();
        result = result * 59 + ($barcodeMaxAmount == null ? 43 : $barcodeMaxAmount.hashCode());
        Object $name = this.getName();
        result = result * 59 + ($name == null ? 43 : $name.hashCode());
        Object $barcode = this.getBarcode();
        result = result * 59 + ($barcode == null ? 43 : $barcode.hashCode());
        Object $gc_name = this.getGc_name();
        result = result * 59 + ($gc_name == null ? 43 : $gc_name.hashCode());
        Object $un_name = this.getUn_name();
        result = result * 59 + ($un_name == null ? 43 : $un_name.hashCode());
        Object $un_code = this.getUn_code();
        result = result * 59 + ($un_code == null ? 43 : $un_code.hashCode());
        return result;
    }

    public String toString() {
        Long var10000 = this.getCategory();
        return "GoodInfoView(category=" + var10000 + ", name=" + this.getName() + ", unit=" + this.getUnit() + ", barcode=" + this.getBarcode() + ", weight=" + this.getWeight() + ", isBalanceMarket=" + this.getIsBalanceMarket() + ", saleType=" + this.getSaleType() + ", unitAmount=" + this.getUnitAmount() + ", isActive=" + this.getIsActive() + ", limtedCount=" + this.getLimtedCount() + ", hasTimeLimitation=" + this.getHasTimeLimitation() + ", gc_name=" + this.getGc_name() + ", un_name=" + this.getUn_name() + ", un_code=" + this.getUn_code() + ", creditUnitAmount=" + this.getCreditUnitAmount() + ", goodSaleId=" + this.getGoodSaleId() + ", gcSaleType=" + this.getGcSaleType() + ", gc_isCreditDetail=" + this.getGc_isCreditDetail() + ", assignedCredit=" + this.getAssignedCredit() + ", baseAssignedCredit=" + this.getBaseAssignedCredit() + ", quantity=" + this.getQuantity() + ", inAmount=" + this.getInAmount() + ", minAmount=" + this.getMinAmount() + ", maxAmount=" + this.getMaxAmount() + ", barcodeMinAmount=" + this.getBarcodeMinAmount() + ", barcodeMaxAmount=" + this.getBarcodeMaxAmount() + ")";
    }
}

