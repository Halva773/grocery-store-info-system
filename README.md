# Информационно-справочная система продуктового магазина

## Описание проекта

Курсовая работа представляет собой веб-приложение для управления продуктовым магазином. Система позволяет вести учёт товаров, категорий, поставщиков и заказов с разграничением прав доступа по ролям.

## Технологии

- **Java 17** - язык программирования
- **Spring Boot 3.2** - фреймворк для создания веб-приложений
- **Spring Security** - аутентификация и авторизация
- **Spring Data JPA + Hibernate** - работа с базой данных (ORM)
- **H2 / PostgreSQL** - база данных
- **Thymeleaf** - шаблонизатор для веб-страниц
- **Bootstrap 5** - CSS фреймворк
- **Maven** - система сборки

## Функциональность

### Общие возможности
- ✅ Регистрация и авторизация пользователей
- ✅ Разделение ролей (Покупатель, Продавец, Менеджер, Администратор)
- ✅ CRUD операции для товаров, категорий, поставщиков
- ✅ Управление заказами с различными статусами
- ✅ Поиск и фильтрация данных
- ✅ Сортировка записей по различным критериям
- ✅ Административная панель для управления пользователями

### Роли пользователей

#### 🛒 Покупатель (CUSTOMER)
- Просмотр каталога товаров и категорий
- Оформление заказов
- Отслеживание статуса своих заказов
- Управление личным профилем

#### 💼 Продавец (SELLER)
- Все права покупателя
- Обработка заказов клиентов
- Изменение статусов заказов
- Просмотр статистики продаж

#### 📊 Менеджер (MANAGER)
- Все права продавца
- Управление товарами (добавление, редактирование, удаление)
- Управление категориями товаров
- Управление поставщиками
- Просмотр аналитики склада

#### 🔐 Администратор (ADMIN)
- Все права менеджера
- Управление пользователями
- Изменение ролей пользователей
- Блокировка/разблокировка аккаунтов

## Запуск проекта

### Требования
- Java 17 или выше
- Maven 3.6+

### Запуск с H2 (для разработки)

```bash
# Клонирование репозитория
cd C:\projects\Art\Cursa4

# Сборка проекта
mvn clean package

# Запуск приложения
mvn spring-boot:run
```

Приложение будет доступно по адресу: http://localhost:8080

### Запуск с PostgreSQL (для продакшена)

1. Создайте базу данных PostgreSQL:
```sql
CREATE DATABASE grocerystore;
```

2. Измените настройки в `application.properties`:
```properties
spring.datasource.url=jdbc:postgresql://localhost:5432/grocerystore
spring.datasource.username=postgres
spring.datasource.password=your_password
spring.jpa.database-platform=org.hibernate.dialect.PostgreSQLDialect
```

3. Запустите приложение:
```bash
mvn spring-boot:run
```

## Тестовые аккаунты

При первом запуске система автоматически создаёт тестовых пользователей:

| Логин | Пароль | Роль |
|-------|--------|------|
| admin | admin | Администратор |
| manager | manager | Менеджер |
| seller | seller | Продавец |
| customer | customer | Покупатель |

## Структура проекта

```
src/
├── main/
│   ├── java/com/grocerystore/
│   │   ├── GroceryStoreApplication.java    # Главный класс
│   │   ├── config/                          # Конфигурация
│   │   │   ├── SecurityConfig.java         # Spring Security
│   │   │   └── DataInitializer.java        # Начальные данные
│   │   ├── controller/                      # Контроллеры (MVC)
│   │   │   ├── AuthController.java
│   │   │   ├── DashboardController.java
│   │   │   ├── ProductController.java
│   │   │   ├── CategoryController.java
│   │   │   ├── SupplierController.java
│   │   │   ├── OrderController.java
│   │   │   ├── AdminController.java
│   │   │   └── ProfileController.java
│   │   ├── entity/                          # JPA сущности
│   │   │   ├── User.java
│   │   │   ├── Role.java
│   │   │   ├── Product.java
│   │   │   ├── Category.java
│   │   │   ├── Supplier.java
│   │   │   ├── Order.java
│   │   │   ├── OrderItem.java
│   │   │   └── OrderStatus.java
│   │   ├── repository/                      # JPA репозитории
│   │   │   ├── UserRepository.java
│   │   │   ├── ProductRepository.java
│   │   │   ├── CategoryRepository.java
│   │   │   ├── SupplierRepository.java
│   │   │   ├── OrderRepository.java
│   │   │   └── OrderItemRepository.java
│   │   ├── service/                         # Бизнес-логика
│   │   │   ├── UserService.java
│   │   │   ├── ProductService.java
│   │   │   ├── CategoryService.java
│   │   │   ├── SupplierService.java
│   │   │   └── OrderService.java
│   │   └── security/                        # Безопасность
│   │       ├── CustomUserDetails.java
│   │       └── CustomUserDetailsService.java
│   └── resources/
│       ├── application.properties           # Настройки
│       └── templates/                       # HTML шаблоны
│           ├── fragments/layout.html
│           ├── home.html
│           ├── about.html
│           ├── auth/
│           ├── dashboard/
│           ├── products/
│           ├── categories/
│           ├── suppliers/
│           ├── orders/
│           ├── admin/
│           └── profile/
└── pom.xml                                  # Maven зависимости
```

## API эндпоинты

### Публичные
- `GET /` - Главная страница
- `GET /login` - Страница входа
- `GET /register` - Страница регистрации
- `POST /register` - Регистрация пользователя

### Для авторизованных пользователей
- `GET /dashboard` - Личный кабинет
- `GET /products` - Каталог товаров
- `GET /categories` - Категории
- `GET /profile` - Профиль пользователя

### Для покупателей
- `GET /orders/my` - Мои заказы
- `POST /orders/new` - Создание заказа

### Для продавцов/менеджеров
- `GET /orders` - Все заказы
- `POST /orders/{id}/status` - Изменение статуса

### Для менеджеров
- `GET /suppliers` - Поставщики
- `POST /products/new` - Добавление товара
- `POST /categories/new` - Добавление категории

### Для администраторов
- `GET /admin` - Панель администратора
- `GET /admin/users` - Управление пользователями
- `POST /admin/users/{id}/role` - Изменение роли

## Консоль H2

При использовании H2 базы данных доступна веб-консоль:
- URL: http://localhost:8080/h2-console
- JDBC URL: `jdbc:h2:file:./data/grocerystore`
- Username: `sa`
- Password: (пустой)

## Автор

Курсовая работа - Информационно-справочная система продуктового магазина

---

© 2024 Grocery Store Information System


