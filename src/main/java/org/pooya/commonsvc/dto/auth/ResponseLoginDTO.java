package org.pooya.commonsvc.dto.auth;

public class ResponseLoginDTO {
    private Long id;
    private String firstname;
    private String lastname;
    private String username;
    private String jwtToken;
    private Boolean isActive;

    public Long getId() {
        return this.id;
    }

    public String getFirstname() {
        return this.firstname;
    }

    public String getLastname() {
        return this.lastname;
    }

    public String getUsername() {
        return this.username;
    }

    public String getJwtToken() {
        return this.jwtToken;
    }

    public Boolean getIsActive() {
        return this.isActive;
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

    public void setUsername(final String username) {
        this.username = username;
    }

    public void setJwtToken(final String jwtToken) {
        this.jwtToken = jwtToken;
    }

    public void setIsActive(final Boolean isActive) {
        this.isActive = isActive;
    }

    public boolean equals(final Object o) {
        if (o == this) {
            return true;
        } else if (!(o instanceof ResponseLoginDTO)) {
            return false;
        } else {
            ResponseLoginDTO other = (ResponseLoginDTO)o;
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

                Object this$username = this.getUsername();
                Object other$username = other.getUsername();
                if (this$username == null) {
                    if (other$username != null) {
                        return false;
                    }
                } else if (!this$username.equals(other$username)) {
                    return false;
                }

                Object this$jwtToken = this.getJwtToken();
                Object other$jwtToken = other.getJwtToken();
                if (this$jwtToken == null) {
                    if (other$jwtToken != null) {
                        return false;
                    }
                } else if (!this$jwtToken.equals(other$jwtToken)) {
                    return false;
                }

                return true;
            }
        }
    }

    protected boolean canEqual(final Object other) {
        return other instanceof ResponseLoginDTO;
    }

    public int hashCode() {
        int PRIME = 59;
        int result = 1;
        Object $id = this.getId();
        result = result * 59 + ($id == null ? 43 : $id.hashCode());
        Object $isActive = this.getIsActive();
        result = result * 59 + ($isActive == null ? 43 : $isActive.hashCode());
        Object $firstname = this.getFirstname();
        result = result * 59 + ($firstname == null ? 43 : $firstname.hashCode());
        Object $lastname = this.getLastname();
        result = result * 59 + ($lastname == null ? 43 : $lastname.hashCode());
        Object $username = this.getUsername();
        result = result * 59 + ($username == null ? 43 : $username.hashCode());
        Object $jwtToken = this.getJwtToken();
        result = result * 59 + ($jwtToken == null ? 43 : $jwtToken.hashCode());
        return result;
    }

    public String toString() {
        Long var10000 = this.getId();
        return "ResponseLoginDTO(id=" + var10000 + ", firstname=" + this.getFirstname() + ", lastname=" + this.getLastname() + ", username=" + this.getUsername() + ", jwtToken=" + this.getJwtToken() + ", isActive=" + this.getIsActive() + ")";
    }

    public ResponseLoginDTO(final Long id, final String firstname, final String lastname, final String username, final String jwtToken, final Boolean isActive) {
        this.id = id;
        this.firstname = firstname;
        this.lastname = lastname;
        this.username = username;
        this.jwtToken = jwtToken;
        this.isActive = isActive;
    }

    public ResponseLoginDTO() {
    }
}
