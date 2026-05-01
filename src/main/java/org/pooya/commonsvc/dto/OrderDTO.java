package org.pooya.commonsvc.dto;

import java.util.Date;

public class OrderDTO {
    private Long id;
    private String orderTrace;
    private Long transactionType;
    private Long terminal;
    private String terminalCode;
    private Long credit;
    private String cardNumber;
    private String rrn;
    private String stan;
    private Long cashAmount;
    private Long assignedCredit;
    private String requestDate;
    private Date createDate;
    private String provider;
    private String responseCode;
    private Integer transactionGroup;

    public static OrderDTOBuilder builder() {
        return new OrderDTOBuilder();
    }

    public Long getId() {
        return this.id;
    }

    public String getOrderTrace() {
        return this.orderTrace;
    }

    public Long getTransactionType() {
        return this.transactionType;
    }

    public Long getTerminal() {
        return this.terminal;
    }

    public String getTerminalCode() {
        return this.terminalCode;
    }

    public Long getCredit() {
        return this.credit;
    }

    public String getCardNumber() {
        return this.cardNumber;
    }

    public String getRrn() {
        return this.rrn;
    }

    public String getStan() {
        return this.stan;
    }

    public Long getCashAmount() {
        return this.cashAmount;
    }

    public Long getAssignedCredit() {
        return this.assignedCredit;
    }

    public String getRequestDate() {
        return this.requestDate;
    }

    public Date getCreateDate() {
        return this.createDate;
    }

    public String getProvider() {
        return this.provider;
    }

    public String getResponseCode() {
        return this.responseCode;
    }

    public Integer getTransactionGroup() {
        return this.transactionGroup;
    }

    public void setId(final Long id) {
        this.id = id;
    }

    public void setOrderTrace(final String orderTrace) {
        this.orderTrace = orderTrace;
    }

    public void setTransactionType(final Long transactionType) {
        this.transactionType = transactionType;
    }

    public void setTerminal(final Long terminal) {
        this.terminal = terminal;
    }

    public void setTerminalCode(final String terminalCode) {
        this.terminalCode = terminalCode;
    }

    public void setCredit(final Long credit) {
        this.credit = credit;
    }

    public void setCardNumber(final String cardNumber) {
        this.cardNumber = cardNumber;
    }

    public void setRrn(final String rrn) {
        this.rrn = rrn;
    }

    public void setStan(final String stan) {
        this.stan = stan;
    }

    public void setCashAmount(final Long cashAmount) {
        this.cashAmount = cashAmount;
    }

    public void setAssignedCredit(final Long assignedCredit) {
        this.assignedCredit = assignedCredit;
    }

    public void setRequestDate(final String requestDate) {
        this.requestDate = requestDate;
    }

    public void setCreateDate(final Date createDate) {
        this.createDate = createDate;
    }

    public void setProvider(final String provider) {
        this.provider = provider;
    }

    public void setResponseCode(final String responseCode) {
        this.responseCode = responseCode;
    }

    public void setTransactionGroup(final Integer transactionGroup) {
        this.transactionGroup = transactionGroup;
    }

    public boolean equals(final Object o) {
        if (o == this) {
            return true;
        } else if (!(o instanceof OrderDTO)) {
            return false;
        } else {
            OrderDTO other = (OrderDTO)o;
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

                Object this$transactionType = this.getTransactionType();
                Object other$transactionType = other.getTransactionType();
                if (this$transactionType == null) {
                    if (other$transactionType != null) {
                        return false;
                    }
                } else if (!this$transactionType.equals(other$transactionType)) {
                    return false;
                }

                Object this$terminal = this.getTerminal();
                Object other$terminal = other.getTerminal();
                if (this$terminal == null) {
                    if (other$terminal != null) {
                        return false;
                    }
                } else if (!this$terminal.equals(other$terminal)) {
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

                Object this$transactionGroup = this.getTransactionGroup();
                Object other$transactionGroup = other.getTransactionGroup();
                if (this$transactionGroup == null) {
                    if (other$transactionGroup != null) {
                        return false;
                    }
                } else if (!this$transactionGroup.equals(other$transactionGroup)) {
                    return false;
                }

                Object this$orderTrace = this.getOrderTrace();
                Object other$orderTrace = other.getOrderTrace();
                if (this$orderTrace == null) {
                    if (other$orderTrace != null) {
                        return false;
                    }
                } else if (!this$orderTrace.equals(other$orderTrace)) {
                    return false;
                }

                Object this$terminalCode = this.getTerminalCode();
                Object other$terminalCode = other.getTerminalCode();
                if (this$terminalCode == null) {
                    if (other$terminalCode != null) {
                        return false;
                    }
                } else if (!this$terminalCode.equals(other$terminalCode)) {
                    return false;
                }

                Object this$cardNumber = this.getCardNumber();
                Object other$cardNumber = other.getCardNumber();
                if (this$cardNumber == null) {
                    if (other$cardNumber != null) {
                        return false;
                    }
                } else if (!this$cardNumber.equals(other$cardNumber)) {
                    return false;
                }

                Object this$rrn = this.getRrn();
                Object other$rrn = other.getRrn();
                if (this$rrn == null) {
                    if (other$rrn != null) {
                        return false;
                    }
                } else if (!this$rrn.equals(other$rrn)) {
                    return false;
                }

                Object this$stan = this.getStan();
                Object other$stan = other.getStan();
                if (this$stan == null) {
                    if (other$stan != null) {
                        return false;
                    }
                } else if (!this$stan.equals(other$stan)) {
                    return false;
                }

                Object this$requestDate = this.getRequestDate();
                Object other$requestDate = other.getRequestDate();
                if (this$requestDate == null) {
                    if (other$requestDate != null) {
                        return false;
                    }
                } else if (!this$requestDate.equals(other$requestDate)) {
                    return false;
                }

                Object this$createDate = this.getCreateDate();
                Object other$createDate = other.getCreateDate();
                if (this$createDate == null) {
                    if (other$createDate != null) {
                        return false;
                    }
                } else if (!this$createDate.equals(other$createDate)) {
                    return false;
                }

                Object this$provider = this.getProvider();
                Object other$provider = other.getProvider();
                if (this$provider == null) {
                    if (other$provider != null) {
                        return false;
                    }
                } else if (!this$provider.equals(other$provider)) {
                    return false;
                }

                Object this$responseCode = this.getResponseCode();
                Object other$responseCode = other.getResponseCode();
                if (this$responseCode == null) {
                    if (other$responseCode != null) {
                        return false;
                    }
                } else if (!this$responseCode.equals(other$responseCode)) {
                    return false;
                }

                return true;
            }
        }
    }

    protected boolean canEqual(final Object other) {
        return other instanceof OrderDTO;
    }

    public int hashCode() {
        int PRIME = 59;
        int result = 1;
        Object $id = this.getId();
        result = result * 59 + ($id == null ? 43 : $id.hashCode());
        Object $transactionType = this.getTransactionType();
        result = result * 59 + ($transactionType == null ? 43 : $transactionType.hashCode());
        Object $terminal = this.getTerminal();
        result = result * 59 + ($terminal == null ? 43 : $terminal.hashCode());
        Object $credit = this.getCredit();
        result = result * 59 + ($credit == null ? 43 : $credit.hashCode());
        Object $cashAmount = this.getCashAmount();
        result = result * 59 + ($cashAmount == null ? 43 : $cashAmount.hashCode());
        Object $assignedCredit = this.getAssignedCredit();
        result = result * 59 + ($assignedCredit == null ? 43 : $assignedCredit.hashCode());
        Object $transactionGroup = this.getTransactionGroup();
        result = result * 59 + ($transactionGroup == null ? 43 : $transactionGroup.hashCode());
        Object $orderTrace = this.getOrderTrace();
        result = result * 59 + ($orderTrace == null ? 43 : $orderTrace.hashCode());
        Object $terminalCode = this.getTerminalCode();
        result = result * 59 + ($terminalCode == null ? 43 : $terminalCode.hashCode());
        Object $cardNumber = this.getCardNumber();
        result = result * 59 + ($cardNumber == null ? 43 : $cardNumber.hashCode());
        Object $rrn = this.getRrn();
        result = result * 59 + ($rrn == null ? 43 : $rrn.hashCode());
        Object $stan = this.getStan();
        result = result * 59 + ($stan == null ? 43 : $stan.hashCode());
        Object $requestDate = this.getRequestDate();
        result = result * 59 + ($requestDate == null ? 43 : $requestDate.hashCode());
        Object $createDate = this.getCreateDate();
        result = result * 59 + ($createDate == null ? 43 : $createDate.hashCode());
        Object $provider = this.getProvider();
        result = result * 59 + ($provider == null ? 43 : $provider.hashCode());
        Object $responseCode = this.getResponseCode();
        result = result * 59 + ($responseCode == null ? 43 : $responseCode.hashCode());
        return result;
    }

    public String toString() {
        Long var10000 = this.getId();
        return "OrderDTO(id=" + var10000 + ", orderTrace=" + this.getOrderTrace() + ", transactionType=" + this.getTransactionType() + ", terminal=" + this.getTerminal() + ", terminalCode=" + this.getTerminalCode() + ", credit=" + this.getCredit() + ", cardNumber=" + this.getCardNumber() + ", rrn=" + this.getRrn() + ", stan=" + this.getStan() + ", cashAmount=" + this.getCashAmount() + ", assignedCredit=" + this.getAssignedCredit() + ", requestDate=" + this.getRequestDate() + ", createDate=" + this.getCreateDate() + ", provider=" + this.getProvider() + ", responseCode=" + this.getResponseCode() + ", transactionGroup=" + this.getTransactionGroup() + ")";
    }

    public OrderDTO(final Long id, final String orderTrace, final Long transactionType, final Long terminal, final String terminalCode, final Long credit, final String cardNumber, final String rrn, final String stan, final Long cashAmount, final Long assignedCredit, final String requestDate, final Date createDate, final String provider, final String responseCode, final Integer transactionGroup) {
        this.id = id;
        this.orderTrace = orderTrace;
        this.transactionType = transactionType;
        this.terminal = terminal;
        this.terminalCode = terminalCode;
        this.credit = credit;
        this.cardNumber = cardNumber;
        this.rrn = rrn;
        this.stan = stan;
        this.cashAmount = cashAmount;
        this.assignedCredit = assignedCredit;
        this.requestDate = requestDate;
        this.createDate = createDate;
        this.provider = provider;
        this.responseCode = responseCode;
        this.transactionGroup = transactionGroup;
    }

    public OrderDTO() {
    }

    public static class OrderDTOBuilder {
        private Long id;
        private String orderTrace;
        private Long transactionType;
        private Long terminal;
        private String terminalCode;
        private Long credit;
        private String cardNumber;
        private String rrn;
        private String stan;
        private Long cashAmount;
        private Long assignedCredit;
        private String requestDate;
        private Date createDate;
        private String provider;
        private String responseCode;
        private Integer transactionGroup;

        OrderDTOBuilder() {
        }

        public OrderDTOBuilder id(final Long id) {
            this.id = id;
            return this;
        }

        public OrderDTOBuilder orderTrace(final String orderTrace) {
            this.orderTrace = orderTrace;
            return this;
        }

        public OrderDTOBuilder transactionType(final Long transactionType) {
            this.transactionType = transactionType;
            return this;
        }

        public OrderDTOBuilder terminal(final Long terminal) {
            this.terminal = terminal;
            return this;
        }

        public OrderDTOBuilder terminalCode(final String terminalCode) {
            this.terminalCode = terminalCode;
            return this;
        }

        public OrderDTOBuilder credit(final Long credit) {
            this.credit = credit;
            return this;
        }

        public OrderDTOBuilder cardNumber(final String cardNumber) {
            this.cardNumber = cardNumber;
            return this;
        }

        public OrderDTOBuilder rrn(final String rrn) {
            this.rrn = rrn;
            return this;
        }

        public OrderDTOBuilder stan(final String stan) {
            this.stan = stan;
            return this;
        }

        public OrderDTOBuilder cashAmount(final Long cashAmount) {
            this.cashAmount = cashAmount;
            return this;
        }

        public OrderDTOBuilder assignedCredit(final Long assignedCredit) {
            this.assignedCredit = assignedCredit;
            return this;
        }

        public OrderDTOBuilder requestDate(final String requestDate) {
            this.requestDate = requestDate;
            return this;
        }

        public OrderDTOBuilder createDate(final Date createDate) {
            this.createDate = createDate;
            return this;
        }

        public OrderDTOBuilder provider(final String provider) {
            this.provider = provider;
            return this;
        }

        public OrderDTOBuilder responseCode(final String responseCode) {
            this.responseCode = responseCode;
            return this;
        }

        public OrderDTOBuilder transactionGroup(final Integer transactionGroup) {
            this.transactionGroup = transactionGroup;
            return this;
        }

        public OrderDTO build() {
            return new OrderDTO(this.id, this.orderTrace, this.transactionType, this.terminal, this.terminalCode, this.credit, this.cardNumber, this.rrn, this.stan, this.cashAmount, this.assignedCredit, this.requestDate, this.createDate, this.provider, this.responseCode, this.transactionGroup);
        }

        public String toString() {
            return "OrderDTO.OrderDTOBuilder(id=" + this.id + ", orderTrace=" + this.orderTrace + ", transactionType=" + this.transactionType + ", terminal=" + this.terminal + ", terminalCode=" + this.terminalCode + ", credit=" + this.credit + ", cardNumber=" + this.cardNumber + ", rrn=" + this.rrn + ", stan=" + this.stan + ", cashAmount=" + this.cashAmount + ", assignedCredit=" + this.assignedCredit + ", requestDate=" + this.requestDate + ", createDate=" + this.createDate + ", provider=" + this.provider + ", responseCode=" + this.responseCode + ", transactionGroup=" + this.transactionGroup + ")";
        }
    }
}

