-- CUSTOMERS
CREATE TABLE IF NOT EXISTS CUSTOMERS (
                                         id           BIGINT GENERATED ALWAYS AS IDENTITY PRIMARY KEY,
                                         name         VARCHAR(50)  NOT NULL,
    surname      VARCHAR(50)  NOT NULL,
    age          INT          NOT NULL CHECK (age >= 0),
    phone_number VARCHAR(20)
    );

-- ORDERS
CREATE TABLE IF NOT EXISTS ORDERS (
                                      id            BIGINT GENERATED ALWAYS AS IDENTITY PRIMARY KEY,
                                      "date"        DATE         NOT NULL,
                                      customer_id   BIGINT       NOT NULL,
                                      product_name  VARCHAR(200) NOT NULL,
    amount        DECIMAL(12,2) NOT NULL CHECK (amount >= 0),
    CONSTRAINT fk_orders_customer
    FOREIGN KEY (customer_id) REFERENCES CUSTOMERS(id)
    ON DELETE CASCADE
    );
