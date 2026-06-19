-- MySQL dump 10.13  Distrib 8.0.45, for Win64 (x86_64)
--
-- Host: localhost    Database: lancamento
-- ------------------------------------------------------
-- Server version	8.0.45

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
-- Table structure for table `lancamento`
--

DROP TABLE IF EXISTS `lancamento`;
/*!40101 SET @saved_cs_client     = @@character_set_client */;
/*!50503 SET character_set_client = utf8mb4 */;
CREATE TABLE `lancamento` (
  `id` int NOT NULL AUTO_INCREMENT,
  `data` date DEFAULT NULL,
  `descricao` text,
  `valor` double DEFAULT NULL,
  `formaPagamento` enum('DINHEIRO','PIX','CARTAO','OUTRO') DEFAULT 'OUTRO',
  `quantidadeParcelas` int DEFAULT '1',
  `vencimento` date DEFAULT NULL,
  `debitado` tinyint(1) DEFAULT NULL,
  `tipoid` int DEFAULT NULL,
  PRIMARY KEY (`id`),
  KEY `fktipo` (`tipoid`),
  CONSTRAINT `fktipo` FOREIGN KEY (`tipoid`) REFERENCES `tipomovimento` (`id`)
) ENGINE=InnoDB AUTO_INCREMENT=15 DEFAULT CHARSET=utf8mb3;
/*!40101 SET character_set_client = @saved_cs_client */;

--
-- Dumping data for table `lancamento`
--

LOCK TABLES `lancamento` WRITE;
/*!40000 ALTER TABLE `lancamento` DISABLE KEYS */;
INSERT INTO `lancamento` VALUES (1,'2025-04-05','Plano de saúde abril',320,'CARTAO',1,'2025-04-10',1,1),(2,'2025-04-08','Corte e escova',85,'PIX',1,'2025-04-08',1,2),(3,'2025-04-10','Conta de luz abril',210.5,'PIX',1,'2025-04-15',1,3),(4,'2025-04-12','Gás de cozinha abril',110,'DINHEIRO',1,'2025-04-12',1,4),(5,'2025-04-15','Fatura celular abril',89.9,'CARTAO',1,'2025-04-20',0,5),(6,'2025-04-18','Conta de água abril',75.3,'PIX',1,'2025-04-25',1,6),(7,'2025-05-05','Plano de saúde maio',320,'CARTAO',1,'2025-05-10',1,1),(8,'2025-05-07','Corte e escova',85,'DINHEIRO',1,'2025-05-07',1,2),(9,'2025-05-10','Conta de luz maio',198.7,'PIX',1,'2025-05-15',0,3),(10,'2025-05-12','Gás de cozinha maio',110,'DINHEIRO',1,'2025-05-12',1,4),(11,'2025-05-14','Fatura celular maio',89.9,'CARTAO',1,'2025-05-20',0,5),(12,'2025-05-18','Conta de água maio',68.4,'PIX',1,'2025-05-25',0,6),(13,'2025-05-20','Plano de saúde parcelado',960,'CARTAO',3,'2025-06-10',0,1),(14,'2025-05-22','Manutenção celular',150,'PIX',1,'2025-05-22',1,5);
/*!40000 ALTER TABLE `lancamento` ENABLE KEYS */;
UNLOCK TABLES;

--
-- Table structure for table `tipomovimento`
--

DROP TABLE IF EXISTS `tipomovimento`;
/*!40101 SET @saved_cs_client     = @@character_set_client */;
/*!50503 SET character_set_client = utf8mb4 */;
CREATE TABLE `tipomovimento` (
  `id` int NOT NULL AUTO_INCREMENT,
  `descricao` text,
  PRIMARY KEY (`id`)
) ENGINE=InnoDB AUTO_INCREMENT=13 DEFAULT CHARSET=utf8mb3;
/*!40101 SET character_set_client = @saved_cs_client */;

--
-- Dumping data for table `tipomovimento`
--

LOCK TABLES `tipomovimento` WRITE;
/*!40000 ALTER TABLE `tipomovimento` DISABLE KEYS */;
INSERT INTO `tipomovimento` VALUES (1,'Plano de saúde'),(2,'Salão'),(3,'Energia elétrica'),(4,'Gás de cozinha'),(5,'Celular'),(6,'Companhia de água'),(7,'Plano de saúde'),(8,'Salão'),(9,'Energia elétrica'),(10,'Gás de cozinha'),(11,'Celular'),(12,'Companhia de água');
/*!40000 ALTER TABLE `tipomovimento` ENABLE KEYS */;
UNLOCK TABLES;
/*!40103 SET TIME_ZONE=@OLD_TIME_ZONE */;

/*!40101 SET SQL_MODE=@OLD_SQL_MODE */;
/*!40014 SET FOREIGN_KEY_CHECKS=@OLD_FOREIGN_KEY_CHECKS */;
/*!40014 SET UNIQUE_CHECKS=@OLD_UNIQUE_CHECKS */;
/*!40101 SET CHARACTER_SET_CLIENT=@OLD_CHARACTER_SET_CLIENT */;
/*!40101 SET CHARACTER_SET_RESULTS=@OLD_CHARACTER_SET_RESULTS */;
/*!40101 SET COLLATION_CONNECTION=@OLD_COLLATION_CONNECTION */;
/*!40111 SET SQL_NOTES=@OLD_SQL_NOTES */;

-- Dump completed on 2026-06-19 12:49:24
