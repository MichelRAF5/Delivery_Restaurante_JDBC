create database delivery_restaurante;

use delivery_restaurante;

-- Tabela do cardápio
create table cardapio (
	id int primary key auto_increment,
    nome_produto varchar(100) not null,
    preco decimal(10, 2) not null
);

insert into cardapio (nome_produto, preco)
values
('Hambúrguer Artesanal Combo', 65.00),
('Batata Frita Especial Suprema', 38.70),
('Pizza Margherita Grande', 89.99),
('Feijoada Executiva Completa', 74.00),
('Refrigerante Lata', 8.00),
('Pudim de Leite Família', 28.50);

-- Tabela de clientes registrados
create table clientes (
	id int primary key auto_increment,
    email varchar(100) not null,
    senha varchar(100) not null
);

insert into clientes (email, senha)
values
('cliente1@gmail.com', 'cliente1'),
('cliente2@gmail.com', 'cliente2'),
('cliente3@gmail.com', 'clinete3');