INSERT INTO user (user_name, tax_number, place_of_birth, date_of_birth,deleted)
VALUES ('Bill', '123456', 'Budapest', '2000-01-01',false);
INSERT INTO user (user_name, tax_number, place_of_birth, date_of_birth,deleted)
VALUES ('Bob', '123457', 'Mátészalka', '2000-01-01',false);
INSERT INTO user (user_name, tax_number, place_of_birth, date_of_birth,deleted)
VALUES ('John', '123458', 'Budapest', '2000-01-01',false);

INSERT INTO recipe (product_code, panel_code, cover_code, cable_code, cable_length, cable_length_tolerance,
                     deleted, machine_type)
VALUES ('P0001', 'PP0001', 'PC001', 'PK001Ye-Bl', '500', '10', false, 'assy90');

INSERT INTO recipe (product_code, panel_code, cover_code, cable_code, cable_length, cable_length_tolerance,
                     deleted, machine_type)
VALUES ('P0002', 'PP0001', 'PC001', 'PK001Ye-Bl', '600', '10', false, 'assy90');
INSERT INTO recipe (product_code, panel_code, cover_code, cable_code, cable_length, cable_length_tolerance,
                     deleted, machine_type)
VALUES ('P0003', 'PP0002', 'PC002', 'PK002R-Bl', '300', '5', false, 'assy90');

INSERT INTO machine (machine_number,machine_type) VALUES ('ASSY01','assy90');
INSERT INTO machine (machine_number,machine_type) VALUES ('ASSY02','assy90');
INSERT INTO machine (machine_number,machine_type) VALUES ('ASSY03','assy180');

INSERT INTO product  (machine_id,recipe_id,user_id,product_lot,panel_id,panel_lot,cover_lot,cable_lot,production_time,deleted)
VALUES (1,1,1,'PL000','PPL000','PP000','PCL000','PKL000','2000-01-01',false);

INSERT INTO product  (machine_id,recipe_id,user_id,product_lot,panel_id,panel_lot,cover_lot,cable_lot,production_time,deleted)
VALUES (1,1,1,'PL001','PPL001','PP001','PCL001','PKL001','2020-06-01',false);

INSERT INTO product  (machine_id,recipe_id,user_id,product_lot,panel_id,panel_lot,cover_lot,cable_lot,production_time,deleted)
VALUES (1,1,1,'PL001','PPL002','PP001','PCL001','PKL001','2020-06-01',false);

INSERT INTO product  (machine_id,recipe_id,user_id,product_lot,panel_id,panel_lot,cover_lot,cable_lot,production_time,deleted)
VALUES (1,1,1,'PL001','PPL003','PP001','PCL001','PKL001','2020-01-01',false);

INSERT INTO product  (machine_id,recipe_id,user_id,product_lot,panel_id,panel_lot,cover_lot,cable_lot,production_time,deleted)
VALUES (1,3,1,'PL003','PPL100','PP100','PCL100','PKL100','2022-06-01',false);

INSERT INTO product  (machine_id,recipe_id,user_id,product_lot,panel_id,panel_lot,cover_lot,cable_lot,production_time,deleted)
VALUES (1,3,1,'PL003','PPL101','PP100','PCL100','PKL100','2022-06-01',false);

INSERT INTO product  (machine_id,recipe_id,user_id,product_lot,panel_id,panel_lot,cover_lot,cable_lot,production_time,deleted)
VALUES (2,3,1,'PL003','PPL102','PP100','PCL100','PKL001','2022-06-01',false);

INSERT INTO product  (machine_id,recipe_id,user_id,product_lot,panel_id,panel_lot,cover_lot,cable_lot,production_time,deleted)
VALUES (2,3,1,'PL000','PPL103','PP100','PCL100','PKL001','2022-06-01',false);

INSERT INTO machine_status (machine_id,product_id,status_type,station_number,start_time,end_time,description,active)
VALUES (1,1,'STOP','0','2022-06-01','2022-06-01','Machine created',true);

INSERT INTO machine_status (machine_id,product_id,status_type,station_number,start_time,end_time,description,active)
VALUES (2,1,'STOP','0','2022-06-01','2022-06-01','Machine created',true);

INSERT INTO machine_status (machine_id,product_id,status_type,station_number,start_time,end_time,description,active)
VALUES (3,1,'STOP','0','2022-06-01','2022-06-01','Machine created',true);