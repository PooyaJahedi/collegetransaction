package org.pooya.commonsvc.mapper;

import java.util.Date;
import java.util.List;
import org.incn.common.model.model.dto.OrderDTO;
import org.incn.common.model.model.dto.OrderDetailDTO;
import org.incn.common.model.model.entity.Order;
import org.incn.common.model.model.entity.OrderDetail;
import org.modelmapper.ModelMapper;

public class OrderConverter {
    private static final ModelMapper modelMapper = new ModelMapper();

    public OrderConverter() {
    }

    public static Order convertDtoToEntity(OrderDTO dto) {
        return Order.builder().id((Long)null).transactionType(dto.getTransactionType()).terminal(dto.getTerminal()).credit(dto.getCredit()).cardNumber(dto.getCardNumber()).orderTrace(dto.getOrderTrace()).rrn(dto.getRrn()).stan(dto.getStan()).cashAmount(dto.getCashAmount()).assignedCredit(dto.getAssignedCredit()).requestDate(dto.getRequestDate()).terminalCode(dto.getTerminalCode()).provider(dto.getProvider()).transactionGroup(dto.getTransactionGroup()).createDate(new Date()).responseCode(dto.getResponseCode()).build();
    }

    public static OrderDTO convertEntityToDto(Order entity) {
        return OrderDTO.builder().id(entity.getId()).transactionType(entity.getTransactionType()).terminal(entity.getTerminal()).credit(entity.getCredit()).cardNumber(entity.getCardNumber()).orderTrace(entity.getOrderTrace()).rrn(entity.getRrn()).stan(entity.getStan()).cashAmount(entity.getCashAmount()).assignedCredit(entity.getAssignedCredit()).requestDate(entity.getRequestDate()).terminalCode(entity.getTerminalCode()).provider(entity.getProvider()).transactionGroup(entity.getTransactionGroup()).createDate(entity.getCreateDate()).responseCode(entity.getResponseCode()).build();
    }

    public static List<OrderDetail> convertDetailsDtoToEntities(List<OrderDetailDTO> dto, Long orderId) {
        List<OrderDetail> list = dto.stream().map(OrderConverter::convertDetailDtoToEntity).toList();
        list.forEach((item) -> item.setOrders(orderId));
        return list;
    }

    public static OrderDetail convertDetailDtoToEntity(OrderDetailDTO dto) {
        return OrderDetail.builder().id((Long)null).orders(dto.getOrders()).goodSale(dto.getGoodSale()).goodCategory(dto.getGoodCategory()).quantity(dto.getQuantity()).cashAmount(dto.getCashAmount()).assignedCredit(dto.getAssignedCredit()).credit(dto.getCredit()).isCreditDetail(dto.getIsCreditDetail()).discount(dto.getDiscount()).vat(dto.getVat()).build();
    }

    public static List<OrderDetailDTO> convertDetailsEntityToDtos(List<OrderDetail> dto) {
        return dto.stream().map(OrderConverter::convertDetailEntityToDto).toList();
    }

    public static OrderDetailDTO convertDetailEntityToDto(OrderDetail dto) {
        return OrderDetailDTO.builder().id(dto.getId()).orders(dto.getOrders()).goodSale(dto.getGoodSale()).goodCategory(dto.getGoodCategory()).quantity(dto.getQuantity()).cashAmount(dto.getCashAmount()).assignedCredit(dto.getAssignedCredit()).credit(dto.getCredit()).isCreditDetail(dto.getIsCreditDetail()).build();
    }
}

