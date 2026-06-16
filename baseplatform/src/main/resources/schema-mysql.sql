CREATE TABLE IF NOT EXISTS uav_drone (
    id                 BIGINT       NOT NULL AUTO_INCREMENT PRIMARY KEY,
    model_name         VARCHAR(100) NOT NULL,
    serial_number      VARCHAR(64)  NOT NULL,
    manufacturer       VARCHAR(100),
    weight_kg          DECIMAL(10, 2),
    max_flight_minutes INT,
    max_range_km       DECIMAL(10, 2),
    camera_type        VARCHAR(100),
    status             VARCHAR(32)  NOT NULL DEFAULT 'ACTIVE',
    remark             VARCHAR(500),
    created_at         DATETIME     NOT NULL,
    updated_at         DATETIME     NOT NULL
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4;
