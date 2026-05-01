package org.pooya.commonsvc.model.entity;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;

@Entity(
        name = "GUILDS"
)
public class Guild {
    private static final long serialVersionUID = 1L;
    @Id
    @GeneratedValue(
            strategy = GenerationType.IDENTITY
    )
    private Long id;
    @Column(
            name = "title"
    )
    String title;
    @Column(
            name = "code"
    )
    String code;
    @Column(
            name = "isvisible"
    )
    Boolean isVisible;

    public Guild() {
    }

    public Long getId() {
        return this.id;
    }

    public String getTitle() {
        return this.title;
    }

    public String getCode() {
        return this.code;
    }

    public Boolean getIsVisible() {
        return this.isVisible;
    }

    public void setId(final Long id) {
        this.id = id;
    }

    public void setTitle(final String title) {
        this.title = title;
    }

    public void setCode(final String code) {
        this.code = code;
    }

    public void setIsVisible(final Boolean isVisible) {
        this.isVisible = isVisible;
    }

    public boolean equals(final Object o) {
        if (o == this) {
            return true;
        } else if (!(o instanceof Guild)) {
            return false;
        } else {
            Guild other = (Guild)o;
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

                Object this$isVisible = this.getIsVisible();
                Object other$isVisible = other.getIsVisible();
                if (this$isVisible == null) {
                    if (other$isVisible != null) {
                        return false;
                    }
                } else if (!this$isVisible.equals(other$isVisible)) {
                    return false;
                }

                Object this$title = this.getTitle();
                Object other$title = other.getTitle();
                if (this$title == null) {
                    if (other$title != null) {
                        return false;
                    }
                } else if (!this$title.equals(other$title)) {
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

                return true;
            }
        }
    }

    protected boolean canEqual(final Object other) {
        return other instanceof Guild;
    }

    public int hashCode() {
        int PRIME = 59;
        int result = 1;
        Object $id = this.getId();
        result = result * 59 + ($id == null ? 43 : $id.hashCode());
        Object $isVisible = this.getIsVisible();
        result = result * 59 + ($isVisible == null ? 43 : $isVisible.hashCode());
        Object $title = this.getTitle();
        result = result * 59 + ($title == null ? 43 : $title.hashCode());
        Object $code = this.getCode();
        result = result * 59 + ($code == null ? 43 : $code.hashCode());
        return result;
    }

    public String toString() {
        Long var10000 = this.getId();
        return "Guild(id=" + var10000 + ", title=" + this.getTitle() + ", code=" + this.getCode() + ", isVisible=" + this.getIsVisible() + ")";
    }
}

