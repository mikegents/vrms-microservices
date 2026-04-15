CREATE TABLE owners (
                        id VARCHAR(50) PRIMARY KEY,
                        full_name VARCHAR(120) NOT NULL,
                        address VARCHAR(255) NOT NULL,
                        status VARCHAR(20) NOT NULL
);

INSERT INTO owners (id, full_name, address, status) VALUES
                                                        ('owner-001', 'Alice Martin', '123 Main St', 'ACTIVE'),
                                                        ('owner-002', 'Bob Tremblay', '456 Oak Ave', 'ACTIVE'),
                                                        ('owner-003', 'Sarah Lee', '789 Pine Rd', 'INACTIVE');