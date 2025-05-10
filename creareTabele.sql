use assigment;
create table Client (
    idClient int primary key,
    name varchar(50) not null,
    address varchar(50) not null,
    cellphone varchar(12),
    email varchar(25) not null
);
create table Product (
    idProduct int primary key,
    productName varchar(50) not null,
    productPrice float,
    cuantity int
);

create table OrderTable (
    idO int primary key ,
    idClient int,
    idProdus int,
    cuantity int,
    constraint fk_idClient_Order
    foreign key (idClient) references Client(idClient) on delete cascade on update cascade,
    constraint fk_idProdus_Order
    foreign key (idProdus) references Product(idProduct) on delete cascade on update cascade
);
