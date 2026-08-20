\c cashflow_db;

INSERT INTO expenseFrequency (id, name) VALUES
(1, 'NONE'),
(2, 'MONTHLY'),
(3, 'WEEKLY'),
(4, 'YEARLY');

INSERT INTO users (id, firstName, lastName, email, phone) VALUES
('U001', 'Jean', 'Dupont', 'jean.dupont@email.com', '0612345678'),
('U002', 'Marie', 'Martin', 'marie.martin@email.com', '0623456789'),
('U003', 'Pierre', 'Bernard', 'pierre.bernard@email.com', '0634567890');

INSERT INTO cashFlow (id, userId, createdAt, amount, type) VALUES
('CF001', 'U001', '2024-01-15 10:30:00', 50.00, 'DONATION'),
('CF002', 'U001', '2024-01-20 14:45:00', 120.50, 'EXPENSE'),
('CF003', 'U002', '2024-02-01 09:15:00', 200.00, 'DONATION'),
('CF004', 'U002', '2024-02-05 16:20:00', 75.25, 'EXPENSE'),
('CF005', 'U003', '2024-02-10 11:00:00', 100.00, 'DONATION');

INSERT INTO donation (cashFlowId, comment) VALUES
('CF001', 'Don pour l''association des étudiants'),
('CF003', 'Contribution projet humanitaire'),
('CF005', 'Donation mensuelle régulière');

INSERT INTO expense (cashFlowId, reason, frequencyId) VALUES
('CF002', 'Achat fournitures bureau', 2),
('CF004', 'Abonnement logiciel', 2);
