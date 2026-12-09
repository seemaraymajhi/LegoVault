INSERT INTO themes (name, age_range, description)
VALUES ('Star Wars', '9+', 'Sets based on the Star Wars universe'),
       ('Technic', '18+', 'Detailed display models for adult builders'),
       ('City', '5+', 'Vehicles and buildings inspired by everyday life'),
       ('Speed Champions', '9+', 'Detailed LEGO models of famous cars'),
       ('Creator Expert', '18+', 'Advanced display models for experienced builders'),
       ('Architecture', '13+', 'Models of famous buildings and landmarks'),
       ('Friends', '6+', 'Sets focused on Heartlake City and its characters'),
       ('Ninjago', '7+', 'Action sets based on the Ninjago universe'),
       ('Harry Potter', '9+', 'Sets based on the Harry Potter world'),
       ('Ideas', '18+', 'Fan-designed LEGO sets selected for production');

INSERT INTO lego_sets (id, name, piece_count, price, release_date, difficulty, retired, image_url, theme_id)
VALUES ('00000000-0000-0000-0000-000000000001', 'Millennium Falcon', 7541, 849.99, '2017-10-01', 'EXPERT', FALSE, 'https://images.brickset.com/sets/images/75192-1.jpg', 1),
       ('00000000-0000-0000-0000-000000000002', 'Police Station', 668, 79.99, '2022-01-01', 'MEDIUM', FALSE, 'https://images.brickset.com/sets/images/60316-1.jpg', 3),
       ('00000000-0000-0000-0000-000000000003', 'Bugatti Chiron', 3599, 349.99, '2018-06-01', 'HARD', TRUE, 'https://images.brickset.com/sets/images/42083-1.jpg', 2),
       ('00000000-0000-0000-0000-000000000004', 'Luke Skywalker''s X-Wing Fighter', 474, 49.99, '2021-03-01', 'MEDIUM', TRUE, 'https://images.brickset.com/sets/images/75301-1.jpg', 1),
       ('00000000-0000-0000-0000-000000000005', 'Fire Station', 540, 64.99, '2022-01-01', 'EASY', FALSE, 'https://images.brickset.com/sets/images/60320-1.jpg', 3),
       ('00000000-0000-0000-0000-000000000006', 'Ferrari 812 Competizione', 261, 24.99, '2023-03-01', 'EASY', FALSE, 'https://images.brickset.com/sets/images/76914-1.jpg', 4),
       ('00000000-0000-0000-0000-000000000007', 'Eiffel Tower', 10001, 629.99, '2022-11-25', 'EXPERT', FALSE, 'https://images.brickset.com/sets/images/10307-1.jpg', 5),
       ('00000000-0000-0000-0000-000000000008', 'Hogwarts Castle', 6020, 469.99, '2018-09-01', 'EXPERT', TRUE, 'https://images.brickset.com/sets/images/71043-1.jpg', 9),
       ('00000000-0000-0000-0000-000000000009', 'Ninja Dojo Temple', 1394, 99.99, '2022-01-01', 'HARD', FALSE, 'https://images.brickset.com/sets/images/71767-1.jpg', 8),
       ('00000000-0000-0000-0000-000000000010', 'Central Perk', 1070, 69.99, '2019-09-01', 'MEDIUM', TRUE, 'https://images.brickset.com/sets/images/21319-1.jpg', 10);

INSERT INTO lego_pieces (name, color, material)
VALUES ('2x4 Brick', 'Red', 'PLASTIC'),
       ('2x6 Plate', 'Light Grey', 'PLASTIC'),
       ('Technic Pin', 'Black', 'PLASTIC'),
       ('Vehicle Tyre', 'Black', 'RUBBER'),
       ('Plant Leaf', 'Green', 'PLASTIC'),
       ('Car Windshield', 'Transparent', 'PLASTIC'),
       ('Technic Axle', 'Grey', 'PLASTIC'),
       ('Wheel Rim', 'Silver', 'PLASTIC'),
       ('Small Chain', 'Dark Grey', 'METAL'),
       ('Rubber Band', 'Black', 'RUBBER');

INSERT INTO lego_set_pieces (lego_set_id, lego_piece_id)
VALUES ((SELECT id FROM lego_sets WHERE name = 'Millennium Falcon'), 2),
       ((SELECT id FROM lego_sets WHERE name = 'Millennium Falcon'), 3),
       ((SELECT id FROM lego_sets WHERE name = 'Luke Skywalker''s X-Wing Fighter'), 2),
       ((SELECT id FROM lego_sets WHERE name = 'Luke Skywalker''s X-Wing Fighter'), 5),
       ((SELECT id FROM lego_sets WHERE name = 'Luke Skywalker''s X-Wing Fighter'), 3),
       ((SELECT id FROM lego_sets WHERE name = 'Police Station'), 1),
       ((SELECT id FROM lego_sets WHERE name = 'Police Station'), 4),
       ((SELECT id FROM lego_sets WHERE name = 'Fire Station'), 1),
       ((SELECT id FROM lego_sets WHERE name = 'Fire Station'), 4),
       ((SELECT id FROM lego_sets WHERE name = 'Bugatti Chiron'), 3),
       ((SELECT id FROM lego_sets WHERE name = 'Bugatti Chiron'), 4),
       ((SELECT id FROM lego_sets WHERE name = 'Ferrari 812 Competizione'), 6),
       ((SELECT id FROM lego_sets WHERE name = 'Eiffel Tower'), 9),
       ((SELECT id FROM lego_sets WHERE name = 'Hogwarts Castle'), 1),
       ((SELECT id FROM lego_sets WHERE name = 'Hogwarts Castle'), 5),
       ((SELECT id FROM lego_sets WHERE name = 'Ninja Dojo Temple'), 7),
       ((SELECT id FROM lego_sets WHERE name = 'Ninja Dojo Temple'), 9),
       ((SELECT id FROM lego_sets WHERE name = 'Ninja Dojo Temple'), 10);