package domain;

public class ClothingProduct extends Product {
    private String size;
    private String color;
    private String material;

    public ClothingProduct(int id, String name, String description, double price, 
                          int stockQuantity, String size, String color, String material) {
        super(id, name, description, price, stockQuantity, "Clothing");
        this.size = size;
        this.color = color;
        this.material = material;
    }

    @Override
    public String getProductDetails() {
        return String.format("Одежда: %s\nОписание: %s\nЦена: %.2f тг\nРазмер: %s\nЦвет: %s\nМатериал: %s\nВ наличии: %d шт.",
                getName(), getDescription(), getPrice(), size, color, material, getStockQuantity());
    }

    public String getSize() {
        return size;
    }

    public void setSize(String size) {
        this.size = size;
    }

    public String getColor() {
        return color;
    }

    public void setColor(String color) {
        this.color = color;
    }

    public String getMaterial() {
        return material;
    }

    public void setMaterial(String material) {
        this.material = material;
    }
}