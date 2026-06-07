use session20_database;

INSERT INTO roles(role_name)
VALUES ('ROLE_ADMIN'),
       ('ROLE_ARTIST');

INSERT INTO accounts(username, password, is_active)
VALUES ('admin', '$2a$10$meHAVmsqVdhMc23P7xGE3uFcD0XjEPF89fdZOFKVKdhStbJ6MU', true);


INSERT INTO accounts(username, password, is_active)
VALUES ('artist1', '$2a$10$meHAVmsqVdhMc23P7xGE3uFcD0XjEPF89fdZOFKVKdhStbJ6MU', true);

INSERT INTO account_roles(account_id, role_id)
VALUES (1, 1),
       (2, 2);

INSERT INTO artworks(title, description, is_published, owner_id)
VALUES ('Mona Lisa', 'Public artwork', true, 2),
       ('Secret Sketch', 'Private artwork', false, 2),
       ('Admin Hidden', 'Admin artwork', false, 1);