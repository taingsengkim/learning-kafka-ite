package kh.edu.istad.platform.order.domain.mapper;

import kh.edu.istad.platform.order.domain.command.create.CreateOrderResult;
import kh.edu.istad.platform.order.domain.entity.Order;
import org.mapstruct.Mapper;

@Mapper(componentModel = "spring")
public interface OrderDomainMapper {

    CreateOrderResult toResult(Order order);
}
