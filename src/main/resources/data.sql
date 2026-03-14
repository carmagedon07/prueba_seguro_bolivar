INSERT INTO POLIZA (id, tipo, estado, prima, canon, fecha_inicio, fecha_fin) VALUES (1, 'INDIVIDUAL', 'VIGENTE', 10000, 5000, '2026-01-01', '2026-12-31');
INSERT INTO POLIZA (id, tipo, estado, prima, canon, fecha_inicio, fecha_fin) VALUES (2, 'COLECTIVA', 'VIGENTE', 20000, 10000, '2026-01-01', '2026-12-31');
INSERT INTO POLIZA (id, tipo, estado, prima, canon, fecha_inicio, fecha_fin) VALUES (3, 'INDIVIDUAL', 'CANCELADA', 15000, 7000, '2025-06-01', '2026-05-31');

INSERT INTO RIESGO (id, poliza_id, descripcion, estado, valor_asegurado) VALUES (1, 1, 'Riesgo individual A', 'ACTIVO', 5000);
INSERT INTO RIESGO (id, poliza_id, descripcion, estado, valor_asegurado) VALUES (2, 2, 'Riesgo colectiva A', 'ACTIVO', 12000);

