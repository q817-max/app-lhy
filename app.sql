/*
 Navicat Premium Dump SQL

 Source Server         : ss
 Source Server Type    : MySQL
 Source Server Version : 110502 (11.5.2-MariaDB)
 Source Host           : localhost:3307
 Source Schema         : demoapp

 Target Server Type    : MySQL
 Target Server Version : 110502 (11.5.2-MariaDB)
 File Encoding         : 65001

 Date: 13/06/2026 23:31:01
*/

SET NAMES utf8mb4;
SET FOREIGN_KEY_CHECKS = 0;

-- ----------------------------
-- Table structure for address
-- ----------------------------
DROP TABLE IF EXISTS `address`;
CREATE TABLE `address`  (
  `id` int NOT NULL AUTO_INCREMENT,
  `name` varchar(255) CHARACTER SET utf8mb3 COLLATE utf8mb3_unicode_ci NULL DEFAULT NULL,
  `default_selection` bit(1) NOT NULL,
  `detailed_address` varchar(255) CHARACTER SET utf8mb3 COLLATE utf8mb3_unicode_ci NULL DEFAULT NULL,
  `telephone` varchar(255) CHARACTER SET utf8mb3 COLLATE utf8mb3_unicode_ci NULL DEFAULT NULL,
  `user_id` int NULL DEFAULT NULL,
  PRIMARY KEY (`id`) USING BTREE,
  INDEX `FKl6b9lua3hqsgtj34clpv418fv`(`user_id` ASC) USING BTREE,
  CONSTRAINT `FKl6b9lua3hqsgtj34clpv418fv` FOREIGN KEY (`user_id`) REFERENCES `user` (`id`) ON DELETE RESTRICT ON UPDATE RESTRICT
) ENGINE = InnoDB AUTO_INCREMENT = 35 CHARACTER SET = utf8mb3 COLLATE = utf8mb3_unicode_ci ROW_FORMAT = Dynamic;

-- ----------------------------
-- Records of address
-- ----------------------------
INSERT INTO `address` VALUES (32, 'Russia', b'1', 'Russia', '+7 9937478888', 2);
INSERT INTO `address` VALUES (33, 'Russia', b'1', 'Russia', '+7 9999998888', 1);
INSERT INTO `address` VALUES (34, 'Russia', b'1', 'Russia', '+7 9999998888', 16);

-- ----------------------------
-- Table structure for admin
-- ----------------------------
DROP TABLE IF EXISTS `admin`;
CREATE TABLE `admin`  (
  `id` int NOT NULL AUTO_INCREMENT,
  `name` varchar(255) CHARACTER SET utf8mb3 COLLATE utf8mb3_unicode_ci NULL DEFAULT NULL,
  `password` varchar(255) CHARACTER SET utf8mb3 COLLATE utf8mb3_unicode_ci NULL DEFAULT NULL,
  `username` varchar(255) CHARACTER SET utf8mb3 COLLATE utf8mb3_unicode_ci NULL DEFAULT NULL,
  PRIMARY KEY (`id`) USING BTREE
) ENGINE = InnoDB AUTO_INCREMENT = 3 CHARACTER SET = utf8mb3 COLLATE = utf8mb3_unicode_ci ROW_FORMAT = Dynamic;

-- ----------------------------
-- Records of admin
-- ----------------------------
INSERT INTO `admin` VALUES (1, 'jack', '1', '1');
INSERT INTO `admin` VALUES (2, '2', '3', '3');

-- ----------------------------
-- Table structure for apply
-- ----------------------------
DROP TABLE IF EXISTS `apply`;
CREATE TABLE `apply`  (
  `id` int NOT NULL AUTO_INCREMENT,
  `image_url` varchar(255) CHARACTER SET utf8mb3 COLLATE utf8mb3_unicode_ci NULL DEFAULT NULL,
  `name` varchar(255) CHARACTER SET utf8mb3 COLLATE utf8mb3_unicode_ci NULL DEFAULT NULL,
  `price` int NOT NULL,
  `state` varchar(255) CHARACTER SET utf8mb3 COLLATE utf8mb3_unicode_ci NULL DEFAULT NULL,
  `type` varchar(255) CHARACTER SET utf8mb3 COLLATE utf8mb3_unicode_ci NULL DEFAULT NULL,
  `commodity_id` int NULL DEFAULT NULL,
  `merchants_id` int NULL DEFAULT NULL,
  `application_results` varchar(255) CHARACTER SET utf8mb3 COLLATE utf8mb3_unicode_ci NULL DEFAULT NULL,
  PRIMARY KEY (`id`) USING BTREE,
  INDEX `FKbjw0unx87gxouxcvgl0jq87bm`(`commodity_id` ASC) USING BTREE,
  INDEX `FKgwgcgsq1becdqjh9xa3yd8r4c`(`merchants_id` ASC) USING BTREE
) ENGINE = InnoDB AUTO_INCREMENT = 16 CHARACTER SET = utf8mb3 COLLATE = utf8mb3_unicode_ci ROW_FORMAT = Dynamic;

-- ----------------------------
-- Records of apply
-- ----------------------------
INSERT INTO `apply` VALUES (15, 'bc27d2a5-ec14-4ee2-89c8-926f5acbe0e0.ico', 'computer', 10000, 'Completed', 'add', NULL, 16, 'pass');

-- ----------------------------
-- Table structure for cart_commodity
-- ----------------------------
DROP TABLE IF EXISTS `cart_commodity`;
CREATE TABLE `cart_commodity`  (
  `id` int NOT NULL AUTO_INCREMENT,
  `quantity` int NOT NULL,
  `commodity_id` int NULL DEFAULT NULL,
  `user_id` int NULL DEFAULT NULL,
  PRIMARY KEY (`id`) USING BTREE,
  INDEX `FKof4wov78ft0ioo4r5ya0bnthq`(`commodity_id` ASC) USING BTREE,
  INDEX `FK6c5sld94bh2faxgl1f13cjoqe`(`user_id` ASC) USING BTREE,
  CONSTRAINT `FK6c5sld94bh2faxgl1f13cjoqe` FOREIGN KEY (`user_id`) REFERENCES `user` (`id`) ON DELETE RESTRICT ON UPDATE RESTRICT,
  CONSTRAINT `FKof4wov78ft0ioo4r5ya0bnthq` FOREIGN KEY (`commodity_id`) REFERENCES `commodity` (`id`) ON DELETE RESTRICT ON UPDATE RESTRICT
) ENGINE = InnoDB AUTO_INCREMENT = 66 CHARACTER SET = utf8mb3 COLLATE = utf8mb3_unicode_ci ROW_FORMAT = Dynamic;

-- ----------------------------
-- Records of cart_commodity
-- ----------------------------
INSERT INTO `cart_commodity` VALUES (65, 1, 4, 16);

-- ----------------------------
-- Table structure for commodity
-- ----------------------------
DROP TABLE IF EXISTS `commodity`;
CREATE TABLE `commodity`  (
  `id` int NOT NULL AUTO_INCREMENT,
  `image_url` varchar(255) CHARACTER SET utf8mb3 COLLATE utf8mb3_unicode_ci NULL DEFAULT NULL,
  `name` varchar(255) CHARACTER SET utf8mb3 COLLATE utf8mb3_unicode_ci NULL DEFAULT NULL,
  `price` int NOT NULL,
  `merchants_id` int NULL DEFAULT NULL,
  PRIMARY KEY (`id`) USING BTREE,
  INDEX `FKk0at77g26lys27s44p0mvhyr6`(`merchants_id` ASC) USING BTREE
) ENGINE = InnoDB AUTO_INCREMENT = 14 CHARACTER SET = utf8mb3 COLLATE = utf8mb3_unicode_ci ROW_FORMAT = Dynamic;

-- ----------------------------
-- Records of commodity
-- ----------------------------
INSERT INTO `commodity` VALUES (1, 'iphone.jpg', 'iphone10', 800, 2);
INSERT INTO `commodity` VALUES (4, 'c132b249-4b92-44aa-931b-ea2639d6827e_download.jpg', 't-shirt', 10, 1);
INSERT INTO `commodity` VALUES (5, 'watermelon.jpg', 'watermelon', 10, 14);
INSERT INTO `commodity` VALUES (13, 'bc27d2a5-ec14-4ee2-89c8-926f5acbe0e0.ico', 'computer', 10000, 16);

-- ----------------------------
-- Table structure for commodity_type
-- ----------------------------
DROP TABLE IF EXISTS `commodity_type`;
CREATE TABLE `commodity_type`  (
  `public class commodity {
commodity_id` int NOT NULL,
  `type_id` bigint NOT NULL,
  INDEX `FKhqf1uy3erpa53hnsm9nky66dh`(`type_id` ASC) USING BTREE,
  INDEX `FK8gh25ik76ld5li83al8967rno`(`public class commodity {
commodity_id` ASC) USING BTREE,
  CONSTRAINT `FKhqf1uy3erpa53hnsm9nky66dh` FOREIGN KEY (`type_id`) REFERENCES `type` (`id`) ON DELETE RESTRICT ON UPDATE RESTRICT
) ENGINE = InnoDB CHARACTER SET = utf8mb3 COLLATE = utf8mb3_unicode_ci ROW_FORMAT = Dynamic;

-- ----------------------------
-- Records of commodity_type
-- ----------------------------

-- ----------------------------
-- Table structure for complaint
-- ----------------------------
DROP TABLE IF EXISTS `complaint`;
CREATE TABLE `complaint`  (
  `id` int NOT NULL AUTO_INCREMENT,
  `complainant_id` int NOT NULL COMMENT '买家ID（投诉发起人）',
  `merchant_id` int NOT NULL COMMENT '卖家ID（被投诉商家）',
  `order_id` int NOT NULL COMMENT '关联订单ID',
  `reason` varchar(500) CHARACTER SET utf8mb3 COLLATE utf8mb3_unicode_ci NULL DEFAULT '' COMMENT '申诉原因',
  `state` varchar(50) CHARACTER SET utf8mb3 COLLATE utf8mb3_unicode_ci NULL DEFAULT 'Pending' COMMENT '状态: Pending=待处理, Rejected=已驳回, Refunded=已退款',
  `created_at` timestamp NULL DEFAULT current_timestamp COMMENT '创建时间',
  PRIMARY KEY (`id`) USING BTREE
) ENGINE = InnoDB AUTO_INCREMENT = 6 CHARACTER SET = utf8mb3 COLLATE = utf8mb3_unicode_ci ROW_FORMAT = Dynamic;

-- ----------------------------
-- Records of complaint
-- ----------------------------
INSERT INTO `complaint` VALUES (3, 16, 1, 92, 'bed', 'Rejected', '2026-06-13 17:52:31');
INSERT INTO `complaint` VALUES (4, 16, 14, 93, 'bed', 'Pending', '2026-06-13 22:25:57');
INSERT INTO `complaint` VALUES (5, 16, 1, 94, 'bed', 'Rejected', '2026-06-13 22:26:01');

-- ----------------------------
-- Table structure for merchants
-- ----------------------------
DROP TABLE IF EXISTS `merchants`;
CREATE TABLE `merchants`  (
  `id` int NOT NULL AUTO_INCREMENT,
  `name` varchar(255) CHARACTER SET utf8mb3 COLLATE utf8mb3_unicode_ci NULL DEFAULT NULL,
  `password` varchar(255) CHARACTER SET utf8mb3 COLLATE utf8mb3_unicode_ci NULL DEFAULT NULL,
  `username` varchar(255) CHARACTER SET utf8mb3 COLLATE utf8mb3_unicode_ci NULL DEFAULT NULL,
  PRIMARY KEY (`id`) USING BTREE
) ENGINE = InnoDB AUTO_INCREMENT = 2 CHARACTER SET = utf8mb3 COLLATE = utf8mb3_unicode_ci ROW_FORMAT = Dynamic;

-- ----------------------------
-- Records of merchants
-- ----------------------------
INSERT INTO `merchants` VALUES (1, 'ww', 'ww', 'ww');

-- ----------------------------
-- Table structure for order_commodity
-- ----------------------------
DROP TABLE IF EXISTS `order_commodity`;
CREATE TABLE `order_commodity`  (
  `id` int NOT NULL AUTO_INCREMENT,
  `quantity` int NOT NULL,
  `state` varchar(255) CHARACTER SET utf8mb3 COLLATE utf8mb3_unicode_ci NULL DEFAULT NULL,
  `address_id` int NULL DEFAULT NULL,
  `commodity_id` int NULL DEFAULT NULL,
  `user_id` int NULL DEFAULT NULL,
  PRIMARY KEY (`id`) USING BTREE,
  INDEX `FK4hataqbcwulee9levddgf8xal`(`address_id` ASC) USING BTREE,
  INDEX `FKhtts6o72px9rvy44d3soju7gb`(`commodity_id` ASC) USING BTREE,
  INDEX `FK43a7p4xeymyrj1mp38fp49rh3`(`user_id` ASC) USING BTREE,
  CONSTRAINT `FK43a7p4xeymyrj1mp38fp49rh3` FOREIGN KEY (`user_id`) REFERENCES `user` (`id`) ON DELETE RESTRICT ON UPDATE RESTRICT,
  CONSTRAINT `FK4hataqbcwulee9levddgf8xal` FOREIGN KEY (`address_id`) REFERENCES `address` (`id`) ON DELETE RESTRICT ON UPDATE RESTRICT,
  CONSTRAINT `FKhtts6o72px9rvy44d3soju7gb` FOREIGN KEY (`commodity_id`) REFERENCES `commodity` (`id`) ON DELETE RESTRICT ON UPDATE RESTRICT
) ENGINE = InnoDB AUTO_INCREMENT = 95 CHARACTER SET = utf8mb3 COLLATE = utf8mb3_unicode_ci ROW_FORMAT = Dynamic;

-- ----------------------------
-- Records of order_commodity
-- ----------------------------
INSERT INTO `order_commodity` VALUES (88, 1, 'Unfinished', 32, 1, 2);
INSERT INTO `order_commodity` VALUES (89, 1, 'Unfinished', 32, 4, 2);
INSERT INTO `order_commodity` VALUES (92, 1, 'Completed', 34, 4, 16);
INSERT INTO `order_commodity` VALUES (93, 1, 'Completed', 34, 5, 16);
INSERT INTO `order_commodity` VALUES (94, 1, 'Completed', 34, 4, 16);

-- ----------------------------
-- Table structure for type
-- ----------------------------
DROP TABLE IF EXISTS `type`;
CREATE TABLE `type`  (
  `id` bigint NOT NULL AUTO_INCREMENT,
  `name` varchar(255) CHARACTER SET utf8mb3 COLLATE utf8mb3_unicode_ci NULL DEFAULT NULL,
  PRIMARY KEY (`id`) USING BTREE
) ENGINE = InnoDB AUTO_INCREMENT = 1 CHARACTER SET = utf8mb3 COLLATE = utf8mb3_unicode_ci ROW_FORMAT = Dynamic;

-- ----------------------------
-- Records of type
-- ----------------------------

-- ----------------------------
-- Table structure for user
-- ----------------------------
DROP TABLE IF EXISTS `user`;
CREATE TABLE `user`  (
  `id` int NOT NULL AUTO_INCREMENT,
  `name` varchar(255) CHARACTER SET utf8mb3 COLLATE utf8mb3_unicode_ci NULL DEFAULT NULL,
  `username` varchar(255) CHARACTER SET utf8mb3 COLLATE utf8mb3_unicode_ci NULL DEFAULT NULL,
  `password` varchar(255) CHARACTER SET utf8mb3 COLLATE utf8mb3_unicode_ci NULL DEFAULT NULL,
  `telephone` varchar(255) CHARACTER SET armscii8 COLLATE armscii8_bin NULL DEFAULT NULL,
  `balance` int UNSIGNED NULL DEFAULT 0,
  PRIMARY KEY (`id`) USING BTREE
) ENGINE = InnoDB AUTO_INCREMENT = 17 CHARACTER SET = armscii8 COLLATE = armscii8_bin ROW_FORMAT = Dynamic;

-- ----------------------------
-- Records of user
-- ----------------------------
INSERT INTO `user` VALUES (1, 'jack', '1', '1', '+7 912 345 6789', 909522);
INSERT INTO `user` VALUES (2, 'anna', '2', '2', '+7 903 123 4567', 954985);
INSERT INTO `user` VALUES (5, 'lip', '333', '3', '+7 926 789 0123', 0);
INSERT INTO `user` VALUES (9, 'max', '3', '1', '+7 950 456 7890', 989223);
INSERT INTO `user` VALUES (10, 'jay', '1231', '221212', '+7 965 234 5678', 0);
INSERT INTO `user` VALUES (11, 'anton', 'anton', '12345', '+7 977 890 1234', 100);
INSERT INTO `user` VALUES (12, 'mia', '1w', '1', '+7 981 567 8901', 0);
INSERT INTO `user` VALUES (13, 'lris', 'qq', 'qq', '+7 933 678 9012', 9999999);
INSERT INTO `user` VALUES (14, 'amy', 'w', 'w', '+7 945 901 2345', 99999897);
INSERT INTO `user` VALUES (15, 'anna2', 'u', 'u', '+7 9998888888', 0);
INSERT INTO `user` VALUES (16, 'anna3', 's', 's', '+7 9999998888', 99970);

SET FOREIGN_KEY_CHECKS = 1;
