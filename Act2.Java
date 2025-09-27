public class Item {
  
    private String item_name;
    private double price;
    private int sold;
    private int stock;

 
    public Item(String item_name, double price, int stock) {
        this.item_name = item_name;
        this.price = price;
        this.stock = stock;
        this.sold = 0;
    }

    
    public String getItemName() {
        return item_name;
    }

    public void setItemName(String item_name) {
        this.item_name = item_name;
    }

    public double getPrice() {
        return price;
    }

    public void setPrice(double price) {
        this.price = price;
    }

    public int getSold() {
        return sold;
    }

    public int getStock() {
        return stock;
    }

    public void setStock(int stock) {
        this.stock = stock;
    }

  
    public void logDetails() {
        System.out.println("Item Name: " + item_name);
        System.out.println("Price: $" + price);
        System.out.println("Stock: " + stock);
        System.out.println("Sold: " + sold);
        System.out.println("--------------------------");
    }

    
    public void buy() {
        if (stock > 0) {
            stock--;
            sold++;
            System.out.println("Bought 1 " + item_name);
        } else {
            System.out.println("Cannot buy " + item_name + ". Out of stock.");
        }
    }

   
    public void returnItem() {
        if (sold > 0) {
            stock++;
            sold--;
            System.out.println("Returned 1 " + item_name);
        } else {
            System.out.println("No " + item_name + " to return.");
        }
    }


    public static void main(String[] args) {
    
        Item lipstick = new Item("Lipstick", 299.99, 3);
        lipstick.buy();
        lipstick.buy();
        lipstick.buy();
        lipstick.returnItem();
        lipstick.logDetails();

      
        Item foundation = new Item("Foundation", 499.99, 3);
        foundation.buy();
        foundation.buy();
        foundation.returnItem();
        foundation.returnItem();
        foundation.logDetails();

  
        Item blush = new Item("Blush", 199.99, 5);
        blush.returnItem();
        blush.returnItem();
        blush.returnItem();
        blush.logDetails();

        
        Item mascara = new Item("Mascara", 149.99, 1);
        mascara.buy();
        mascara.buy(); // Should show "Out of stock"
        mascara.logDetails();
    }
}