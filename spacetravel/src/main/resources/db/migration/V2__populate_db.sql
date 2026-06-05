-- Planets (5)
INSERT INTO planet (id, name) VALUES ('EARTH',   'Earth');
INSERT INTO planet (id, name) VALUES ('MARS',    'Mars');
INSERT INTO planet (id, name) VALUES ('VENUS',   'Venus');
INSERT INTO planet (id, name) VALUES ('JUPITER', 'Jupiter');
INSERT INTO planet (id, name) VALUES ('SATURN',  'Saturn');

-- Clients (10)
INSERT INTO client (name) VALUES ('Alice Johnson');
INSERT INTO client (name) VALUES ('Bob Martinez');
INSERT INTO client (name) VALUES ('Carol White');
INSERT INTO client (name) VALUES ('David Brown');
INSERT INTO client (name) VALUES ('Eva Green');
INSERT INTO client (name) VALUES ('Frank Lee');
INSERT INTO client (name) VALUES ('Grace Kim');
INSERT INTO client (name) VALUES ('Henry Park');
INSERT INTO client (name) VALUES ('Irene Clark');
INSERT INTO client (name) VALUES ('Jack Wilson');

-- Tickets (10)
INSERT INTO ticket (created_at, client_id, from_planet_id, to_planet_id)
VALUES ('2024-01-10 08:00:00', 1, 'EARTH',   'MARS');

INSERT INTO ticket (created_at, client_id, from_planet_id, to_planet_id)
VALUES ('2024-01-15 09:30:00', 2, 'MARS',    'VENUS');

INSERT INTO ticket (created_at, client_id, from_planet_id, to_planet_id)
VALUES ('2024-02-01 11:00:00', 3, 'EARTH',   'JUPITER');

INSERT INTO ticket (created_at, client_id, from_planet_id, to_planet_id)
VALUES ('2024-02-14 14:00:00', 4, 'VENUS',   'SATURN');

INSERT INTO ticket (created_at, client_id, from_planet_id, to_planet_id)
VALUES ('2024-03-05 07:45:00', 5, 'JUPITER', 'EARTH');

INSERT INTO ticket (created_at, client_id, from_planet_id, to_planet_id)
VALUES ('2024-03-20 16:20:00', 6, 'SATURN',  'MARS');

INSERT INTO ticket (created_at, client_id, from_planet_id, to_planet_id)
VALUES ('2024-04-02 10:10:00', 7, 'MARS',    'EARTH');

INSERT INTO ticket (created_at, client_id, from_planet_id, to_planet_id)
VALUES ('2024-04-18 13:00:00', 8, 'VENUS',   'JUPITER');

INSERT INTO ticket (created_at, client_id, from_planet_id, to_planet_id)
VALUES ('2024-05-07 06:30:00', 9, 'EARTH',   'SATURN');

INSERT INTO ticket (created_at, client_id, from_planet_id, to_planet_id)
VALUES ('2024-05-22 18:45:00', 10, 'JUPITER', 'VENUS');
