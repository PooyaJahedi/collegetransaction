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
        name = "GUILDSALES"
)
public class GuildSales implements Serializable {
    private static final long serialVersionUID = 1L;
    @Id
    @GeneratedValue(
            strategy = GenerationType.IDENTITY
    )
    private Long id;
    @Column(
            name = "guild"
    )
    private Long guild;
    @Column(
            name = "GOODCATEGORY"
    )
    private Long goodCategory;
    @Column(
            name = "ISACTIVE"
    )
    private Boolean isActive;

    public GuildSales() {
    }

    public Long getId() {
        return this.id;
    }

    public Long getGuild() {
        return this.guild;
    }

    public Long getGoodCategory() {
        return this.goodCategory;
    }

    public Boolean getIsActive() {
        return this.isActive;
    }

    public void setId(final Long id) {
        this.id = id;
    }

    public void setGuild(final Long guild) {
        this.guild = guild;
    }

    public void setGoodCategory(final Long goodCategory) {
        this.goodCategory = goodCategory;
    }

    public void setIsActive(final Boolean isActive) {
        this.isActive = isActive;
    }

    public boolean equals(final Object o) {
        if (o == this) {
            return true;
        } else if (!(o instanceof GuildSales)) {
            return false;
        } else {
            GuildSales other = (GuildSales)o;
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

                Object this$guild = this.getGuild();
                Object other$guild = other.getGuild();
                if (this$guild == null) {
                    if (other$guild != null) {
                        return false;
                    }
                } else if (!this$guild.equals(other$guild)) {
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

                return true;
            }
        }
    }

    protected boolean canEqual(final Object other) {
        return other instanceof GuildSales;
    }

    public int hashCode() {
        int PRIME = 59;
        int result = 1;
        Object $id = this.getId();
        result = result * 59 + ($id == null ? 43 : $id.hashCode());
        Object $guild = this.getGuild();
        result = result * 59 + ($guild == null ? 43 : $guild.hashCode());
        Object $goodCategory = this.getGoodCategory();
        result = result * 59 + ($goodCategory == null ? 43 : $goodCategory.hashCode());
        Object $isActive = this.getIsActive();
        result = result * 59 + ($isActive == null ? 43 : $isActive.hashCode());
        return result;
    }

    public String toString() {
        Long var10000 = this.getId();
        return "GuildSales(id=" + var10000 + ", guild=" + this.getGuild() + ", goodCategory=" + this.getGoodCategory() + ", isActive=" + this.getIsActive() + ")";
    }
}
