CREATE TABLE customer (
                          id BIGINT NOT NULL AUTO_INCREMENT,
                          document VARCHAR(30) NOT NULL,
                          first_name VARCHAR(100) NOT NULL,
                          last_name VARCHAR(100) NOT NULL,
                          email VARCHAR(254) NOT NULL,
                          phone VARCHAR(30) NOT NULL,

                          CONSTRAINT pk_customer PRIMARY KEY (id),
                          CONSTRAINT uk_customer_document UNIQUE (document),
                          CONSTRAINT uk_customer_email UNIQUE (email)
) ENGINE = InnoDB
  DEFAULT CHARACTER SET = utf8mb4
  COLLATE = utf8mb4_0900_ai_ci;