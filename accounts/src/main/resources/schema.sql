CREATE TABLE IF NOT EXISTS `customers` (
                                           `customer_id` int AUTO_INCREMENT  PRIMARY KEY,
                                           `name` varchar(100) NOT NULL,
                                           `email` varchar(100) NOT NULL,
                                           `mobile_number` varchar(10) NOT NULL,
                                           `date_birth` date NOT NULL,
                                           `created_at` date NOT NULL,
                                           `created_by` varchar(20) NOT NULL,
                                           `updated_at` date DEFAULT NULL,
                                           `updated_by` varchar(20) DEFAULT NULL
);

CREATE TABLE IF NOT EXISTS `accounts` (
                                          `account_number` int AUTO_INCREMENT  PRIMARY KEY,
                                          `customer_id` int UNIQUE NOT NULL,
                                          `account_type` varchar(100) NOT NULL,
                                          `branch_address` varchar(200) NOT NULL,
                                          `created_at` date NOT NULL,
                                          `created_by` varchar(20) NOT NULL,
                                          `updated_at` date DEFAULT NULL,
                                          `updated_by` varchar(20) DEFAULT NULL,
                                          FOREIGN KEY (`customer_id`) REFERENCES `customers`(`customer_id`) ON DELETE CASCADE
);
