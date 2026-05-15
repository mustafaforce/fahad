-- Fahad's Knowledge — schema V1
SET FOREIGN_KEY_CHECKS = 0;

CREATE TABLE roles (
    id          BIGINT AUTO_INCREMENT PRIMARY KEY,
    name        VARCHAR(32) NOT NULL UNIQUE
);

CREATE TABLE users (
    id              BIGINT AUTO_INCREMENT PRIMARY KEY,
    username        VARCHAR(64) NOT NULL UNIQUE,
    email           VARCHAR(128) NOT NULL UNIQUE,
    password_hash   VARCHAR(255) NOT NULL,
    full_name       VARCHAR(128) NOT NULL,
    enabled         BOOLEAN NOT NULL DEFAULT TRUE,
    created_at      TIMESTAMP NOT NULL DEFAULT CURRENT_TIMESTAMP,
    updated_at      TIMESTAMP NOT NULL DEFAULT CURRENT_TIMESTAMP ON UPDATE CURRENT_TIMESTAMP
);

CREATE TABLE user_roles (
    user_id     BIGINT NOT NULL,
    role_id     BIGINT NOT NULL,
    PRIMARY KEY (user_id, role_id),
    FOREIGN KEY (user_id) REFERENCES users(id) ON DELETE CASCADE,
    FOREIGN KEY (role_id) REFERENCES roles(id) ON DELETE CASCADE
);

CREATE TABLE members (
    id              BIGINT AUTO_INCREMENT PRIMARY KEY,
    user_id         BIGINT UNIQUE,
    membership_no   VARCHAR(32) NOT NULL UNIQUE,
    full_name       VARCHAR(128) NOT NULL,
    email           VARCHAR(128) NOT NULL UNIQUE,
    phone           VARCHAR(32),
    address         VARCHAR(255),
    member_type     ENUM('STUDENT','FACULTY','GUEST') NOT NULL DEFAULT 'STUDENT',
    status          ENUM('ACTIVE','SUSPENDED','EXPIRED') NOT NULL DEFAULT 'ACTIVE',
    joined_at       TIMESTAMP NOT NULL DEFAULT CURRENT_TIMESTAMP,
    expires_at      DATE,
    FOREIGN KEY (user_id) REFERENCES users(id) ON DELETE SET NULL
);

CREATE TABLE categories (
    id          BIGINT AUTO_INCREMENT PRIMARY KEY,
    name        VARCHAR(64) NOT NULL UNIQUE,
    description VARCHAR(255)
);

CREATE TABLE books (
    id              BIGINT AUTO_INCREMENT PRIMARY KEY,
    isbn            VARCHAR(20) NOT NULL UNIQUE,
    title           VARCHAR(255) NOT NULL,
    author          VARCHAR(255) NOT NULL,
    publisher       VARCHAR(128),
    publish_year    INT,
    category_id     BIGINT,
    total_copies    INT NOT NULL DEFAULT 1,
    available_copies INT NOT NULL DEFAULT 1,
    cover_url       VARCHAR(512),
    description     TEXT,
    created_at      TIMESTAMP NOT NULL DEFAULT CURRENT_TIMESTAMP,
    updated_at      TIMESTAMP NOT NULL DEFAULT CURRENT_TIMESTAMP ON UPDATE CURRENT_TIMESTAMP,
    FOREIGN KEY (category_id) REFERENCES categories(id) ON DELETE SET NULL,
    INDEX idx_books_title (title),
    INDEX idx_books_author (author)
);

CREATE TABLE loans (
    id              BIGINT AUTO_INCREMENT PRIMARY KEY,
    book_id         BIGINT NOT NULL,
    member_id       BIGINT NOT NULL,
    issued_by       BIGINT,
    issued_at       TIMESTAMP NOT NULL DEFAULT CURRENT_TIMESTAMP,
    due_date        DATE NOT NULL,
    returned_at     TIMESTAMP NULL,
    renewal_count   INT NOT NULL DEFAULT 0,
    status          ENUM('ACTIVE','RETURNED','OVERDUE','LOST') NOT NULL DEFAULT 'ACTIVE',
    FOREIGN KEY (book_id) REFERENCES books(id),
    FOREIGN KEY (member_id) REFERENCES members(id),
    FOREIGN KEY (issued_by) REFERENCES users(id) ON DELETE SET NULL,
    INDEX idx_loans_member (member_id),
    INDEX idx_loans_status (status)
);

CREATE TABLE fines (
    id              BIGINT AUTO_INCREMENT PRIMARY KEY,
    loan_id         BIGINT NOT NULL UNIQUE,
    member_id       BIGINT NOT NULL,
    amount          DECIMAL(10,2) NOT NULL,
    paid            BOOLEAN NOT NULL DEFAULT FALSE,
    paid_at         TIMESTAMP NULL,
    created_at      TIMESTAMP NOT NULL DEFAULT CURRENT_TIMESTAMP,
    FOREIGN KEY (loan_id) REFERENCES loans(id) ON DELETE CASCADE,
    FOREIGN KEY (member_id) REFERENCES members(id)
);

CREATE TABLE reservations (
    id              BIGINT AUTO_INCREMENT PRIMARY KEY,
    book_id         BIGINT NOT NULL,
    member_id       BIGINT NOT NULL,
    reserved_at     TIMESTAMP NOT NULL DEFAULT CURRENT_TIMESTAMP,
    expires_at      TIMESTAMP NULL,
    status          ENUM('PENDING','FULFILLED','CANCELLED','EXPIRED') NOT NULL DEFAULT 'PENDING',
    FOREIGN KEY (book_id) REFERENCES books(id),
    FOREIGN KEY (member_id) REFERENCES members(id),
    INDEX idx_res_book (book_id),
    INDEX idx_res_status (status)
);

CREATE TABLE audit_logs (
    id          BIGINT AUTO_INCREMENT PRIMARY KEY,
    user_id     BIGINT,
    action      VARCHAR(64) NOT NULL,
    entity      VARCHAR(64),
    entity_id   VARCHAR(64),
    detail      TEXT,
    created_at  TIMESTAMP NOT NULL DEFAULT CURRENT_TIMESTAMP,
    FOREIGN KEY (user_id) REFERENCES users(id) ON DELETE SET NULL,
    INDEX idx_audit_user (user_id),
    INDEX idx_audit_action (action)
);

-- seed
INSERT INTO roles (name) VALUES ('ADMIN'), ('LIBRARIAN'), ('MEMBER');

-- default admin: username=admin password=admin123  (BCrypt hash)
INSERT INTO users (username, email, password_hash, full_name) VALUES
('admin', 'admin@fahadsknowledge.local',
 '$2a$10$N0EeQX0n.NwgUjJ.4sFqOuKfBHr3oo6yqB6P0z4ApRR8z8Cb1qY1G',
 'System Administrator');

INSERT INTO user_roles (user_id, role_id)
SELECT u.id, r.id FROM users u, roles r WHERE u.username='admin' AND r.name='ADMIN';

INSERT INTO categories (name, description) VALUES
('Fiction', 'Novels and short stories'),
('Science', 'Scientific texts'),
('Technology', 'Computing, engineering'),
('History', 'Historical works'),
('Biography', 'Biographies and memoirs');

SET FOREIGN_KEY_CHECKS = 1;
