package Classes;

public class Electronic extends Product {
  private String _brand = "";
  private int _warrantyMonths = 0;

  public Electronic(int id, String name, double price, String brand, int warrantyMonths) {
    super(id, name, price);
    this._brand = brand;
    this._warrantyMonths = warrantyMonths;
  }

  public void showInfo() {
    super.showInfo();
    System.out.println("| brand = " + _brand + "| warrantyMonths = " + _warrantyMonths);
  }

  public String toString() {
    return super.toString() + "| brand = " + _brand + "| warrantyMonths = " + _warrantyMonths;
  }

  @Override
  public boolean equals(Object obj) {
    return super.equals(obj);
  }
}
