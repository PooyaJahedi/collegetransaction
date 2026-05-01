package org.pooya.transactionsvc.app.service;

import java.util.ArrayList;
import java.util.Date;
import java.util.List;
import java.util.Objects;
import org.incn.common.configs.exceptions.InvalidOrderTraceException;
import org.incn.common.configs.exceptions.InvalidRequestException;
import org.incn.common.dao.repository.coupon.OrderDetailRepository;
import org.incn.common.dao.repository.coupon.OrderRepository;
import org.incn.common.model.model.dto.OrderCompositeDTO;
import org.incn.common.model.model.dto.OrderDTO;
import org.incn.common.model.model.dto.OrderDetailDTO;
import org.incn.common.model.model.entity.Order;
import org.incn.common.model.model.entity.OrderDetail;
import org.incn.common.service.api.OrderService;
import org.incn.common.util.converter.OrderConverter;
import org.modelmapper.ModelMapper;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

@Service
public class OrderServiceImpl implements OrderService {
    private final OrderRepository orderRepository;
    private final OrderDetailRepository orderDetailRepository;
    private final ModelMapper modelMapper;

    @Transactional
    public OrderCompositeDTO save(OrderCompositeDTO orderCompositeDTO) {
        Order order = OrderConverter.convertDtoToEntity(orderCompositeDTO.getOrderDTO());
        this.orderRepository.save(order);
        List<OrderDetail> orderDetails = OrderConverter.convertDetailsDtoToEntities(orderCompositeDTO.getOrderDetailDTOS(), order.getId());
        this.orderDetailRepository.saveAll(orderDetails);
        return new OrderCompositeDTO(OrderConverter.convertEntityToDto(order), OrderConverter.convertDetailsEntityToDtos(orderDetails));
    }

    @Transactional
    public OrderDTO saveNewOrder(OrderDTO orderDTO) {
        Order order = OrderConverter.convertDtoToEntity(orderDTO);
        return (OrderDTO)this.modelMapper.map(this.orderRepository.save(order), OrderDTO.class);
    }

    public Long getItemOrderSeq() {
        return this.orderRepository.getItemOrderSeq();
    }

    public OrderDTO findTopByOrderTrace(String orderTrace) {
        Order order = (Order)this.orderRepository.findTopByOrderTraceOrderByIdDesc(orderTrace).orElse((Object)null);
        if (Objects.isNull(order)) {
            throw new InvalidOrderTraceException();
        } else {
            return OrderConverter.convertEntityToDto(order);
        }
    }

    public List<OrderDetailDTO> findOrderDetailsByOrderHeadIdAndTransactionType(String orderTrace, String rrn, Long transactionType) {
        List<OrderDetail> details = this.orderDetailRepository.findAllByOrdersAndTransactionType(orderTrace, rrn, transactionType);
        return (List<OrderDetailDTO>)(details.isEmpty() ? new ArrayList() : details.stream().map(OrderConverter::convertDetailEntityToDto).toList());
    }

    public OrderDTO findLastTransactionByOrderTraceAndRrnAndProvider(String orderTrace, String rrn, String iin) {
        Order order = (Order)this.orderRepository.findTopByOrderTraceAndRrnAndProviderOrderByIdDesc(orderTrace, rrn, iin).orElse((Object)null);
        if (Objects.isNull(order)) {
            throw new InvalidRequestException();
        } else {
            return OrderConverter.convertEntityToDto(order);
        }
    }

    public String findNationalCodeByOrderTrace(String orderTrace) {
        return (String)this.orderRepository.findNationalCodeByOrderTrace(orderTrace).orElse((Object)null);
    }

    public List<OrderDTO> getNotCompletedOrder(Date thresholdTime) {
        List<Object[]> rows = this.orderRepository.getNotCompletedOrder(thresholdTime);
        Date date = new Date();
        return rows.stream().map((r) -> OrderDTO.builder().transactionType(((Number)r[0]).longValue()).terminal(((Number)r[1]).longValue()).credit(((Number)r[2]).longValue()).cardNumber((String)r[3]).orderTrace((String)r[4]).rrn((String)r[5]).stan((String)r[6]).cashAmount(((Number)r[7]).longValue()).assignedCredit(((Number)r[8]).longValue()).requestDate((String)r[9]).provider((String)r[10]).terminalCode((String)r[11]).responseCode((String)r[12]).createDate(date).build()).toList();
    }

    public OrderServiceImpl(final OrderRepository orderRepository, final OrderDetailRepository orderDetailRepository, final ModelMapper modelMapper) {
        this.orderRepository = orderRepository;
        this.orderDetailRepository = orderDetailRepository;
        this.modelMapper = modelMapper;
    }
}
