# Clean Architecture Spring Boot Application

시니어 레벨의 Clean Architecture 기반 Spring Boot API 예제 프로젝트입니다.

## 🏗️ 아키텍처 개요

이 프로젝트는 Clean Architecture (헥사고날 아키텍처) 원칙을 따르며, 다음과 같은 특징을 가집니다:

- **Domain-Driven Design (DDD)** 원칙 적용
- **CQRS** 패턴 (Command와 Query 분리)
- **Ports and Adapters** 패턴
- **멀티모듈 구조**로 레이어 간 명확한 분리
- **도메인 이벤트** 기반 비동기 처리

## 📦 모듈 구조

```
clean-architecture-spring/
├── domain/              # 핵심 비즈니스 로직 (가장 안쪽 레이어)
│   ├── entity/         # 도메인 엔티티 (Aggregate Root)
│   ├── valueobject/    # 값 객체
│   ├── event/          # 도메인 이벤트
│   └── exception/      # 도메인 예외
├── application/         # 애플리케이션 비즈니스 로직
│   ├── usecase/        # Use Case (비즈니스 플로우)
│   ├── port/           # 포트 인터페이스 (입출력)
│   ├── dto/            # Data Transfer Objects
│   └── mapper/         # DTO ↔ Domain 매핑
├── infrastructure/      # 외부 세계와의 통신 (가장 바깥 레이어)
│   ├── persistence/    # 데이터베이스 어댑터
│   ├── web/            # REST API 컨트롤러
│   └── messaging/      # 이벤트 발행/구독
└── bootstrap/          # 애플리케이션 시작점
    └── CleanArchitectureApplication.java
```

## 🎯 핵심 원칙

### 1. 의존성 규칙 (Dependency Rule)
- 의존성은 항상 **안쪽으로** 향합니다
- Domain ← Application ← Infrastructure ← Bootstrap
- 도메인 레이어는 외부 레이어를 알지 못합니다

### 2. 포트와 어댑터
- **Input Port**: Use Case 인터페이스
- **Output Port**: Repository, EventPublisher 인터페이스
- **Adapter**: 포트 구현체 (Controller, Repository Adapter 등)

### 3. 도메인 중심
- 비즈니스 로직은 도메인 레이어에 집중
- 프레임워크로부터 독립적
- 테스트 가능한 순수 Java 코드

## 🚀 주요 기능

### Order Management System
- 주문 생성 (Create Order)
- 주문 조회 (Get Order)
- 주문 승인 (Approve Order)
- 주문 취소 (Cancel Order)

### 도메인 이벤트
- `OrderCreatedEvent`: 주문 생성 시 발행
- `OrderApprovedEvent`: 주문 승인 시 발행
- `OrderCancelledEvent`: 주문 취소 시 발행

## 🛠️ 기술 스택

- **Java 21**
- **Spring Boot 3.2.1**
- **Spring Data JPA**
- **H2 Database** (인메모리)
- **Gradle** (멀티모듈)
- **Lombok**

## 📋 빌드 및 실행

### 빌드
```bash
./gradlew clean build
```

### 실행
```bash
./gradlew :bootstrap:bootRun
```

애플리케이션은 `http://localhost:8080`에서 실행됩니다.

## 🔧 API 엔드포인트

### 1. 주문 생성
```bash
POST /api/v1/orders
Content-Type: application/json

{
  "customerId": "550e8400-e29b-41d4-a716-446655440000",
  "items": [
    {
      "productId": "PROD-001",
      "productName": "Laptop",
      "price": 1500.00,
      "quantity": 2
    },
    {
      "productId": "PROD-002",
      "productName": "Mouse",
      "price": 25.50,
      "quantity": 1
    }
  ]
}
```

### 2. 주문 조회
```bash
GET /api/v1/orders/{orderId}
```

### 3. 주문 승인
```bash
POST /api/v1/orders/{orderId}/approve
```

## 🧪 테스트 예제

```bash
# 주문 생성
curl -X POST http://localhost:8080/api/v1/orders \
  -H "Content-Type: application/json" \
  -d '{
    "customerId": "550e8400-e29b-41d4-a716-446655440000",
    "items": [
      {
        "productId": "PROD-001",
        "productName": "Laptop",
        "price": 1500.00,
        "quantity": 2
      }
    ]
  }'

# 주문 조회 (위에서 받은 orderId 사용)
curl -X GET http://localhost:8080/api/v1/orders/{orderId}

# 주문 승인
curl -X POST http://localhost:8080/api/v1/orders/{orderId}/approve
```

## 🎓 학습 포인트

### 시니어 레벨 베스트 프랙티스

1. **Value Object 패턴**
   - `Money`, `OrderId`, `CustomerId` 등
   - 불변성 보장
   - 비즈니스 규칙 캡슐화

2. **Aggregate Root 패턴**
   - `Order`가 Aggregate Root
   - 트랜잭션 일관성 경계
   - 도메인 이벤트 발행

3. **Use Case 패턴**
   - 하나의 Use Case = 하나의 비즈니스 플로우
   - 명확한 입출력 (Command/Query)
   - 트랜잭션 관리

4. **포트와 어댑터**
   - 인터페이스를 통한 추상화
   - 구현체 교체 가능
   - 테스트 용이성

5. **도메인 이벤트**
   - 비동기 처리
   - 느슨한 결합
   - 이벤트 소싱 준비

6. **예외 처리 전략**
   - 도메인 예외 vs 애플리케이션 예외
   - RFC 7807 Problem Details
   - 전역 예외 처리

## 🔍 H2 Console

H2 데이터베이스 콘솔: `http://localhost:8080/h2-console`

- JDBC URL: `jdbc:h2:mem:orderdb`
- Username: `sa`
- Password: (비워두기)

## 📚 추가 개선 사항

실무 프로젝트에서는 다음을 추가할 수 있습니다:

- [ ] Spring Security (인증/인가)
- [ ] API Documentation (Swagger/OpenAPI)
- [ ] 통합 테스트 및 단위 테스트
- [ ] Docker 컨테이너화
- [ ] CI/CD 파이프라인
- [ ] 메시징 시스템 (Kafka, RabbitMQ)
- [ ] 캐싱 전략 (Redis)
- [ ] 모니터링 및 로깅 (ELK Stack, Prometheus)
- [ ] API Gateway 통합
- [ ] 분산 추적 (Zipkin, Jaeger)

## 📖 참고 자료

- [Clean Architecture (Robert C. Martin)](https://blog.cleancoder.com/uncle-bob/2012/08/13/the-clean-architecture.html)
- [Domain-Driven Design (Eric Evans)](https://www.domainlanguage.com/ddd/)
- [Hexagonal Architecture (Alistair Cockburn)](https://alistair.cockburn.us/hexagonal-architecture/)

## 👨‍💻 작성자

Claude AI

## 📝 라이선스

MIT License
