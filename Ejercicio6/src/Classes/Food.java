package Classes;

public class Food extends Product {
  private String _expireDate = "";
  private int _calories = 0;

  public Food(int id, String name, double price, String expireDate, int calories) {
    super(id, name, price);
    this._expireDate = expireDate;
    this._calories = calories;
  }

  public void showInfo() {
    super.showInfo();
    System.out.println("| expireDate = " + _expireDate + "| calories = " + _calories);
  }

  public String toString() {
    return super.toString() + "| expireDate = " + _expireDate + "| calories = " + _calories;
  }

  @Override
  public boolean equals(Object obj) {
    return super.equals(obj);
  }
}
