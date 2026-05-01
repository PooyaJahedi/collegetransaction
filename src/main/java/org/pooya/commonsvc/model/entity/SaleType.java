package org.pooya.commonsvc.model.entity;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.Table;
import java.io.Serializable;
import java.time.LocalDateTime;

@Entity
@Table(
        name = "saletypes"
)
public class SaleType implements Serializable {
    private static final long serialVersionUID = 1L;
    @Id
    @GeneratedValue(
            strategy = GenerationType.IDENTITY
    )
    private Long id;
    @Column(
            name = "NAME"
    )
    private String name;
    @Column(
            name = "HASTIMELIMITATION"
    )
    private Boolean hasTimeLimitation;
    @Column(
            name = "SALEFROM"
    )
    private LocalDateTime saleFrom;
    @Column(
            name = "SALETO"
    )
    private LocalDateTime saleTo;
    @Column(
            name = "PRIORITY"
    )
    private Integer priority;
    @Column(
            name = "HASDETAIL"
    )
    private boolean hasDetail;

    public SaleType() {
    }

    public Long getId() {
        return this.id;
    }

    public String getName() {
        return this.name;
    }

    public Boolean getHasTimeLimitation() {
        return this.hasTimeLimitation;
    }

    public LocalDateTime getSaleFrom() {
        return this.saleFrom;
    }

    public LocalDateTime getSaleTo() {
        return this.saleTo;
    }

    public Integer getPriority() {
        return this.priority;
    }

    public boolean isHasDetail() {
        return this.hasDetail;
    }

    public void setId(final Long id) {
        this.id = id;
    }

    public void setName(final String name) {
        this.name = name;
    }

    public void setHasTimeLimitation(final Boolean hasTimeLimitation) {
        this.hasTimeLimitation = hasTimeLimitation;
    }

    public void setSaleFrom(final LocalDateTime saleFrom) {
        this.saleFrom = saleFrom;
    }

    public void setSaleTo(final LocalDateTime saleTo) {
        this.saleTo = saleTo;
    }

    public void setPriority(final Integer priority) {
        this.priority = priority;
    }

    public void setHasDetail(final boolean hasDetail) {
        this.hasDetail = hasDetail;
    }

    public boolean equals(final Object o) {
        if (o == this) {
            return true;
        } else if (!(o instanceof SaleType)) {
            return false;
        } else {
            SaleType other = (SaleType)o;
            if (!other.canEqual(this)) {
                return false;
            } else if (this.isHasDetail() != other.isHasDetail()) {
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

                Object this$hasTimeLimitation = this.getHasTimeLimitation();
                Object other$hasTimeLimitation = other.getHasTimeLimitation();
                if (this$hasTimeLimitation == null) {
                    if (other$hasTimeLimitation != null) {
                        return false;
                    }
                } else if (!this$hasTimeLimitation.equals(other$hasTimeLimitation)) {
                    return false;
                }

                Object this$priority = this.getPriority();
                Object other$priority = other.getPriority();
                if (this$priority == null) {
                    if (other$priority != null) {
                        return false;
                    }
                } else if (!this$priority.equals(other$priority)) {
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

                Object this$saleFrom = this.getSaleFrom();
                Object other$saleFrom = other.getSaleFrom();
                if (this$saleFrom == null) {
                    if (other$saleFrom != null) {
                        return false;
                    }
                } else if (!this$saleFrom.equals(other$saleFrom)) {
                    return false;
                }

                Object this$saleTo = this.getSaleTo();
                Object other$saleTo = other.getSaleTo();
                if (this$saleTo == null) {
                    if (other$saleTo != null) {
                        return false;
                    }
                } else if (!this$saleTo.equals(other$saleTo)) {
                    return false;
                }

                return true;
            }
        }
    }

    protected boolean canEqual(final Object other) {
        return other instanceof SaleType;
    }

    public int hashCode() {
        int PRIME = 59;
        int result = 1;
        result = result * 59 + (this.isHasDetail() ? 79 : 97);
        Object $id = this.getId();
        result = result * 59 + ($id == null ? 43 : $id.hashCode());
        Object $hasTimeLimitation = this.getHasTimeLimitation();
        result = result * 59 + ($hasTimeLimitation == null ? 43 : $hasTimeLimitation.hashCode());
        Object $priority = this.getPriority();
        result = result * 59 + ($priority == null ? 43 : $priority.hashCode());
        Object $name = this.getName();
        result = result * 59 + ($name == null ? 43 : $name.hashCode());
        Object $saleFrom = this.getSaleFrom();
        result = result * 59 + ($saleFrom == null ? 43 : $saleFrom.hashCode());
        Object $saleTo = this.getSaleTo();
        result = result * 59 + ($saleTo == null ? 43 : $saleTo.hashCode());
        return result;
    }

    public String toString() {
        Long var10000 = this.getId();
        return "SaleType(id=" + var10000 + ", name=" + this.getName() + ", hasTimeLimitation=" + this.getHasTimeLimitation() + ", saleFrom=" + this.getSaleFrom() + ", saleTo=" + this.getSaleTo() + ", priority=" + this.getPriority() + ", hasDetail=" + this.isHasDetail() + ")";
    }
}
