create extension if not exists pgcrypto;

create table autores(
    id serial not null primary key,
    uuid uuid default gen_random_uuid(),
    nome varchar(100) not null,
    nacionalidade varchar(50) not null
);

create table livros(
    id serial not null primary key,
    uuid uuid default gen_random_uuid(),
    titulo varchar(150) not null,
    isbn varchar(30) not null unique,
    genero varchar(50) not null,
    ano_publicacao integer,
    quantidade integer not null
);

create table leitores(
    id serial not null primary key,
    uuid uuid default gen_random_uuid(),
    nome varchar(100) not null,
    email varchar(100) not null unique,
    telefone varchar(20) not null
);
