CREATE TABLE authors(
    author_id SERIAL PRIMARY KEY,
    author_name VARCHAR(30),
    gender VARCHAR(10)

);

INSERT INTO authors(author_name, gender) VALUES ('karong','male');
SELECT * FROM authors;

CREATE  TABLE books(
    book_id SERIAL PRIMARY KEY ,
    title VARCHAR (50),
    published_date timestamp,
    author_id int not null,
    constraint fk_key foreign key (author_id) references authors(author_id) on update cascade on delete cascade
);

INSERT INTO books (title, published_date, author_id)
VALUES ('Koko', '2026-04-23 12:37:49', 3);


CREATE TABLE categories(
    category_id SERIAL PRIMARY KEY ,
    category_name VARCHAR(50) NOT NULL
);

CREATE TABLE book_category(
    book_id int not null ,
    category_id int not null ,
    PRIMARY KEY (book_id,category_id),
    CONSTRAINT fk_book FOREIGN KEY (book_id)
        references books(book_id) on update cascade on delete cascade ,
    constraint fk_category foreign key (category_id)
        references categories(category_id) on update cascade on delete cascade
);

INSERT INTO categories(category_name) VALUES ('Math'),
                                             ('History'),
                                             ('Khmer'),
                                             ('English');

INSERT INTO book_category(book_id, category_id) VALUES (11,1),
                                                       (12,2),
                                                       (13,3),
                                                       (11,4);

SELECT c.category_id,c.category_name
FROM book_category bc
         INNER JOIN categories c
                    ON bc.category_id= c.category_id
WHERE book_id = 11;
