package new_project;
import java.util.Scanner;
public class Main {
	    public static void main(String[] args) {
	        InventoryTree inventory = new InventoryTree();
	        Scanner scanner = new Scanner(System.in);
	        inventory.addProduct(new Product("Laptop", 10, 15000));
	        inventory.addProduct(new Product("Mouse", 50, 250));
	        inventory.addProduct(new Product("Klavye", 20, 500));
	        System.out.println("--- Stok Takip Sistemine Hoş Geldiniz ---");
	        System.out.println("Tüm Stok Listesi:");
	        inventory.listInventory(inventory.root);

	        System.out.print("\nAranacak ürün adını giriniz: ");
	        String searchName = scanner.nextLine();
	        
	        Product result = inventory.search(searchName);
	        if (result != null) {
	            System.out.println("Ürün Bulundu: " + result);
	        } else {
	            System.out.println("Ürün stokta bulunamadı.");
	        }
	    }
	}

