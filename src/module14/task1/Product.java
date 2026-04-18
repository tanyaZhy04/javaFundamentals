package module14.task1;

import inputCheckException.InputChecker;

import java.time.LocalDate;
import java.time.format.DateTimeFormatter;
import java.util.Scanner;

public class Product {
    private static final Scanner SCANNER = new Scanner(System.in);
    private Category manufactureCategory;
    private LocalDate manufactureDate;

    // In euro: 1EU ~ 50₴
    private double price;

    public Product() {
        setManufactureCategory(null);
        setManufactureDate(null);
        setPrice(0.);
    }

    public Product(Object manufactureCategory, LocalDate manufactureDate, double price) {
        setManufactureCategory(manufactureCategory);
        setManufactureDate(manufactureDate);
        setPrice(price);
    }

    @Override
    public String toString() {
        return "Product{" +
                "manufactureCategory=" + manufactureCategory +
                ", manufactureDate=" + manufactureDate +
                ", price=" + price +
                "}\n";
    }

    public Category getManufactureCategory() {
        return manufactureCategory;
    }

    public LocalDate getManufactureDate() {
        return manufactureDate;
    }

    private void setManufactureCategory(Object manufactureCategory) {
        while (!(manufactureCategory instanceof Category)) {
            manufactureCategory = InputChecker.inputFromEnum("There is no such category!", Category.class);
        }
        this.manufactureCategory = (Category) manufactureCategory;
    }

    private void setManufactureDate(LocalDate manufactureDate) {
        int year, month, day;
        String sf;
        while (manufactureDate == null || manufactureDate.isAfter(LocalDate.now())) {
            System.out.println("Manufacture date can't be later than " + LocalDate.now());
            System.out.println("Input new manufacture date in format yyyy-MM-dd:");
            sf = SCANNER.nextLine();
            if (!sf.matches("^\\d{4}(-\\d{2}){2}")) continue;
            manufactureDate = LocalDate.parse(sf);
        }
        this.manufactureDate = manufactureDate;
    }

    public double getPrice() {
        return price;
    }

    public void setPrice(double price) {
        while (price <= 0) {
            price = InputChecker.inputDouble("Price must be double number more than 0.0");
        }
        this.price = price;
    }
}
