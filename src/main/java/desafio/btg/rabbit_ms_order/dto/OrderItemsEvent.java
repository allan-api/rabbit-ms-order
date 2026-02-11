package desafio.btg.rabbit_ms_order.dto;

import java.math.BigDecimal;

public record OrderItemsEvent(String produto,
                              Integer quantidade,
                              BigDecimal preco) {
}
