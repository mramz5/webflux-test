drop table if exists customer_order;
drop table if exists customer;
drop table if exists product;

create table customer
(
    id    integer primary key generated always as identity,
    name  varchar(50),
    email varchar(100)
);

create table product
(
    id          integer primary key generated always as IDENTITY,
    description varchar(100),
    price       numeric(5, 2)
);

create table customer_order
(
    order_id    uuid primary key         default gen_random_uuid(),
    customer_id integer,
    product_id  integer,
    amount      integer,
    order_date  timestamp with time zone default current_timestamp,
    foreign key (customer_id) references customer (id),
    foreign key (product_id) references product (id)
);

