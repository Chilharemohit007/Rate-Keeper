-- src/main/resources/data.sql (loaded on startup if schema empty)
INSERT INTO users(id, full_name, username, password) VALUES
(1,'Admin','admin','$2a$10$S0b3QqYzqkSgkq7aYb2H7u1mI7m1pWQmQb0r5Qzqg0cG0r1n7YHma');
-- password: changeit (bcrypt example)
INSERT INTO user_roles(user_id, role) VALUES (1,'ADMIN');