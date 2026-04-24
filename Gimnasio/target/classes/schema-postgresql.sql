CREATE TABLE usuarios (
    id BIGSERIAL PRIMARY KEY,
    email VARCHAR(150) NOT NULL UNIQUE,
    nombre VARCHAR(100) NOT NULL,
    password VARCHAR(255) NOT NULL,
    rol VARCHAR(20) NOT NULL
);

CREATE TABLE membresias (
    id BIGSERIAL PRIMARY KEY,
    tipo VARCHAR(60) NOT NULL,
    duracion_dias INTEGER NOT NULL,
    fecha_inicio DATE NOT NULL,
    fecha_fin DATE NOT NULL,
    precio NUMERIC(10, 2) NOT NULL,
    usuario_id BIGINT NOT NULL,
    CONSTRAINT fk_membresias_usuario
        FOREIGN KEY (usuario_id) REFERENCES usuarios (id) ON DELETE CASCADE
);

CREATE TABLE pagos (
    id BIGSERIAL PRIMARY KEY,
    fecha DATE NOT NULL,
    metodo VARCHAR(40),
    monto NUMERIC(10, 2) NOT NULL,
    usuario_id BIGINT NOT NULL,
    CONSTRAINT fk_pagos_usuario
        FOREIGN KEY (usuario_id) REFERENCES usuarios (id) ON DELETE CASCADE
);

CREATE TABLE rutinas (
    id BIGSERIAL PRIMARY KEY,
    nombre VARCHAR(100) NOT NULL,
    descripcion TEXT NOT NULL,
    usuario_id BIGINT NOT NULL,
    entrenador_id BIGINT NOT NULL,
    CONSTRAINT fk_rutinas_usuario
        FOREIGN KEY (usuario_id) REFERENCES usuarios (id) ON DELETE CASCADE,
    CONSTRAINT fk_rutinas_entrenador
        FOREIGN KEY (entrenador_id) REFERENCES usuarios (id) ON DELETE CASCADE
);

CREATE INDEX idx_membresias_usuario_id ON membresias (usuario_id);
CREATE INDEX idx_pagos_usuario_id ON pagos (usuario_id);
CREATE INDEX idx_rutinas_usuario_id ON rutinas (usuario_id);
CREATE INDEX idx_rutinas_entrenador_id ON rutinas (entrenador_id);
