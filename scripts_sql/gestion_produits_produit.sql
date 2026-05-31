-- MySQL dump 10.13  Distrib 8.0.44, for Win64 (x86_64)
--
-- Host: 127.0.0.1    Database: gestion_produits
-- ------------------------------------------------------
-- Server version	8.0.44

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
-- Table structure for table `produit`
--

DROP TABLE IF EXISTS `produit`;
/*!40101 SET @saved_cs_client     = @@character_set_client */;
/*!50503 SET character_set_client = utf8mb4 */;
CREATE TABLE `produit` (
  `id` int NOT NULL AUTO_INCREMENT,
  `code` varchar(50) NOT NULL,
  `libelle` varchar(100) NOT NULL,
  `type` varchar(50) NOT NULL,
  `quantite_stock` int NOT NULL,
  `disponibilite` tinyint(1) NOT NULL,
  PRIMARY KEY (`id`),
  UNIQUE KEY `code` (`code`)
) ENGINE=InnoDB AUTO_INCREMENT=36 DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_0900_ai_ci;
/*!40101 SET character_set_client = @saved_cs_client */;

--
-- Dumping data for table `produit`
--

LOCK TABLES `produit` WRITE;
/*!40000 ALTER TABLE `produit` DISABLE KEYS */;
INSERT INTO `produit` VALUES (1,'H001','Oversized tee noir heavy cotton','Homme',34,1),(2,'H002','Carhartt hoodie beige','Homme',12,1),(3,'H003','Nike Air Max T-shirt logo','Homme',23,1),(4,'H004','Lefties pantalon cargo noir','Homme',8,1),(5,'H005','Veste The North Face bleu','Homme',2,1),(6,'H006','Jean slim Levis 511','Homme',18,1),(7,'H007','Champion sweater bleu marine','Homme',9,1),(8,'H008','Adidas jogger 3 stripes','Homme',21,1),(9,'H009','Vans old skool noir/blanc','Homme',14,1),(10,'H010','Casquette New Era Yankees','Homme',27,1),(11,'H011','Celio jogger gris','Homme',6,1),(12,'H012','Perfecto cuir noir','Homme',0,0),(13,'F001','Uniqlo boxy crop top blanc','Femme',42,1),(14,'F002','Robe Zara satin rose poudré','Femme',0,0),(15,'F003','Jean mom fit Levis 501','Femme',15,1),(16,'F004','Blazer oversized beige','Femme',1,1),(17,'F005','New Balance 327 vert','Femme',11,1),(18,'F006','Jupe plissée cuire marron','Femme',8,1),(19,'F007','Pull à grosses côtes blanc','Femme',19,1),(20,'F008','Sac besace en cuir noir','Femme',13,0),(21,'F009','Salomon XT-6 beige','Femme',6,1),(22,'F010','Veste carhartt Detroit vintage','Femme',2,1),(23,'F011','Brassière sport Nike Swoosh','Femme',28,1),(24,'F012','Legging Gymshark training noir','Femme',31,1),(25,'E001','T-shirt Stranger Things Demogorgon','Enfant',22,1),(26,'E002','Sweat Disney Mickey noir','Enfant',16,1),(27,'E003','Jean élastique Decathlon','Enfant',14,1),(28,'E004','Basket Lelli Kelly rose pailleté','Enfant',9,1),(29,'E005','Veste Patagonia Soy Luna','Enfant',0,0),(30,'E006','Pyjama One Piece Luffy','Enfant',18,1),(31,'E007','Casquette DC Shoes','Enfant',25,1),(32,'E008','T-shirt Naruto Sharingan','Enfant',20,1);
/*!40000 ALTER TABLE `produit` ENABLE KEYS */;
UNLOCK TABLES;
/*!40103 SET TIME_ZONE=@OLD_TIME_ZONE */;

/*!40101 SET SQL_MODE=@OLD_SQL_MODE */;
/*!40014 SET FOREIGN_KEY_CHECKS=@OLD_FOREIGN_KEY_CHECKS */;
/*!40014 SET UNIQUE_CHECKS=@OLD_UNIQUE_CHECKS */;
/*!40101 SET CHARACTER_SET_CLIENT=@OLD_CHARACTER_SET_CLIENT */;
/*!40101 SET CHARACTER_SET_RESULTS=@OLD_CHARACTER_SET_RESULTS */;
/*!40101 SET COLLATION_CONNECTION=@OLD_COLLATION_CONNECTION */;
/*!40111 SET SQL_NOTES=@OLD_SQL_NOTES */;

-- Dump completed on 2026-05-31 22:12:42
