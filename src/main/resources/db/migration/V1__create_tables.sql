create table machine_status
(
    id             integer AUTO_INCREMENT PRIMARY KEY,
    machine_id     integer,
    product_id     integer,
    status_type    varchar(50),
    station_number varchar(10),
    start_time     timestamp,
    end_time       timestamp,
    description    varchar(255),
    active         bit
);
CREATE TABLE machine
(
    id                integer AUTO_INCREMENT PRIMARY KEY,
    machine_number    varchar(50),
    machine_type      varchar(50)
);

create table product
(
    id              integer AUTO_INCREMENT PRIMARY KEY,
    machine_id      integer,
    recipe_id       integer,
    user_id         integer,
    product_lot     varchar(50),
    panel_id        varchar(50) UNIQUE,
    panel_lot       varchar(50),
    cover_lot       varchar(50),
    cable_lot       varchar(50),
    production_time timestamp,
    deleted         bit default false
);

create table recipe
(
    id                     integer AUTO_INCREMENT PRIMARY KEY,
    product_code           varchar(50) UNIQUE,
    panel_code             varchar(50),
    cover_code             varchar(50),
    cable_code             varchar(50),
    cable_length           varchar(50),
    cable_length_tolerance varchar(10),
    deleted                bit default false,
    machine_type           varchar(50)

);

create table user
(
    id             integer AUTO_INCREMENT PRIMARY KEY,
    user_name      varchar(255),
    tax_number     varchar(50) UNIQUE,
    place_of_birth varchar(50),
    date_of_birth  date,
    deleted        bit default false
);

ALTER TABLE machine_status
    ADD CONSTRAINT fk_machine_id FOREIGN KEY (machine_id) REFERENCES machine (id);
ALTER TABLE machine_status
ADD CONSTRAINT fk_product_id FOREIGN KEY (product_id) REFERENCES product(id);
ALTER TABLE product
    ADD CONSTRAINT fk_machine2_id FOREIGN KEY (machine_id) REFERENCES machine (id);
ALTER TABLE product
    ADD CONSTRAINT fk_recipe_id FOREIGN KEY (recipe_id) REFERENCES recipe (id);
ALTER TABLE product
    ADD CONSTRAINT fk_user_id_products FOREIGN KEY (user_id) REFERENCES user (id);
