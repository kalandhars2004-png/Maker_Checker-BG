# Maker-Checker API Documentation

Base URL: `/api`

---

## Authentication

### Login
**POST** `/auth/login`

Request:
```json
{
  "email": "maker@example.com",
  "password": "password123"
}
```

Response:
```json
{
  "id": 1,
  "email": "maker@example.com",
  "name": "John Maker",
  "role": "MAKER",
  "balance": 5000.0
}
```

---

## Maker Endpoints

### Initiate Transfer
**POST** `/maker/transfer`

Request:
```json
{
  "makerId": 1,
  "beneficiaryId": 2,
  "amount": 1000.0
}
```

Response:
```json
{
  "id": 1,
  "makerId": 1,
  "beneficiaryId": 2,
  "amount": 1000.0,
  "status": "PENDING",
  "createdAt": "2026-08-16T13:00:00",
  "checkerId": null,
  "checkerMessage": null,
  "approvedAt": null
}
```

### Dashboard
**GET** `/maker/dashboard/{makerId}`

Response:
```json
{
  "name": "John Maker",
  "balance": 4000.0,
  "pendingTransactions": 2
}
```

### Recent Transactions
**GET** `/maker/transactions/{makerId}`

Response:
```json
[
  {
    "id": 1,
    "beneficiaryId": 2,
    "beneficiaryName": "ABC Corp",
    "amount": 1000.0,
    "status": "PENDING",
    "createdAt": "2026-08-16T13:00:00"
  }
]
```

### Transaction Logs
**GET** `/maker/transactions/{transactionId}/logs`

Response:
```json
{
  "transactionId": 1,
  "amount": 1000.0,
  "status": "PENDING",
  "makerName": "John Maker",
  "checkerName": null,
  "checkerMessage": null,
  "createdAt": "2026-08-16T13:00:00",
  "approvedAt": null
}
```

---

## Checker Endpoints

### Dashboard
**GET** `/checker/dashboard/{checkerId}`

Response:
```json
{
  "name": "Jane Checker",
  "pendingTransactions": 5,
  "approvedTransactions": 12
}
```

### Pending Transactions
**GET** `/checker/pending`

Response:
```json
[
  {
    "id": 1,
    "makerId": 1,
    "makerName": "John Maker",
    "beneficiaryId": 2,
    "beneficiaryName": "ABC Corp",
    "amount": 1000.0,
    "status": "PENDING",
    "createdAt": "2026-08-16T13:00:00"
  }
]
```

### Approve Transaction
**POST** `/checker/approve`

Request:
```json
{
  "transactionId": 1,
  "checkerId": 1,
  "checkerMessage": "Approved"
}
```

Response:
```json
{
  "id": 1,
  "status": "APPROVED",
  "checkerId": 1,
  "checkerMessage": "Approved",
  "approvedAt": "2026-08-16T13:30:00"
}
```

### Reject Transaction
**POST** `/checker/reject`

Request:
```json
{
  "transactionId": 1,
  "checkerId": 1,
  "checkerMessage": "Insufficient funds"
}
```

Response:
```json
{
  "id": 1,
  "status": "REJECTED",
  "checkerId": 1,
  "checkerMessage": "Insufficient funds",
  "approvedAt": "2026-08-16T13:30:00"
}
```
