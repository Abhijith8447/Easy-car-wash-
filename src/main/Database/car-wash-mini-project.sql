-- MySQL dump 10.13  Distrib 8.0.43, for Win64 (x86_64)
--
-- Host: localhost    Database: car_wash_project
-- ------------------------------------------------------
-- Server version	8.0.43

/*!40101 SET @OLD_CHARACTER_SET_CLIENT=@@CHARACTER_SET_CLIENT */;
/*!40101 SET @OLD_CHARACTER_SET_RESULTS=@@CHARACTER_SET_RESULTS */;
/*!40101 SET @OLD_COLLATION_CONNECTION=@@COLLATION_CONNECTION */;
/*!50503 SET NAMES utf8 */;
/*!40103 SET @OLD_TIME_ZONE=@@TIME_ZONE */;
/*!40103 SET TIME_ZONE='+00:00' */;
/*!40014 SET @OLD_UNIQUE_CHECKS=@@UNIQUE_CHECKS, UNIQUE_CHECKS=0 */;
/*!40014 SET @OLD_FOREIGN_KEY_CHECKS=@@FOREIGN_KEY_CHECKS, FOREIGN_KEY_CHECKS=0 */;
/*!40101 SET @OLD_SQL_MODE=@@SQL_MODE, SQL_MODE='NO_AUTO_VALUE_ON_ZERO' */;
/*!40111 SET @OLD_SQL_NOTES=@@SQL_NOTES, SQL_NOTES=0 */;

--
-- Table structure for table `car_wash_details`
--

DROP TABLE IF EXISTS `car_wash_details`;
/*!40101 SET @saved_cs_client     = @@character_set_client */;
/*!50503 SET character_set_client = utf8mb4 */;
CREATE TABLE `car_wash_details` (
  `car_wash_id` int NOT NULL AUTO_INCREMENT,
  `vehicle_no` varchar(20) DEFAULT NULL,
  `wash_date` date NOT NULL,
  `status` enum('pending','completed') DEFAULT 'completed',
  PRIMARY KEY (`car_wash_id`),
  KEY `vehicle_no` (`vehicle_no`),
  CONSTRAINT `car_wash_details_ibfk_1` FOREIGN KEY (`vehicle_no`) REFERENCES `vehicle_details` (`vehicle_no`)
) ENGINE=InnoDB AUTO_INCREMENT=4 DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_0900_ai_ci;
/*!40101 SET character_set_client = @saved_cs_client */;

--
-- Dumping data for table `car_wash_details`
--

LOCK TABLES `car_wash_details` WRITE;
/*!40000 ALTER TABLE `car_wash_details` DISABLE KEYS */;
INSERT INTO `car_wash_details` VALUES (1,'KL03B4533','2025-10-28','pending'),(3,'KL56A2347','2025-11-04','pending');
/*!40000 ALTER TABLE `car_wash_details` ENABLE KEYS */;
UNLOCK TABLES;

--
-- Table structure for table `car_wash_staff`
--

DROP TABLE IF EXISTS `car_wash_staff`;
/*!40101 SET @saved_cs_client     = @@character_set_client */;
/*!50503 SET character_set_client = utf8mb4 */;
CREATE TABLE `car_wash_staff` (
  `car_wash_staff_id` int NOT NULL AUTO_INCREMENT,
  `car_wash_id` int DEFAULT NULL,
  `staff_id` int DEFAULT NULL,
  `staff_name` varchar(100) DEFAULT NULL,
  PRIMARY KEY (`car_wash_staff_id`),
  KEY `car_wash_id` (`car_wash_id`),
  KEY `staff_id` (`staff_id`),
  CONSTRAINT `car_wash_staff_ibfk_1` FOREIGN KEY (`car_wash_id`) REFERENCES `car_wash_details` (`car_wash_id`),
  CONSTRAINT `car_wash_staff_ibfk_2` FOREIGN KEY (`staff_id`) REFERENCES `staff` (`staff_id`)
) ENGINE=InnoDB AUTO_INCREMENT=3 DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_0900_ai_ci;
/*!40101 SET character_set_client = @saved_cs_client */;

--
-- Dumping data for table `car_wash_staff`
--

LOCK TABLES `car_wash_staff` WRITE;
/*!40000 ALTER TABLE `car_wash_staff` DISABLE KEYS */;
INSERT INTO `car_wash_staff` VALUES (2,1,8,'vishnu');
/*!40000 ALTER TABLE `car_wash_staff` ENABLE KEYS */;
UNLOCK TABLES;

--
-- Table structure for table `complaint_details`
--

DROP TABLE IF EXISTS `complaint_details`;
/*!40101 SET @saved_cs_client     = @@character_set_client */;
/*!50503 SET character_set_client = utf8mb4 */;
CREATE TABLE `complaint_details` (
  `complaint_id` int NOT NULL AUTO_INCREMENT,
  `car_wash_id` int NOT NULL,
  `complaint` varchar(255) NOT NULL,
  `resolved` enum('yes','no') DEFAULT 'no',
  PRIMARY KEY (`complaint_id`),
  KEY `fk_carwash` (`car_wash_id`),
  CONSTRAINT `fk_carwash` FOREIGN KEY (`car_wash_id`) REFERENCES `car_wash_details` (`car_wash_id`) ON DELETE CASCADE ON UPDATE CASCADE
) ENGINE=InnoDB AUTO_INCREMENT=2 DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_0900_ai_ci;
/*!40101 SET character_set_client = @saved_cs_client */;

--
-- Dumping data for table `complaint_details`
--

LOCK TABLES `complaint_details` WRITE;
/*!40000 ALTER TABLE `complaint_details` DISABLE KEYS */;
INSERT INTO `complaint_details` VALUES (1,1,'jabxjahxh','yes');
/*!40000 ALTER TABLE `complaint_details` ENABLE KEYS */;
UNLOCK TABLES;

--
-- Table structure for table `customer_details`
--

DROP TABLE IF EXISTS `customer_details`;
/*!40101 SET @saved_cs_client     = @@character_set_client */;
/*!50503 SET character_set_client = utf8mb4 */;
CREATE TABLE `customer_details` (
  `customer_id` int NOT NULL AUTO_INCREMENT,
  `flat_id` int DEFAULT NULL,
  `customer_name` varchar(100) NOT NULL,
  `flat_no` varchar(10) NOT NULL,
  `customer_phone` varchar(20) DEFAULT NULL,
  PRIMARY KEY (`customer_id`),
  KEY `flat_id` (`flat_id`),
  CONSTRAINT `customer_details_ibfk_1` FOREIGN KEY (`flat_id`) REFERENCES `flat_details` (`flat_id`)
) ENGINE=InnoDB AUTO_INCREMENT=12 DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_0900_ai_ci;
/*!40101 SET character_set_client = @saved_cs_client */;

--
-- Dumping data for table `customer_details`
--

LOCK TABLES `customer_details` WRITE;
/*!40000 ALTER TABLE `customer_details` DISABLE KEYS */;
INSERT INTO `customer_details` VALUES (9,9,'Kannan','12','9746598447'),(10,9,'Midhun','13','9846548447'),(11,10,'Karthik R','18A','9846548447');
/*!40000 ALTER TABLE `customer_details` ENABLE KEYS */;
UNLOCK TABLES;

--
-- Table structure for table `flat_details`
--

DROP TABLE IF EXISTS `flat_details`;
/*!40101 SET @saved_cs_client     = @@character_set_client */;
/*!50503 SET character_set_client = utf8mb4 */;
CREATE TABLE `flat_details` (
  `flat_id` int NOT NULL AUTO_INCREMENT,
  `flat_name` varchar(45) DEFAULT NULL,
  `flat_address` text,
  PRIMARY KEY (`flat_id`)
) ENGINE=InnoDB AUTO_INCREMENT=11 DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_0900_ai_ci;
/*!40101 SET character_set_client = @saved_cs_client */;

--
-- Dumping data for table `flat_details`
--

LOCK TABLES `flat_details` WRITE;
/*!40000 ALTER TABLE `flat_details` DISABLE KEYS */;
INSERT INTO `flat_details` VALUES (9,'xyz','kollam'),(10,'Rose Building','303, Rose Building, Orchid Apartments');
/*!40000 ALTER TABLE `flat_details` ENABLE KEYS */;
UNLOCK TABLES;

--
-- Table structure for table `login`
--

DROP TABLE IF EXISTS `login`;
/*!40101 SET @saved_cs_client     = @@character_set_client */;
/*!50503 SET character_set_client = utf8mb4 */;
CREATE TABLE `login` (
  `user_id` int NOT NULL AUTO_INCREMENT,
  `user_name` varchar(45) DEFAULT NULL,
  `user_password` varchar(45) DEFAULT NULL,
  `user_role` varchar(45) DEFAULT NULL,
  PRIMARY KEY (`user_id`)
) ENGINE=InnoDB AUTO_INCREMENT=7 DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_0900_ai_ci;
/*!40101 SET character_set_client = @saved_cs_client */;

--
-- Dumping data for table `login`
--

LOCK TABLES `login` WRITE;
/*!40000 ALTER TABLE `login` DISABLE KEYS */;
INSERT INTO `login` VALUES (1,'Abhi','abhi@123','admin'),(2,'vishnu','vishnu@12','staff');
/*!40000 ALTER TABLE `login` ENABLE KEYS */;
UNLOCK TABLES;

--
-- Table structure for table `payment_details`
--

DROP TABLE IF EXISTS `payment_details`;
/*!40101 SET @saved_cs_client     = @@character_set_client */;
/*!50503 SET character_set_client = utf8mb4 */;
CREATE TABLE `payment_details` (
  `payment_id` int NOT NULL AUTO_INCREMENT,
  `car_wash_id` int DEFAULT NULL,
  `amount` decimal(10,2) NOT NULL,
  `payment_date` date NOT NULL,
  `payment_mode` enum('cash','upi','card') DEFAULT NULL,
  `payment_status` enum('paid','unpaid') DEFAULT 'paid',
  PRIMARY KEY (`payment_id`),
  KEY `car_wash_id` (`car_wash_id`),
  CONSTRAINT `payment_details_ibfk_1` FOREIGN KEY (`car_wash_id`) REFERENCES `car_wash_details` (`car_wash_id`)
) ENGINE=InnoDB AUTO_INCREMENT=3 DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_0900_ai_ci;
/*!40101 SET character_set_client = @saved_cs_client */;

--
-- Dumping data for table `payment_details`
--

LOCK TABLES `payment_details` WRITE;
/*!40000 ALTER TABLE `payment_details` DISABLE KEYS */;
INSERT INTO `payment_details` VALUES (1,1,1001.00,'2025-11-16','upi','paid');
/*!40000 ALTER TABLE `payment_details` ENABLE KEYS */;
UNLOCK TABLES;

--
-- Table structure for table `staff`
--

DROP TABLE IF EXISTS `staff`;
/*!40101 SET @saved_cs_client     = @@character_set_client */;
/*!50503 SET character_set_client = utf8mb4 */;
CREATE TABLE `staff` (
  `staff_id` int NOT NULL AUTO_INCREMENT,
  `user_id` int DEFAULT NULL,
  `full_name` varchar(100) NOT NULL,
  `address` text,
  `phone_no` varchar(20) DEFAULT NULL,
  `dob` date DEFAULT NULL,
  `aadhar` varchar(20) DEFAULT NULL,
  PRIMARY KEY (`staff_id`),
  KEY `user_id` (`user_id`),
  CONSTRAINT `staff_ibfk_1` FOREIGN KEY (`user_id`) REFERENCES `login` (`user_id`)
) ENGINE=InnoDB AUTO_INCREMENT=9 DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_0900_ai_ci;
/*!40101 SET character_set_client = @saved_cs_client */;

--
-- Dumping data for table `staff`
--

LOCK TABLES `staff` WRITE;
/*!40000 ALTER TABLE `staff` DISABLE KEYS */;
INSERT INTO `staff` VALUES (8,2,'vishnu','Alappuzha','9746598447','2025-11-04','182828282122');
/*!40000 ALTER TABLE `staff` ENABLE KEYS */;
UNLOCK TABLES;

--
-- Table structure for table `staff_monthly_salary_details`
--

DROP TABLE IF EXISTS `staff_monthly_salary_details`;
/*!40101 SET @saved_cs_client     = @@character_set_client */;
/*!50503 SET character_set_client = utf8mb4 */;
CREATE TABLE `staff_monthly_salary_details` (
  `monthly_salary_id` int NOT NULL AUTO_INCREMENT,
  `staff_id` int DEFAULT NULL,
  `salary_month` date DEFAULT NULL,
  `salary` decimal(10,2) DEFAULT NULL,
  PRIMARY KEY (`monthly_salary_id`),
  KEY `staff_id` (`staff_id`),
  CONSTRAINT `staff_monthly_salary_details_ibfk_1` FOREIGN KEY (`staff_id`) REFERENCES `staff` (`staff_id`)
) ENGINE=InnoDB AUTO_INCREMENT=3 DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_0900_ai_ci;
/*!40101 SET character_set_client = @saved_cs_client */;

--
-- Dumping data for table `staff_monthly_salary_details`
--

LOCK TABLES `staff_monthly_salary_details` WRITE;
/*!40000 ALTER TABLE `staff_monthly_salary_details` DISABLE KEYS */;
INSERT INTO `staff_monthly_salary_details` VALUES (1,8,'2025-11-11',30000.00);
/*!40000 ALTER TABLE `staff_monthly_salary_details` ENABLE KEYS */;
UNLOCK TABLES;

--
-- Table structure for table `staff_salary_details`
--

DROP TABLE IF EXISTS `staff_salary_details`;
/*!40101 SET @saved_cs_client     = @@character_set_client */;
/*!50503 SET character_set_client = utf8mb4 */;
CREATE TABLE `staff_salary_details` (
  `salary_id` int NOT NULL AUTO_INCREMENT,
  `staff_id` int DEFAULT NULL,
  `basic_salary` decimal(10,2) DEFAULT NULL,
  PRIMARY KEY (`salary_id`),
  KEY `staff_id` (`staff_id`),
  CONSTRAINT `staff_salary_details_ibfk_1` FOREIGN KEY (`staff_id`) REFERENCES `staff` (`staff_id`)
) ENGINE=InnoDB AUTO_INCREMENT=3 DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_0900_ai_ci;
/*!40101 SET character_set_client = @saved_cs_client */;

--
-- Dumping data for table `staff_salary_details`
--

LOCK TABLES `staff_salary_details` WRITE;
/*!40000 ALTER TABLE `staff_salary_details` DISABLE KEYS */;
INSERT INTO `staff_salary_details` VALUES (1,8,15000.00);
/*!40000 ALTER TABLE `staff_salary_details` ENABLE KEYS */;
UNLOCK TABLES;

--
-- Table structure for table `vehicle_details`
--

DROP TABLE IF EXISTS `vehicle_details`;
/*!40101 SET @saved_cs_client     = @@character_set_client */;
/*!50503 SET character_set_client = utf8mb4 */;
CREATE TABLE `vehicle_details` (
  `vehicle_id` int NOT NULL AUTO_INCREMENT,
  `customer_id` int NOT NULL,
  `vehicle_type` enum('car','bike','other') NOT NULL,
  `vehicle_no` varchar(20) NOT NULL,
  PRIMARY KEY (`vehicle_id`),
  UNIQUE KEY `vehicle_no` (`vehicle_no`),
  KEY `customer_id` (`customer_id`),
  CONSTRAINT `vehicle_details_ibfk_1` FOREIGN KEY (`customer_id`) REFERENCES `customer_details` (`customer_id`) ON DELETE CASCADE
) ENGINE=InnoDB AUTO_INCREMENT=5 DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_0900_ai_ci;
/*!40101 SET character_set_client = @saved_cs_client */;

--
-- Dumping data for table `vehicle_details`
--

LOCK TABLES `vehicle_details` WRITE;
/*!40000 ALTER TABLE `vehicle_details` DISABLE KEYS */;
INSERT INTO `vehicle_details` VALUES (1,9,'car','KL03B4533'),(3,9,'bike','KL56A2345'),(4,10,'bike','KL56A2347');
/*!40000 ALTER TABLE `vehicle_details` ENABLE KEYS */;
UNLOCK TABLES;
/*!40103 SET TIME_ZONE=@OLD_TIME_ZONE */;

/*!40101 SET SQL_MODE=@OLD_SQL_MODE */;
/*!40014 SET FOREIGN_KEY_CHECKS=@OLD_FOREIGN_KEY_CHECKS */;
/*!40014 SET UNIQUE_CHECKS=@OLD_UNIQUE_CHECKS */;
/*!40101 SET CHARACTER_SET_CLIENT=@OLD_CHARACTER_SET_CLIENT */;
/*!40101 SET CHARACTER_SET_RESULTS=@OLD_CHARACTER_SET_RESULTS */;
/*!40101 SET COLLATION_CONNECTION=@OLD_COLLATION_CONNECTION */;
/*!40111 SET SQL_NOTES=@OLD_SQL_NOTES */;

-- Dump completed on 2025-11-17 19:19:45
