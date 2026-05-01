package org.pooya.commonsvc.model.entity;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.Table;
import java.io.Serializable;

@Entity
@Table(
        name = "orderdetails"
)
public class OrderDetail implements Serializable {
    private static final long serialVersionUID = 1L;
    @Id
    @GeneratedValue(
            strategy = GenerationType.IDENTITY
    )
    private Long id;
    @Column(
            name = "orders"
    )
    private Long orders;
    @Column(
            name = "goodsale"
    )
    private Long goodSale;
    @Column(
            name = "goodcategory"
    )
    private Long goodCategory;
    @Column(
            name = "quantity"
    )
    private Long quantity;
    @Column(
            name = "cashamount"
    )
    private Long cashAmount;
    @Column(
            name = "assignedcredit"
    )
    private Long assignedCredit;
    @Column(
            name = "CREDIT"
    )
    private Long credit;
    @Column(
            name = "ISCREDITDETAIL"
    )
    private Boolean isCreditDetail;
    @Column(
            name = "DISCOUNT"
    )
    private Long discount;
    @Column(
            name = "VAT"
    )
    private Long vat;

    public static OrderDetailBuilder builder() {
        return new OrderDetailBuilder();
    }

    public Long getId() {
        return this.id;
    }

    public Long getOrders() {
        return this.orders;
    }

    public Long getGoodSale() {
        return this.goodSale;
    }

    public Long getGoodCategory() {
        return this.goodCategory;
    }

    public Long getQuantity() {
        return this.quantity;
    }

    public Long getCashAmount() {
        return this.cashAmount;
    }

    public Long getAssignedCredit() {
        return this.assignedCredit;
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

    public void setId(final Long id) {
        this.id = id;
    }

    public void setOrders(final Long orders) {
        this.orders = orders;
    }

    public void setGoodSale(final Long goodSale) {
        this.goodSale = goodSale;
    }

    public void setGoodCategory(final Long goodCategory) {
        this.goodCategory = goodCategory;
    }

    public void setQuantity(final Long quantity) {
        this.quantity = quantity;
    }

    public void setCashAmount(final Long cashAmount) {
        this.cashAmount = cashAmount;
    }

    public void setAssignedCredit(final Long assignedCredit) {
        this.assignedCredit = assignedCredit;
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
        } else if (!(o instanceof OrderDetail)) {
            return false;
        } else {
            OrderDetail other = (OrderDetail)o;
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

                Object this$orders = this.getOrders();
                Object other$orders = other.getOrders();
                if (this$orders == null) {
                    if (other$orders != null) {
                        return false;
                    }
                } else if (!this$orders.equals(other$orders)) {
                    return false;
                }

                Object this$goodSale = this.getGoodSale();
                Object other$goodSale = other.getGoodSale();
                if (this$goodSale == null) {
                    if (other$goodSale != null) {
                        return false;
                    }
                } else if (!this$goodSale.equals(other$goodSale)) {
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

                Object this$quantity = this.getQuantity();
                Object other$quantity = other.getQuantity();
                if (this$quantity == null) {
                    if (other$quantity != null) {
                        return false;
                    }
                } else if (!this$quantity.equals(other$quantity)) {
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

                Object this$assignedCredit = this.getAssignedCredit();
                Object other$assignedCredit = other.getAssignedCredit();
                if (this$assignedCredit == null) {
                    if (other$assignedCredit != null) {
                        return false;
                    }
                } else if (!this$assignedCredit.equals(other$assignedCredit)) {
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

                return true;
            }
        }
    }

    protected boolean canEqual(final Object other) {
        return other instanceof OrderDetail;
    }

    public int hashCode() {
        int PRIME = 59;
        int result = 1;
        Object $id = this.getId();
        result = result * 59 + ($id == null ? 43 : $id.hashCode());
        Object $orders = this.getOrders();
        result = result * 59 + ($orders == null ? 43 : $orders.hashCode());
        Object $goodSale = this.getGoodSale();
        result = result * 59 + ($goodSale == null ? 43 : $goodSale.hashCode());
        Object $goodCategory = this.getGoodCategory();
        result = result * 59 + ($goodCategory == null ? 43 : $goodCategory.hashCode());
        Object $quantity = this.getQuantity();
        result = result * 59 + ($quantity == null ? 43 : $quantity.hashCode());
        Object $cashAmount = this.getCashAmount();
        result = result * 59 + ($cashAmount == null ? 43 : $cashAmount.hashCode());
        Object $assignedCredit = this.getAssignedCredit();
        result = result * 59 + ($assignedCredit == null ? 43 : $assignedCredit.hashCode());
        Object $credit = this.getCredit();
        result = result * 59 + ($credit == null ? 43 : $credit.hashCode());
        Object $isCreditDetail = this.getIsCreditDetail();
        result = result * 59 + ($isCreditDetail == null ? 43 : $isCreditDetail.hashCode());
        Object $discount = this.getDiscount();
        result = result * 59 + ($discount == null ? 43 : $discount.hashCode());
        Object $vat = this.getVat();
        result = result * 59 + ($vat == null ? 43 : $vat.hashCode());
        return result;
    }

    public String toString() {
        Long var10000 = this.getId();
        return "OrderDetail(id=" + var10000 + ", orders=" + this.getOrders() + ", goodSale=" + this.getGoodSale() + ", goodCategory=" + this.getGoodCategory() + ", quantity=" + this.getQuantity() + ", cashAmount=" + this.getCashAmount() + ", assignedCredit=" + this.getAssignedCredit() + ", credit=" + this.getCredit() + ", isCreditDetail=" + this.getIsCreditDetail() + ", discount=" + this.getDiscount() + ", vat=" + this.getVat() + ")";
    }

    public OrderDetail(final Long id, final Long orders, final Long goodSale, final Long goodCategory, final Long quantity, final Long cashAmount, final Long assignedCredit, final Long credit, final Boolean isCreditDetail, final Long discount, final Long vat) {
        this.id = id;
        this.orders = orders;
        this.goodSale = goodSale;
        this.goodCategory = goodCategory;
        this.quantity = quantity;
        this.cashAmount = cashAmount;
        this.assignedCredit = assignedCredit;
        this.credit = credit;
        this.isCreditDetail = isCreditDetail;
        this.discount = discount;
        this.vat = vat;
    }

    public OrderDetail() {
    }

    public static class OrderDetailBuilder {
        private Long id;
        private Long orders;
        private Long goodSale;
        private Long goodCategory;
        private Long quantity;
        private Long cashAmount;
        private Long assignedCredit;
        private Long credit;
        private Boolean isCreditDetail;
        private Long discount;
        private Long vat;

        OrderDetailBuilder() {
        }

        public OrderDetailBuilder id(final Long id) {
            this.id = id;
            return this;
        }

        public OrderDetailBuilder orders(final Long orders) {
            this.orders = orders;
            return this;
        }

        public OrderDetailBuilder goodSale(final Long goodSale) {
            this.goodSale = goodSale;
            return this;
        }

        public OrderDetailBuilder goodCategory(final Long goodCategory) {
            this.goodCategory = goodCategory;
            return this;
        }

        public OrderDetailBuilder quantity(final Long quantity) {
            this.quantity = quantity;
            return this;
        }

        public OrderDetailBuilder cashAmount(final Long cashAmount) {
            this.cashAmount = cashAmount;
            return this;
        }

        public OrderDetailBuilder assignedCredit(final Long assignedCredit) {
            this.assignedCredit = assignedCredit;
            return this;
        }

        public OrderDetailBuilder credit(final Long credit) {
            this.credit = credit;
            return this;
        }

        public OrderDetailBuilder isCreditDetail(final Boolean isCreditDetail) {
            this.isCreditDetail = isCreditDetail;
            return this;
        }

        public OrderDetailBuilder discount(final Long discount) {
            this.discount = discount;
            return this;
        }

        public OrderDetailBuilder vat(final Long vat) {
            this.vat = vat;
            return this;
        }

        public OrderDetail build() {
            return new OrderDetail(this.id, this.orders, this.goodSale, this.goodCategory, this.quantity, this.cashAmount, this.assignedCredit, this.credit, this.isCreditDetail, this.discount, this.vat);
        }

        public String toString() {
            return "OrderDetail.OrderDetailBuilder(id=" + this.id + ", orders=" + this.orders + ", goodSale=" + this.goodSale + ", goodCategory=" + this.goodCategory + ", quantity=" + this.quantity + ", cashAmount=" + this.cashAmount + ", assignedCredit=" + this.assignedCredit + ", credit=" + this.credit + ", isCreditDetail=" + this.isCreditDetail + ", discount=" + this.discount + ", vat=" + this.vat + ")";
        }
    }
}

