package model;

public class Cart {
	private String DonutName;
	private int DonutPrice;
	private int Quantity;
	private int Total;
	
	public Cart(String donutName, int donutPrice, int quantity, int total) {
		super();
		DonutName = donutName;
		DonutPrice = donutPrice;
		Quantity = quantity;
		Total = total;
	}

	public int getTotal() {
		return Total;
	}

	public void setTotal(int total) {
		Total = total;
	}

	public String getDonutName() {
		return DonutName;
	}

	public void setDonutName(String donutName) {
		DonutName = donutName;
	}

	public int getDonutPrice() {
		return DonutPrice;
	}

	public void setDonutPrice(int donutPrice) {
		DonutPrice = donutPrice;
	}

	public int getQuantity() {
		return Quantity;
	}

	public void setQuantity(int quantity) {
		Quantity = quantity;
	}
}