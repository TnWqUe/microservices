

CREATE TABLE IF NOT EXISTS `olympic_rounds`
(
    `olympic_round_id`     int AUTO_INCREMENT PRIMARY KEY,
    `mobile_number`        varchar(10)                                   NOT NULL,
    `olympic_round_number` varchar(100)                                  NOT NULL,
    `name`                 varchar(150)                                  NOT NULL,
    `url`                  varchar(150) DEFAULT NULL,
    `round_quantity`       int                                           NOT NULL,
    `round_number`         int                                           NOT NULL,
    `registration_start`   date         DEFAULT NULL,
    `registration_end`     date         DEFAULT NULL,
    `round_start`          date         DEFAULT NULL,
    `round_end`            date         DEFAULT NULL,
    `format`               varchar(20)                                   NOT NULL,
    `round_level`          varchar(25)                                   NOT NULL,
    `main_lang`            varchar(15)                                   NOT NULL,
    `comment`              varchar(250) DEFAULT NULL,
    `created_at`           date                                          NOT NULL,
    `created_by`           varchar(20)                                   NOT NULL,
    `updated_at`           date         DEFAULT NULL,
    `updated_by`           varchar(20)  DEFAULT NULL
    );

