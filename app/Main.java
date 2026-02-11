package app;

import domain.*;
import repository.*;
import service.*;

import java.util.Scanner;

public class Main {
    private static ProductService productService;
    private static CustomerService customerService;
    private static ShoppingCartService cartService;
    private static OrderService orderService;
    
    private static Scanner scanner = new Scanner(System.in);
    private static int productIdCounter = 1;
    private static int customerIdCounter = 1;
    private static int cartIdCounter = 1;
    private static int orderIdCounter = 1;
    
    private static Customer currentCustomer = null;
    private static ShoppingCart currentCart = null;

    public static void main(String[] args) {
        initializeServices();
        addSampleData();
        
        System.out.println("=== ДОБРО ПОЖАЛОВАТЬ В ИНТЕРНЕТ-МАГАЗИН ===\n");
        
        while (true) {
            showMainMenu();
            int choice = getIntInput("Выберите пункт: ");
            
            switch (choice) {
                case 1:
                    manageProducts();
                    break;
                case 2:
                    manageCustomers();
                    break;
                case 3:
                    manageCart();
                    break;
                case 4:
                    manageOrders();
                    break;
                case 5:
                    System.out.println("Спасибо за использование! До свидания!");
                    return;
                default:
                    System.out.println("Неверный выбор!");
            }
        }
    }

    private static void initializeServices() {
        ProductRepository productRepo = new ProductRepositoryImpl();
        CustomerRepository customerRepo = new CustomerRepositoryImpl();
        ShoppingCartRepository cartRepo = new ShoppingCartRepositoryImpl();
        OrderRepository orderRepo = new OrderRepositoryImpl();
        
        productService = new ProductService(productRepo);
        customerService = new CustomerService(customerRepo);
        cartService = new ShoppingCartService(cartRepo, productService);
        orderService = new OrderService(orderRepo, cartService, productService);
    }

    private static void addSampleData() {
        Product p1 = new ElectronicsProduct(productIdCounter++, "iPhone 15", "Смартфон Apple", 450000, 10, "Apple", 12, "iPhone 15 Pro");
        Product p2 = new ElectronicsProduct(productIdCounter++, "Samsung Galaxy S24", "Флагманский смартфон", 380000, 15, "Samsung", 12, "Galaxy S24");
        Product p3 = new ClothingProduct(productIdCounter++, "Футболка", "Хлопковая футболка", 5000, 50, "L", "Черный", "Хлопок");
        
        productService.addProduct(p1);
        productService.addProduct(p2);
        productService.addProduct(p3);
    }

    private static void showMainMenu() {
        System.out.println("\n=== ГЛАВНОЕ МЕНЮ ===");
        System.out.println("1. Управление товарами");
        System.out.println("2. Управление покупателями");
        System.out.println("3. Корзина");
        System.out.println("4. Заказы");
        System.out.println("5. Выход");
    }

    private static void manageProducts() {
        while (true) {
            System.out.println("\n=== УПРАВЛЕНИЕ ТОВАРАМИ ===");
            System.out.println("1. Просмотреть все товары");
            System.out.println("2. Добавить товар");
            System.out.println("3. Удалить товар");
            System.out.println("4. Назад");
            
            int choice = getIntInput("Выберите пункт: ");
            
            switch (choice) {
                case 1:
                    viewAllProducts();
                    break;
                case 2:
                    addProduct();
                    break;
                case 3:
                    deleteProduct();
                    break;
                case 4:
                    return;
                default:
                    System.out.println("Неверный выбор!");
            }
        }
    }

    private static void viewAllProducts() {
        System.out.println("\n=== СПИСОК ТОВАРОВ ===");
        for (Product product : productService.getAllProducts()) {
            System.out.println(product);
        }
    }

    private static void addProduct() {
        System.out.println("\n=== ДОБАВЛЕНИЕ ТОВАРА ===");
        System.out.println("Выберите тип товара:");
        System.out.println("1. Электроника");
        System.out.println("2. Одежда");
        
        int type = getIntInput("Тип: ");
        
        System.out.print("Название: ");
        String name = scanner.nextLine();
        
        System.out.print("Описание: ");
        String description = scanner.nextLine();
        
        double price = getDoubleInput("Цена: ");
        int stock = getIntInput("Количество: ");
        
        Product product = null;
        
        if (type == 1) {
            System.out.print("Бренд: ");
            String brand = scanner.nextLine();
            
            System.out.print("Модель: ");
            String model = scanner.nextLine();
            
            int warranty = getIntInput("Гарантия (месяцев): ");
            
            product = new ElectronicsProduct(productIdCounter++, name, description, price, stock, brand, warranty, model);
        } else if (type == 2) {
            System.out.print("Размер: ");
            String size = scanner.nextLine();
            
            System.out.print("Цвет: ");
            String color = scanner.nextLine();
            
            System.out.print("Материал: ");
            String material = scanner.nextLine();
            
            product = new ClothingProduct(productIdCounter++, name, description, price, stock, size, color, material);
        }
        
        if (product != null) {
            productService.addProduct(product);
            System.out.println("Товар успешно добавлен!");
        }
    }

    private static void deleteProduct() {
        int id = getIntInput("Введите ID товара для удаления: ");
        try {
            productService.deleteProduct(id);
            System.out.println("Товар удален!");
        } catch (Exception e) {
            System.out.println("Ошибка: " + e.getMessage());
        }
    }

    private static void manageCustomers() {
        while (true) {
            System.out.println("\n=== УПРАВЛЕНИЕ ПОКУПАТЕЛЯМИ ===");
            System.out.println("1. Просмотреть всех покупателей");
            System.out.println("2. Добавить покупателя");
            System.out.println("3. Войти как покупатель");
            System.out.println("4. Назад");
            
            int choice = getIntInput("Выберите пункт: ");
            
            switch (choice) {
                case 1:
                    viewAllCustomers();
                    break;
                case 2:
                    addCustomer();
                    break;
                case 3:
                    loginCustomer();
                    break;
                case 4:
                    return;
                default:
                    System.out.println("Неверный выбор!");
            }
        }
    }

    private static void viewAllCustomers() {
        System.out.println("\n=== СПИСОК ПОКУПАТЕЛЕЙ ===");
        for (Customer customer : customerService.getAllCustomers()) {
            System.out.println(customer);
        }
    }

    private static void addCustomer() {
        System.out.println("\n=== РЕГИСТРАЦИЯ ПОКУПАТЕЛЯ ===");
        
        System.out.print("Имя: ");
        String name = scanner.nextLine();
        
        System.out.print("Email: ");
        String email = scanner.nextLine();
        
        System.out.print("Телефон: ");
        String phone = scanner.nextLine();
        
        System.out.print("Адрес: ");
        String address = scanner.nextLine();
        
        Customer customer = new Customer(customerIdCounter++, name, email, phone, address);
        customerService.addCustomer(customer);
        System.out.println("Покупатель успешно зарегистрирован!");
    }

    private static void loginCustomer() {
        int id = getIntInput("Введите ID покупателя: ");
        try {
            currentCustomer = customerService.getCustomerById(id);
            currentCart = cartService.getCartByCustomerId(currentCustomer.getId());
            
            if (currentCart == null) {
                currentCart = cartService.createCart(cartIdCounter++, currentCustomer);
            }
            
            System.out.println("Вход выполнен! Добро пожаловать, " + currentCustomer.getName());
        } catch (Exception e) {
            System.out.println("Ошибка: " + e.getMessage());
        }
    }

    private static void manageCart() {
        if (currentCustomer == null) {
            System.out.println("Сначала войдите как покупатель!");
            return;
        }
        
        while (true) {
            System.out.println("\n=== КОРЗИНА ===");
            System.out.println("1. Просмотреть корзину");
            System.out.println("2. Добавить товар в корзину");
            System.out.println("3. Удалить товар из корзины");
            System.out.println("4. Очистить корзину");
            System.out.println("5. Назад");
            
            int choice = getIntInput("Выберите пункт: ");
            
            switch (choice) {
                case 1:
                    viewCart();
                    break;
                case 2:
                    addToCart();
                    break;
                case 3:
                    removeFromCart();
                    break;
                case 4:
                    clearCart();
                    break;
                case 5:
                    return;
                default:
                    System.out.println("Неверный выбор!");
            }
        }
    }

    private static void viewCart() {
        System.out.println(currentCart);
    }

    private static void addToCart() {
        viewAllProducts();
        int productId = getIntInput("ID товара: ");
        int quantity = getIntInput("Количество: ");
        
        try {
            cartService.addProductToCart(currentCart.getId(), productId, quantity);
            System.out.println("Товар добавлен в корзину!");
        } catch (Exception e) {
            System.out.println("Ошибка: " + e.getMessage());
        }
    }

    private static void removeFromCart() {
        viewCart();
        int productId = getIntInput("ID товара для удаления: ");
        
        try {
            cartService.removeProductFromCart(currentCart.getId(), productId);
            System.out.println("Товар удален из корзины!");
        } catch (Exception e) {
            System.out.println("Ошибка: " + e.getMessage());
        }
    }

    private static void clearCart() {
        cartService.clearCart(currentCart.getId());
        System.out.println("Корзина очищена!");
    }

    private static void manageOrders() {
        if (currentCustomer == null) {
            System.out.println("Сначала войдите как покупатель!");
            return;
        }
        
        while (true) {
            System.out.println("\n=== ЗАКАЗЫ ===");
            System.out.println("1. Оформить заказ");
            System.out.println("2. Мои заказы");
            System.out.println("3. Все заказы");
            System.out.println("4. Назад");
            
            int choice = getIntInput("Выберите пункт: ");
            
            switch (choice) {
                case 1:
                    createOrder();
                    break;
                case 2:
                    viewMyOrders();
                    break;
                case 3:
                    viewAllOrders();
                    break;
                case 4:
                    return;
                default:
                    System.out.println("Неверный выбор!");
            }
        }
    }

    private static void createOrder() {
        if (currentCart.isEmpty()) {
            System.out.println("Корзина пуста!");
            return;
        }
        
        System.out.print("Адрес доставки (или Enter для использования адреса профиля): ");
        String address = scanner.nextLine();
        if (address.isEmpty()) {
            address = currentCustomer.getAddress();
        }
        
        try {
            Order order = orderService.createOrder(orderIdCounter++, currentCart.getId(), address);
            System.out.println("Заказ создан!");
            System.out.println(order);
            
            System.out.println("\nВыберите способ оплаты:");
            System.out.println("1. Наличные");
            System.out.println("2. Банковская карта");
            System.out.println("3. Онлайн оплата");
            
            int paymentChoice = getIntInput("Способ оплаты: ");
            Payment payment = null;
            
            switch (paymentChoice) {
                case 1:
                    payment = new CashPayment();
                    break;
                case 2:
                    System.out.print("Номер карты: ");
                    String cardNumber = scanner.nextLine();
                    System.out.print("Держатель карты: ");
                    String cardHolder = scanner.nextLine();
                    payment = new CardPayment(cardNumber, cardHolder);
                    break;
                case 3:
                    System.out.print("ID аккаунта: ");
                    String accountId = scanner.nextLine();
                    System.out.print("Сервис (Kaspi/PayPal): ");
                    String service = scanner.nextLine();
                    payment = new OnlinePayment(accountId, service);
                    break;
            }
            
            if (payment != null) {
                boolean success = orderService.processPayment(order.getId(), payment);
                if (success) {
                    System.out.println("\nЗаказ успешно оплачен!");
                } else {
                    System.out.println("\nОшибка оплаты!");
                }
            }
            
        } catch (Exception e) {
            System.out.println("Ошибка: " + e.getMessage());
        }
    }

    private static void viewMyOrders() {
        System.out.println("\n=== МОИ ЗАКАЗЫ ===");
        for (Order order : orderService.getOrdersByCustomerId(currentCustomer.getId())) {
            System.out.println(order);
        }
    }

    private static void viewAllOrders() {
        System.out.println("\n=== ВСЕ ЗАКАЗЫ ===");
        for (Order order : orderService.getAllOrders()) {
            System.out.println(order);
        }
    }

    private static int getIntInput(String prompt) {
        System.out.print(prompt);
        while (!scanner.hasNextInt()) {
            scanner.next();
            System.out.print("Введите число: ");
        }
        int value = scanner.nextInt();
        scanner.nextLine();
        return value;
    }

    private static double getDoubleInput(String prompt) {
        System.out.print(prompt);
        while (!scanner.hasNextDouble()) {
            scanner.next();
            System.out.print("Введите число: ");
        }
        double value = scanner.nextDouble();
        scanner.nextLine();
        return value;
    }
}