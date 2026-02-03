-- ============================
-- TABLA: USUARIOS
-- ============================
CREATE TABLE IF NOT EXISTS usuarios (
                                        id UUID PRIMARY KEY,
                                        nombre VARCHAR(100) NOT NULL,
    email VARCHAR(100) UNIQUE NOT NULL,
    capital_disponible NUMERIC(12,2) NOT NULL
    );

-- ============================
-- TABLA: PRODUCTOS FINANCIEROS
-- ============================
CREATE TABLE IF NOT EXISTS productos_financieros (
                                                     id UUID PRIMARY KEY,
                                                     nombre VARCHAR(100) NOT NULL,
    descripcion TEXT,
    costo NUMERIC(12,2) NOT NULL,
    porcentaje_retorno NUMERIC(5,2) NOT NULL,
    activo BOOLEAN NOT NULL
    );

-- ============================
-- TABLA: SIMULACIONES
-- ============================
CREATE TABLE IF NOT EXISTS simulaciones (
                                            id UUID PRIMARY KEY,
                                            usuario_id UUID NOT NULL,
                                            fecha_simulacion TIMESTAMP NOT NULL,
                                            capital_invertido NUMERIC(12,2) NOT NULL,
    ganancia_total NUMERIC(12,2) NOT NULL,

    CONSTRAINT fk_usuario
    FOREIGN KEY (usuario_id)
    REFERENCES usuarios(id)
    );

-- ============================
-- TABLA: DETALLE SIMULACION
-- ============================
CREATE TABLE IF NOT EXISTS simulacion_detalle (
                                                  id UUID PRIMARY KEY,
                                                  simulacion_id UUID NOT NULL,
                                                  producto_id UUID NOT NULL,
                                                  monto_invertido NUMERIC(12,2) NOT NULL,
    ganancia_esperada NUMERIC(12,2) NOT NULL,

    CONSTRAINT fk_simulacion
    FOREIGN KEY (simulacion_id)
    REFERENCES simulaciones(id),

    CONSTRAINT fk_producto
    FOREIGN KEY (producto_id)
    REFERENCES productos_financieros(id)
    );
