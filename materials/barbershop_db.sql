-- phpMyAdmin SQL Dump
-- version 5.2.1
-- https://www.phpmyadmin.net/
--
-- Host: localhost
-- Generation Time: Nov 09, 2025 at 07:46 PM
-- Server version: 10.4.28-MariaDB
-- PHP Version: 8.2.4

SET SQL_MODE = "NO_AUTO_VALUE_ON_ZERO";
START TRANSACTION;
SET time_zone = "+00:00";


/*!40101 SET @OLD_CHARACTER_SET_CLIENT=@@CHARACTER_SET_CLIENT */;
/*!40101 SET @OLD_CHARACTER_SET_RESULTS=@@CHARACTER_SET_RESULTS */;
/*!40101 SET @OLD_COLLATION_CONNECTION=@@COLLATION_CONNECTION */;
/*!40101 SET NAMES utf8mb4 */;

--
-- Database: `barbershop_db`
--

-- --------------------------------------------------------

--
-- Table structure for table `kapsters`
--

CREATE TABLE `kapsters` (
  `id` bigint(20) NOT NULL,
  `email` varchar(255) NOT NULL,
  `name` varchar(255) NOT NULL,
  `phone` varchar(255) NOT NULL,
  `status` varchar(255) NOT NULL
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_unicode_ci;

--
-- Dumping data for table `kapsters`
--

INSERT INTO `kapsters` (`id`, `email`, `name`, `phone`, `status`) VALUES
(5, 'panca@barbershop.com', 'Panca', '0821034249', 'ACTIVE');

-- --------------------------------------------------------

--
-- Table structure for table `pos_transactions`
--

CREATE TABLE `pos_transactions` (
  `id` bigint(20) NOT NULL,
  `customer_name` varchar(255) NOT NULL,
  `date` datetime(6) NOT NULL,
  `kapster_id` bigint(20) DEFAULT NULL,
  `kapster_name` varchar(255) NOT NULL,
  `service_id` bigint(20) DEFAULT NULL,
  `service_name` varchar(255) NOT NULL,
  `status` varchar(255) NOT NULL,
  `total_price` decimal(38,2) NOT NULL
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_unicode_ci;

--
-- Dumping data for table `pos_transactions`
--

INSERT INTO `pos_transactions` (`id`, `customer_name`, `date`, `kapster_id`, `kapster_name`, `service_id`, `service_name`, `status`, `total_price`) VALUES
(1, 'hasbi', '2025-11-09 16:35:08.000000', 5, 'Panca', 1, 'Haircut Standard', 'COMPLETED', 45000.00),
(2, 'dea', '2025-11-09 16:36:50.045709', 5, 'Panca', 2, 'Haircut + Wash', 'PENDING', 55000.00);

-- --------------------------------------------------------

--
-- Table structure for table `reservations`
--

CREATE TABLE `reservations` (
  `id` bigint(20) UNSIGNED NOT NULL,
  `reservation_code` varchar(255) DEFAULT NULL,
  `phone` varchar(255) DEFAULT NULL,
  `service_id` bigint(20) UNSIGNED NOT NULL,
  `reservation_date` date NOT NULL,
  `reservation_time` time(6) NOT NULL,
  `status` enum('PENDING','CONFIRMED','CANCELLED','COMPLETED') DEFAULT 'PENDING',
  `created_at` timestamp NOT NULL DEFAULT current_timestamp(),
  `barber_name` varchar(255) NOT NULL,
  `customer_name` varchar(255) NOT NULL,
  `service_name` varchar(255) NOT NULL
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_unicode_ci;

--
-- Dumping data for table `reservations`
--

INSERT INTO `reservations` (`id`, `reservation_code`, `phone`, `service_id`, `reservation_date`, `reservation_time`, `status`, `created_at`, `barber_name`, `customer_name`, `service_name`) VALUES
(1, 'RSV-20251109-8458', '0821034249', 1, '2025-11-10', '08:28:00.000000', 'CONFIRMED', '2025-11-09 16:02:33', 'Panca', 'dea', 'Haircut Standard'),
(2, 'RSV-20251110-0679', '08123456789', 1, '2025-10-09', '10:00:00.000000', 'CANCELLED', '2025-11-09 17:59:47', 'Panca', 'dea', 'Haircut Standard'),
(3, 'RSV-20251110-6322', '08123456789', 2, '2025-12-10', '11:00:00.000000', 'PENDING', '2025-11-09 18:44:23', 'Panca', 'dea', 'Haircut + Wash');

-- --------------------------------------------------------

--
-- Table structure for table `services`
--

CREATE TABLE `services` (
  `id` bigint(20) UNSIGNED NOT NULL,
  `code` varchar(255) DEFAULT NULL,
  `name` varchar(255) DEFAULT NULL,
  `description` varchar(255) DEFAULT NULL,
  `duration_minutes` int(11) NOT NULL DEFAULT 30,
  `price` double NOT NULL,
  `category_id` bigint(20) DEFAULT NULL,
  `created_at` timestamp NOT NULL DEFAULT current_timestamp(),
  `updated_at` datetime(6) DEFAULT NULL
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_unicode_ci;

--
-- Dumping data for table `services`
--

INSERT INTO `services` (`id`, `code`, `name`, `description`, `duration_minutes`, `price`, `category_id`, `created_at`, `updated_at`) VALUES
(1, 'HC01', 'Haircut Standard', 'Potong rambut standar dengan gaya bebas', 35, 45000, NULL, '2025-11-07 06:41:05', '2025-11-09 06:45:45.421683'),
(2, 'HC02', 'Haircut + Wash', 'Potong rambut dengan keramas dan pijat kepala', 45, 55000, 1, '2025-11-07 06:41:05', NULL),
(3, 'SH01', 'Cukur Jenggot', 'Layanan cukur jenggot dan kumis dengan pisau steril', 20, 35000, 2, '2025-11-07 06:41:05', NULL),
(4, 'ST01', 'Hair Styling', 'Penataan rambut dengan produk premium', 25, 50000, 3, '2025-11-07 06:41:05', NULL);

-- --------------------------------------------------------

--
-- Table structure for table `transactions`
--

CREATE TABLE `transactions` (
  `id` bigint(20) NOT NULL,
  `created_at` datetime(6) NOT NULL,
  `invoice_no` varchar(255) NOT NULL,
  `payment_method` varchar(255) DEFAULT NULL,
  `total_amount` decimal(38,2) NOT NULL,
  `created_by` bigint(20) DEFAULT NULL
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_general_ci;

-- --------------------------------------------------------

--
-- Table structure for table `transaction_details`
--

CREATE TABLE `transaction_details` (
  `id` bigint(20) NOT NULL,
  `item_id` bigint(20) NOT NULL,
  `item_type` enum('PRODUCT','SERVICE') NOT NULL,
  `name` varchar(255) NOT NULL,
  `quantity` int(11) NOT NULL,
  `subtotal` decimal(38,2) NOT NULL,
  `unit_price` decimal(38,2) NOT NULL,
  `transaction_id` bigint(20) NOT NULL
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_general_ci;

-- --------------------------------------------------------

--
-- Table structure for table `users`
--

CREATE TABLE `users` (
  `id` bigint(20) NOT NULL,
  `username` varchar(255) DEFAULT NULL,
  `email` varchar(255) DEFAULT NULL,
  `password` varchar(255) NOT NULL,
  `full_name` varchar(255) DEFAULT NULL,
  `role` varchar(255) DEFAULT NULL,
  `created_at` timestamp NOT NULL DEFAULT current_timestamp()
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_unicode_ci;

--
-- Dumping data for table `users`
--

INSERT INTO `users` (`id`, `username`, `email`, `password`, `full_name`, `role`, `created_at`) VALUES
(4, 'deamelyaa', 'dea@barbershop.com', '2323', 'Dea Amel', 'ADMIN', '2025-11-08 06:11:03'),
(6, 'hasbi', 'hasbi@barbershop.com', '1234', 'hasbiashidiq', 'ADMIN', '2025-11-08 19:16:54');

--
-- Indexes for dumped tables
--

--
-- Indexes for table `kapsters`
--
ALTER TABLE `kapsters`
  ADD PRIMARY KEY (`id`),
  ADD UNIQUE KEY `UKe1mi4if3qhtjgtqurbp0et4sm` (`email`);

--
-- Indexes for table `pos_transactions`
--
ALTER TABLE `pos_transactions`
  ADD PRIMARY KEY (`id`);

--
-- Indexes for table `reservations`
--
ALTER TABLE `reservations`
  ADD PRIMARY KEY (`id`),
  ADD UNIQUE KEY `reservation_code` (`reservation_code`),
  ADD KEY `service_id` (`service_id`),
  ADD KEY `idx_reservations_date_time` (`reservation_date`,`reservation_time`);

--
-- Indexes for table `services`
--
ALTER TABLE `services`
  ADD PRIMARY KEY (`id`);

--
-- Indexes for table `transactions`
--
ALTER TABLE `transactions`
  ADD PRIMARY KEY (`id`),
  ADD UNIQUE KEY `UK9xl2h1f0qo2y6g8i3o7l15m64` (`invoice_no`),
  ADD KEY `FKejem3mgn2s0rcputq0m42nx1t` (`created_by`);

--
-- Indexes for table `transaction_details`
--
ALTER TABLE `transaction_details`
  ADD PRIMARY KEY (`id`),
  ADD KEY `FKm5vjjt9jqvf7y69innpgqnipr` (`transaction_id`);

--
-- Indexes for table `users`
--
ALTER TABLE `users`
  ADD PRIMARY KEY (`id`),
  ADD UNIQUE KEY `username` (`username`),
  ADD UNIQUE KEY `email` (`email`);

--
-- AUTO_INCREMENT for dumped tables
--

--
-- AUTO_INCREMENT for table `kapsters`
--
ALTER TABLE `kapsters`
  MODIFY `id` bigint(20) NOT NULL AUTO_INCREMENT, AUTO_INCREMENT=7;

--
-- AUTO_INCREMENT for table `pos_transactions`
--
ALTER TABLE `pos_transactions`
  MODIFY `id` bigint(20) NOT NULL AUTO_INCREMENT, AUTO_INCREMENT=3;

--
-- AUTO_INCREMENT for table `reservations`
--
ALTER TABLE `reservations`
  MODIFY `id` bigint(20) UNSIGNED NOT NULL AUTO_INCREMENT, AUTO_INCREMENT=4;

--
-- AUTO_INCREMENT for table `services`
--
ALTER TABLE `services`
  MODIFY `id` bigint(20) UNSIGNED NOT NULL AUTO_INCREMENT, AUTO_INCREMENT=6;

--
-- AUTO_INCREMENT for table `transactions`
--
ALTER TABLE `transactions`
  MODIFY `id` bigint(20) NOT NULL AUTO_INCREMENT;

--
-- AUTO_INCREMENT for table `transaction_details`
--
ALTER TABLE `transaction_details`
  MODIFY `id` bigint(20) NOT NULL AUTO_INCREMENT;

--
-- AUTO_INCREMENT for table `users`
--
ALTER TABLE `users`
  MODIFY `id` bigint(20) NOT NULL AUTO_INCREMENT, AUTO_INCREMENT=10;

--
-- Constraints for dumped tables
--

--
-- Constraints for table `reservations`
--
ALTER TABLE `reservations`
  ADD CONSTRAINT `reservations_ibfk_1` FOREIGN KEY (`service_id`) REFERENCES `services` (`id`) ON DELETE CASCADE;

--
-- Constraints for table `transactions`
--
ALTER TABLE `transactions`
  ADD CONSTRAINT `FKejem3mgn2s0rcputq0m42nx1t` FOREIGN KEY (`created_by`) REFERENCES `users` (`id`);

--
-- Constraints for table `transaction_details`
--
ALTER TABLE `transaction_details`
  ADD CONSTRAINT `FKm5vjjt9jqvf7y69innpgqnipr` FOREIGN KEY (`transaction_id`) REFERENCES `transactions` (`id`);
COMMIT;

/*!40101 SET CHARACTER_SET_CLIENT=@OLD_CHARACTER_SET_CLIENT */;
/*!40101 SET CHARACTER_SET_RESULTS=@OLD_CHARACTER_SET_RESULTS */;
/*!40101 SET COLLATION_CONNECTION=@OLD_COLLATION_CONNECTION */;
