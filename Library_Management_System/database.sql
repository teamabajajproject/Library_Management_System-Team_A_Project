
CREATE DATABASE IF NOT EXISTS `library`
  DEFAULT CHARACTER SET utf8mb4
  COLLATE utf8mb4_0900_ai_ci;

USE `library`;

-- -----------------------------------------------------
-- Table: books
-- -----------------------------------------------------
CREATE TABLE `books` (
  `bookid` int NOT NULL AUTO_INCREMENT,
  `bookname` varchar(100) NOT NULL,
  `author` varchar(100) NOT NULL,
  `category` varchar(50) NOT NULL,
  `price` decimal(10,2) NOT NULL,
  `quantity` int NOT NULL DEFAULT '0',
  PRIMARY KEY (`bookid`),
  CONSTRAINT `books_chk_1` CHECK ((`price` >= 0)),
  CONSTRAINT `books_chk_2` CHECK ((`quantity` >= 0))
) ENGINE=InnoDB AUTO_INCREMENT=6 DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_0900_ai_ci;

INSERT INTO `books` (`bookid`, `bookname`, `author`, `category`, `price`, `quantity`) VALUES
(1, 'Wings of Fire', 'A. P. J. Abdul Kalam', 'Biography', 350.00, 8),
(2, 'The Guide', 'R. K. Narayan', 'Fiction', 299.00, 5),
(3, 'The God of Small Things', 'Arundhati Roy', 'Fiction', 450.00, 4),
(4, 'India After Gandhi', 'Ramachandra Guha', 'History', 799.00, 3),
(5, 'Train to Pakistan', 'Khushwant Singh', 'Historical Fiction', 320.00, 6);

-- -----------------------------------------------------
-- Table: students
-- -----------------------------------------------------
CREATE TABLE `students` (
  `student_id` int NOT NULL AUTO_INCREMENT,
  `name` varchar(100) NOT NULL,
  `roll_number` varchar(50) NOT NULL,
  `course` varchar(50) NOT NULL,
  `mobile_number` varchar(15) NOT NULL,
  PRIMARY KEY (`student_id`)
) ENGINE=InnoDB AUTO_INCREMENT=4 DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_0900_ai_ci;

INSERT INTO `students` (`student_id`, `name`, `roll_number`, `course`, `mobile_number`) VALUES
(1, 'Aarav Sharma', 'CS2026001', 'BCA', '9876543210'),
(2, 'Ananya Patil', 'CS2026002', 'BSc Computer Science', '9823456710'),
(3, 'Rohan Deshmukh', 'CS2026003', 'BE Computer Engineering', '9765432108'),
(4, 'Priya Nair', 'CS2026004', 'BBA', '9890123456'),
(5, 'Aditya Kulkarni', 'CS2026005', 'BCom', '9701234567');

-- -----------------------------------------------------
-- Table: issudetails
-- Original table name retained from the uploaded file.
-- -----------------------------------------------------
CREATE TABLE `issudetails` (
  `issue_id` int NOT NULL AUTO_INCREMENT,
  `student_id` int NOT NULL,
  `book_id` int NOT NULL,
  `issue_date` date NOT NULL,
  `due_date` date NOT NULL,
  `return_date` date DEFAULT NULL,
  `fine` double DEFAULT '0',
  `status` varchar(20) NOT NULL DEFAULT 'ISSUED',
  PRIMARY KEY (`issue_id`)
) ENGINE=InnoDB AUTO_INCREMENT=4 DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_0900_ai_ci;

INSERT INTO `issudetails`
  (`issue_id`, `student_id`, `book_id`, `issue_date`, `due_date`, `return_date`, `fine`, `status`) VALUES
(1, 1, 1, '2026-12-01', '2026-12-16', '2026-12-14', 0, 'RETURNED'),
(2, 2, 2, '2026-12-10', '2026-12-25', NULL, 0, 'ISSUED'),
(3, 3, 3, '2026-11-20', '2026-12-05', '2026-12-04', 0, 'RETURNED'),
(4, 4, 4, '2026-12-12', '2026-12-27', NULL, 0, 'ISSUED'),
(5, 5, 5, '2026-11-25', '2026-12-10', '2026-12-10', 0, 'RETURNED');


