CREATE TABLE IF NOT EXISTS courses
(
    `course_id`   BIGINT AUTO_INCREMENT PRIMARY KEY,
    `mobile_number` varchar(15) NOT NULL,
    `course_number` varchar(100) NOT NULL,
    `title`       varchar(100)                           NOT NULL,
    `semester`    varchar(5)                             NOT NULL,
    `timetable`   varchar(15)                            NOT NULL,
    `began_on`    date         DEFAULT NULL,
    `day_name`    varchar(11)                            NOT NULL,
    `auditorium`  varchar(16)                            NOT NULL,
    `description` varchar(250) DEFAULT NULL,
    `created_at`  date NOT NULL,
    `created_by`  varchar(20) NOT NULL,
    `updated_at`  date DEFAULT NULL,
    `updated_by`  varchar(20) DEFAULT NULL,
);