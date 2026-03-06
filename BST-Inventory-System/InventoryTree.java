package new_project;
	class Node {
	    Product product;
	    Node left, right;
	    public Node(Product product) {
	        this.product = product;
	        left = right = null;
	    }
	}
	public class InventoryTree {
	    Node root;
	    public void addProduct(Product product) {
	        root = addRecursive(root, product);
	    }
	    private Node addRecursive(Node current, Product product) {
	        if (current == null) return new Node(product);

	        if (product.name.compareToIgnoreCase(current.product.name) < 0) {
	            current.left = addRecursive(current.left, product);
	        } else if (product.name.compareToIgnoreCase(current.product.name) > 0) {
	            current.right = addRecursive(current.right, product);
	        }
	        return current;
	    }
	    public Product search(String name) {
	        return searchRecursive(root, name);
	    }
	    private Product searchRecursive(Node current, String name) {
	        if (current == null) return null;
	        if (name.equalsIgnoreCase(current.product.name)) return current.product;
	        return name.compareToIgnoreCase(current.product.name) < 0
	               ? searchRecursive(current.left, name)
	               : searchRecursive(current.right, name);
	    }
	    public void listInventory(Node node) {
	        if (node != null) {
	            listInventory(node.left);
	            System.out.println(node.product);
	            listInventory(node.right);
	        }
	    }
	}

