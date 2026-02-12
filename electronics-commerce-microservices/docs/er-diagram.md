# ER Diagram (Per Service)

```mermaid
erDiagram
    USERS ||--o{ ADDRESS : has
    USERS }o--o{ ROLE : assigned

    PRODUCT }o--|| CATEGORY : belongs_to
    PRODUCT }o--|| BRAND : manufactured_by
    PRODUCT ||--o{ REVIEW : has

    ORDERS ||--o{ ORDER_ITEM : contains

    PAYMENT }o--|| ORDERS : for
```
