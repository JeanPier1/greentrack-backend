---- sqlite
-- --------------------- UserEntity-------------------
--
-- -- El username test123 y la contraseña  'root123456' ya encriptada con BCrypt
-- INSERT INTO users (user_id, name, username, email, password, is_active)
-- VALUES (x'550e8400e29b41d4a716446655440000', 'test', 'test123', 'test@test.com',
--         '$2a$10$gcB9N4KiaMj7fVa0USBYlOS4CqYpDA5RbWvmcK4iWwG2U0R0SOizG', 1);
-- --- Roles
-- INSERT INTO user_roles (user_id, role)
-- VALUES (x'550e8400e29b41d4a716446655440000', 'ADMIN');
-- INSERT INTO user_roles (user_id, role)
-- VALUES (x'550e8400e29b41d4a716446655440000', 'USER');
--
--
-- -- El username 'cruiz'  y la contraseña 'root123456' ya encriptada con BCrypt
-- INSERT INTO users (user_id, name, username, email, password, is_active)
-- VALUES (x'a1b2c3d4e5f64789aabbccddeeff0011', 'Carlos Ruiz', 'cruiz', 'carlos@test.com',
--         '$2a$10$gcB9N4KiaMj7fVa0USBYlOS4CqYpDA5RbWvmcK4iWwG2U0R0SOizG', 1);
--
-- INSERT INTO user_roles (user_id, role)
-- VALUES (x'a1b2c3d4e5f64789aabbccddeeff0011', 'USER');
--
-- ------------------------ Equipos -----------------------------
-- INSERT INTO apparatus (apparatus_id, name, type, mark, state, is_active)
-- VALUES (x'b1b2c3d4e5f64789aabbccddeeff0001', 'TV-Living-01', 'hogar', 'Samsung', 'DISPONIBLE', 1);
--
-- INSERT INTO apparatus (apparatus_id, name, type, mark, state, is_active)
-- VALUES (x'b1b2c3d4e5f64789aabbccddeeff0002', 'Laptop-Work-02', 'electronica', 'Asus', 'DISPONIBLE', 1);
--
-- INSERT INTO apparatus (apparatus_id, name, type, mark, state, is_active)
-- VALUES (x'b1b2c3d4e5f64789aabbccddeeff0003', 'Fridge-Smart-03', 'hogar', 'Whirlpool', 'DISPONIBLE', 1);
--
-- INSERT INTO apparatus (apparatus_id, name, type, mark, state, is_active)
-- VALUES (x'b1b2c3d4e5f64789aabbccddeeff0004', 'Osc-Rigol-04', 'electronica', 'Rigol', 'DISPONIBLE', 1);
--
-- INSERT INTO apparatus (apparatus_id, name, type, mark, state, is_active)
-- VALUES (x'b1b2c3d4e5f64789aabbccddeeff0005', 'Microwave-Kitchen-05', 'hogar', 'Panasonic', 'PRESTADO', 1);
--
-- ----------------------- Credito ---------------------------------
--
-- INSERT INTO credits (id, date_apparatus, date_return, state, is_active, apparatus_id, user_id)
-- VALUES (x'd1d2d3d4e5f64789aabbccddeeff0001',
--         '2026-01-20 00:00:00.000',
--         NULL,
--         'ACTIVO',
--         1,
--         x'b1b2c3d4e5f64789aabbccddeeff0005',
--         x'a1b2c3d4e5f64789aabbccddeeff0011');
--
-- INSERT INTO credits (id, date_apparatus, date_return, state, is_active, apparatus_id, user_id)
-- VALUES (x'd1d2d3d4e5f64789aabbccddeeff0002',
--         '2026-01-10 00:00:00.000',
--         '2026-01-15 00:00:00.000',
--         'DEVUELTO',
--         1,
--         x'b1b2c3d4e5f64789aabbccddeeff0005',
--         x'a1b2c3d4e5f64789aabbccddeeff0011');
--


----- Postgresql
--------------------- UserEntity -------------------

-- El username test123 y la contraseña 'root123456'
INSERT INTO users (user_id, name, username, email, password, is_active)
VALUES ('550e8400-e29b-41d4-a716-446655440000', 'test', 'test123', 'test@test.com',
        '$2a$10$gcB9N4KiaMj7fVa0USBYlOS4CqYpDA5RbWvmcK4iWwG2U0R0SOizG', true);

--- Roles
INSERT INTO user_roles (user_id, role)
VALUES ('550e8400-e29b-41d4-a716-446655440000', 'ADMIN');
INSERT INTO user_roles (user_id, role)
VALUES ('550e8400-e29b-41d4-a716-446655440000', 'USER');

-- El username 'cruiz' y la contraseña 'root123456'
INSERT INTO users (user_id, name, username, email, password, is_active)
VALUES ('a1b2c3d4-e5f6-4789-aabb-ccddeeff0011', 'Carlos Ruiz', 'cruiz', 'carlos@test.com',
        '$2a$10$gcB9N4KiaMj7fVa0USBYlOS4CqYpDA5RbWvmcK4iWwG2U0R0SOizG', true);

INSERT INTO user_roles (user_id, role)
VALUES ('a1b2c3d4-e5f6-4789-aabb-ccddeeff0011', 'USER');

------------------------ Equipos -----------------------------
INSERT INTO apparatus (apparatus_id, name, type, mark, state, is_active)
VALUES ('b1b2c3d4-e5f6-4789-aabb-ccddeeff0001', 'TV-Living-01', 'hogar', 'Samsung', 'DISPONIBLE', true);

INSERT INTO apparatus (apparatus_id, name, type, mark, state, is_active)
VALUES ('b1b2c3d4-e5f6-4789-aabb-ccddeeff0002', 'Laptop-Work-02', 'electronica', 'Asus', 'DISPONIBLE', true);

INSERT INTO apparatus (apparatus_id, name, type, mark, state, is_active)
VALUES ('b1b2c3d4-e5f6-4789-aabb-ccddeeff0003', 'Fridge-Smart-03', 'hogar', 'Whirlpool', 'DISPONIBLE', true);

INSERT INTO apparatus (apparatus_id, name, type, mark, state, is_active)
VALUES ('b1b2c3d4-e5f6-4789-aabb-ccddeeff0004', 'Osc-Rigol-04', 'electronica', 'Rigol', 'DISPONIBLE', true);

INSERT INTO apparatus (apparatus_id, name, type, mark, state, is_active)
VALUES ('b1b2c3d4-e5f6-4789-aabb-ccddeeff0005', 'Microwave-Kitchen-05', 'hogar', 'Panasonic', 'PRESTADO', true);

----------------------- Credito ---------------------------------

INSERT INTO credits (id, date_apparatus, date_return, state, is_active, apparatus_id, user_id)
VALUES ('d1d2d3d4-e5f6-4789-aabb-ccddeeff0001',
        '2026-01-20 00:00:00.000',
        NULL,
        'ACTIVO',
        true,
        'b1b2c3d4-e5f6-4789-aabb-ccddeeff0005',
        'a1b2c3d4-e5f6-4789-aabb-ccddeeff0011');

INSERT INTO credits (id, date_apparatus, date_return, state, is_active, apparatus_id, user_id)
VALUES ('d1d2d3d4-e5f6-4789-aabb-ccddeeff0002',
        '2026-01-10 00:00:00.000',
        '2026-01-15 00:00:00.000',
        'DEVUELTO',
        true,
        'b1b2c3d4-e5f6-4789-aabb-ccddeeff0005',
        'a1b2c3d4-e5f6-4789-aabb-ccddeeff0011');