public class cartItem {

    private int productId;
    private String productName;
    private double unitPrice;
    private int quantity;
    private boolean addToCart;

    cartItem(String productName, double unitPrice,  int quantity, boolean addToCart) {
        productId = (int)(Math.random()*1000)+1;

        this.productName = productName;

        if (unitPrice > 0) {
        this.unitPrice = unitPrice;

        }
        else {
            this.unitPrice = 0.0;
            System.out.println("Warning: unit price is negative");
        }
        this.quantity = quantity;
        this.addToCart = addToCart;


    }

    public int getProductId() {
        return productId;
    }

    public void setProductId(int productId) {
        this.productId = productId;
    }

    public String getProductName() {
        return productName;
    }

    public void setProductName(String productName) {
        this.productName = productName;
    }

    public double getUnitPrice() {
        return unitPrice;
    }

    public void setUnitPrice(double unitPrice) {
        this.unitPrice = unitPrice;
    }

    public int getQuantity() {
        return quantity;
    }

    public void setQuantity(int quantity) {
        this.quantity = quantity;
    }

    public boolean isAddToCart() {
        return addToCart;
    }

    public void setAddToCart(boolean addToCart) {
        this.addToCart = addToCart;
    }


    public String toString() {
        return " productId: " + productId +'\n' +
                " productName: " + productName +'\n' +
                " unitPrice: " + unitPrice +'\n'+
                " quantity: "+this.quantity +'\n'+
                " addToCart: " + addToCart;
    }
}
