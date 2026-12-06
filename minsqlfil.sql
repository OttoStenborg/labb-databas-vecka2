CREATE USER 'labb2'@'localhost' IDENTIFIED BY 'kljdfaewkljfaekjfeskjle';
CREATE DATABASE labb2database;
GRANT ALL PRIVILEGES ON labb2database.* TO 'labb2'@'localhost';

USE labb2database;

CREATE TABLE sections (
    section_id      INT AUTO_INCREMENT,
    section_name    VARCHAR(30) NOT NULL UNIQUE,
    office_location VARCHAR(30) NOT NULL,
    PRIMARY KEY (section_id)
);

INSERT INTO sections (section_id, section_name, office_location)
VALUES (1, 'IT',           'Stockholm'),
       (2, 'HR',           'Göteborg'),
       (3, 'Finance',      'Malmö'),
       (4, 'tomavdelning', 'Uppsala');

CREATE TABLE employees (
    employee_id        INT AUTO_INCREMENT,
    first_name         VARCHAR(30) NOT NULL,
    last_name          VARCHAR(30) NOT NULL,
    email              VARCHAR(50) NOT NULL UNIQUE,
    date_of_employment DATE        NOT NULL,
    section_id         INT         NOT NULL,
    PRIMARY KEY (employee_id),
    FOREIGN KEY (section_id) REFERENCES sections (section_id)
);

INSERT INTO employees (employee_id, first_name, last_name, email, date_of_employment, section_id)
VALUES (1, 'Anna',    'Andersson',  'anna.andersson@hotmail.com',    '2020-01-15', 1),
       (2, 'Bo',      'Bengtsson',  'bo.bengtsson@hotmail.com',      '2019-03-22', 2),
       (3, 'Cecilia', 'Carlsson',   'cecilia.carlsson@hotmail.com',  '2021-07-10', 3),
       (4, 'Gunnar',  'Gustafsson', 'gunnar.gustafsson@hotmail.com', '2018-05-30', 1),
       (5, 'David',   'Dahl',       'david.dahl@hotmail.com',        '2022-02-01', 2),
       (6, 'Elin',    'Ek',         'elin.ek@hotmail.com',           '2023-09-15', 3),
       (7, 'Fredrik', 'Fors',       'fredrik.fors@hotmail.com',      '2024-04-08', 1);

CREATE TABLE competences (
                             competence_id          INT AUTO_INCREMENT,
                             competence_name        VARCHAR(50)  NOT NULL UNIQUE,
                             competence_description VARCHAR(300) NOT NULL,
                             PRIMARY KEY (competence_id)
);

INSERT INTO competences (competence_id, competence_name, competence_description)
VALUES (1, 'Java',               'Programmering och utveckling av applikationer i Java.'),
       (2, 'SQL',                'Skapa frågor och hantera data i relationsdatabaser.'),
       (3, 'Recruitment',        'Planera och genomföra rekryteringsprocesser.'),
       (4, 'Communication',      'Kommunicera tydligt med kollegor och intressenter.'),
       (5, 'Accounting',         'Arbeta med bokföring och ekonomisk uppföljning.'),
       (6, 'Excel',              'Organisera, analysera och presentera data i Excel.'),
       (7, 'Network',         'Konfigurera och felsöka nätverk.'),
       (8, 'Security',           'Arbeta med informationssäkerhet och skydd av system.'),
       (9, 'Project management', 'Planera och leda projekt.');

CREATE TABLE employee_competences (
    employee_id   INT NOT NULL,
    competence_id INT NOT NULL,
    PRIMARY KEY (employee_id, competence_id),
    FOREIGN KEY (employee_id)   REFERENCES employees (employee_id),
    FOREIGN KEY (competence_id) REFERENCES competences (competence_id)
);

INSERT INTO employee_competences (employee_id, competence_id)
VALUES (1, 1),
       (1, 2),
       (2, 3),
       (2, 4),
       (3, 5),
       (3, 6),
       (4, 7),
       (4, 8),
       (7, 1);

CREATE TABLE keycards (
    keycard_id     INT AUTO_INCREMENT,
    keycard_number VARCHAR(20) NOT NULL UNIQUE,
    issue_date     DATE        NOT NULL,
    expiry_date    DATE        NOT NULL,
    employee_id    INT         NOT NULL UNIQUE,
    PRIMARY KEY (keycard_id),
    FOREIGN KEY (employee_id) REFERENCES employees (employee_id)
);

INSERT INTO keycards (keycard_id, keycard_number, issue_date, expiry_date, employee_id)
VALUES (1, 'KC12345', '2024-01-10', '2027-01-10', 1),
       (2, 'KC67890', '2024-03-05', '2027-03-05', 2),
       (3, 'KC54321', '2025-06-01', '2028-06-01', 3);

SELECT e.first_name,
       e.last_name,
       s.section_name
FROM employees AS e
         INNER JOIN sections AS s ON e.section_id = s.section_id
ORDER BY e.employee_id;

SELECT s.section_name,
       e.first_name,
       e.last_name
FROM sections AS s
         LEFT JOIN employees AS e ON s.section_id = e.section_id
ORDER BY s.section_id, e.employee_id;

SELECT e.first_name,
       e.last_name,
       s.section_name,
       k.keycard_number
FROM employees AS e
         LEFT JOIN sections AS s ON e.section_id = s.section_id
         LEFT JOIN keycards AS k ON e.employee_id = k.employee_id
ORDER BY e.employee_id;

SELECT s.section_name,
       e.first_name,
       e.last_name,
       k.keycard_number
FROM sections AS s
         LEFT JOIN employees AS e ON s.section_id = e.section_id
         LEFT JOIN keycards AS k ON e.employee_id = k.employee_id
ORDER BY s.section_id, e.employee_id;

SELECT e.employee_id,
       e.first_name,
       e.last_name,
       e.email,
       e.date_of_employment,
       s.section_id,
       s.section_name,
       s.office_location,
       k.keycard_id,
       k.keycard_number,
       k.issue_date,
       k.expiry_date,
       c.competence_name,
       c.competence_description
FROM employees AS e
         LEFT JOIN sections AS s ON e.section_id = s.section_id
         LEFT JOIN keycards AS k ON e.employee_id = k.employee_id
         LEFT JOIN employee_competences AS ec ON e.employee_id = ec.employee_id
         LEFT JOIN competences AS c ON ec.competence_id = c.competence_id
WHERE e.employee_id = 1;

SELECT e.employee_id,
       e.first_name,
       e.last_name,
       e.email,
       e.date_of_employment,
       s.section_id,
       s.section_name,
       s.office_location,
       k.keycard_id,
       k.keycard_number,
       k.issue_date,
       k.expiry_date,
       c.competence_name,
       c.competence_description
FROM employees AS e
         LEFT JOIN sections AS s ON e.section_id = s.section_id
         LEFT JOIN keycards AS k ON e.employee_id = k.employee_id
         LEFT JOIN employee_competences AS ec ON e.employee_id = ec.employee_id
         LEFT JOIN competences AS c ON ec.competence_id = c.competence_id
WHERE e.employee_id = 4;

SELECT e.employee_id,
       e.first_name,
       e.last_name,
       e.email,
       e.date_of_employment,
       s.section_id,
       s.section_name,
       s.office_location,
       k.keycard_id,
       k.keycard_number,
       k.issue_date,
       k.expiry_date,
       c.competence_name,
       c.competence_description
FROM employees AS e
         LEFT JOIN sections AS s ON e.section_id = s.section_id
         LEFT JOIN keycards AS k ON e.employee_id = k.employee_id
         LEFT JOIN employee_competences AS ec ON e.employee_id = ec.employee_id
         LEFT JOIN competences AS c ON ec.competence_id = c.competence_id
WHERE e.employee_id = 5;

SELECT s.section_name,
       e.first_name,
       e.last_name
FROM sections AS s
         INNER JOIN employees AS e ON s.section_id = e.section_id
ORDER BY s.section_id, e.employee_id;

SELECT s.section_name,
       e.first_name,
       e.last_name
FROM sections AS s
         LEFT JOIN employees AS e ON s.section_id = e.section_id
ORDER BY s.section_id, e.employee_id;

SELECT s.section_name
FROM sections AS s;