CREATE TABLE `category` (
                            `id` binary(16) NOT NULL,
                            `name` varchar(20) NOT NULL,
                            PRIMARY KEY (`id`),
                            UNIQUE KEY `UK46ccwnsi9409t36lurvtyljak` (`name`)
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_0900_ai_ci

CREATE TABLE `control_input` (
                                 `id` binary(16) NOT NULL,
                                 `date` datetime(6) NOT NULL,
                                 `caterer` varchar(255) DEFAULT NULL,
                                 `number_invoice` varchar(255) DEFAULT NULL,
                                 `employee_id` binary(16) DEFAULT NULL,
                                 PRIMARY KEY (`id`),
                                 KEY `FKho94a2pqlebn8onu3rpjqpjje` (`employee_id`),
                                 CONSTRAINT `FKho94a2pqlebn8onu3rpjqpjje` FOREIGN KEY (`employee_id`) REFERENCES `employee` (`id`)
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_0900_ai_ci;

CREATE TABLE `control_input_item` (
                                      `input_id` binary(16) NOT NULL,
                                      `item_id` int NOT NULL,
                                      UNIQUE KEY `UK6trt4le337v3vkj9pb2g3xnl0` (`item_id`),
                                      KEY `FKtmn0hnre687xwlwih99sbru48` (`input_id`),
                                      CONSTRAINT `FKq4f0qyeuafwo9ko2069u79r1h` FOREIGN KEY (`item_id`) REFERENCES `item` (`id`),
                                      CONSTRAINT `FKtmn0hnre687xwlwih99sbru48` FOREIGN KEY (`input_id`) REFERENCES `control_input` (`id`)
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_0900_ai_ci;

CREATE TABLE `control_output` (
                                  `id` binary(16) NOT NULL,
                                  `date` datetime(6) NOT NULL,
                                  `employee_id` binary(16) DEFAULT NULL,
                                  `customer` binary(16) DEFAULT NULL,
                                  PRIMARY KEY (`id`),
                                  KEY `FKgj451gxaf7exwlrn98j9emboc` (`employee_id`),
                                  KEY `FKdwd9bu1c17u4p0820xr7w8bss` (`customer`),
                                  CONSTRAINT `FKdwd9bu1c17u4p0820xr7w8bss` FOREIGN KEY (`customer`) REFERENCES `customer` (`id`),
                                  CONSTRAINT `FKgj451gxaf7exwlrn98j9emboc` FOREIGN KEY (`employee_id`) REFERENCES `employee` (`id`)
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_0900_ai_ci;

CREATE TABLE `control_output_item` (
                                       `output_id` binary(16) NOT NULL,
                                       `item_id` int NOT NULL,
                                       UNIQUE KEY `UKj8o9okhlkowvhmop6f49rb0oe` (`item_id`),
                                       KEY `FKfvlv6iwyks5f71wntrha6l19v` (`output_id`),
                                       CONSTRAINT `FK9k1loykbrldx8kk2xkntaghws` FOREIGN KEY (`item_id`) REFERENCES `item` (`id`),
                                       CONSTRAINT `FKfvlv6iwyks5f71wntrha6l19v` FOREIGN KEY (`output_id`) REFERENCES `control_output` (`id`)
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_0900_ai_ci;

CREATE TABLE `customer` (
                            `id` binary(16) NOT NULL,
                            `name` varchar(255) NOT NULL,
                            PRIMARY KEY (`id`)
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_0900_ai_ci;

CREATE TABLE `employee` (
                            `id` binary(16) NOT NULL,
                            `name` varchar(255) NOT NULL,
                            PRIMARY KEY (`id`)
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_0900_ai_ci;

CREATE TABLE `item` (
                        `id` int NOT NULL,
                        `amount` int NOT NULL,
                        `type_movement` enum('DEVOLVIDO','ENTRADA','PENDENTE','VENDIDO') NOT NULL,
                        `stock_sku` varchar(10) DEFAULT NULL,
                        PRIMARY KEY (`id`),
                        KEY `FKn48us0wha2pb840id5gx2tehq` (`stock_sku`),
                        CONSTRAINT `FKn48us0wha2pb840id5gx2tehq` FOREIGN KEY (`stock_sku`) REFERENCES `stock` (`sku`)
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_0900_ai_ci;

CREATE TABLE `item_seq` (
                            `next_val` bigint DEFAULT NULL
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_0900_ai_ci;

CREATE TABLE `product` (
                           `id` binary(16) NOT NULL,
                           `amount_minimum` int NOT NULL,
                           `description` varchar(50) NOT NULL,
                           `name` varchar(10) NOT NULL,
                           `category_id` binary(16) NOT NULL,
                           `type_id` binary(16) NOT NULL,
                           PRIMARY KEY (`id`),
                           UNIQUE KEY `UKjmivyxk9rmgysrmsqw15lqr5b` (`name`),
                           KEY `FK1mtsbur82frn64de7balymq9s` (`category_id`),
                           KEY `FKq3fvcsydiaotwy3iqn1erqsfd` (`type_id`),
                           CONSTRAINT `FK1mtsbur82frn64de7balymq9s` FOREIGN KEY (`category_id`) REFERENCES `category` (`id`),
                           CONSTRAINT `FKq3fvcsydiaotwy3iqn1erqsfd` FOREIGN KEY (`type_id`) REFERENCES `type` (`id`)
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_0900_ai_ci;

CREATE TABLE `stock` (
                         `id` binary(16) NOT NULL,
                         `amount` int NOT NULL,
                         `sku` varchar(10) NOT NULL,
                         `value_buy` decimal(38,2) NOT NULL,
                         `value_sale` decimal(38,2) NOT NULL,
                         `product_id` binary(16) NOT NULL,
                         PRIMARY KEY (`id`),
                         UNIQUE KEY `UKpyx6ne0aobpe19lwvyr9wetr` (`sku`),
                         UNIQUE KEY `UKkhabtqwr86p7x9mt2krib98tx` (`product_id`),
                         CONSTRAINT `FKjghkvw2snnsr5gpct0of7xfcf` FOREIGN KEY (`product_id`) REFERENCES `product` (`id`)
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_0900_ai_ci;

CREATE TABLE `type` (
                        `id` binary(16) NOT NULL,
                        `name` varchar(20) NOT NULL,
                        PRIMARY KEY (`id`),
                        UNIQUE KEY `UK3tg65hx29l2ser69ddfwvhy4h` (`name`)
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_0900_ai_ci

