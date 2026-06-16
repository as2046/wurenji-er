-- 单条语句，避免 Spring sql.init 按分号拆分 IF/BEGIN 块
IF NOT EXISTS (SELECT 1 FROM sys.tables WHERE name = 'uav_drone')
CREATE TABLE uav_drone (
    id                 BIGINT IDENTITY(1,1) PRIMARY KEY,
    model_name         NVARCHAR(100) NOT NULL,
    serial_number      NVARCHAR(64)  NOT NULL,
    manufacturer       NVARCHAR(100),
    weight_kg          DECIMAL(10, 2),
    max_flight_minutes INT,
    max_range_km       DECIMAL(10, 2),
    camera_type        NVARCHAR(100),
    status             NVARCHAR(32)  NOT NULL DEFAULT 'ACTIVE',
    remark             NVARCHAR(500),
    created_at         DATETIME2     NOT NULL,
    updated_at         DATETIME2     NOT NULL
);
