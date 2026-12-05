alter table livros add column autor_id integer;
alter table livros add constraint fk_livros_autores foreign key (autor_id) references autores(id);
create index idx_livros_autor_id on livros(autor_id);
