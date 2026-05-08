CREATE TABLE users (
    id BIGSERIAL PRIMARY KEY,
    username VARCHAR(100) UNIQUE NOT NULL,
    password VARCHAR(255) NOT NULL,
    email VARCHAR(255),
    role VARCHAR(50),
    created_at TIMESTAMP DEFAULT CURRENT_TIMESTAMP
);


SET search_path TO invent_platform;

CREATE TABLE inventions (
    id BIGSERIAL PRIMARY KEY,
    name VARCHAR(255) NOT NULL,
    description TEXT,
    category VARCHAR(100),
    status VARCHAR(50),
    innovation_level INTEGER,
    production_complexity INTEGER,
    target_market VARCHAR(255),
    estimated_cost NUMERIC,
    inventor_id BIGINT REFERENCES users(id),
    created_at TIMESTAMP DEFAULT CURRENT_TIMESTAMP
);

CREATE TABLE manufacturers (
    id BIGSERIAL PRIMARY KEY,
    company_name VARCHAR(255),
    industry_type VARCHAR(255),
    production_capabilities TEXT,
    minimum_order_quantity INTEGER,
    country VARCHAR(100),
    city VARCHAR(100),
    contact_email VARCHAR(255),
    phone VARCHAR(50),
    score INTEGER
);


CREATE TABLE suppliers (
    id BIGSERIAL PRIMARY KEY,
    supplier_name VARCHAR(255),
    materials TEXT,
    delivery_capabilities TEXT,
    country VARCHAR(100),
    city VARCHAR(100),
    contact_email VARCHAR(255)
);

CREATE TABLE distributors (
    id BIGSERIAL PRIMARY KEY,
    distributor_name VARCHAR(255),
    market_type VARCHAR(255),
    distribution_channels TEXT,
    country VARCHAR(100),
    city VARCHAR(100)
);

CREATE TABLE service_providers (
    id BIGSERIAL PRIMARY KEY,
    provider_name VARCHAR(255),
    service_type VARCHAR(255),
    supported_categories TEXT,
    country VARCHAR(100),
    city VARCHAR(100)
);


CREATE TABLE matches (
    id BIGSERIAL PRIMARY KEY,
    invention_id BIGINT REFERENCES inventions(id),
    manufacturer_id BIGINT REFERENCES manufacturers(id),
    match_score INTEGER,
    match_reason TEXT,
    created_at TIMESTAMP DEFAULT CURRENT_TIMESTAMP
);


INSERT INTO users (username, password, email, role) VALUES
('amit_cohen', '1234', 'amit@demo.com', 'INVENTOR'),
('noa_levy', '1234', 'noa@demo.com', 'INVENTOR'),
('daniel_tlv', '1234', 'daniel@demo.com', 'ADMIN'),
('startup_admin', '1234', 'admin@innovationhub.com', 'ADMIN');

INSERT INTO inventions 
(name, description, category, status, innovation_level, production_complexity, target_market, estimated_cost, inventor_id)
VALUES

('AI Medical Scanner',
'Portable AI device for early cancer detection using image analysis',
'Medical AI',
'PENDING',
9, 8,
'Healthcare',
500000,
1),

('Smart Irrigation System',
'IoT system optimizing water usage for agriculture in arid regions',
'Agritech',
'PENDING',
8, 7,
'Agriculture',
120000,
2),

('Cyber Threat Detector',
'Real-time AI cybersecurity monitoring platform for enterprises',
'Cybersecurity',
'REVIEW',
9, 9,
'Enterprise IT',
300000,
1);



