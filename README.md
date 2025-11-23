# FinHub — Fintech Microservice Platform

> Mô phỏng hệ thống ví điện tử & giao dịch liên ngân hàng (ví dụ Momo / ZaloPay / Revolut)  
> Microservice demo: Auth, User, Wallet, Bank, Transaction, Notification, Eureka, API Gateway.  
> DB: MySQL (mỗi service 1 DB). Event bus: Kafka (optional). Docker Compose để chạy toàn bộ.

---

## Mục lục
1. Tổng quan
2. Kiến trúc & modules

---

## 1. Tổng quan
FinHub là project demo microservice backend cho ví điện tử, mục tiêu:
- Cho phép user đăng ký / login (Auth)
- Tự động tạo profile & wallet khi đăng ký (event-driven)
- Nạp tiền, chuyển tiền giữa ví (atomic transaction, rollback)
- Liên kết tài khoản ngân hàng (Bank)
- Ghi lịch sử giao dịch (Transaction)
- Gửi thông báo realtime (Notification)
- Service discovery (Eureka) + API Gateway

Dự án phù hợp để trình diễn trên CV backend (Spring Boot, MySQL, Kafka, Docker).

---

## 2. Kiến trúc & modules
FinHub Platform (Microservice)
├─ api-gateway
├─ service-registry (Eureka)
├─ auth-service
├─ user-service
├─ wallet-service
├─ bank-service
├─ transaction-service
└─ notification-service