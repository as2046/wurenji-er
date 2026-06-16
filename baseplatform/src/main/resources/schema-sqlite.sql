CREATE TABLE IF NOT EXISTS uav_drone (
    id                 INTEGER PRIMARY KEY AUTOINCREMENT,
    model_name         VARCHAR(100) NOT NULL,
    serial_number      VARCHAR(64)  NOT NULL,
    manufacturer       VARCHAR(100),
    weight_kg          DECIMAL(10, 2),
    max_flight_minutes INTEGER,
    max_range_km       DECIMAL(10, 2),
    camera_type        VARCHAR(100),
    status             VARCHAR(32)  NOT NULL DEFAULT 'ACTIVE',
    remark             VARCHAR(500),
    created_at         TEXT         NOT NULL,
    updated_at         TEXT         NOT NULL
);
