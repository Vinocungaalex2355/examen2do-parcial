-- ============================
-- USUARIOS (5)
-- ============================
INSERT INTO usuarios (id, nombre, email, capital_disponible) VALUES
                                                                 ('11111111-1111-1111-1111-111111111111', 'Ana Ruiz', 'ana@andesfin.com', 1200.00),
                                                                 ('22222222-2222-2222-2222-222222222222', 'Luis Vera', 'luis@andesfin.com', 900.00),
                                                                 ('33333333-3333-3333-3333-333333333333', 'Carla Paz', 'carla@andesfin.com', 600.00),
                                                                 ('44444444-4444-4444-4444-444444444444', 'Pedro Sol', 'pedro@andesfin.com', 1500.00),
                                                                 ('55555555-5555-5555-5555-555555555555', 'Majo Diaz', 'majo@andesfin.com', 400.00);

-- ============================
-- PRODUCTOS FINANCIEROS (8)
-- ============================
INSERT INTO productos_financieros (id, nombre, descripcion, costo, porcentaje_retorno, activo) VALUES
                                                                                                   ('aaaaaaaa-aaaa-aaaa-aaaa-aaaaaaaaaaa1', 'Bono A', 'Bono estatal', 200.00, 8.00, true),
                                                                                                   ('aaaaaaaa-aaaa-aaaa-aaaa-aaaaaaaaaaa2', 'Bono B', 'Bono corporativo', 300.00, 10.00, true),
                                                                                                   ('aaaaaaaa-aaaa-aaaa-aaaa-aaaaaaaaaaa3', 'Fondo C', 'Fondo mixto', 450.00, 12.00, true),
                                                                                                   ('aaaaaaaa-aaaa-aaaa-aaaa-aaaaaaaaaaa4', 'Acción D', 'Acción crecimiento', 500.00, 15.00, true),
                                                                                                   ('aaaaaaaa-aaaa-aaaa-aaaa-aaaaaaaaaaa5', 'Plazo Fijo E', 'Depósito', 150.00, 6.00, true),
                                                                                                   ('aaaaaaaa-aaaa-aaaa-aaaa-aaaaaaaaaaa6', 'ETF F', 'ETF índice', 350.00, 9.00, true),
                                                                                                   ('aaaaaaaa-aaaa-aaaa-aaaa-aaaaaaaaaaa7', 'Cripto G', 'Alta volatilidad', 250.00, 20.00, false),
                                                                                                   ('aaaaaaaa-aaaa-aaaa-aaaa-aaaaaaaaaaa8', 'Seguro H', 'Seguro inversión', 100.00, 5.00, true);
