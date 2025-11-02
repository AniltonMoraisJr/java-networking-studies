package com.aniltonmoraisjr;

import com.google.gson.Gson;
import java.nio.file.Files;
import java.nio.file.Path;
import java.util.List;

public class MenuItemsFactoryJson {

  public static void main(String[] args) throws Exception {
    Database database = new Database();
    final List<MenuItem> menuItems = database.listMenuItems();

    Gson gson = new Gson();
    String json = gson.toJson(menuItems);

    Path path = Path.of("menuItems.json");
    Files.writeString(path, json);

    System.out.println(json);
  }

}
