import Classes.*;
import java.util.ArrayList;
import java.util.List;

void main() {
  List<Product> products = new ArrayList<>();
  //En este ejercicio la lista esta de mas, pero podria ser util si hubiera mas productos
  // cargados de antemano, o si hubiese algo como un json

  new Electronic(1, "Laptop", 1000.0, "Apple", 12);
  new Food(2, "Apple", 1.0, "2023-06-15", 100);
  //Productos hardcodeados

  products.add(new Electronic(1, "Laptop", 1000.0, "Apple", 12));
  products.add(new Food(2, "Apple", 1.0, "2023-06-15", 100));

  for (Product product : products) {
    product.showInfo();
  }
  //La unica razon por la que deje la lista, es para testear si la herencia funcaba como debia
  //y si tenia el polimorfismo
}