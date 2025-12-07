package com.grocerystore.config;

import com.grocerystore.entity.*;
import com.grocerystore.repository.*;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.CommandLineRunner;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Component;
import org.springframework.transaction.annotation.Transactional;

import java.math.BigDecimal;
import java.time.LocalDate;

/**
 * Инициализация начальных данных при запуске приложения
 */
@Component
public class DataInitializer implements CommandLineRunner {
    
    private final UserRepository userRepository;
    private final CategoryRepository categoryRepository;
    private final SupplierRepository supplierRepository;
    private final ProductRepository productRepository;
    private final PasswordEncoder passwordEncoder;
    
    @Autowired
    public DataInitializer(UserRepository userRepository,
                          CategoryRepository categoryRepository,
                          SupplierRepository supplierRepository,
                          ProductRepository productRepository,
                          PasswordEncoder passwordEncoder) {
        this.userRepository = userRepository;
        this.categoryRepository = categoryRepository;
        this.supplierRepository = supplierRepository;
        this.productRepository = productRepository;
        this.passwordEncoder = passwordEncoder;
    }
    
    @Override
    @Transactional
    public void run(String... args) {
        // Создаем пользователей, если их нет
        if (userRepository.count() == 0) {
            createUsers();
        }
        
        // Создаем категории, если их нет
        if (categoryRepository.count() == 0) {
            createCategories();
        }
        
        // Создаем поставщиков, если их нет
        if (supplierRepository.count() == 0) {
            createSuppliers();
        }
        
        // Создаем товары, если их нет
        if (productRepository.count() == 0) {
            createProducts();
        }
    }
    
    private void createUsers() {
        // Администратор
        User admin = new User();
        admin.setUsername("admin");
        admin.setPassword(passwordEncoder.encode("admin"));
        admin.setEmail("admin@grocery.com");
        admin.setFirstName("Администратор");
        admin.setLastName("Системы");
        admin.setRole(Role.ADMIN);
        admin.setPhone("+7 (999) 000-00-01");
        userRepository.save(admin);
        
        // Менеджер
        User manager = new User();
        manager.setUsername("manager");
        manager.setPassword(passwordEncoder.encode("manager"));
        manager.setEmail("manager@grocery.com");
        manager.setFirstName("Иван");
        manager.setLastName("Менеджеров");
        manager.setRole(Role.MANAGER);
        manager.setPhone("+7 (999) 000-00-02");
        userRepository.save(manager);
        
        // Продавец
        User seller = new User();
        seller.setUsername("seller");
        seller.setPassword(passwordEncoder.encode("seller"));
        seller.setEmail("seller@grocery.com");
        seller.setFirstName("Мария");
        seller.setLastName("Продавцова");
        seller.setRole(Role.SELLER);
        seller.setPhone("+7 (999) 000-00-03");
        userRepository.save(seller);
        
        // Покупатель
        User customer = new User();
        customer.setUsername("customer");
        customer.setPassword(passwordEncoder.encode("customer"));
        customer.setEmail("customer@mail.com");
        customer.setFirstName("Петр");
        customer.setLastName("Покупателев");
        customer.setRole(Role.CUSTOMER);
        customer.setPhone("+7 (999) 000-00-04");
        customer.setAddress("г. Москва, ул. Примерная, д. 1, кв. 1");
        userRepository.save(customer);
        
        System.out.println("✓ Пользователи созданы:");
        System.out.println("  - admin / admin (Администратор)");
        System.out.println("  - manager / manager (Менеджер)");
        System.out.println("  - seller / seller (Продавец)");
        System.out.println("  - customer / customer (Покупатель)");
    }
    
    private void createCategories() {
        categoryRepository.save(new Category("Молочные продукты", "Молоко, сыр, творог, йогурты и другие молочные продукты"));
        categoryRepository.save(new Category("Хлеб и выпечка", "Хлеб, булочки, батоны, кондитерские изделия"));
        categoryRepository.save(new Category("Мясо и птица", "Свежее мясо, курица, индейка, полуфабрикаты"));
        categoryRepository.save(new Category("Овощи и фрукты", "Свежие овощи, фрукты, зелень"));
        categoryRepository.save(new Category("Напитки", "Соки, воды, газированные напитки, чай, кофе"));
        categoryRepository.save(new Category("Бакалея", "Крупы, макароны, мука, сахар, соль"));
        categoryRepository.save(new Category("Кондитерские изделия", "Конфеты, шоколад, печенье, торты"));
        categoryRepository.save(new Category("Замороженные продукты", "Пельмени, замороженные овощи, мороженое"));
        
        System.out.println("✓ Категории созданы");
    }
    
    private void createSuppliers() {
        Supplier supplier1 = new Supplier();
        supplier1.setCompanyName("ООО \"Молочная ферма\"");
        supplier1.setContactPerson("Сидоров Алексей");
        supplier1.setPhone("+7 (495) 123-45-67");
        supplier1.setEmail("milk@supplier.ru");
        supplier1.setAddress("Московская область, г. Коломна");
        supplier1.setDescription("Поставщик молочной продукции");
        supplierRepository.save(supplier1);
        
        Supplier supplier2 = new Supplier();
        supplier2.setCompanyName("ООО \"Хлебозавод №1\"");
        supplier2.setContactPerson("Петрова Ольга");
        supplier2.setPhone("+7 (495) 234-56-78");
        supplier2.setEmail("bread@supplier.ru");
        supplier2.setAddress("г. Москва, ул. Хлебная, 15");
        supplier2.setDescription("Производитель хлебобулочных изделий");
        supplierRepository.save(supplier2);
        
        Supplier supplier3 = new Supplier();
        supplier3.setCompanyName("ООО \"Мясной двор\"");
        supplier3.setContactPerson("Козлов Дмитрий");
        supplier3.setPhone("+7 (495) 345-67-89");
        supplier3.setEmail("meat@supplier.ru");
        supplier3.setAddress("Московская область, г. Подольск");
        supplier3.setDescription("Поставщик мясной продукции");
        supplierRepository.save(supplier3);
        
        Supplier supplier4 = new Supplier();
        supplier4.setCompanyName("ООО \"Овощи и Фрукты\"");
        supplier4.setContactPerson("Иванова Елена");
        supplier4.setPhone("+7 (495) 456-78-90");
        supplier4.setEmail("vegetables@supplier.ru");
        supplier4.setAddress("г. Москва, Рынок \"Фуд Сити\"");
        supplier4.setDescription("Поставщик свежих овощей и фруктов");
        supplierRepository.save(supplier4);
        
        System.out.println("✓ Поставщики созданы");
    }
    
    private void createProducts() {
        Category dairy = categoryRepository.findByName("Молочные продукты").orElse(null);
        Category bread = categoryRepository.findByName("Хлеб и выпечка").orElse(null);
        Category meat = categoryRepository.findByName("Мясо и птица").orElse(null);
        Category vegetables = categoryRepository.findByName("Овощи и фрукты").orElse(null);
        Category drinks = categoryRepository.findByName("Напитки").orElse(null);
        Category grocery = categoryRepository.findByName("Бакалея").orElse(null);
        
        Supplier milkSupplier = supplierRepository.findByCompanyName("ООО \"Молочная ферма\"").orElse(null);
        Supplier breadSupplier = supplierRepository.findByCompanyName("ООО \"Хлебозавод №1\"").orElse(null);
        Supplier meatSupplier = supplierRepository.findByCompanyName("ООО \"Мясной двор\"").orElse(null);
        Supplier vegSupplier = supplierRepository.findByCompanyName("ООО \"Овощи и Фрукты\"").orElse(null);
        
        // Молочные продукты
        createProduct("Молоко 3.2%", "Молоко пастеризованное, 1 литр", new BigDecimal("89.90"), 100, "л", dairy, milkSupplier, 14);
        createProduct("Сыр Российский", "Сыр твердый, 300г", new BigDecimal("359.00"), 50, "шт.", dairy, milkSupplier, 30);
        createProduct("Творог 5%", "Творог рассыпчатый, 200г", new BigDecimal("129.00"), 40, "шт.", dairy, milkSupplier, 7);
        createProduct("Йогурт клубничный", "Йогурт фруктовый, 125г", new BigDecimal("49.90"), 80, "шт.", dairy, milkSupplier, 14);
        createProduct("Сметана 20%", "Сметана, 400г", new BigDecimal("119.00"), 60, "шт.", dairy, milkSupplier, 10);
        
        // Хлеб и выпечка
        createProduct("Хлеб белый", "Хлеб пшеничный формовой, 500г", new BigDecimal("45.00"), 50, "шт.", bread, breadSupplier, 3);
        createProduct("Батон нарезной", "Батон пшеничный нарезной, 400г", new BigDecimal("39.00"), 40, "шт.", bread, breadSupplier, 3);
        createProduct("Хлеб бородинский", "Хлеб ржано-пшеничный, 500г", new BigDecimal("55.00"), 30, "шт.", bread, breadSupplier, 5);
        createProduct("Булочки с маком", "Булочки сдобные с маком, 6 шт.", new BigDecimal("89.00"), 25, "уп.", bread, breadSupplier, 4);
        
        // Мясо и птица
        createProduct("Куриная грудка", "Филе куриной грудки охлажденное, 1кг", new BigDecimal("389.00"), 30, "кг", meat, meatSupplier, 5);
        createProduct("Свинина шейка", "Свинина шейка охлажденная, 1кг", new BigDecimal("459.00"), 25, "кг", meat, meatSupplier, 5);
        createProduct("Фарш говяжий", "Фарш из говядины охлажденный, 500г", new BigDecimal("299.00"), 20, "шт.", meat, meatSupplier, 3);
        createProduct("Колбаса докторская", "Колбаса вареная, 500г", new BigDecimal("289.00"), 35, "шт.", meat, meatSupplier, 15);
        
        // Овощи и фрукты
        createProduct("Картофель", "Картофель свежий, 1кг", new BigDecimal("49.00"), 100, "кг", vegetables, vegSupplier, 30);
        createProduct("Помидоры", "Помидоры свежие, 1кг", new BigDecimal("189.00"), 50, "кг", vegetables, vegSupplier, 7);
        createProduct("Огурцы", "Огурцы свежие, 1кг", new BigDecimal("169.00"), 40, "кг", vegetables, vegSupplier, 7);
        createProduct("Яблоки Голден", "Яблоки сорта Голден, 1кг", new BigDecimal("149.00"), 60, "кг", vegetables, vegSupplier, 14);
        createProduct("Бананы", "Бананы свежие, 1кг", new BigDecimal("99.00"), 70, "кг", vegetables, vegSupplier, 7);
        createProduct("Морковь", "Морковь свежая, 1кг", new BigDecimal("59.00"), 80, "кг", vegetables, vegSupplier, 30);
        
        // Напитки
        createProduct("Сок апельсиновый", "Сок апельсиновый, 1л", new BigDecimal("99.00"), 50, "л", drinks, null, 180);
        createProduct("Вода минеральная", "Вода минеральная газированная, 1.5л", new BigDecimal("49.00"), 100, "шт.", drinks, null, 365);
        createProduct("Чай черный", "Чай черный листовой, 100г", new BigDecimal("189.00"), 40, "шт.", drinks, null, 730);
        
        // Бакалея
        createProduct("Рис круглозерный", "Рис шлифованный, 900г", new BigDecimal("129.00"), 60, "шт.", grocery, null, 365);
        createProduct("Гречка", "Крупа гречневая ядрица, 800г", new BigDecimal("99.00"), 70, "шт.", grocery, null, 365);
        createProduct("Макароны спагетти", "Макаронные изделия, 500г", new BigDecimal("79.00"), 80, "шт.", grocery, null, 365);
        createProduct("Сахар", "Сахар-песок, 1кг", new BigDecimal("69.00"), 100, "кг", grocery, null, 730);
        createProduct("Масло подсолнечное", "Масло подсолнечное рафинированное, 1л", new BigDecimal("149.00"), 50, "л", grocery, null, 365);
        
        System.out.println("✓ Товары созданы");
    }
    
    private void createProduct(String name, String description, BigDecimal price, int quantity,
                               String unit, Category category, Supplier supplier, int shelfLifeDays) {
        Product product = new Product();
        product.setName(name);
        product.setDescription(description);
        product.setPrice(price);
        product.setQuantity(quantity);
        product.setUnit(unit);
        product.setCategory(category);
        product.setSupplier(supplier);
        product.setManufactureDate(LocalDate.now());
        product.setExpirationDate(LocalDate.now().plusDays(shelfLifeDays));
        product.setAvailable(true);
        productRepository.save(product);
    }
}


