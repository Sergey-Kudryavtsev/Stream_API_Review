package org.seregaK;

import java.math.BigDecimal;
import java.time.LocalDate;
import java.util.*;
import java.util.stream.Collectors;

public class Main {
    public static void main(String[] args) {
        Product p1 = new Product(1L, "Преступление и наказание", "Books", new BigDecimal(200));
        Product p2 = new Product(2L, "Война и мир", "Books", new BigDecimal(150));
        Product p3 = new Product(3L, "Мастер и Маргарита", "Books", new BigDecimal(90));
        Product p4 = new Product(4L, "Конструктор", "Toys", new BigDecimal(200));
        Product p5 = new Product(5L, "Тихий Дон", "Books", new BigDecimal(110));
        Product p6 = new Product(6L, "Машинка", "Children's products", new BigDecimal(80));
        Product p7 = new Product(7L, "Лего", "Toys", new BigDecimal(120));
        Product p8 = new Product(8L, "Бутылочка для пить", "Children's products", new BigDecimal(130));

        Order o1 = new Order(11L, LocalDate.of(2025, 1, 3), LocalDate.of(2025, 1, 5), "Delivered",
                new HashSet<>(Arrays.asList(p1, p2)));
        Order o2 = new Order(12L, LocalDate.of(2025, 2, 5), LocalDate.of(2025, 2, 4), "Delivered",
                new HashSet<>(Arrays.asList(p3, p4)));
        Order o3 = new Order(13L, LocalDate.of(2025, 1, 7), LocalDate.of(2025, 1, 9), "Delivered",
                new HashSet<>(Arrays.asList(p5, p6)));
        Order o4 = new Order(14L, LocalDate.of(2025, 3, 10), LocalDate.of(2025, 3, 13), "Processing",
                new HashSet<>(Arrays.asList(p7, p8)));
        Order o5 = new Order(15L, LocalDate.of(2025, 4, 14), LocalDate.of(2025, 4, 16), "Delivered",
                new HashSet<>(Arrays.asList(p1, p3)));
        Order o6 = new Order(16L, LocalDate.of(2025, 5, 11), LocalDate.of(2025, 5, 15), "Processing",
                new HashSet<>(Arrays.asList(p4, p6)));
        Order o7 = new Order(17L, LocalDate.of(2025, 6, 4), LocalDate.of(2025, 6, 8), "Delivered",
                new HashSet<>(Arrays.asList(p8, p2)));
        Order o8 = new Order(18L, LocalDate.of(2025, 7, 20), LocalDate.of(2025, 7, 24), "Delivered",
                new HashSet<>(Arrays.asList(p3, p5)));
        Order o9 = new Order(19L, LocalDate.of(2025, 8, 22), LocalDate.of(2025, 8, 25), "Delivered",
                new HashSet<>(Arrays.asList(p6, p7)));
        Order o10 = new Order(20L, LocalDate.of(2025, 8, 2), LocalDate.of(2025, 8, 7), "Processing",
                new HashSet<>(Arrays.asList(p1, p8)));

        Customer c1 = new Customer(1L, "Иван", 1L, new HashSet<>(Arrays.asList(o1, o2, o3, o4, o5)));
        Customer c2 = new Customer(2L, "Петр", 2L, new HashSet<>(Arrays.asList(o6, o7, o8, o9, o10)));
        Customer c3 = new Customer(3L, "Антон", 3L, new HashSet<>(Arrays.asList(o1, o3, o5, o7, o9)));
        Customer c4 = new Customer(4L, "Анна", 2L, new HashSet<>(Arrays.asList(o2, o4, o6, o8, o10)));
        Customer c5 = new Customer(5L, "Вероника", 1L, new HashSet<>(Arrays.asList(o1, o2, o3, o8, o9)));

        List<Customer> customers = Arrays.asList(c1, c2, c3, c4, c5);

//        Задание 1: Получите список продуктов из категории "Books" с ценой более 100.
        List<Product> booksOver100 = customers.stream()
                .flatMap(customer -> customer.getOrders().stream())
                .flatMap(order -> order.getProducts().stream())
                .filter(product -> product.getCategory().equals("Books")
                        && product.getPrice().compareTo(new BigDecimal("100")) > 0)
                .distinct()
                .toList();
        System.out.println("Книги с ценой больше 100: ");
        booksOver100.forEach(System.out::println);

//        2. Получите список заказов с продуктами из категории "Children's products"
        List<Order> ordersChildProducts = customers.stream()
                .flatMap(customer -> customer.getOrders().stream())
                .filter(order -> order.getProducts().stream()
                        .anyMatch(product -> product.getCategory().equals("Children's products")))
                .distinct()
                .toList();
        System.out.println("продуктами из категории Children's products: ");
        ordersChildProducts.forEach(System.out::println);

//        3. Получите список продуктов из категории "Toys" и примените скидку 10% и получите сумму всех
//продуктов.
        List<Product> toysDiscount = customers.stream()
                .flatMap(customer -> customer.getOrders().stream())
                .flatMap(order -> order.getProducts().stream())
                .filter(product -> product.getCategory().equals("Toys"))
                .distinct()
                .map(product -> new Product(
                        product.getId(),
                        product.getName(),
                        product.getCategory(),
                        product.getPrice().multiply(new BigDecimal("0.9"))
                ))
                .toList();
        BigDecimal bigDecimal = toysDiscount.stream()
                .map(Product::getPrice)
                .reduce(BigDecimal.ZERO, BigDecimal::add);
        System.out.println("Продукты из категории Toys со скидкой 10% и общей суммой: ");
        toysDiscount.forEach(System.out::println);
        System.out.println("Общая сумма: " + bigDecimal);


//    4. Получите список продуктов, заказанных клиентом второго уровня между 01-фев-2025 и 01-апр-2025.

        List<Product> productsLeve2 = customers.stream()
                .filter(customer -> customer.getLevel() == 2)
                .flatMap(customer -> customer.getOrders().stream())
                .filter(order -> !order.getOrderDate().isBefore(LocalDate.of(2025, 2, 1))
                        && order.getOrderDate().isBefore(LocalDate.of(2025, 4, 1)))
                .flatMap(order -> order.getProducts().stream())
                .distinct()
                .toList();
        System.out.println("Продукты заказанные в указанный период: ");
        productsLeve2.forEach(System.out::println);

//     5. Получите топ 2 самых дешевых продукта из категории "Books".

        List<Product> top2Product = customers.stream()
                .flatMap(customer -> customer.getOrders().stream())
                .flatMap(order -> order.getProducts().stream())
                .filter(product -> product.getCategory().equals("Books"))
                .distinct()
                .sorted(Comparator.comparing(Product::getPrice))
                .limit(2)
                .toList();
        System.out.println("топ 2 самых дешевых продукта из категории Books: ");
        top2Product.forEach(System.out::println);

//     6.  Получите 3 самых последних сделанных заказа.

        List<Order> lastOrders = customers.stream()
                .flatMap(customer -> customer.getOrders().stream())
                .distinct()
                .sorted(Comparator.comparing(Order::getOrderDate).reversed())
                .limit(3)
                .toList();
        System.out.println("3 самых последних сделанных заказа: ");
        lastOrders.forEach(System.out::println);

//      7. Получите список заказов, сделанных 15-марта-2025, выведите id заказов в консоль и затем верните
//список их продуктов.
        List<Product> productsMarch = customers.stream()
                .flatMap(customer -> customer.getOrders().stream())
                .filter(order -> order.getOrderDate().equals(LocalDate.of(2025, 3, 15)))
                .peek(order -> System.out.println("ID заказа: " + order.getId()))
                .flatMap(order -> order.getProducts().stream())
                .distinct()
                .toList();
        System.out.println("Заказы сделанные 15-марта-2025: ");
        productsMarch.forEach(System.out::println);

//      8. Рассчитайте общую сумму всех заказов, сделанных в феврале 2021.
        BigDecimal ordersFebruary = customers.stream()
                .flatMap(customer -> customer.getOrders().stream())
                .filter(order -> order.getOrderDate().getYear() == 2025
                        && order.getOrderDate().getMonthValue() == 2)
                .flatMap(order -> order.getProducts().stream())
                .map(Product::getPrice)
                .filter(Objects::nonNull)
                .reduce(BigDecimal.ZERO, BigDecimal::add);
        System.out.println("Общая сумма всех заказов, сделанных в феврале 2025: " + ordersFebruary);

//     9. Рассчитайте средний платеж по заказам, сделанным 14-марта-2025.

        List<BigDecimal> total14March = customers.stream()
                .filter(Objects::nonNull)
                .flatMap(customer -> customer.getOrders().stream())
                .filter(order -> order.getOrderDate().equals(LocalDate.of(2025, 3, 14)))
                .map(order -> {
                    List<Product> products = (List<Product>) order.getProducts();
                    if (products != null && !products.isEmpty()) {
                        return products.stream()
                                .map(Product::getPrice)
                                .reduce(BigDecimal.ZERO, BigDecimal::add);
                    }
                    return BigDecimal.ZERO;
                })
                .collect(Collectors.toList());

        double average14Mar = total14March.stream()
                .mapToDouble(BigDecimal::doubleValue)
                .average()
                .orElse(0.0);
        System.out.println("Средний платеж по заказам 14.03.2021: " + average14Mar);

//    10. Получите набор статистических данных (сумма, среднее, максимум, минимум, количество) для всех
//  продуктов категории "Книги"

        DoubleSummaryStatistics statBooks = customers.stream()
                .flatMap(customer -> customer.getOrders().stream())
                .flatMap(order -> order.getProducts().stream())
                .filter(product -> product.getCategory().equals("Books"))
                .distinct()
                .mapToDouble(product -> product.getPrice().doubleValue())
                .summaryStatistics();

        System.out.println("Сумма: " + statBooks.getSum());

        if (statBooks.getCount() > 0) {
            System.out.println("Среднее: " + statBooks.getAverage());
        } else {
            System.out.println("Нет данных для расчета среднего");
        }

        System.out.println("Максимум: " + statBooks.getMax());
        System.out.println("Минимум: " + statBooks.getMin());
        System.out.println("Количество: " + statBooks.getCount());

//    11. Получите данные Map<Long, Integer> → key - id заказа, value - кол-во товаров в заказе

        Map<Long, Integer> countOrderProduct = customers.stream()
                .flatMap(customer -> customer.getOrders().stream())
                .distinct()
                .collect(Collectors.toMap(Order::getId, order -> order.getProducts().size()));
        System.out.println("Кол-во товаров: ");
        countOrderProduct.forEach((id, count) -> System.out.println("Order ID: " + id + "-" + count));


//    12. Создайте Map<Customer, List<Order>> → key - покупатель, value - список его заказов

        Map<Customer, List<Order>> mapCustomerOrder = customers.stream()
                .collect(Collectors.toMap(
                        customer -> customer,
                        customer -> new ArrayList<>(customer.getOrders())
                ));
        System.out.println("Список заказов: ");
        mapCustomerOrder.forEach(((customer, orders) -> {
            System.out.println(customer);
            orders.forEach(order -> System.out.println(" " + order));
        }));

//    13. Создайте Map<Order, Double> → key - заказ, value - общая сумма продуктов заказа.
        Map<Order, Double> totalSumOrder = customers.stream()
                .flatMap(customer -> customer.getOrders().stream())
                .distinct()
                .collect(Collectors.toMap(
                        order -> order,
                        order -> order.getProducts().stream()
                                .map(Product::getPrice)
                                .reduce(BigDecimal.ZERO, BigDecimal::add)
                                .doubleValue()
                ));
        System.out.println("Общая сумма: ");
        totalSumOrder.forEach((order,total) -> System.out.println("Order ID: " + order.getId() + "-" + total));

//    14. Получите Map<String, List<String>> → key - категория, value - список названий товаров в категории
        Map<String, List<String>> listNameCategory = customers.stream()
                .flatMap(customer -> customer.getOrders().stream())
                .flatMap(order -> order.getProducts().stream())
                .distinct()
                .collect(Collectors.groupingBy(
                        Product::getCategory,
                        Collectors.mapping(Product::getName,Collectors.toList())
                ));
        System.out.println("Список названий товаров: ");
        listNameCategory.forEach((category, names) -> System.out.println(category + "-" + names));

//     15. Получите Map<String, Product> → самый дорогой продукт по каждой категории.
        Map<String, Product> mostExpensiveByCategory = customers.stream()
                .flatMap(customer -> customer.getOrders().stream())
                .flatMap(order -> order.getProducts().stream())
                .distinct()
                .collect(Collectors.groupingBy(
                        Product::getCategory,
                        Collectors.collectingAndThen(
                                 Collectors.maxBy(Comparator.comparing(Product::getPrice)),
                                opt -> opt.orElse(null)
                        )
                ));
        System.out.println("Самый дорогой продукт по каждой категории: ");
        mostExpensiveByCategory.forEach((category, product) -> System.out.println(category + "-" + product));

    }

}


