CREATE TABLE agents (
                        id VARCHAR(50) PRIMARY KEY,
                        name VARCHAR(120) NOT NULL,
                        role VARCHAR(30) NOT NULL,
                        status VARCHAR(20) NOT NULL
);

INSERT INTO agents (id, name, role, status) VALUES
                                                ('agent-001', 'Mia Carter', 'CLERK', 'ACTIVE'),
                                                ('agent-002', 'Noah Roy', 'SUPERVISOR', 'INACTIVE'),
                                                ('agent-003', 'Emma Wilson', 'CLERK', 'ACTIVE');