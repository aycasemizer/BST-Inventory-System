package new_project;

public class Product {
	    String name;
	    int quantity;
	    double price;
	    public Product(String name, int quantity, double price) {
	        this.name = name;
	        this.quantity = quantity;
	        this.price = price;
	    }
	    @Override
	    public String toString() {
	        return "Ürün: " + name + " | Stok: " + quantity + " | Fiyat: " + price + " TL";
	    }
	}

