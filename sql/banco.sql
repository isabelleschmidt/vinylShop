
CREATE DATABASE vinyl_shop;

USE vinyl_shop;

CREATE TABLE disco (
                       id INT PRIMARY KEY AUTO_INCREMENT,
                       titulo VARCHAR(100) NOT NULL,
                       artista VARCHAR(100) NOT NULL,
                       genero VARCHAR(50),
                       ano INT,
                       preco_locacao DOUBLE,
                       disponivel BOOLEAN
);

CREATE TABLE disco_especial (
                                id_disco INT PRIMARY KEY,
                                edicao_limitada BOOLEAN,
                                numero_edicao INT,
                                conteudo_extra VARCHAR(200),

                                FOREIGN KEY (id_disco) REFERENCES disco(id)
);

INSERT INTO disco
(titulo, artista, genero, ano, preco_locacao, disponivel)
VALUES
    ('1989', 'Taylor Swift', 'Pop', 2014, 15.00, TRUE),
    ('AM', 'Arctic Monkeys', 'Rock', 2013, 12.00, TRUE);

SELECT * FROM disco;

INSERT INTO disco
(titulo, artista, genero, ano, preco_locacao, disponivel)
VALUES
    ('folklore', 'Taylor Swift', 'Indie Folk', 2020, 25.00, TRUE);

INSERT INTO disco_especial
(id_disco, edicao_limitada, numero_edicao, conteudo_extra)
VALUES
    (LAST_INSERT_ID(), TRUE, 1, 'Encarte exclusivo');


SELECT
    d.id,
    d.titulo,
    d.artista,
    d.genero,
    d.ano,
    d.preco_locacao,
    d.disponivel,
    de.edicao_limitada,
    de.numero_edicao,
    de.conteudo_extra
FROM disco d
         JOIN disco_especial de
              ON d.id = de.id_disco;

select * from disco;

show tables;
show databases;

USE vinyl_shop;

SHOW TABLES;

SELECT * FROM disco;

describe disco_especial;

SELECT *
FROM disco
         JOIN disco_especial
              ON disco.id = disco_especial.id_disco;