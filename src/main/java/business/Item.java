package business;

public class Item {

    private String name;
    private Double price;
    private String description;
    private boolean canAddToCart;

    public String name() {
        return name;
    }

    public void name(String name) {
        this.name = name;
    }

    public Double getPrice() {
        return price;
    }

    public void setPrice(Double price) {
        this.price = price;
    }

    public String getDescription() {
        return description;
    }

    public void setDescription(String description) {
        this.description = description;
    }

    public boolean canAddToCart() {
        return canAddToCart;
    }

    public void canAddToCart(boolean canAddToCart) {
        this.canAddToCart = canAddToCart;
    }




}
