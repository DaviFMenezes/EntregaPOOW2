create table usuarios (
    id serial primary key,
    uuid uuid not null unique,
    nome varchar(100) not null,
    login varchar(60) not null unique,
    senha_hash varchar(100) not null,
    perfil varchar(30) not null default 'ROLE_USER'
);
