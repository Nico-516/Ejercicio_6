package Classes;

public class Product {
  private int _id = 0;
  private String _name = "";
  private double _price = 0.0;

  public Product(int id, String name, double price) {
    this._id = id;
    this._name = name;
    this._price = price;
  }

  public void showInfo() {
    System.out.print(this.toString());
  }

  @Override
  public String toString() {
    return "id = " + _id + " | name = " + _name + "| price = " + _price;
  }

  @Override
  public boolean equals(Object obj) {
    return super.equals(obj);
  }
}
