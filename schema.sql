CREATE DATABASE canteen; USE canteen;
CREATE TABLE users(id INT AUTO_INCREMENT PRIMARY KEY, name VARCHAR(60) NOT NULL,
 email VARCHAR(100) NOT NULL UNIQUE, password CHAR(64) NOT NULL, role VARCHAR(10) NOT NULL DEFAULT 'user');
CREATE TABLE menu(id INT AUTO_INCREMENT PRIMARY KEY, name VARCHAR(60) NOT NULL, price DECIMAL(7,2) NOT NULL);
CREATE TABLE orders(id INT AUTO_INCREMENT PRIMARY KEY, user_id INT NOT NULL, item VARCHAR(60) NOT NULL,
 price DECIMAL(7,2) NOT NULL, qty INT NOT NULL, pickup TIME NOT NULL, status VARCHAR(15) NOT NULL DEFAULT 'Pending',
 FOREIGN KEY(user_id) REFERENCES users(id));
INSERT INTO users(name,email,password,role) VALUES('Admin','admin@canteen.com',SHA2('admin123',256),'admin');
INSERT INTO menu(name,price) VALUES('Veg Sandwich',40),('Masala Dosa',50),('Tea',10);
