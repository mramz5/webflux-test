insert into customer(name, email)
values ('sam', 'sam@yahoo.com'),
       ('mike', 'mike@gmail.com'),
       ('jake', 'jake@gmail.com'),
       ('hassan', 'hassan@gmail.com'),
       ('hossein', 'hossein@gmail.com'),
       ('lorem', 'lorem@gmail.com'),
       ('nooh', 'nooh@gmail.com'),
       ('eisa', 'nooh@gmail.com'),
       ('yunos', 'yunos@gmail.com'),
       ('ebrahim', 'ebrahim@gmail.com');

insert into product(description, price)
values ('xiaomi', 100),
       ('iphone', 40),
       ('ipad', 20),
       ('sumsong', 90),
       ('apple pro', 200),
       ('xiaomi redmi note 17', 98),
       ('xiaomi', 120),
       ('xpreia', 190),
       ('blackberry', 300),
       ('sony six', 78);

insert into customer_order(customer_id, product_id, amount)
values (1, 1, 100),
       (1, 2, 310),
       (2, 1, 344),
       (2, 4, 3123),
       (3, 5, 455),
       (4, 6, 454),
       (5, 7, 123),
       (6, 8, 343),
       (7, 9, 12),
       (8, 3, 965);