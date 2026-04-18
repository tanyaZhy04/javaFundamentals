package module14.task1;

import java.time.LocalDate;
import java.util.ArrayList;
import java.util.Comparator;
import java.util.List;
import java.util.stream.Collectors;

public class Main {
    public static void main(String[] args) {
        List<Product> products = new ArrayList<>(List.of(
                new Product(Category.PHONE, LocalDate.of(2026, 1, 15), 399.99),
                new Product(Category.PHONE, LocalDate.of(2019, 8, 13), 210.50),
                new Product(Category.PHONE, LocalDate.of(2015, 6, 5), 111.95),
                new Product(Category.PHONE, LocalDate.of(2010, 4, 27), 29.99),

                new Product(Category.TABLET, LocalDate.of(2025, 1, 15), 250.00),
                new Product(Category.TABLET, LocalDate.of(2022, 11, 16), 175.89),
                new Product(Category.TABLET, LocalDate.of(2023, 3, 27), 214.99),
                new Product(Category.TABLET, LocalDate.of(2018, 7, 13), 120.75),

                new Product(Category.LAPTOP, LocalDate.of(2019, 8, 30), 700.99),
                new Product(Category.LAPTOP, LocalDate.of(2022, 12, 16), 1500.97),
                new Product(Category.LAPTOP, LocalDate.of(2023, 6, 13), 1800.39),
                new Product(Category.LAPTOP, LocalDate.of(2025, 7, 15), 2100.75),

                new Product(Category.COMPUTER, LocalDate.of(2026, 2, 2), 5100.),
                new Product(Category.COMPUTER, LocalDate.of(2024, 4, 3), 3200.01),
                new Product(Category.COMPUTER, LocalDate.of(2022, 2, 15), 2999.99),
                new Product(Category.COMPUTER, LocalDate.of(2020, 5, 31), 1990.10),

                new Product(Category.ACCESSORY, LocalDate.of(2025, 11, 6), 5.99),
                new Product(Category.ACCESSORY, LocalDate.of(2026, 1, 5), 12.55),
                new Product(Category.ACCESSORY, LocalDate.of(2023, 10, 1), 23.15),
                new Product(Category.ACCESSORY, LocalDate.of(2026, 3, 14), 19.98)
        ));
        products.add(new Product());
        System.out.println(products);
        List<Product> filteredProducts = products.stream()
                .filter(p -> {
                    return p.getManufactureCategory() == Category.PHONE
                            && p.getPrice() > 60
                            && LocalDate.now().minusYears(1).isAfter(p.getManufactureDate());
                })
                .sorted(Comparator.comparing(Product::getPrice))
                .toList();
        System.out.println(filteredProducts);
    }
}
