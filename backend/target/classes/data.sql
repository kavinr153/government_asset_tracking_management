-- Seed Users
INSERT INTO users (username, password, role, full_name) SELECT 'admin', 'admin123', 'ADMIN', 'System Administrator' WHERE NOT EXISTS (SELECT 1 FROM users WHERE username = 'admin');
INSERT INTO users (username, password, role, full_name) SELECT 'client1', 'client123', 'CLIENT', 'John Doe' WHERE NOT EXISTS (SELECT 1 FROM users WHERE username = 'client1');
INSERT INTO users (username, password, role, full_name) SELECT 'client2', 'client123', 'CLIENT', 'Jane Smith' WHERE NOT EXISTS (SELECT 1 FROM users WHERE username = 'client2');

-- Seed Departments
INSERT INTO departments (name) SELECT 'IT Department' WHERE NOT EXISTS (SELECT 1 FROM departments WHERE name = 'IT Department');
INSERT INTO departments (name) SELECT 'Health Department' WHERE NOT EXISTS (SELECT 1 FROM departments WHERE name = 'Health Department');
INSERT INTO departments (name) SELECT 'Education Department' WHERE NOT EXISTS (SELECT 1 FROM departments WHERE name = 'Education Department');
