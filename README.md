````md
# Hệ Thống E-Commerce Microservices

Nền tảng thương mại điện tử tập trung vào backend, được xây dựng theo kiến trúc **Spring Boot Microservices**.  
Dự án mô phỏng hệ thống phân tán thực tế với chia tách service theo domain, định tuyến tập trung, service discovery, xác thực bảo mật, cache hiệu năng cao và xử lý bất đồng bộ bằng message broker.

---

## Điểm Nổi Bật

- Kiến trúc Microservices tách biệt theo nghiệp vụ
- API Gateway làm cổng vào tập trung
- Service Registry dùng để đăng ký và tìm kiếm service động
- JWT Authentication & Authorization
- Giao tiếp đồng bộ bằng REST API / OpenFeign
- Giao tiếp bất đồng bộ bằng Apache Kafka
- Redis Caching tăng tốc truy vấn dữ liệu
- Docker Compose triển khai môi trường local
- Cấu trúc backend dễ mở rộng và bảo trì

---

## Kiến Trúc Hệ Thống

```text
Client
  ↓
API Gateway
  ↓
Service Registry

 ├── Auth Service
 ├── Product Service
 ├── Order Service
 └── Promotion Service

Kafka Broker
Redis Cache
````

---

## Tổng Quan Các Service

| Service           | Chức năng                                          |
| ----------------- | -------------------------------------------------- |
| API Gateway       | Cổng vào hệ thống, routing request, filter bảo mật |
| Service Registry  | Đăng ký service, service discovery                 |
| Auth Service      | Đăng ký, đăng nhập, JWT token, phân quyền          |
| Product Service   | Quản lý sản phẩm, tìm kiếm, giá bán                |
| Order Service     | Tạo đơn hàng, checkout, trạng thái đơn             |
| Promotion Service | Kiểm tra coupon, xử lý khuyến mãi                  |
| Kafka             | Xử lý event bất đồng bộ giữa các service           |
| Redis             | Cache dữ liệu truy cập nhiều                       |

---

## Công Nghệ Sử Dụng

### Backend

* Java
* Spring Boot
* Spring Security
* Spring Cloud Gateway
* Spring Cloud Netflix Eureka
* Spring Data JPA
* Hibernate

### Database

* MySQL / PostgreSQL

### Cache

* Redis

### Message Broker

* Apache Kafka

### Giao Tiếp Service

* REST API
* OpenFeign
* Event-Driven Communication

### DevOps

* Docker
* Docker Compose

### Tools

* Maven
* Postman
* Git

---

## Chức Năng Chính

### Authentication & Authorization

* Đăng ký tài khoản
* Đăng nhập
* JWT Access Token
* Phân quyền theo Role

### Quản Lý Sản Phẩm

* Thêm / sửa / xoá sản phẩm
* Danh sách sản phẩm
* Tìm kiếm sản phẩm
* Cache dữ liệu sản phẩm bằng Redis

### Quản Lý Đơn Hàng

* Tạo đơn hàng
* Kiểm tra dữ liệu sản phẩm
* Cập nhật trạng thái đơn
* Luồng checkout

### Promotion System

* Kiểm tra coupon
* Giảm giá phần trăm / số tiền cố định
* Kiểm tra hạn sử dụng

### Kafka Event Processing

* Publish event khi tạo đơn hàng
* Consume event để xử lý nghiệp vụ liên quan
* Tách xử lý bất đồng bộ giữa các service
* Dễ mở rộng Notification / Inventory sau này

### API Gateway

* Routing tập trung
* Security filters
* Forward request tới service phù hợp

### Service Discovery

* Service tự đăng ký khi khởi động
* Gateway tìm service động qua Eureka

---

## Luồng Đặt Hàng

```text
1. Client gửi request tạo đơn hàng
2. Request đi qua API Gateway
3. Gateway chuyển tới Order Service
4. Order Service gọi Product Service kiểm tra sản phẩm
5. Promotion Service kiểm tra mã giảm giá
6. Order Service lưu đơn hàng
7. Publish OrderCreated Event lên Kafka
8. Các service khác consume event để xử lý tiếp
9. Trả response về client
```

---

## Cấu Trúc Thư Mục

```text
.
├── README.md
├── docker-compose.yml
│
├── api-gateway/
├── authService/
├── order_service/
├── product_service/
├── promotion-service/
└── service-registry/
```

---

## Khởi Chạy Dự Án

### Clone Source Code

```bash
git clone https://github.com/your-username/your-project.git
cd your-project
```

### Chạy Toàn Bộ Hệ Thống

```bash
docker-compose up --build
```

---

## Port Mặc Định

| Service           | Port |
| ----------------- | ---- |
| API Gateway       | 8080 |
| Service Registry  | 8761 |
| Auth Service      | 8081 |
| Product Service   | 8082 |
| Order Service     | 8083 |
| Promotion Service | 8084 |
| Redis             | 6379 |
| Kafka             | 9092 |

---

## API Mẫu

### Authentication

```http
POST /api/auth/login
POST /api/auth/register
```

### Product

```http
GET /api/products
POST /api/products
GET /api/products/{id}
```

### Order

```http
POST /api/orders
GET /api/orders/{id}
```

### Promotion

```http
POST /api/promotions/validate
```

---

## Kiến Thức Thực Hành Từ Dự Án

* Thiết kế kiến trúc Microservices
* API Gateway thực tế
* Service Discovery với Eureka
* JWT Security với Spring Security
* REST Communication giữa service
* Apache Kafka Event-Driven Architecture
* Redis Caching
* Docker multi-service deployment
* Tổ chức source code chuẩn production

---

## Hướng Mở Rộng

* Inventory Service
* Notification Service
* Payment Service
* Centralized Logging
* Distributed Tracing
* CI/CD Pipeline
* Kubernetes Deployment

