package kh.edu.istad.platform.order.domain.command.create;

import kh.edu.istad.platform.order.domain.event.OrderCreatedEvent;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Component;
import org.springframework.transaction.annotation.Transactional;
import reactor.core.publisher.Mono;

@Component
@Slf4j
@RequiredArgsConstructor
public class CreateOrderHelper {
    @Transactional
    public Mono<OrderCreatedEvent> persistOrder(CreateOrderCommand createOrderCommand) {
        return Mono.empty();
    }
 }
