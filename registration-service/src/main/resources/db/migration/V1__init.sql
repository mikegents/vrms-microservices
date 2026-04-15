CREATE TABLE registrations (
                               id VARCHAR(50) PRIMARY KEY,
                               owner_id VARCHAR(50) NOT NULL,
                               vehicle_id VARCHAR(50) NOT NULL,
                               agent_id VARCHAR(50) NOT NULL,
                               plate VARCHAR(20) NOT NULL,
                               status VARCHAR(20) NOT NULL,
                               expiry DATE NOT NULL
);

INSERT INTO registrations (id, owner_id, vehicle_id, agent_id, plate, status, expiry) VALUES
                                                                                          ('reg-001', 'owner-001', 'veh-001', 'agent-001', 'ABC123', 'ACTIVE', '2027-01-01'),
                                                                                          ('reg-002', 'owner-002', 'veh-002', 'agent-002', 'XYZ789', 'ACTIVE', '2027-06-01');