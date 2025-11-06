
DROP TABLE IF EXISTS credito CASCADE;
DROP TABLE IF EXISTS cliente CASCADE;

CREATE TABLE cliente (
    id BIGINT AUTO_INCREMENT PRIMARY KEY,
    nombre VARCHAR(100) NOT NULL,
    apellido VARCHAR(100) NOT NULL,
    documento VARCHAR(20) NOT NULL UNIQUE,
    fecha_nacimiento DATE NOT NULL
);

CREATE TABLE credito (
    id BIGINT AUTO_INCREMENT PRIMARY KEY,
    monto_solicitado DECIMAL(15, 2) NOT NULL,
    monto_total DECIMAL(15, 2) NOT NULL,
    cuotas INT NOT NULL,
    fecha_solicitud DATE NOT NULL,
    fecha_pago DATE,
    estado VARCHAR(20) NOT NULL,
    cliente_id BIGINT NOT NULL,
    CONSTRAINT fk_solicitud_cliente
        FOREIGN KEY (cliente_id)
        REFERENCES cliente(id)
);