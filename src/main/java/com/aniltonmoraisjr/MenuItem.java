package com.aniltonmoraisjr;

import java.math.BigDecimal;

public record MenuItem(Long id, String name, String description, Category category,
                       BigDecimal price, BigDecimal promotionalPrice) {

  public enum Category {
    ENTRADAS, PRATOS_PRINCIPAIS, BEBIDAS, SOBREMESA;
  }

  public MenuItem changePrice(BigDecimal novoPreco) {
    return new MenuItem(id, name, description, category, novoPreco, promotionalPrice);
  }

}
