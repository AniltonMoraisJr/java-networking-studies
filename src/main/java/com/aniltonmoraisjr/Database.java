package com.aniltonmoraisjr;

import static com.aniltonmoraisjr.MenuItem.Category.*;

import java.math.BigDecimal;
import java.util.HashMap;
import java.util.IdentityHashMap;
import java.util.LinkedList;
import java.util.List;
import java.util.Map;
import java.util.Optional;
import java.util.concurrent.ConcurrentHashMap;

public class Database {
  private static final Map<Long, MenuItem> itemsById = new ConcurrentHashMap<>();
  private final Map<MenuItem, BigDecimal> priceUpdateMap = new IdentityHashMap<>();

//  static {
//    itemsById = new HashMap<>();
//    var refrescoDoChaves = new MenuItem(1L, "Refresco do Chaves",
//        "Suco de limão que parece de tamarindo e tem gosto de groselha.",
//        BEBIDAS, new BigDecimal("2.99"), null);
//    itemsById.put(refrescoDoChaves.id(), refrescoDoChaves);
//
//    var sanduicheDoChaves = new MenuItem(2L, "Sanduíche de Presunto do Chaves",
//        "Sanduíche de presunto simples, mas feito com muito amor.",
//        PRATOS_PRINCIPAIS, new BigDecimal("3.50"), new BigDecimal("2.99"));
//    itemsById.put(sanduicheDoChaves.id(), sanduicheDoChaves);
//
//    var tortaDaDonaFlorinda = new MenuItem(5L, "Torta de Frango da Dona Florinda",
//        "Torta de frango com recheio cremoso e massa crocante.",
//        PRATOS_PRINCIPAIS, new BigDecimal("12.99"), new BigDecimal("10.99"));
//    itemsById.put(tortaDaDonaFlorinda.id(), tortaDaDonaFlorinda);
//
//    var pipocaDoQuico = new MenuItem(6L, "Pipoca do Quico",
//        "Balde de pipoca preparado com carinho pelo Quico.",
//        PRATOS_PRINCIPAIS, new BigDecimal("4.99"), new BigDecimal("3.99"));
//    itemsById.put(pipocaDoQuico.id(), pipocaDoQuico);
//
//    var aguaDeJamaica = new MenuItem(7L, "Água de Jamaica",
//        "Água aromatizada com hibisco e toque de açúcar.",
//        BEBIDAS, new BigDecimal("2.50"), new BigDecimal("2.00"));
//    itemsById.put(aguaDeJamaica.id(), aguaDeJamaica);
//
//    var churrosDoChaves = new MenuItem(9L, "Churros do Chaves",
//        "Churros recheados com doce de leite, clássicos e irresistíveis.",
//        SOBREMESA, new BigDecimal("4.99"), new BigDecimal("3.99"));
//    itemsById.put(churrosDoChaves.id(), churrosDoChaves);
//  }

  public Database() {

  }

  public List<MenuItem> listMenuItems() {
    return new LinkedList<>(itemsById.values());
  }

  public Optional<MenuItem> getMenuItemById(Long id) {
    return Optional.ofNullable(itemsById.get(id));
  }

  public boolean removeItemById(Long id) {
    MenuItem removido = itemsById.remove(id);
    return removido != null;
  }

  public boolean changeItemPrice(Long id, BigDecimal novoPreco) {
    MenuItem item = itemsById.get(id);
    if (item == null ) return false;
    MenuItem updatedItem = item.changePrice(novoPreco);
    itemsById.put(id, updatedItem);
    priceUpdateMap.put(item, novoPreco);
    return true;
  }

  public void auditMenuItemPrices() {
    System.out.println("\nPrices audit:");
    priceUpdateMap.forEach((item, preco) ->
        System.out.printf(" - %s: %s => %s\n", item.name(), item.price(), preco));
    System.out.println();
  }

  public void addNewMenuItem(MenuItem menuItem) {
    itemsById.put(menuItem.id(), menuItem);
  }

}
