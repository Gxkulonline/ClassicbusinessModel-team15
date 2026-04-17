BEGIN;

-- Offices
INSERT INTO offices (office_code, city, phone, address_line1, address_line2, state, country, postal_code, territory) VALUES
('1', 'New York', '212-555-0100', '123 Madison Ave', '', 'NY', 'USA', '10001', 'NA'),
('2', 'Los Angeles', '310-555-0101', '456 Sunset Blvd', '', 'CA', 'USA', '90001', 'NA'),
('3', 'Chicago', '312-555-0102', '789 Michigan Ave', '', 'IL', 'USA', '60601', 'NA'),
('4', 'Houston', '713-555-0103', '101 Main St', '', 'TX', 'USA', '77001', 'NA'),
('5', 'Miami', '305-555-0104', '202 Ocean Dr', '', 'FL', 'USA', '33101', 'NA'),
('6', 'Toronto', '416-555-0105', '303 Queen St', '', 'ON', 'Canada', 'M5H 2N2', 'NA'),
('7', 'London', '+44-20-5550-106', '10 Downing St', '', '', 'UK', 'SW1A 2AA', 'EMEA'),
('8', 'Paris', '+33-1-5550-107', '55 Champs Elysees', '', '', 'France', '75008', 'EMEA'),
('9', 'Berlin', '+49-30-5550-108', '1 Kurfurstendamm', '', '', 'Germany', '10707', 'EMEA'),
('10', 'Sydney', '+61-2-5550-109', '77 George St', '', 'NSW', 'Australia', '2000', 'APAC'),
('11', 'Tokyo', '+81-3-5550-110', '5 Chome-11-1 Ginza', '', 'Tokyo', 'Japan', '104-0061', 'APAC'),
('12', 'Singapore', '+65-5550-111', '1 Marina Blvd', '', '', 'Singapore', '018989', 'APAC'),
('13', 'Dubai', '+971-4-5550-112', '10 Sheikh Zayed Rd', '', '', 'UAE', '00000', 'EMEA'),
('14', 'Mumbai', '+91-22-5550-113', '99 Marine Drive', '', 'MH', 'India', '400001', 'APAC'),
('15', 'Sao Paulo', '+55-11-5550-114', '500 Avenida Paulista', '', '', 'Brazil', '01310-000', 'LATAM')
ON CONFLICT DO NOTHING;

-- Employees
INSERT INTO employees (employee_number, last_name, first_name, extension, email, reports_to, office_code, job_title) VALUES
(100, 'Smith', 'John', 'x100', 'john.smith@classicmodels.com', NULL, '1', 'VP Sales'),
(101, 'Jones', 'Lisa', 'x101', 'lisa.jones@classicmodels.com', 100, '2', 'Sales Manager'),
(102, 'Brown', 'Michael', 'x102', 'michael.brown@classicmodels.com', 100, '3', 'Sales Manager'),
(103, 'Davis', 'Angela', 'x103', 'angela.davis@classicmodels.com', 101, '4', 'Sales Rep'),
(104, 'Wilson', 'Robert', 'x104', 'robert.wilson@classicmodels.com', 101, '5', 'Sales Rep'),
(105, 'Taylor', 'Jessica', 'x105', 'jessica.taylor@classicmodels.com', 102, '6', 'Sales Rep'),
(106, 'Anderson', 'David', 'x106', 'david.anderson@classicmodels.com', 102, '7', 'Sales Rep'),
(107, 'Thomas', 'Emily', 'x107', 'emily.thomas@classicmodels.com', 100, '8', 'Sales Rep'),
(108, 'Jackson', 'Brian', 'x108', 'brian.jackson@classicmodels.com', 100, '9', 'Sales Rep'),
(109, 'White', 'Rachel', 'x109', 'rachel.white@classicmodels.com', 104, '10', 'Sales Rep'),
(110, 'Harris', 'Daniel', 'x110', 'daniel.harris@classicmodels.com', 105, '11', 'Sales Rep'),
(111, 'Martin', 'Hannah', 'x111', 'hannah.martin@classicmodels.com', 106, '12', 'Sales Rep'),
(112, 'Thompson', 'Kevin', 'x112', 'kevin.thompson@classicmodels.com', 107, '13', 'Sales Rep'),
(113, 'Garcia', 'Natalie', 'x113', 'natalie.garcia@classicmodels.com', 108, '14', 'Sales Rep'),
(114, 'Martinez', 'Steven', 'x114', 'steven.martinez@classicmodels.com', 109, '15', 'Sales Rep')
ON CONFLICT DO NOTHING;

-- Product lines
INSERT INTO productlines (product_line, text_description, html_description) VALUES
('Classic Cars', 'Classic car models', 'Classic Cars description'),
('Motorcycles', 'Motorcycle models', 'Motorcycles description'),
('Planes', 'Aircraft models', 'Planes description'),
('Ships', 'Ship models', 'Ships description'),
('Trains', 'Train models', 'Trains description'),
('Trucks and Buses', 'Trucks and buses', 'Trucks and Buses description'),
('Vintage Cars', 'Vintage automotive models', 'Vintage Cars description'),
('Sports Cars', 'Sports car models', 'Sports Cars description'),
('Vintage Planes', 'Vintage aircraft', 'Vintage Planes description'),
('Motor Scooters', 'Scooter models', 'Motor Scooters description'),
('Electric Cars', 'Electric car models', 'Electric Cars description'),
('Luxury Cars', 'Luxury automotive models', 'Luxury Cars description'),
('Muscle Cars', 'High performance cars', 'Muscle Cars description'),
('Off-Road', 'Off-road vehicles', 'Off-Road description'),
('Helicopters', 'Helicopter models', 'Helicopters description')
ON CONFLICT DO NOTHING;

-- Products
INSERT INTO products (product_code, product_name, product_line, product_scale, product_vendor, product_description, quantity_in_stock, buy_price, msrp) VALUES
('P1000', 'Classic Speedster', 'Classic Cars', '1:18', 'ClassicVendor', 'Red classic speedster', 120, 45.00, 90.00),
('P1001', 'Roadster Coupe', 'Classic Cars', '1:18', 'ClassicVendor', 'Black roadster coupe', 80, 50.00, 100.00),
('P1002', 'Street Bike', 'Motorcycles', '1:12', 'CycleWorks', 'Blue street bike', 150, 30.00, 65.00),
('P1003', 'Racing Motorcycle', 'Motorcycles', '1:10', 'CycleWorks', 'Green racing bike', 90, 35.00, 75.00),
('P1004', 'Jet Plane', 'Planes', '1:72', 'AeroScale', 'White jet plane', 60, 85.00, 170.00),
('P1005', 'Vintage Prop Plane', 'Planes', '1:72', 'AeroScale', 'Yellow prop plane', 70, 60.00, 120.00),
('P1006', 'Cruise Liner', 'Ships', '1:200', 'OceanCraft', 'Large cruise liner', 40, 120.00, 250.00),
('P1007', 'Cargo Freighter', 'Ships', '1:200', 'OceanCraft', 'Grey cargo ship', 45, 110.00, 220.00),
('P1008', 'Steam Engine', 'Trains', '1:32', 'RailMasters', 'Black steam engine', 95, 25.00, 55.00),
('P1009', 'Freight Train', 'Trains', '1:32', 'RailMasters', 'Green freight train', 100, 30.00, 65.00),
('P1010', 'City Bus', 'Trucks and Buses', '1:24', 'TransitModels', 'Red city bus', 85, 40.00, 90.00),
('P1011', 'Off-Road Truck', 'Off-Road', '1:18', 'TerrainCorp', 'Mud truck', 77, 55.00, 110.00),
('P1012', 'Vintage Sedan', 'Vintage Cars', '1:18', 'ClassicVendor', 'Two-tone sedan', 65, 42.00, 88.00),
('P1013', 'Luxury Coupe', 'Luxury Cars', '1:18', 'EliteWheels', 'Silver coupe', 50, 70.00, 140.00),
('P1014', 'Electric Hatch', 'Electric Cars', '1:18', 'GreenDrive', 'Eco-friendly hatchback', 78, 48.00, 95.00),
('P1015', 'Muscle Roadster', 'Muscle Cars', '1:18', 'PowerAuto', 'Yellow muscle car', 55, 80.00, 160.00),
('P1016', 'Helicopter Rescue', 'Helicopters', '1:48', 'SkyLift', 'Rescue helicopter', 68, 90.00, 180.00),
('P1017', 'Helicopter Transport', 'Helicopters', '1:48', 'SkyLift', 'Cargo helicopter', 56, 95.00, 190.00),
('P1018', 'Motor Scooter Classic', 'Motor Scooters', '1:10', 'ScootFast', 'Classic scooter', 82, 20.00, 45.00),
('P1019', 'Electric Sport', 'Electric Cars', '1:18', 'GreenDrive', 'Sporty electric car', 69, 75.00, 155.00)
ON CONFLICT DO NOTHING;

-- Customers
INSERT INTO customers (customer_number, customer_name, contact_last_name, contact_first_name, phone, address_line1, address_line2, city, state, postal_code, country, credit_limit, sales_rep_employee_number) VALUES
(10001, 'Acme Corp', 'Smith', 'Jane', '555-0101', '101 Market St', '', 'New York', 'NY', '10001', 'USA', 20000.00, 100),
(10002, 'Blue Horizon', 'Jones', 'Mark', '555-0102', '202 Sunset Blvd', '', 'Los Angeles', 'CA', '90001', 'USA', 15000.00, 101),
(10003, 'Delta Supplies', 'Brown', 'Lisa', '555-0103', '303 Lakeview Dr', '', 'Chicago', 'IL', '60601', 'USA', 12000.00, 102),
(10004, 'East Coast Traders', 'Davis', 'Gary', '555-0104', '404 Harbor Ave', '', 'Houston', 'TX', '77001', 'USA', 18000.00, 103),
(10005, 'Field Ventures', 'Wilson', 'Monica', '555-0105', '505 Palm St', '', 'Miami', 'FL', '33101', 'USA', 16000.00, 104),
(10006, 'Global Parts', 'Taylor', 'Aaron', '555-0106', '606 Maple Ave', '', 'Toronto', 'ON', 'M5H 2N2', 'Canada', 14000.00, 105),
(10007, 'Horizon Group', 'Anderson', 'Sara', '555-0107', '707 King St', '', 'London', '', 'SW1A 2AA', 'UK', 22000.00, 106),
(10008, 'Imperial Import', 'Thomas', 'Luke', '555-0108', '808 Rue de Rivoli', '', 'Paris', '', '75008', 'France', 19000.00, 107),
(10009, 'Jade Logistics', 'Jackson', 'Emma', '555-0109', '909 Kurfurstendamm', '', 'Berlin', '', '10707', 'Germany', 17500.00, 108),
(10010, 'Kinetic Supply', 'White', 'Noah', '555-0110', '1001 George St', '', 'Sydney', 'NSW', '2000', 'Australia', 21000.00, 109),
(10011, 'Luna Enterprises', 'Harris', 'Mia', '555-0111', '1102 Ginza', '', 'Tokyo', 'Tokyo', '104-0061', 'Japan', 23000.00, 110),
(10012, 'Monarch Goods', 'Martin', 'Ethan', '555-0112', '1203 Marina Blvd', '', 'Singapore', '', '018989', 'Singapore', 17000.00, 111),
(10013, 'Nexus Trading', 'Thompson', 'Ava', '555-0113', '1304 Sheikh Zayed Rd', '', 'Dubai', '', '00000', 'UAE', 24000.00, 112),
(10014, 'Omega Distributors', 'Garcia', 'Liam', '555-0114', '1405 Marine Drive', '', 'Mumbai', 'MH', '400001', 'India', 20000.00, 113),
(10015, 'Pioneer Retail', 'Martinez', 'Sophia', '555-0115', '1506 Paulista Ave', '', 'Sao Paulo', '', '01310-000', 'Brazil', 19500.00, 114),
(10016, 'Quantum Sales', 'Adams', 'Eli', '555-0116', '1607 Fifth Ave', '', 'New York', 'NY', '10002', 'USA', 18500.00, 100),
(10017, 'Ridge Wholesale', 'Baker', 'Zoe', '555-0117', '1708 Beach St', '', 'Los Angeles', 'CA', '90002', 'USA', 16500.00, 101),
(10018, 'Summit Imports', 'Carter', 'Owen', '555-0118', '1809 Northside Blvd', '', 'Chicago', 'IL', '60602', 'USA', 17500.00, 102),
(10019, 'Titan Resources', 'Evans', 'Grace', '555-0119', '1901 Central Park', '', 'Miami', 'FL', '33102', 'USA', 18500.00, 103),
(10020, 'United Supply', 'Foster', 'Avery', '555-0120', '2002 Harbor St', '', 'Houston', 'TX', '77002', 'USA', 19000.00, 104)
ON CONFLICT DO NOTHING;

-- Orders
INSERT INTO orders (order_number, order_date, required_date, shipped_date, status, comments, customer_number) VALUES
(20001, '2026-01-05', '2026-01-12', '2026-01-09', 'Shipped', 'First order', 10001),
(20002, '2026-01-10', '2026-01-18', '2026-01-15', 'Shipped', 'Second order', 10002),
(20003, '2026-02-01', '2026-02-10', '2026-02-08', 'Shipped', 'Quarterly purchase', 10003),
(20004, '2026-02-05', '2026-02-13', '2026-02-11', 'Shipped', 'Express delivery', 10004),
(20005, '2026-02-10', '2026-02-18', '2026-02-16', 'Shipped', 'Repeat order', 10005),
(20006, '2026-03-01', '2026-03-08', '2026-03-07', 'Shipped', 'Scheduled order', 10006),
(20007, '2026-03-04', '2026-03-11', '2026-03-10', 'Shipped', 'Rush order', 10007),
(20008, '2026-03-09', '2026-03-16', '2026-03-15', 'Shipped', 'Special order', 10008),
(20009, '2026-03-15', '2026-03-22', '2026-03-20', 'Shipped', 'Bulk purchase', 10009),
(20010, '2026-03-20', '2026-03-27', '2026-03-25', 'Shipped', 'New product order', 10010),
(20011, '2026-04-01', '2026-04-08', '2026-04-07', 'Shipped', 'April order', 10011),
(20012, '2026-04-03', '2026-04-10', '2026-04-09', 'Shipped', 'Fleet supplies', 10012),
(20013, '2026-04-07', '2026-04-14', '2026-04-13', 'Shipped', 'Replacement order', 10013),
(20014, '2026-04-10', '2026-04-17', '2026-04-15', 'Shipped', 'Seasonal order', 10014),
(20015, '2026-04-12', '2026-04-19', '2026-04-18', 'Shipped', 'Large volume', 10015),
(20016, '2026-04-14', '2026-04-21', '2026-04-20', 'Shipped', 'Important order', 10016),
(20017, '2026-04-15', '2026-04-22', '2026-04-21', 'Shipped', 'Priority order', 10017),
(20018, '2026-04-16', '2026-04-23', '2026-04-22', 'Shipped', 'Routine order', 10018),
(20019, '2026-04-17', '2026-04-24', '2026-04-23', 'Shipped', 'Office order', 10019),
(20020, '2026-04-18', '2026-04-25', '2026-04-24', 'Shipped', 'End of quarter', 10020)
ON CONFLICT DO NOTHING;

-- Order details
INSERT INTO orderdetails (order_number, product_code, quantity_ordered, price_each, order_line_number) VALUES
(20001, 'P1000', 10, 90.00, 1),
(20002, 'P1001', 8, 100.00, 1),
(20003, 'P1002', 15, 65.00, 1),
(20004, 'P1003', 12, 75.00, 1),
(20005, 'P1004', 5, 170.00, 1),
(20006, 'P1005', 6, 120.00, 1),
(20007, 'P1006', 2, 250.00, 1),
(20008, 'P1007', 3, 220.00, 1),
(20009, 'P1008', 20, 55.00, 1),
(20010, 'P1009', 18, 65.00, 1),
(20011, 'P1010', 9, 90.00, 1),
(20012, 'P1011', 11, 110.00, 1),
(20013, 'P1012', 7, 88.00, 1),
(20014, 'P1013', 4, 140.00, 1),
(20015, 'P1014', 14, 95.00, 1),
(20016, 'P1015', 5, 160.00, 1),
(20017, 'P1016', 8, 180.00, 1),
(20018, 'P1017', 6, 190.00, 1),
(20019, 'P1018', 13, 45.00, 1),
(20020, 'P1019', 10, 155.00, 1)
ON CONFLICT DO NOTHING;

-- Payments
INSERT INTO payments (check_number, customer_number, amount, payment_date) VALUES
('CHK10001', 10001, 2000.00, '2026-01-15'),
('CHK10002', 10002, 1800.00, '2026-01-20'),
('CHK10003', 10003, 1600.00, '2026-02-12'),
('CHK10004', 10004, 1750.00, '2026-02-15'),
('CHK10005', 10005, 1700.00, '2026-02-20'),
('CHK10006', 10006, 1550.00, '2026-03-10'),
('CHK10007', 10007, 1900.00, '2026-03-12'),
('CHK10008', 10008, 1850.00, '2026-03-18'),
('CHK10009', 10009, 1825.00, '2026-03-22'),
('CHK10010', 10010, 1950.00, '2026-03-26'),
('CHK10011', 10011, 2100.00, '2026-04-05'),
('CHK10012', 10012, 1750.00, '2026-04-08'),
('CHK10013', 10013, 2200.00, '2026-04-14'),
('CHK10014', 10014, 1900.00, '2026-04-16'),
('CHK10015', 10015, 1850.00, '2026-04-19'),
('CHK10016', 10016, 1800.00, '2026-04-21'),
('CHK10017', 10017, 1750.00, '2026-04-22'),
('CHK10018', 10018, 1780.00, '2026-04-23'),
('CHK10019', 10019, 1820.00, '2026-04-24'),
('CHK10020', 10020, 1880.00, '2026-04-25')
ON CONFLICT DO NOTHING;

COMMIT;
