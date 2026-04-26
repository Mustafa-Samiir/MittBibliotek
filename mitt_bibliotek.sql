-- ============================================================
-- Mitt Bibliotek - Databasschema och Testdata
-- ============================================================

CREATE DATABASE IF NOT EXISTS mitt_bibliotek;
USE mitt_bibliotek;

-- ------------------------------------------------------------
-- AUTHORS
-- ------------------------------------------------------------
CREATE TABLE authors (
    id          INT AUTO_INCREMENT PRIMARY KEY,
    first_name  VARCHAR(100) NOT NULL,
    last_name   VARCHAR(100) NOT NULL,
    nationality VARCHAR(100),
    birth_date  DATE
);

-- ------------------------------------------------------------
-- CATEGORIES
-- ------------------------------------------------------------
CREATE TABLE categories (
    id          INT AUTO_INCREMENT PRIMARY KEY,
    name        VARCHAR(100) NOT NULL,
    description VARCHAR(255)
);

-- ------------------------------------------------------------
-- BOOKS
-- ------------------------------------------------------------
CREATE TABLE books (
    id               INT AUTO_INCREMENT PRIMARY KEY,
    title            VARCHAR(255) NOT NULL,
    isbn             VARCHAR(20)  NOT NULL UNIQUE,
    year_published   INT,
    total_copies     INT          NOT NULL DEFAULT 1,
    available_copies INT          NOT NULL DEFAULT 1,
    summary          TEXT,
    language         VARCHAR(50),
    page_count       INT
);

-- ------------------------------------------------------------
-- BOOK_AUTHORS (M:M books <-> authors)
-- ------------------------------------------------------------
CREATE TABLE book_authors (
    book_id   INT NOT NULL,
    author_id INT NOT NULL,
    PRIMARY KEY (book_id, author_id),
    FOREIGN KEY (book_id)   REFERENCES books(id)   ON DELETE CASCADE,
    FOREIGN KEY (author_id) REFERENCES authors(id) ON DELETE CASCADE
);

-- ------------------------------------------------------------
-- BOOK_CATEGORIES (M:M books <-> categories)
-- ------------------------------------------------------------
CREATE TABLE book_categories (
    book_id     INT NOT NULL,
    category_id INT NOT NULL,
    PRIMARY KEY (book_id, category_id),
    FOREIGN KEY (book_id)     REFERENCES books(id)      ON DELETE CASCADE,
    FOREIGN KEY (category_id) REFERENCES categories(id) ON DELETE CASCADE
);

-- ------------------------------------------------------------
-- MEMBERS
-- ------------------------------------------------------------
CREATE TABLE members (
    id              INT AUTO_INCREMENT PRIMARY KEY,
    first_name      VARCHAR(100) NOT NULL,
    last_name       VARCHAR(100) NOT NULL,
    email           VARCHAR(255) NOT NULL UNIQUE,
    phone           VARCHAR(20),
    membership_date DATE         NOT NULL,
    membership_type VARCHAR(50)  NOT NULL DEFAULT 'STANDARD',
    status          VARCHAR(50)  NOT NULL DEFAULT 'ACTIVE'
);

-- ------------------------------------------------------------
-- LOANS
-- ------------------------------------------------------------
CREATE TABLE loans (
    id          INT AUTO_INCREMENT PRIMARY KEY,
    book_id     INT  NOT NULL,
    member_id   INT,
    loan_date   DATE NOT NULL,
    due_date    DATE NOT NULL,
    return_date DATE,
    FOREIGN KEY (book_id)   REFERENCES books(id)   ON DELETE RESTRICT,
    FOREIGN KEY (member_id) REFERENCES members(id) ON DELETE SET NULL
);

-- ============================================================
-- TESTDATA
-- ============================================================

-- AUTHORS
INSERT INTO authors (id, first_name, last_name, nationality, birth_date) VALUES
(1, 'Frank',  'Herbert',  'American', '1920-10-08'),
(2, 'J.R.R.', 'Tolkien',  'British',  '1892-01-03'),
(3, 'George', 'Martin',   'American', '1948-09-20'),
(4, 'J.K.',   'Rowling',  'British',  '1965-07-31'),
(5, 'Stieg',  'Larsson',  'Swedish',  '1954-08-15'),
(6, 'Astrid', 'Lindgren', 'Swedish',  '1907-11-14');

-- CATEGORIES
INSERT INTO categories (id, name, description) VALUES
(1, 'Science Fiction', 'Spekulativ fiktion med vetenskap och teknologi'),
(2, 'Fantasy',         'Fiktion med magi och övernaturliga element'),
(3, 'Thriller',        'Spänningsroman med action och mysterium'),
(4, 'Barn',            'Böcker för barn och unga');

-- BOOKS
INSERT INTO books (id, title, isbn, year_published, total_copies, available_copies, summary, language, page_count) VALUES
(1,  'Dune',                      '978-0-441-17271-9', 1965, 3, 2, 'En episk sci-fi saga om planeten Arrakis och det värdefulla kryddorna.',          'English', 412),
(2,  'Dune Messiah',               '978-0-441-17272-6', 1969, 2, 2, 'Fortsättningen på Dune - Paul Atreides kämpar med sin roll som messias.',         'English', 331),
(3,  'The Lord of the Rings',      '978-0-618-64561-7', 1954, 4, 3, 'Hobbiterna Frodo och Sam ger sig ut på ett farligt uppdrag för att förstöra ringen.', 'English', 1178),
(4,  'The Hobbit',                 '978-0-618-00221-3', 1937, 3, 3, 'Bilbo Baggins äventyr med dvärgar och draken Smaug.',                             'English', 310),
(5,  'A Game of Thrones',          '978-0-553-10354-0', 1996, 3, 1, 'Sju adelshus kämpar om kontrollen av järntronen i Westeros.',                     'English', 694),
(6,  'A Clash of Kings',           '978-0-553-10803-3', 1998, 2, 2, 'Kriget om järntronen fortsätter med nya allierade och fiender.',                  'English', 761),
(7,  'Harry Potter och de vises sten', '978-91-29-65242-4', 1997, 5, 4, 'Harry Potter börjar på Hogwarts och upptäcker sin magiska identitet.',         'Swedish', 267),
(8,  'Harry Potter och hemligheternas kammare', '978-91-29-65243-1', 1998, 4, 3, 'Harry återvänder till Hogwarts och möter nya faror.',                   'Swedish', 318),
(9,  'Män som hatar kvinnor',      '978-91-46-21000-3', 2005, 3, 2, 'Journalist Mikael Blomkvist utreder ett 40-år gammalt försvinnande.',              'Swedish', 533),
(10, 'Flickan som lekte med elden','978-91-46-21001-0', 2006, 2, 1, 'Lisbeth Salander är misstänkt för mord och måste rensa sitt namn.',               'Swedish', 569),
(11, 'Pippi Långstrump',           '978-91-29-65100-7', 1945, 5, 5, 'Den starka och självständiga Pippi bor ensam med sin häst och apa.',              'Swedish', 160),
(12, 'Emil i Lönneberga',          '978-91-29-65101-4', 1963, 4, 4, 'Emil är en pojke i Småland som alltid hittar på bus.',                            'Swedish', 158);

-- BOOK_AUTHORS
INSERT INTO book_authors (book_id, author_id) VALUES
(1,  1), -- Dune - Frank Herbert
(2,  1), -- Dune Messiah - Frank Herbert
(3,  2), -- Lord of the Rings - Tolkien
(4,  2), -- The Hobbit - Tolkien
(5,  3), -- Game of Thrones - Martin
(6,  3), -- Clash of Kings - Martin
(7,  4), -- Harry Potter 1 - Rowling
(8,  4), -- Harry Potter 2 - Rowling
(9,  5), -- Män som hatar kvinnor - Larsson
(10, 5), -- Flickan som lekte med elden - Larsson
(11, 6), -- Pippi - Lindgren
(12, 6); -- Emil - Lindgren

-- BOOK_CATEGORIES
INSERT INTO book_categories (book_id, category_id) VALUES
(1,  1), -- Dune - Sci-fi
(2,  1), -- Dune Messiah - Sci-fi
(3,  2), -- Lord of the Rings - Fantasy
(4,  2), -- The Hobbit - Fantasy
(5,  2), -- Game of Thrones - Fantasy
(6,  2), -- Clash of Kings - Fantasy
(7,  2), -- Harry Potter 1 - Fantasy
(7,  4), -- Harry Potter 1 - Barn
(8,  2), -- Harry Potter 2 - Fantasy
(8,  4), -- Harry Potter 2 - Barn
(9,  3), -- Män som hatar kvinnor - Thriller
(10, 3), -- Flickan som lekte med elden - Thriller
(11, 4), -- Pippi - Barn
(12, 4); -- Emil - Barn

-- MEMBERS
INSERT INTO members (id, first_name, last_name, email, phone, membership_date, membership_type, status) VALUES
(1, 'Nils',    'Karlsson', 'nils.karlsson@email.com',   '070-1234567', '2023-01-15', 'STANDARD', 'ACTIVE'),
(2, 'Ronaldo', 'Silva',    'ronaldo.silva@email.com',   '070-2345678', '2022-06-10', 'PREMIUM',  'ACTIVE'),
(3, 'Messi',   'Garcia',   'messi.garcia@email.com',    '070-3456789', '2023-03-20', 'STANDARD', 'ACTIVE'),
(4, 'Johanna', 'Berg',     'johanna.berg@email.com',    '070-4567890', '2021-11-05', 'PREMIUM',  'ACTIVE'),
(5, 'Elsa',    'Svensson', 'elsa.svensson@email.com',   '070-5678901', '2024-01-08', 'STANDARD', 'ACTIVE');

-- LOANS
INSERT INTO loans (id, book_id, member_id, loan_date, due_date, return_date) VALUES
(1, 1, 1, '2026-03-01', '2026-03-22', '2026-03-20'), -- Nils lånade Dune, återlämnad
(2, 5, 2, '2026-03-10', '2026-03-31', NULL),          -- Ronaldo har Game of Thrones, ej återlämnad
(3, 7, 3, '2026-03-15', '2026-04-05', NULL),          -- Messi har Harry Potter 1, ej återlämnad
(4, 9, 4, '2026-02-01', '2026-02-22', '2026-02-20'), -- Johanna lånade Män som hatar kvinnor, återlämnad
(5, 3, 5, '2026-04-01', '2026-04-22', NULL);          -- Elsa har Lord of the Rings, ej återlämnad
