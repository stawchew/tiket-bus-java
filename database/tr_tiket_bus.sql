-- -------------------------------------------------------------
-- TablePlus 27.4.0(854)
--
-- https://tableplus.com/
--
-- Database: tr_tiket_bus
-- Generation Time: 2026-12-04 11:24:26.0760
-- -------------------------------------------------------------


/*!40101 SET @OLD_CHARACTER_SET_CLIENT=@@CHARACTER_SET_CLIENT */;
/*!40101 SET @OLD_CHARACTER_SET_RESULTS=@@CHARACTER_SET_RESULTS */;
/*!40101 SET @OLD_COLLATION_CONNECTION=@@COLLATION_CONNECTION */;
/*!40101 SET NAMES utf8mb4 */;
/*!40014 SET @OLD_UNIQUE_CHECKS=@@UNIQUE_CHECKS, UNIQUE_CHECKS=0 */;
/*!40014 SET @OLD_FOREIGN_KEY_CHECKS=@@FOREIGN_KEY_CHECKS, FOREIGN_KEY_CHECKS=0 */;
/*!40101 SET @OLD_SQL_MODE=@@SQL_MODE, SQL_MODE='NO_AUTO_VALUE_ON_ZERO' */;
/*!40111 SET @OLD_SQL_NOTES=@@SQL_NOTES, SQL_NOTES=0 */;


DROP TABLE IF EXISTS `jadwal`;
CREATE TABLE `jadwal` (
  `id_jadwal` int NOT NULL AUTO_INCREMENT,
  `id_rute` int NOT NULL,
  `tanggal` date NOT NULL,
  `sesi_waktu` varchar(30) NOT NULL,
  `harga_dasar` int NOT NULL,
  `biaya_tambahan` int NOT NULL DEFAULT '0',
  `kapasitas` int NOT NULL DEFAULT '40',
  PRIMARY KEY (`id_jadwal`),
  KEY `id_rute` (`id_rute`),
  CONSTRAINT `jadwal_ibfk_1` FOREIGN KEY (`id_rute`) REFERENCES `rute` (`id_rute`) ON DELETE CASCADE
) ENGINE=InnoDB AUTO_INCREMENT=2 DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_0900_ai_ci;

DROP TABLE IF EXISTS `pemesanan`;
CREATE TABLE `pemesanan` (
  `id_pesan` int NOT NULL AUTO_INCREMENT,
  `id_user` int NOT NULL,
  `id_jadwal` int NOT NULL,
  `nomor_kursi` varchar(5) NOT NULL,
  `total_bayar` int NOT NULL,
  `status` enum('Aktif','Dibatalkan') NOT NULL DEFAULT 'Aktif',
  `waktu_pesan` timestamp NULL DEFAULT CURRENT_TIMESTAMP,
  PRIMARY KEY (`id_pesan`),
  KEY `id_user` (`id_user`),
  KEY `id_jadwal` (`id_jadwal`),
  CONSTRAINT `pemesanan_ibfk_1` FOREIGN KEY (`id_user`) REFERENCES `users` (`id_user`) ON DELETE CASCADE,
  CONSTRAINT `pemesanan_ibfk_2` FOREIGN KEY (`id_jadwal`) REFERENCES `jadwal` (`id_jadwal`) ON DELETE CASCADE
) ENGINE=InnoDB AUTO_INCREMENT=3 DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_0900_ai_ci;

DROP TABLE IF EXISTS `rute`;
CREATE TABLE `rute` (
  `id_rute` int NOT NULL AUTO_INCREMENT,
  `asal` varchar(50) NOT NULL,
  `tujuan` varchar(50) NOT NULL,
  `nama_armada` varchar(80) NOT NULL,
  `kelas` enum('Ekonomi','VIP','Eksekutif') NOT NULL,
  PRIMARY KEY (`id_rute`)
) ENGINE=InnoDB AUTO_INCREMENT=2 DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_0900_ai_ci;

DROP TABLE IF EXISTS `users`;
CREATE TABLE `users` (
  `id_user` int NOT NULL AUTO_INCREMENT,
  `username` varchar(50) NOT NULL,
  `password` varchar(100) NOT NULL,
  `nama_lengkap` varchar(100) NOT NULL,
  `no_hp` varchar(20) NOT NULL,
  `role` enum('admin','member') NOT NULL DEFAULT 'member',
  PRIMARY KEY (`id_user`),
  UNIQUE KEY `username` (`username`)
) ENGINE=InnoDB AUTO_INCREMENT=4 DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_0900_ai_ci;

INSERT INTO `jadwal` (`id_jadwal`, `id_rute`, `tanggal`, `sesi_waktu`, `harga_dasar`, `biaya_tambahan`, `kapasitas`) VALUES
(1, 1, '2026-12-10', 'Pagi (07:00)', 200000, 10000, 40);

INSERT INTO `pemesanan` (`id_pesan`, `id_user`, `id_jadwal`, `nomor_kursi`, `total_bayar`, `status`, `waktu_pesan`) VALUES
(1, 2, 1, '1A', 210000, 'Dibatalkan', '2026-11-29 06:25:05'),
(2, 3, 1, '10A', 210000, 'Aktif', '2026-12-04 11:10:22');

INSERT INTO `rute` (`id_rute`, `asal`, `tujuan`, `nama_armada`, `kelas`) VALUES
(1, 'Semarang', 'Jakarta', 'Sinar Jaya', 'Eksekutif');

INSERT INTO `users` (`id_user`, `username`, `password`, `nama_lengkap`, `no_hp`, `role`) VALUES
(1, 'admin', 'admin123', 'Admin Utama', '081234567890', 'admin'),
(2, 'keysha', '12345', 'keysha', '12345678', 'member'),
(3, 'sabrine', '12345', 'sabrine florencia', '08123456', 'member');



/*!40101 SET SQL_MODE=@OLD_SQL_MODE */;
/*!40014 SET FOREIGN_KEY_CHECKS=@OLD_FOREIGN_KEY_CHECKS */;
/*!40014 SET UNIQUE_CHECKS=@OLD_UNIQUE_CHECKS */;
/*!40101 SET CHARACTER_SET_CLIENT=@OLD_CHARACTER_SET_CLIENT */;
/*!40101 SET CHARACTER_SET_RESULTS=@OLD_CHARACTER_SET_RESULTS */;
/*!40101 SET COLLATION_CONNECTION=@OLD_COLLATION_CONNECTION */;
/*!40111 SET SQL_NOTES=@OLD_SQL_NOTES */;