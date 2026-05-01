package org.pooya.transactionsvc.infra.cache;


import org.springframework.data.annotation.Id;
import org.springframework.data.redis.core.RedisHash;
import org.springframework.data.redis.core.TimeToLive;

@RedisHash("ActiveRequestDTO")
public class ActiveRequestRedisDTO {
    @Id
    private String id;
    private String orderTraceId;
    private Long statusCode;
    @TimeToLive
    private Long ttl;

    public static ActiveRequestRedisDTOBuilder builder() {
        return new ActiveRequestRedisDTOBuilder();
    }

    public String getId() {
        return this.id;
    }

    public String getOrderTraceId() {
        return this.orderTraceId;
    }

    public Long getStatusCode() {
        return this.statusCode;
    }

    public Long getTtl() {
        return this.ttl;
    }

    public void setId(final String id) {
        this.id = id;
    }

    public void setOrderTraceId(final String orderTraceId) {
        this.orderTraceId = orderTraceId;
    }

    public void setStatusCode(final Long statusCode) {
        this.statusCode = statusCode;
    }

    public void setTtl(final Long ttl) {
        this.ttl = ttl;
    }

    public boolean equals(final Object o) {
        if (o == this) {
            return true;
        } else if (!(o instanceof ActiveRequestRedisDTO)) {
            return false;
        } else {
            ActiveRequestRedisDTO other = (ActiveRequestRedisDTO)o;
            if (!other.canEqual(this)) {
                return false;
            } else {
                Object this$statusCode = this.getStatusCode();
                Object other$statusCode = other.getStatusCode();
                if (this$statusCode == null) {
                    if (other$statusCode != null) {
                        return false;
                    }
                } else if (!this$statusCode.equals(other$statusCode)) {
                    return false;
                }

                Object this$ttl = this.getTtl();
                Object other$ttl = other.getTtl();
                if (this$ttl == null) {
                    if (other$ttl != null) {
                        return false;
                    }
                } else if (!this$ttl.equals(other$ttl)) {
                    return false;
                }

                Object this$id = this.getId();
                Object other$id = other.getId();
                if (this$id == null) {
                    if (other$id != null) {
                        return false;
                    }
                } else if (!this$id.equals(other$id)) {
                    return false;
                }

                Object this$orderTraceId = this.getOrderTraceId();
                Object other$orderTraceId = other.getOrderTraceId();
                if (this$orderTraceId == null) {
                    if (other$orderTraceId != null) {
                        return false;
                    }
                } else if (!this$orderTraceId.equals(other$orderTraceId)) {
                    return false;
                }

                return true;
            }
        }
    }

    protected boolean canEqual(final Object other) {
        return other instanceof ActiveRequestRedisDTO;
    }

    public int hashCode() {
        int PRIME = 59;
        int result = 1;
        Object $statusCode = this.getStatusCode();
        result = result * 59 + ($statusCode == null ? 43 : $statusCode.hashCode());
        Object $ttl = this.getTtl();
        result = result * 59 + ($ttl == null ? 43 : $ttl.hashCode());
        Object $id = this.getId();
        result = result * 59 + ($id == null ? 43 : $id.hashCode());
        Object $orderTraceId = this.getOrderTraceId();
        result = result * 59 + ($orderTraceId == null ? 43 : $orderTraceId.hashCode());
        return result;
    }

    public String toString() {
        String var10000 = this.getId();
        return "ActiveRequestRedisDTO(id=" + var10000 + ", orderTraceId=" + this.getOrderTraceId() + ", statusCode=" + this.getStatusCode() + ", ttl=" + this.getTtl() + ")";
    }

    public ActiveRequestRedisDTO(final String id, final String orderTraceId, final Long statusCode, final Long ttl) {
        this.id = id;
        this.orderTraceId = orderTraceId;
        this.statusCode = statusCode;
        this.ttl = ttl;
    }

    public ActiveRequestRedisDTO() {
    }

    public static class ActiveRequestRedisDTOBuilder {
        private String id;
        private String orderTraceId;
        private Long statusCode;
        private Long ttl;

        ActiveRequestRedisDTOBuilder() {
        }

        public ActiveRequestRedisDTOBuilder id(final String id) {
            this.id = id;
            return this;
        }

        public ActiveRequestRedisDTOBuilder orderTraceId(final String orderTraceId) {
            this.orderTraceId = orderTraceId;
            return this;
        }

        public ActiveRequestRedisDTOBuilder statusCode(final Long statusCode) {
            this.statusCode = statusCode;
            return this;
        }

        public ActiveRequestRedisDTOBuilder ttl(final Long ttl) {
            this.ttl = ttl;
            return this;
        }

        public ActiveRequestRedisDTO build() {
            return new ActiveRequestRedisDTO(this.id, this.orderTraceId, this.statusCode, this.ttl);
        }

        public String toString() {
            return "ActiveRequestRedisDTO.ActiveRequestRedisDTOBuilder(id=" + this.id + ", orderTraceId=" + this.orderTraceId + ", statusCode=" + this.statusCode + ", ttl=" + this.ttl + ")";
        }
    }
}

