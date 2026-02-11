package desafio.btg.rabbit_ms_order.dto;

public record OrderCreatedEvent(Long codigoPedido,
                                Long codigoCliente,
                                List<OrderItemsEvent> itens) {
}
