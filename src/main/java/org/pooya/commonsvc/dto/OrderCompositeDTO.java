package org.pooya.commonsvc.dto;

import java.util.List;

public class OrderCompositeDTO {
    private OrderDTO orderDTO;
    private List<OrderDetailDTO> orderDetailDTOS;

    public OrderDTO getOrderDTO() {
        return this.orderDTO;
    }

    public List<OrderDetailDTO> getOrderDetailDTOS() {
        return this.orderDetailDTOS;
    }

    public void setOrderDTO(final OrderDTO orderDTO) {
        this.orderDTO = orderDTO;
    }

    public void setOrderDetailDTOS(final List<OrderDetailDTO> orderDetailDTOS) {
        this.orderDetailDTOS = orderDetailDTOS;
    }

    public boolean equals(final Object o) {
        if (o == this) {
            return true;
        } else if (!(o instanceof OrderCompositeDTO)) {
            return false;
        } else {
            OrderCompositeDTO other = (OrderCompositeDTO)o;
            if (!other.canEqual(this)) {
                return false;
            } else {
                Object this$orderDTO = this.getOrderDTO();
                Object other$orderDTO = other.getOrderDTO();
                if (this$orderDTO == null) {
                    if (other$orderDTO != null) {
                        return false;
                    }
                } else if (!this$orderDTO.equals(other$orderDTO)) {
                    return false;
                }

                Object this$orderDetailDTOS = this.getOrderDetailDTOS();
                Object other$orderDetailDTOS = other.getOrderDetailDTOS();
                if (this$orderDetailDTOS == null) {
                    if (other$orderDetailDTOS != null) {
                        return false;
                    }
                } else if (!this$orderDetailDTOS.equals(other$orderDetailDTOS)) {
                    return false;
                }

                return true;
            }
        }
    }

    protected boolean canEqual(final Object other) {
        return other instanceof OrderCompositeDTO;
    }

    public int hashCode() {
        int PRIME = 59;
        int result = 1;
        Object $orderDTO = this.getOrderDTO();
        result = result * 59 + ($orderDTO == null ? 43 : $orderDTO.hashCode());
        Object $orderDetailDTOS = this.getOrderDetailDTOS();
        result = result * 59 + ($orderDetailDTOS == null ? 43 : $orderDetailDTOS.hashCode());
        return result;
    }

    public String toString() {
        OrderDTO var10000 = this.getOrderDTO();
        return "OrderCompositeDTO(orderDTO=" + var10000 + ", orderDetailDTOS=" + this.getOrderDetailDTOS() + ")";
    }

    public OrderCompositeDTO(final OrderDTO orderDTO, final List<OrderDetailDTO> orderDetailDTOS) {
        this.orderDTO = orderDTO;
        this.orderDetailDTOS = orderDetailDTOS;
    }

    public OrderCompositeDTO() {
    }
}

