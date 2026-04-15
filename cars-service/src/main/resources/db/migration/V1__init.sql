CREATE TABLE vehicles (
                          id VARCHAR(50) PRIMARY KEY,
                          vin VARCHAR(50) NOT NULL UNIQUE,
                          make VARCHAR(100) NOT NULL,
                          model VARCHAR(100) NOT NULL,
                          vehicle_year INT NOT NULL,
                          status VARCHAR(20) NOT NULL
);

INSERT INTO vehicles (id, vin, make, model, vehicle_year, status) VALUES
                                                                      ('car-001', '1HGCM82633A123456', 'Honda', 'Civic', 2020, 'ACTIVE'),
                                                                      ('car-002', '2T1BURHE5JC234567', 'Toyota', 'Corolla', 2019, 'INACTIVE'),
                                                                      ('car-003', '3FA6P0H73KR345678', 'Ford', 'Fusion', 2021, 'ACTIVE');