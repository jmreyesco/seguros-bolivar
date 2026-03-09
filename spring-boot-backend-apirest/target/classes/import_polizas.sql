-- Insertar pólizas de ejemplo

-- Pólizas INDIVIDUALES
INSERT INTO polizas (numero, tipo, estado, canon, prima, porcentaje_ipc, create_at, renovacion_at)
VALUES ('POL-IND-001', 'INDIVIDUAL', 'ACTIVA', 500000.00, 50000.00, 0.00, '2024-01-15', NULL);

INSERT INTO polizas (numero, tipo, estado, canon, prima, porcentaje_ipc, create_at, renovacion_at)
VALUES ('POL-IND-002', 'INDIVIDUAL', 'RENOVADA', 517500.00, 51750.00, 3.5, '2024-02-01', '2024-11-01');

INSERT INTO polizas (numero, tipo, estado, canon, prima, porcentaje_ipc, create_at, renovacion_at)
VALUES ('POL-IND-003', 'INDIVIDUAL', 'CANCELADA', 500000.00, 50000.00, 0.00, '2023-06-10', NULL);

-- Pólizas COLECTIVAS
INSERT INTO polizas (numero, tipo, estado, canon, prima, porcentaje_ipc, create_at, renovacion_at)
VALUES ('POL-COL-001', 'COLECTIVA', 'ACTIVA', 2000000.00, 200000.00, 0.00, '2024-03-01', NULL);

INSERT INTO polizas (numero, tipo, estado, canon, prima, porcentaje_ipc, create_at, renovacion_at)
VALUES ('POL-COL-002', 'COLECTIVA', 'ACTIVA', 1500000.00, 150000.00, 0.00, '2024-04-15', NULL);

INSERT INTO polizas (numero, tipo, estado, canon, prima, porcentaje_ipc, create_at, renovacion_at)
VALUES ('POL-COL-003', 'COLECTIVA', 'RENOVADA', 1545000.00, 154500.00, 3.0, '2023-09-20', '2024-09-20');

INSERT INTO polizas (numero, tipo, estado, canon, prima, porcentaje_ipc, create_at, renovacion_at)
VALUES ('POL-COL-004', 'COLECTIVA', 'CANCELADA', 2000000.00, 200000.00, 0.00, '2023-01-01', NULL);

-- Insertar riesgos para pólizas COLECTIVAS

-- Riesgos para POL-COL-001
INSERT INTO riesgos (descripcion, estado, create_at, cancelacion_at, poliza_id)
VALUES ('Robo de mercancía', 'ACTIVA', '2024-03-01', NULL, 4);

INSERT INTO riesgos (descripcion, estado, create_at, cancelacion_at, poliza_id)
VALUES ('Daño de equipos', 'ACTIVA', '2024-03-01', NULL, 4);

INSERT INTO riesgos (descripcion, estado, create_at, cancelacion_at, poliza_id)
VALUES ('Responsabilidad civil', 'ACTIVA', '2024-03-01', NULL, 4);

-- Riesgos para POL-COL-002
INSERT INTO riesgos (descripcion, estado, create_at, cancelacion_at, poliza_id)
VALUES ('Incendio', 'ACTIVA', '2024-04-15', NULL, 5);

INSERT INTO riesgos (descripcion, estado, create_at, cancelacion_at, poliza_id)
VALUES ('Inundación', 'ACTIVA', '2024-04-15', NULL, 5);

-- Riesgos para POL-COL-003 (renovada)
INSERT INTO riesgos (descripcion, estado, create_at, cancelacion_at, poliza_id)
VALUES ('Pérdida de datos', 'RENOVADA', '2023-09-20', NULL, 6);

INSERT INTO riesgos (descripcion, estado, create_at, cancelacion_at, poliza_id)
VALUES ('Ciberataque', 'RENOVADA', '2023-09-20', NULL, 6);

-- Riesgos para POL-COL-004 (cancelada - todos sus riesgos están cancelados)
INSERT INTO riesgos (descripcion, estado, create_at, cancelacion_at, poliza_id)
VALUES ('Accidente laboral', 'CANCELADA', '2023-01-01', '2024-11-15', 7);

INSERT INTO riesgos (descripcion, estado, create_at, cancelacion_at, poliza_id)
VALUES ('Enfermedad ocupacional', 'CANCELADA', '2023-01-01', '2024-11-15', 7);

-- Riesgo para póliza INDIVIDUAL POL-IND-001 (solo 1 riesgo)
INSERT INTO riesgos (descripcion, estado, create_at, cancelacion_at, poliza_id)
VALUES ('Cobertura de vida', 'ACTIVA', '2024-01-15', NULL, 1);

-- Riesgo para póliza INDIVIDUAL POL-IND-002 (renovada, su riesgo también está renovado)
INSERT INTO riesgos (descripcion, estado, create_at, cancelacion_at, poliza_id)
VALUES ('Cobertura de invalidez', 'RENOVADA', '2024-02-01', NULL, 2);

-- Riesgo para póliza INDIVIDUAL POL-IND-003 (cancelada, su riesgo está cancelado)
INSERT INTO riesgos (descripcion, estado, create_at, cancelacion_at, poliza_id)
VALUES ('Cobertura médica', 'CANCELADA', '2023-06-10', '2024-11-15', 3);

