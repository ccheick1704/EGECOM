-- MySQL dump 10.13  Distrib 5.6.23, for Win32 (x86)
--
-- Host: localhost    Database: egecom_db
-- ------------------------------------------------------
-- Server version	5.6.23-log

/*!40101 SET @OLD_CHARACTER_SET_CLIENT=@@CHARACTER_SET_CLIENT */;
/*!40101 SET @OLD_CHARACTER_SET_RESULTS=@@CHARACTER_SET_RESULTS */;
/*!40101 SET @OLD_COLLATION_CONNECTION=@@COLLATION_CONNECTION */;
/*!40101 SET NAMES utf8mb4 */;
/*!40103 SET @OLD_TIME_ZONE=@@TIME_ZONE */;
/*!40103 SET TIME_ZONE='+00:00' */;
/*!40014 SET @OLD_UNIQUE_CHECKS=@@UNIQUE_CHECKS, UNIQUE_CHECKS=0 */;
/*!40014 SET @OLD_FOREIGN_KEY_CHECKS=@@FOREIGN_KEY_CHECKS, FOREIGN_KEY_CHECKS=0 */;
/*!40101 SET @OLD_SQL_MODE=@@SQL_MODE, SQL_MODE='NO_AUTO_VALUE_ON_ZERO' */;
/*!40111 SET @OLD_SQL_NOTES=@@SQL_NOTES, SQL_NOTES=0 */;

--
-- Table structure for table `achats`
--

DROP TABLE IF EXISTS `achats`;
/*!40101 SET @saved_cs_client     = @@character_set_client */;
/*!40101 SET character_set_client = utf8 */;
CREATE TABLE `achats` (
  `id_achat` int(11) NOT NULL AUTO_INCREMENT,
  `date_achat` datetime NOT NULL,
  `montant_total` decimal(38,2) NOT NULL,
  `id_fournisseur` int(11) NOT NULL,
  PRIMARY KEY (`id_achat`),
  KEY `id_fournisseur` (`id_fournisseur`),
  CONSTRAINT `achats_ibfk_1` FOREIGN KEY (`id_fournisseur`) REFERENCES `fournisseurs` (`id_fournisseur`)
) ENGINE=InnoDB AUTO_INCREMENT=14 DEFAULT CHARSET=utf8;
/*!40101 SET character_set_client = @saved_cs_client */;

--
-- Dumping data for table `achats`
--

LOCK TABLES `achats` WRITE;
/*!40000 ALTER TABLE `achats` DISABLE KEYS */;
INSERT INTO `achats` VALUES (8,'2026-12-02 13:08:49',7500000.00,6),(9,'2026-12-02 13:09:47',2200000.00,5),(11,'2026-12-02 13:12:21',1000000.00,5),(12,'2026-12-02 13:13:32',30000.00,7),(13,'2026-12-15 11:08:59',50000.00,8);
/*!40000 ALTER TABLE `achats` ENABLE KEYS */;
UNLOCK TABLES;

--
-- Table structure for table `categories_depenses`
--

DROP TABLE IF EXISTS `categories_depenses`;
/*!40101 SET @saved_cs_client     = @@character_set_client */;
/*!40101 SET character_set_client = utf8 */;
CREATE TABLE `categories_depenses` (
  `id_categorie` int(11) NOT NULL AUTO_INCREMENT,
  `libelle` varchar(100) NOT NULL,
  PRIMARY KEY (`id_categorie`)
) ENGINE=InnoDB DEFAULT CHARSET=utf8;
/*!40101 SET character_set_client = @saved_cs_client */;

--
-- Dumping data for table `categories_depenses`
--

LOCK TABLES `categories_depenses` WRITE;
/*!40000 ALTER TABLE `categories_depenses` DISABLE KEYS */;
/*!40000 ALTER TABLE `categories_depenses` ENABLE KEYS */;
UNLOCK TABLES;

--
-- Table structure for table `clients`
--

DROP TABLE IF EXISTS `clients`;
/*!40101 SET @saved_cs_client     = @@character_set_client */;
/*!40101 SET character_set_client = utf8 */;
CREATE TABLE `clients` (
  `id_client` int(11) NOT NULL AUTO_INCREMENT,
  `nom` varchar(100) NOT NULL,
  `prenom` varchar(100) DEFAULT NULL,
  `telephone` varchar(20) DEFAULT NULL,
  `adresse` varchar(255) DEFAULT NULL,
  PRIMARY KEY (`id_client`)
) ENGINE=InnoDB AUTO_INCREMENT=14 DEFAULT CHARSET=utf8;
/*!40101 SET character_set_client = @saved_cs_client */;

--
-- Dumping data for table `clients`
--

LOCK TABLES `clients` WRITE;
/*!40000 ALTER TABLE `clients` DISABLE KEYS */;
INSERT INTO `clients` VALUES (2,'BARRY','ALI','89766544','KATI'),(5,'DABO','MARIAM','54567766','KOULIKORO'),(8,'ONGOIBA','Souleymane','79378471','Bamako'),(9,'KOITA','KARIME','56765655','KATI'),(12,'ONGOIBA','Souleymane','79378471','KalabanCoro'),(13,'EDM','SA','70707070','FADJIDUILA');
/*!40000 ALTER TABLE `clients` ENABLE KEYS */;
UNLOCK TABLES;

--
-- Table structure for table `conges`
--

DROP TABLE IF EXISTS `conges`;
/*!40101 SET @saved_cs_client     = @@character_set_client */;
/*!40101 SET character_set_client = utf8 */;
CREATE TABLE `conges` (
  `id_conge` int(11) NOT NULL AUTO_INCREMENT,
  `date_debut` date NOT NULL,
  `date_fin` date NOT NULL,
  `type_conge` varchar(50) NOT NULL,
  `statut` enum('EN_ATTENTE','APPROUVE','REFUSE') DEFAULT 'EN_ATTENTE',
  `id_employe` int(11) NOT NULL,
  PRIMARY KEY (`id_conge`),
  KEY `id_employe` (`id_employe`),
  CONSTRAINT `conges_ibfk_1` FOREIGN KEY (`id_employe`) REFERENCES `employes` (`id_employe`)
) ENGINE=InnoDB DEFAULT CHARSET=utf8;
/*!40101 SET character_set_client = @saved_cs_client */;

--
-- Dumping data for table `conges`
--

LOCK TABLES `conges` WRITE;
/*!40000 ALTER TABLE `conges` DISABLE KEYS */;
/*!40000 ALTER TABLE `conges` ENABLE KEYS */;
UNLOCK TABLES;

--
-- Table structure for table `depenses`
--

DROP TABLE IF EXISTS `depenses`;
/*!40101 SET @saved_cs_client     = @@character_set_client */;
/*!40101 SET character_set_client = utf8 */;
CREATE TABLE `depenses` (
  `id_depense` int(11) NOT NULL AUTO_INCREMENT,
  `date_depense` datetime NOT NULL,
  `montant` decimal(10,2) NOT NULL,
  `description` varchar(255) DEFAULT NULL,
  `id_site` int(11) NOT NULL,
  `id_categorie` int(11) NOT NULL,
  PRIMARY KEY (`id_depense`),
  KEY `id_site` (`id_site`),
  KEY `id_categorie` (`id_categorie`),
  CONSTRAINT `depenses_ibfk_1` FOREIGN KEY (`id_site`) REFERENCES `sites` (`id_site`),
  CONSTRAINT `depenses_ibfk_2` FOREIGN KEY (`id_categorie`) REFERENCES `categories_depenses` (`id_categorie`)
) ENGINE=InnoDB DEFAULT CHARSET=utf8;
/*!40101 SET character_set_client = @saved_cs_client */;

--
-- Dumping data for table `depenses`
--

LOCK TABLES `depenses` WRITE;
/*!40000 ALTER TABLE `depenses` DISABLE KEYS */;
/*!40000 ALTER TABLE `depenses` ENABLE KEYS */;
UNLOCK TABLES;

--
-- Table structure for table `details_achats`
--

DROP TABLE IF EXISTS `details_achats`;
/*!40101 SET @saved_cs_client     = @@character_set_client */;
/*!40101 SET character_set_client = utf8 */;
CREATE TABLE `details_achats` (
  `id_detail_achat` int(11) NOT NULL AUTO_INCREMENT,
  `quantite` decimal(38,2) NOT NULL,
  `prix_unitaire` decimal(38,2) NOT NULL,
  `id_achat` int(11) NOT NULL,
  `id_matiere` int(11) NOT NULL,
  PRIMARY KEY (`id_detail_achat`),
  KEY `id_achat` (`id_achat`),
  KEY `id_matiere` (`id_matiere`),
  CONSTRAINT `details_achats_ibfk_1` FOREIGN KEY (`id_achat`) REFERENCES `achats` (`id_achat`),
  CONSTRAINT `details_achats_ibfk_2` FOREIGN KEY (`id_matiere`) REFERENCES `matieres_premieres` (`id_matiere`)
) ENGINE=InnoDB AUTO_INCREMENT=14 DEFAULT CHARSET=utf8;
/*!40101 SET character_set_client = @saved_cs_client */;

--
-- Dumping data for table `details_achats`
--

LOCK TABLES `details_achats` WRITE;
/*!40000 ALTER TABLE `details_achats` DISABLE KEYS */;
INSERT INTO `details_achats` VALUES (8,1500.00,5000.00,8,3),(9,220.00,10000.00,9,4),(11,100.00,10000.00,11,4),(12,3000.00,10.00,12,6),(13,10.00,5000.00,13,3);
/*!40000 ALTER TABLE `details_achats` ENABLE KEYS */;
UNLOCK TABLES;

--
-- Table structure for table `details_ventes`
--

DROP TABLE IF EXISTS `details_ventes`;
/*!40101 SET @saved_cs_client     = @@character_set_client */;
/*!40101 SET character_set_client = utf8 */;
CREATE TABLE `details_ventes` (
  `id_detail_vente` int(11) NOT NULL AUTO_INCREMENT,
  `prix_unitaire` decimal(38,2) NOT NULL,
  `id_vente` int(11) NOT NULL,
  `id_poteau` int(11) NOT NULL,
  PRIMARY KEY (`id_detail_vente`),
  UNIQUE KEY `id_poteau` (`id_poteau`),
  KEY `id_vente` (`id_vente`),
  CONSTRAINT `details_ventes_ibfk_1` FOREIGN KEY (`id_vente`) REFERENCES `ventes` (`id_vente`),
  CONSTRAINT `details_ventes_ibfk_2` FOREIGN KEY (`id_poteau`) REFERENCES `poteaux` (`id_poteau`)
) ENGINE=InnoDB DEFAULT CHARSET=utf8;
/*!40101 SET character_set_client = @saved_cs_client */;

--
-- Dumping data for table `details_ventes`
--

LOCK TABLES `details_ventes` WRITE;
/*!40000 ALTER TABLE `details_ventes` DISABLE KEYS */;
/*!40000 ALTER TABLE `details_ventes` ENABLE KEYS */;
UNLOCK TABLES;

--
-- Table structure for table `ecritures_comptables`
--

DROP TABLE IF EXISTS `ecritures_comptables`;
/*!40101 SET @saved_cs_client     = @@character_set_client */;
/*!40101 SET character_set_client = utf8 */;
CREATE TABLE `ecritures_comptables` (
  `id_ecriture` int(11) NOT NULL AUTO_INCREMENT,
  `date_ecriture` date NOT NULL,
  `piece_comptable` varchar(50) NOT NULL,
  `libelle` varchar(255) NOT NULL,
  `debit` decimal(15,2) DEFAULT '0.00',
  `credit` decimal(15,2) DEFAULT '0.00',
  `id_journal` int(11) NOT NULL,
  `id_compte` int(11) NOT NULL,
  PRIMARY KEY (`id_ecriture`),
  KEY `id_journal` (`id_journal`),
  KEY `id_compte` (`id_compte`),
  CONSTRAINT `ecritures_comptables_ibfk_1` FOREIGN KEY (`id_journal`) REFERENCES `journaux` (`id_journal`),
  CONSTRAINT `ecritures_comptables_ibfk_2` FOREIGN KEY (`id_compte`) REFERENCES `plan_comptable` (`id_compte`)
) ENGINE=InnoDB DEFAULT CHARSET=utf8;
/*!40101 SET character_set_client = @saved_cs_client */;

--
-- Dumping data for table `ecritures_comptables`
--

LOCK TABLES `ecritures_comptables` WRITE;
/*!40000 ALTER TABLE `ecritures_comptables` DISABLE KEYS */;
/*!40000 ALTER TABLE `ecritures_comptables` ENABLE KEYS */;
UNLOCK TABLES;

--
-- Table structure for table `employes`
--

DROP TABLE IF EXISTS `employes`;
/*!40101 SET @saved_cs_client     = @@character_set_client */;
/*!40101 SET character_set_client = utf8 */;
CREATE TABLE `employes` (
  `id_employe` int(11) NOT NULL AUTO_INCREMENT,
  `nom` varchar(50) NOT NULL,
  `prenom` varchar(50) NOT NULL,
  `telephone` varchar(20) DEFAULT NULL,
  `date_embauche` date NOT NULL,
  `id_site` int(11) NOT NULL,
  `id_poste` int(11) NOT NULL,
  PRIMARY KEY (`id_employe`),
  KEY `id_site` (`id_site`),
  KEY `id_poste` (`id_poste`),
  CONSTRAINT `employes_ibfk_1` FOREIGN KEY (`id_site`) REFERENCES `sites` (`id_site`),
  CONSTRAINT `employes_ibfk_2` FOREIGN KEY (`id_poste`) REFERENCES `postes` (`id_poste`)
) ENGINE=InnoDB AUTO_INCREMENT=2 DEFAULT CHARSET=utf8;
/*!40101 SET character_set_client = @saved_cs_client */;

--
-- Dumping data for table `employes`
--

LOCK TABLES `employes` WRITE;
/*!40000 ALTER TABLE `employes` DISABLE KEYS */;
INSERT INTO `employes` VALUES (1,'ONGOIBA','Souleymane','79378471','2026-12-01',7,6);
/*!40000 ALTER TABLE `employes` ENABLE KEYS */;
UNLOCK TABLES;

--
-- Table structure for table `factures`
--

DROP TABLE IF EXISTS `factures`;
/*!40101 SET @saved_cs_client     = @@character_set_client */;
/*!40101 SET character_set_client = utf8 */;
CREATE TABLE `factures` (
  `id_facture` int(11) NOT NULL AUTO_INCREMENT,
  `date_facture` datetime NOT NULL,
  `statut_paiement` enum('IMPAYE','PARTIEL','PAYE') DEFAULT 'IMPAYE',
  `id_vente` int(11) NOT NULL,
  PRIMARY KEY (`id_facture`),
  UNIQUE KEY `id_vente` (`id_vente`),
  CONSTRAINT `factures_ibfk_1` FOREIGN KEY (`id_vente`) REFERENCES `ventes` (`id_vente`)
) ENGINE=InnoDB DEFAULT CHARSET=utf8;
/*!40101 SET character_set_client = @saved_cs_client */;

--
-- Dumping data for table `factures`
--

LOCK TABLES `factures` WRITE;
/*!40000 ALTER TABLE `factures` DISABLE KEYS */;
/*!40000 ALTER TABLE `factures` ENABLE KEYS */;
UNLOCK TABLES;

--
-- Table structure for table `fournisseurs`
--

DROP TABLE IF EXISTS `fournisseurs`;
/*!40101 SET @saved_cs_client     = @@character_set_client */;
/*!40101 SET character_set_client = utf8 */;
CREATE TABLE `fournisseurs` (
  `id_fournisseur` int(11) NOT NULL AUTO_INCREMENT,
  `nom` varchar(100) NOT NULL,
  `prenom` varchar(255) DEFAULT NULL,
  `contact` varchar(255) DEFAULT NULL,
  PRIMARY KEY (`id_fournisseur`)
) ENGINE=InnoDB AUTO_INCREMENT=9 DEFAULT CHARSET=utf8;
/*!40101 SET character_set_client = @saved_cs_client */;

--
-- Dumping data for table `fournisseurs`
--

LOCK TABLES `fournisseurs` WRITE;
/*!40000 ALTER TABLE `fournisseurs` DISABLE KEYS */;
INSERT INTO `fournisseurs` VALUES (5,'FER','MALI','223786544433'),(6,'CMM','SA','65776655545'),(7,'FRI','DABO','6765554554'),(8,'ONG','DISTRI','65578765');
/*!40000 ALTER TABLE `fournisseurs` ENABLE KEYS */;
UNLOCK TABLES;

--
-- Table structure for table `journaux`
--

DROP TABLE IF EXISTS `journaux`;
/*!40101 SET @saved_cs_client     = @@character_set_client */;
/*!40101 SET character_set_client = utf8 */;
CREATE TABLE `journaux` (
  `id_journal` int(11) NOT NULL AUTO_INCREMENT,
  `code` varchar(10) NOT NULL,
  `libelle` varchar(100) NOT NULL,
  PRIMARY KEY (`id_journal`),
  UNIQUE KEY `code` (`code`)
) ENGINE=InnoDB DEFAULT CHARSET=utf8;
/*!40101 SET character_set_client = @saved_cs_client */;

--
-- Dumping data for table `journaux`
--

LOCK TABLES `journaux` WRITE;
/*!40000 ALTER TABLE `journaux` DISABLE KEYS */;
/*!40000 ALTER TABLE `journaux` ENABLE KEYS */;
UNLOCK TABLES;

--
-- Table structure for table `matieres_premieres`
--

DROP TABLE IF EXISTS `matieres_premieres`;
/*!40101 SET @saved_cs_client     = @@character_set_client */;
/*!40101 SET character_set_client = utf8 */;
CREATE TABLE `matieres_premieres` (
  `id_matiere` int(11) NOT NULL AUTO_INCREMENT,
  `designation` varchar(100) NOT NULL,
  `unite` varchar(20) NOT NULL,
  `stock_actuel` decimal(38,2) DEFAULT NULL,
  PRIMARY KEY (`id_matiere`)
) ENGINE=InnoDB AUTO_INCREMENT=9 DEFAULT CHARSET=utf8;
/*!40101 SET character_set_client = @saved_cs_client */;

--
-- Dumping data for table `matieres_premieres`
--

LOCK TABLES `matieres_premieres` WRITE;
/*!40000 ALTER TABLE `matieres_premieres` DISABLE KEYS */;
INSERT INTO `matieres_premieres` VALUES (3,'Ciment','Sacs',2510.00),(4,'Fer 20','Barre',520.00),(5,'GRAVIER','KG',15000.00),(6,'SABLE','KG',43000.00),(7,'FIL DE FER','ROULO',200.00),(8,'HUILE DE DEROULAGE','LITRE',150.00);
/*!40000 ALTER TABLE `matieres_premieres` ENABLE KEYS */;
UNLOCK TABLES;

--
-- Table structure for table `paies`
--

DROP TABLE IF EXISTS `paies`;
/*!40101 SET @saved_cs_client     = @@character_set_client */;
/*!40101 SET character_set_client = utf8 */;
CREATE TABLE `paies` (
  `id_paie` int(11) NOT NULL AUTO_INCREMENT,
  `mois_annee` varchar(7) NOT NULL,
  `salaire_base` decimal(10,2) NOT NULL,
  `primes` decimal(10,2) DEFAULT '0.00',
  `retenues` decimal(10,2) DEFAULT '0.00',
  `salaire_net` decimal(10,2) NOT NULL,
  `statut` enum('PAYE','EN_ATTENTE') DEFAULT 'EN_ATTENTE',
  `id_employe` int(11) NOT NULL,
  PRIMARY KEY (`id_paie`),
  KEY `id_employe` (`id_employe`),
  CONSTRAINT `paies_ibfk_1` FOREIGN KEY (`id_employe`) REFERENCES `employes` (`id_employe`)
) ENGINE=InnoDB DEFAULT CHARSET=utf8;
/*!40101 SET character_set_client = @saved_cs_client */;

--
-- Dumping data for table `paies`
--

LOCK TABLES `paies` WRITE;
/*!40000 ALTER TABLE `paies` DISABLE KEYS */;
/*!40000 ALTER TABLE `paies` ENABLE KEYS */;
UNLOCK TABLES;

--
-- Table structure for table `plan_comptable`
--

DROP TABLE IF EXISTS `plan_comptable`;
/*!40101 SET @saved_cs_client     = @@character_set_client */;
/*!40101 SET character_set_client = utf8 */;
CREATE TABLE `plan_comptable` (
  `id_compte` int(11) NOT NULL AUTO_INCREMENT,
  `numero_compte` varchar(20) NOT NULL,
  `libelle` varchar(150) NOT NULL,
  `classe` int(11) NOT NULL,
  `type_compte` enum('ACTIF','PASSIF','CHARGE','PRODUIT') NOT NULL,
  PRIMARY KEY (`id_compte`),
  UNIQUE KEY `numero_compte` (`numero_compte`)
) ENGINE=InnoDB DEFAULT CHARSET=utf8;
/*!40101 SET character_set_client = @saved_cs_client */;

--
-- Dumping data for table `plan_comptable`
--

LOCK TABLES `plan_comptable` WRITE;
/*!40000 ALTER TABLE `plan_comptable` DISABLE KEYS */;
/*!40000 ALTER TABLE `plan_comptable` ENABLE KEYS */;
UNLOCK TABLES;

--
-- Table structure for table `pointages`
--

DROP TABLE IF EXISTS `pointages`;
/*!40101 SET @saved_cs_client     = @@character_set_client */;
/*!40101 SET character_set_client = utf8 */;
CREATE TABLE `pointages` (
  `id_pointage` int(11) NOT NULL AUTO_INCREMENT,
  `date_pointage` date NOT NULL,
  `heure_arrivee` time DEFAULT NULL,
  `heure_depart` time DEFAULT NULL,
  `statut` enum('PRESENT','ABSENT','RETARD','CONGE') DEFAULT 'PRESENT',
  `id_employe` int(11) NOT NULL,
  PRIMARY KEY (`id_pointage`),
  KEY `id_employe` (`id_employe`),
  CONSTRAINT `pointages_ibfk_1` FOREIGN KEY (`id_employe`) REFERENCES `employes` (`id_employe`)
) ENGINE=InnoDB DEFAULT CHARSET=utf8;
/*!40101 SET character_set_client = @saved_cs_client */;

--
-- Dumping data for table `pointages`
--

LOCK TABLES `pointages` WRITE;
/*!40000 ALTER TABLE `pointages` DISABLE KEYS */;
/*!40000 ALTER TABLE `pointages` ENABLE KEYS */;
UNLOCK TABLES;

--
-- Table structure for table `postes`
--

DROP TABLE IF EXISTS `postes`;
/*!40101 SET @saved_cs_client     = @@character_set_client */;
/*!40101 SET character_set_client = utf8 */;
CREATE TABLE `postes` (
  `id_poste` int(11) NOT NULL AUTO_INCREMENT,
  `libelle` varchar(100) NOT NULL,
  `type` enum('USINE1','USINE2','BUREAU') NOT NULL,
  PRIMARY KEY (`id_poste`)
) ENGINE=InnoDB AUTO_INCREMENT=7 DEFAULT CHARSET=utf8;
/*!40101 SET character_set_client = @saved_cs_client */;

--
-- Dumping data for table `postes`
--

LOCK TABLES `postes` WRITE;
/*!40000 ALTER TABLE `postes` DISABLE KEYS */;
INSERT INTO `postes` VALUES (1,'Gestionnaire','BUREAU'),(2,'Chef D\'usine','USINE1'),(3,'Comptable','BUREAU'),(5,'RESSOURCES HUMAINE','BUREAU'),(6,'Informaticien','BUREAU');
/*!40000 ALTER TABLE `postes` ENABLE KEYS */;
UNLOCK TABLES;

--
-- Table structure for table `poteaux`
--

DROP TABLE IF EXISTS `poteaux`;
/*!40101 SET @saved_cs_client     = @@character_set_client */;
/*!40101 SET character_set_client = utf8 */;
CREATE TABLE `poteaux` (
  `id_poteau` int(11) NOT NULL AUTO_INCREMENT,
  `id_production` int(11) NOT NULL,
  `numero_serie` varchar(255) NOT NULL,
  `annee_production` int(11) NOT NULL,
  `date_entree_stock` date NOT NULL,
  `statut_stock` enum('EN_MATURATION','PRET_A_VENDRE','VENDU','ENDOMMAGE') DEFAULT 'EN_MATURATION',
  `id_poteau_parent` int(11) DEFAULT NULL,
  `id_site` int(11) NOT NULL,
  PRIMARY KEY (`id_poteau`),
  UNIQUE KEY `id_production` (`id_production`),
  UNIQUE KEY `uniq_poteau_par_site` (`numero_serie`,`annee_production`,`id_site`),
  UNIQUE KEY `UK8ywl0jjqfonc66iv6lgth471p` (`numero_serie`,`annee_production`,`id_site`),
  KEY `id_poteau_parent` (`id_poteau_parent`),
  KEY `fk_poteau_site` (`id_site`),
  CONSTRAINT `fk_poteau_site` FOREIGN KEY (`id_site`) REFERENCES `sites` (`id_site`),
  CONSTRAINT `poteaux_ibfk_1` FOREIGN KEY (`id_production`) REFERENCES `productions` (`id_production`),
  CONSTRAINT `poteaux_ibfk_2` FOREIGN KEY (`id_poteau_parent`) REFERENCES `poteaux` (`id_poteau`)
) ENGINE=InnoDB AUTO_INCREMENT=47 DEFAULT CHARSET=utf8;
/*!40101 SET character_set_client = @saved_cs_client */;

--
-- Dumping data for table `poteaux`
--

LOCK TABLES `poteaux` WRITE;
/*!40000 ALTER TABLE `poteaux` DISABLE KEYS */;
INSERT INTO `poteaux` VALUES (30,30,'350',2026,'2026-12-11','ENDOMMAGE',NULL,5),(31,31,'351',2026,'2026-12-11','EN_MATURATION',NULL,5),(32,32,'352',2026,'2026-12-11','EN_MATURATION',NULL,5),(33,33,'353',2026,'2026-12-19','EN_MATURATION',NULL,5),(34,34,'354',2026,'2026-11-11','EN_MATURATION',NULL,5),(35,35,'355',2026,'2026-11-13','EN_MATURATION',NULL,5),(36,36,'357',2026,'2026-11-14','EN_MATURATION',NULL,5),(37,37,'358',2026,'2026-11-15','EN_MATURATION',NULL,5),(38,38,'359',2026,'2026-11-17','EN_MATURATION',NULL,5),(39,39,'360',2026,'2026-11-18','EN_MATURATION',NULL,5),(40,40,'361',2026,'2026-11-19','EN_MATURATION',NULL,5),(41,41,'362',2026,'2026-11-20','ENDOMMAGE',NULL,5),(42,42,'365',2026,'2026-11-22','EN_MATURATION',NULL,5),(43,43,'366',2026,'2026-11-21','EN_MATURATION',NULL,5),(44,44,'400',2026,'2026-12-11','EN_MATURATION',30,5),(45,45,'500',2026,'2026-12-11','EN_MATURATION',41,5),(46,46,'2A',2026,'2026-12-11','EN_MATURATION',NULL,5);
/*!40000 ALTER TABLE `poteaux` ENABLE KEYS */;
UNLOCK TABLES;

--
-- Table structure for table `productions`
--

DROP TABLE IF EXISTS `productions`;
/*!40101 SET @saved_cs_client     = @@character_set_client */;
/*!40101 SET character_set_client = utf8 */;
CREATE TABLE `productions` (
  `id_production` int(11) NOT NULL AUTO_INCREMENT,
  `numero_serie` varchar(255) NOT NULL,
  `date_fabrication` datetime NOT NULL,
  `id_type` int(11) NOT NULL,
  `id_site` int(11) NOT NULL,
  `id_utilisateur` int(11) DEFAULT NULL,
  PRIMARY KEY (`id_production`),
  KEY `id_type` (`id_type`),
  KEY `id_site` (`id_site`),
  KEY `id_utilisateur` (`id_utilisateur`),
  CONSTRAINT `productions_ibfk_1` FOREIGN KEY (`id_type`) REFERENCES `types_poteaux` (`id_type`),
  CONSTRAINT `productions_ibfk_2` FOREIGN KEY (`id_site`) REFERENCES `sites` (`id_site`),
  CONSTRAINT `productions_ibfk_3` FOREIGN KEY (`id_utilisateur`) REFERENCES `utilisateurs` (`id_utilisateur`)
) ENGINE=InnoDB AUTO_INCREMENT=47 DEFAULT CHARSET=utf8;
/*!40101 SET character_set_client = @saved_cs_client */;

--
-- Dumping data for table `productions`
--

LOCK TABLES `productions` WRITE;
/*!40000 ALTER TABLE `productions` DISABLE KEYS */;
INSERT INTO `productions` VALUES (30,'350','2026-12-11 00:00:00',6,5,NULL),(31,'351','2026-12-11 00:00:00',6,5,NULL),(32,'352','2026-12-11 00:00:00',6,5,NULL),(33,'353','2026-12-19 00:00:00',8,5,NULL),(34,'354','2026-11-11 00:00:00',8,5,NULL),(35,'355','2026-11-13 00:00:00',1,5,NULL),(36,'357','2026-11-14 00:00:00',9,5,NULL),(37,'358','2026-11-15 00:00:00',2,5,NULL),(38,'359','2026-11-17 00:00:00',2,5,NULL),(39,'360','2026-11-18 00:00:00',1,5,NULL),(40,'361','2026-11-19 00:00:00',1,5,NULL),(41,'362','2026-11-20 00:00:00',1,5,NULL),(42,'365','2026-11-22 00:00:00',1,5,NULL),(43,'366','2026-11-21 00:00:00',1,5,NULL),(44,'400','2026-12-11 10:42:27',5,5,NULL),(45,'500','2026-12-11 10:43:49',2,5,NULL),(46,'2A','2026-12-11 00:00:00',1,5,NULL);
/*!40000 ALTER TABLE `productions` ENABLE KEYS */;
UNLOCK TABLES;

--
-- Table structure for table `roles`
--

DROP TABLE IF EXISTS `roles`;
/*!40101 SET @saved_cs_client     = @@character_set_client */;
/*!40101 SET character_set_client = utf8 */;
CREATE TABLE `roles` (
  `id_role` int(11) NOT NULL AUTO_INCREMENT,
  `nom` varchar(50) NOT NULL,
  PRIMARY KEY (`id_role`)
) ENGINE=InnoDB AUTO_INCREMENT=8 DEFAULT CHARSET=utf8;
/*!40101 SET character_set_client = @saved_cs_client */;

--
-- Dumping data for table `roles`
--

LOCK TABLES `roles` WRITE;
/*!40000 ALTER TABLE `roles` DISABLE KEYS */;
INSERT INTO `roles` VALUES (2,'DAF'),(3,'Comptable'),(4,'Réssource Humaine'),(5,'Chef Usine'),(6,'DG'),(7,'Informaticien');
/*!40000 ALTER TABLE `roles` ENABLE KEYS */;
UNLOCK TABLES;

--
-- Table structure for table `sites`
--

DROP TABLE IF EXISTS `sites`;
/*!40101 SET @saved_cs_client     = @@character_set_client */;
/*!40101 SET character_set_client = utf8 */;
CREATE TABLE `sites` (
  `id_site` int(11) NOT NULL AUTO_INCREMENT,
  `nom` varchar(100) NOT NULL,
  `type` enum('USINE1','USINE2','BUREAU') NOT NULL,
  PRIMARY KEY (`id_site`)
) ENGINE=InnoDB AUTO_INCREMENT=8 DEFAULT CHARSET=utf8;
/*!40101 SET character_set_client = @saved_cs_client */;

--
-- Dumping data for table `sites`
--

LOCK TABLES `sites` WRITE;
/*!40000 ALTER TABLE `sites` DISABLE KEYS */;
INSERT INTO `sites` VALUES (5,'Djelibougou','USINE1'),(6,'SANAKOROBA','USINE2'),(7,'Administration','BUREAU');
/*!40000 ALTER TABLE `sites` ENABLE KEYS */;
UNLOCK TABLES;

--
-- Table structure for table `types_poteaux`
--

DROP TABLE IF EXISTS `types_poteaux`;
/*!40101 SET @saved_cs_client     = @@character_set_client */;
/*!40101 SET character_set_client = utf8 */;
CREATE TABLE `types_poteaux` (
  `id_type` int(11) NOT NULL AUTO_INCREMENT,
  `longueur` int(11) NOT NULL,
  `charge` int(11) NOT NULL,
  `serie` varchar(5) NOT NULL,
  `code_type` varchar(50) NOT NULL,
  PRIMARY KEY (`id_type`),
  UNIQUE KEY `code_type` (`code_type`)
) ENGINE=InnoDB AUTO_INCREMENT=10 DEFAULT CHARSET=utf8;
/*!40101 SET character_set_client = @saved_cs_client */;

--
-- Dumping data for table `types_poteaux`
--

LOCK TABLES `types_poteaux` WRITE;
/*!40000 ALTER TABLE `types_poteaux` DISABLE KEYS */;
INSERT INTO `types_poteaux` VALUES (1,8,200,'A','8/200A'),(2,9,200,'A','9/200A'),(3,10,200,'B','10/200B'),(4,9,650,'A','9/650A'),(5,12,1600,'B','12/1600B'),(6,12,2500,'B','12/2500B'),(7,9,400,'B','9/400B'),(8,12,1250,'B','12/1250B'),(9,14,1250,'B','14/1250B');
/*!40000 ALTER TABLE `types_poteaux` ENABLE KEYS */;
UNLOCK TABLES;

--
-- Table structure for table `utilisateurs`
--

DROP TABLE IF EXISTS `utilisateurs`;
/*!40101 SET @saved_cs_client     = @@character_set_client */;
/*!40101 SET character_set_client = utf8 */;
CREATE TABLE `utilisateurs` (
  `id_utilisateur` int(11) NOT NULL AUTO_INCREMENT,
  `nom_utilisateur` varchar(100) NOT NULL,
  `mot_de_passe` varchar(255) NOT NULL,
  `id_role` int(11) NOT NULL,
  `id_site` int(11) DEFAULT NULL,
  PRIMARY KEY (`id_utilisateur`),
  UNIQUE KEY `nom_utilisateur` (`nom_utilisateur`),
  KEY `id_role` (`id_role`),
  KEY `fk_user_site` (`id_site`),
  CONSTRAINT `fk_user_site` FOREIGN KEY (`id_site`) REFERENCES `sites` (`id_site`),
  CONSTRAINT `utilisateurs_ibfk_1` FOREIGN KEY (`id_role`) REFERENCES `roles` (`id_role`)
) ENGINE=InnoDB AUTO_INCREMENT=5 DEFAULT CHARSET=utf8;
/*!40101 SET character_set_client = @saved_cs_client */;

--
-- Dumping data for table `utilisateurs`
--

LOCK TABLES `utilisateurs` WRITE;
/*!40000 ALTER TABLE `utilisateurs` DISABLE KEYS */;
INSERT INTO `utilisateurs` VALUES (2,'Chek Oumar Coulibaly','12345',2,NULL),(3,'Soumaila Coulibaly','12345',5,5),(4,'admin1','6565@.Com',7,NULL);
/*!40000 ALTER TABLE `utilisateurs` ENABLE KEYS */;
UNLOCK TABLES;

--
-- Table structure for table `ventes`
--

DROP TABLE IF EXISTS `ventes`;
/*!40101 SET @saved_cs_client     = @@character_set_client */;
/*!40101 SET character_set_client = utf8 */;
CREATE TABLE `ventes` (
  `id_vente` int(11) NOT NULL AUTO_INCREMENT,
  `date_vente` datetime NOT NULL,
  `montant_total` decimal(38,2) NOT NULL,
  `id_client` int(11) NOT NULL,
  PRIMARY KEY (`id_vente`),
  KEY `id_client` (`id_client`),
  CONSTRAINT `ventes_ibfk_1` FOREIGN KEY (`id_client`) REFERENCES `clients` (`id_client`)
) ENGINE=InnoDB DEFAULT CHARSET=utf8;
/*!40101 SET character_set_client = @saved_cs_client */;

--
-- Dumping data for table `ventes`
--

LOCK TABLES `ventes` WRITE;
/*!40000 ALTER TABLE `ventes` DISABLE KEYS */;
/*!40000 ALTER TABLE `ventes` ENABLE KEYS */;
UNLOCK TABLES;

--
-- Temporary view structure for view `vue_balance_generale`
--

DROP TABLE IF EXISTS `vue_balance_generale`;
/*!50001 DROP VIEW IF EXISTS `vue_balance_generale`*/;
SET @saved_cs_client     = @@character_set_client;
SET character_set_client = utf8;
/*!50001 CREATE VIEW `vue_balance_generale` AS SELECT 
 1 AS `numero_compte`,
 1 AS `libelle_compte`,
 1 AS `total_debit`,
 1 AS `total_credit`,
 1 AS `solde`*/;
SET character_set_client = @saved_cs_client;

--
-- Temporary view structure for view `vue_bilan`
--

DROP TABLE IF EXISTS `vue_bilan`;
/*!50001 DROP VIEW IF EXISTS `vue_bilan`*/;
SET @saved_cs_client     = @@character_set_client;
SET character_set_client = utf8;
/*!50001 CREATE VIEW `vue_bilan` AS SELECT 
 1 AS `type_compte`,
 1 AS `numero_compte`,
 1 AS `libelle`,
 1 AS `total_debit`,
 1 AS `total_credit`*/;
SET character_set_client = @saved_cs_client;

--
-- Temporary view structure for view `vue_compte_resultat`
--

DROP TABLE IF EXISTS `vue_compte_resultat`;
/*!50001 DROP VIEW IF EXISTS `vue_compte_resultat`*/;
SET @saved_cs_client     = @@character_set_client;
SET character_set_client = utf8;
/*!50001 CREATE VIEW `vue_compte_resultat` AS SELECT 
 1 AS `type_compte`,
 1 AS `numero_compte`,
 1 AS `libelle`,
 1 AS `total_debit`,
 1 AS `total_credit`*/;
SET character_set_client = @saved_cs_client;

--
-- Temporary view structure for view `vue_grand_livre`
--

DROP TABLE IF EXISTS `vue_grand_livre`;
/*!50001 DROP VIEW IF EXISTS `vue_grand_livre`*/;
SET @saved_cs_client     = @@character_set_client;
SET character_set_client = utf8;
/*!50001 CREATE VIEW `vue_grand_livre` AS SELECT 
 1 AS `numero_compte`,
 1 AS `libelle_compte`,
 1 AS `date_ecriture`,
 1 AS `piece_comptable`,
 1 AS `libelle_ecriture`,
 1 AS `debit`,
 1 AS `credit`*/;
SET character_set_client = @saved_cs_client;

--
-- Dumping routines for database 'egecom_db'
--

--
-- Final view structure for view `vue_balance_generale`
--

/*!50001 DROP VIEW IF EXISTS `vue_balance_generale`*/;
/*!50001 SET @saved_cs_client          = @@character_set_client */;
/*!50001 SET @saved_cs_results         = @@character_set_results */;
/*!50001 SET @saved_col_connection     = @@collation_connection */;
/*!50001 SET character_set_client      = utf8 */;
/*!50001 SET character_set_results     = utf8 */;
/*!50001 SET collation_connection      = utf8_general_ci */;
/*!50001 CREATE ALGORITHM=UNDEFINED */
/*!50013 DEFINER=`root`@`localhost` SQL SECURITY DEFINER */
/*!50001 VIEW `vue_balance_generale` AS select `pc`.`numero_compte` AS `numero_compte`,`pc`.`libelle` AS `libelle_compte`,sum(`ec`.`debit`) AS `total_debit`,sum(`ec`.`credit`) AS `total_credit`,(sum(`ec`.`debit`) - sum(`ec`.`credit`)) AS `solde` from (`ecritures_comptables` `ec` join `plan_comptable` `pc` on((`ec`.`id_compte` = `pc`.`id_compte`))) group by `pc`.`numero_compte`,`pc`.`libelle` */;
/*!50001 SET character_set_client      = @saved_cs_client */;
/*!50001 SET character_set_results     = @saved_cs_results */;
/*!50001 SET collation_connection      = @saved_col_connection */;

--
-- Final view structure for view `vue_bilan`
--

/*!50001 DROP VIEW IF EXISTS `vue_bilan`*/;
/*!50001 SET @saved_cs_client          = @@character_set_client */;
/*!50001 SET @saved_cs_results         = @@character_set_results */;
/*!50001 SET @saved_col_connection     = @@collation_connection */;
/*!50001 SET character_set_client      = utf8 */;
/*!50001 SET character_set_results     = utf8 */;
/*!50001 SET collation_connection      = utf8_general_ci */;
/*!50001 CREATE ALGORITHM=UNDEFINED */
/*!50013 DEFINER=`root`@`localhost` SQL SECURITY DEFINER */
/*!50001 VIEW `vue_bilan` AS select `pc`.`type_compte` AS `type_compte`,`pc`.`numero_compte` AS `numero_compte`,`pc`.`libelle` AS `libelle`,sum(`ec`.`debit`) AS `total_debit`,sum(`ec`.`credit`) AS `total_credit` from (`ecritures_comptables` `ec` join `plan_comptable` `pc` on((`ec`.`id_compte` = `pc`.`id_compte`))) where (`pc`.`type_compte` in ('ACTIF','PASSIF')) group by `pc`.`type_compte`,`pc`.`numero_compte`,`pc`.`libelle` */;
/*!50001 SET character_set_client      = @saved_cs_client */;
/*!50001 SET character_set_results     = @saved_cs_results */;
/*!50001 SET collation_connection      = @saved_col_connection */;

--
-- Final view structure for view `vue_compte_resultat`
--

/*!50001 DROP VIEW IF EXISTS `vue_compte_resultat`*/;
/*!50001 SET @saved_cs_client          = @@character_set_client */;
/*!50001 SET @saved_cs_results         = @@character_set_results */;
/*!50001 SET @saved_col_connection     = @@collation_connection */;
/*!50001 SET character_set_client      = utf8 */;
/*!50001 SET character_set_results     = utf8 */;
/*!50001 SET collation_connection      = utf8_general_ci */;
/*!50001 CREATE ALGORITHM=UNDEFINED */
/*!50013 DEFINER=`root`@`localhost` SQL SECURITY DEFINER */
/*!50001 VIEW `vue_compte_resultat` AS select `pc`.`type_compte` AS `type_compte`,`pc`.`numero_compte` AS `numero_compte`,`pc`.`libelle` AS `libelle`,sum(`ec`.`debit`) AS `total_debit`,sum(`ec`.`credit`) AS `total_credit` from (`ecritures_comptables` `ec` join `plan_comptable` `pc` on((`ec`.`id_compte` = `pc`.`id_compte`))) where (`pc`.`type_compte` in ('CHARGE','PRODUIT')) group by `pc`.`type_compte`,`pc`.`numero_compte`,`pc`.`libelle` */;
/*!50001 SET character_set_client      = @saved_cs_client */;
/*!50001 SET character_set_results     = @saved_cs_results */;
/*!50001 SET collation_connection      = @saved_col_connection */;

--
-- Final view structure for view `vue_grand_livre`
--

/*!50001 DROP VIEW IF EXISTS `vue_grand_livre`*/;
/*!50001 SET @saved_cs_client          = @@character_set_client */;
/*!50001 SET @saved_cs_results         = @@character_set_results */;
/*!50001 SET @saved_col_connection     = @@collation_connection */;
/*!50001 SET character_set_client      = utf8 */;
/*!50001 SET character_set_results     = utf8 */;
/*!50001 SET collation_connection      = utf8_general_ci */;
/*!50001 CREATE ALGORITHM=UNDEFINED */
/*!50013 DEFINER=`root`@`localhost` SQL SECURITY DEFINER */
/*!50001 VIEW `vue_grand_livre` AS select `pc`.`numero_compte` AS `numero_compte`,`pc`.`libelle` AS `libelle_compte`,`ec`.`date_ecriture` AS `date_ecriture`,`ec`.`piece_comptable` AS `piece_comptable`,`ec`.`libelle` AS `libelle_ecriture`,`ec`.`debit` AS `debit`,`ec`.`credit` AS `credit` from (`ecritures_comptables` `ec` join `plan_comptable` `pc` on((`ec`.`id_compte` = `pc`.`id_compte`))) order by `pc`.`numero_compte`,`ec`.`date_ecriture` */;
/*!50001 SET character_set_client      = @saved_cs_client */;
/*!50001 SET character_set_results     = @saved_cs_results */;
/*!50001 SET collation_connection      = @saved_col_connection */;
/*!40103 SET TIME_ZONE=@OLD_TIME_ZONE */;

/*!40101 SET SQL_MODE=@OLD_SQL_MODE */;
/*!40014 SET FOREIGN_KEY_CHECKS=@OLD_FOREIGN_KEY_CHECKS */;
/*!40014 SET UNIQUE_CHECKS=@OLD_UNIQUE_CHECKS */;
/*!40101 SET CHARACTER_SET_CLIENT=@OLD_CHARACTER_SET_CLIENT */;
/*!40101 SET CHARACTER_SET_RESULTS=@OLD_CHARACTER_SET_RESULTS */;
/*!40101 SET COLLATION_CONNECTION=@OLD_COLLATION_CONNECTION */;
/*!40111 SET SQL_NOTES=@OLD_SQL_NOTES */;

-- Dump completed on 2026-12-18 12:59:16
