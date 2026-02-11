package domain;

public class ElectronicsProduct extends Product {
    private String brand;
    private int warrantyMonths;
    private String model;

    public ElectronicsProduct(int id, String name, String description, double price, 
                             int stockQuantity, String brand, int warrantyMonths, String model) {
        super(id, name, description, price, stockQuantity, "Electronics");
        this.brand = brand;
        this.warrantyMonths = warrantyMonths;
        this.model = model;
    }

    @Override
    public String getProductDetails() {
        return String.format("Электроника: %s %s (Модель: %s)\nОписание: %s\nЦена: %.2f тг\nГарантия: %d месяцев\nВ наличии: %d шт.",
                brand, getName(), model, getDescription(), getPrice(), warrantyMonths, getStockQuantity());
    }

    public String getBrand() {
        return brand;
    }

    public void setBrand(String brand) {
        this.brand = brand;
    }

    public int getWarrantyMonths() {
        return warrantyMonths;
    }

    public void setWarrantyMonths(int warrantyMonths) {
        this.warrantyMonths = warrantyMonths;
    }

    public String getModel() {
        return model;
    }

    public void setModel(String model) {
        this.model = model;
    }
}