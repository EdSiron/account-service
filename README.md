# Account Service

A REST microservice that creates a customer account and retrieves it by customer number.

## Tech stack

- Java 8
- Spring Boot 2.6.15 (Web, Data JPA, Validation)
- Hibernate
- H2 in-memory database
- JUnit 5, Mockito, MockMvc
- Maven

## Getting started

Requirements: JDK 8, and Maven 3.6+ or an IDE with Maven built in.

```bash
git clone https://github.com/EdSiron/account-service.git
cd account-service
mvn spring-boot:run
```

In IntelliJ IDEA, open the project, set the SDK to 1.8 and run `AccountServiceApplication`.

The service starts at `http://localhost:8080`.

### Run the tests

```bash
mvn test
```

### H2 console

Open `http://localhost:8080/h2-console` while the app is running.

| Field | Value |
|---|---|
| JDBC URL | `jdbc:h2:mem:accountdb` |
| User Name | `sa` |
| Password | (empty) |

Data is held in memory and is cleared when the app stops.

## API

### Create account

`POST /api/v1/account`

```json
{
  "customerName": "Test",
  "customerMobile": "09081234567",
  "customerEmail": "test12345@gmail.com",
  "address1": "test",
  "address2": "test",
  "accountType": "S"
}
```

| Field | Required | Rules |
|---|---|---|
| `customerName` | Yes | Up to 50 characters |
| `customerMobile` | Yes | Up to 20 characters |
| `customerEmail` | Yes | Valid email, up to 50 characters |
| `address1` | Yes | Up to 100 characters |
| `address2` | No | Up to 100 characters |
| `accountType` | Yes | `S` (Savings) or `C` (Checking) |

Success, `201 Created`:

```json
{
  "customerNumber": 12345678,
  "transactionStatusCode": 201,
  "transactionStatusDescription": "Customer account created"
}
```

Validation failure, `400 Bad Request`:

```json
{
  "transactionStatusCode": 400,
  "transactionStatusDescription": "Email is required field"
}
```

When several fields are invalid, their messages are combined, for example `Email is required field, Name is required field`.

Other bad requests also return `400` in the same format:

| Case | Message |
|---|---|
| Malformed JSON body | `Malformed request body` |
| Non-numeric customer number | `Customer number must be numeric` |

### Get customer account

`GET /api/v1/account/{customerNumber}`

Success, `302 Found`:

```json
{
  "customerNumber": "12345678",
  "customerName": "Test",
  "customerMobile": "09081234567",
  "customerEmail": "test12345@gmail.com",
  "address1": "test",
  "address2": "test",
  "savings": [
    {
      "accountNumber": 10001,
      "accountType": "Savings",
      "availableBalance": 500
    }
  ],
  "transactionStatusCode": 302,
  "transactionStatusDescription": "Customer Account found"
}
```

Not found, `401`:

```json
{
  "transactionStatusCode": 401,
  "transactionStatusDescription": "Customer not found"
}
```

In Postman, turn off **Automatically follow redirects** if the 302 response is not shown as expected.

## Project structure

```
com.emasiron.account
├── controller   HTTP endpoints
├── service      Service interfaces
│   └── impl     Business logic
├── repository   Database access
├── entity       Database mappings
├── dto          Request and response objects
└── exception    Error handling
```

## Database design

One customer can have many accounts.

```
customer (customer_number PK, customer_name, customer_mobile,
          customer_email, address1, address2)
    1
    |
    *
account  (account_number PK, customer_number FK, account_type,
          available_balance)
```

- Customer details are stored once, and each account references its owner.
- `account.customer_number` is indexed for faster lookups.
- A customer and their accounts are fetched in one query.
- Balances use `BigDecimal`.
- Customer numbers start at 12345678 and account numbers at 10001.

## Tests

| Area | What is checked |
|---|---|
| Service | Account creation with initial balance, customer retrieval, customer not found |
| Controller | Blank email returns 400, unknown customer returns 401 |
| Repository | A customer and account are saved and read back |
| Application | The application context loads |

## Assumptions

- New accounts open with a balance of 500, matching the sample response. The request has no balance field.
- `302 Found` and `401` are used as written in the requirements, although `200 OK` and `404 Not Found` are the usual choices.
- All of a customer's accounts, including Checking, are returned under `savings`.
- Spaces inside some sample keys (such as `"accountNumber "`) are treated as typos.
- `customerNumber` is a number in the create response and a string in the get response, as in the samples.

## Author

- **Name:** Ed Mark Angelo Siron
- **Email:** edmarkangelo.siron@gmail.com
- **GitHub:** https://github.com/EdSiron
- **LinkedIn:** https://www.linkedin.com/in/ed-mark-siron/