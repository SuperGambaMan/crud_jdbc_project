create table user
(
    id       int auto_increment
        primary key,
    username varchar(100) not null,
    password varchar(255) not null
);
