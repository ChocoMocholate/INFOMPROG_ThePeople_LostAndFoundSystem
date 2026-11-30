CREATE DATABASE cbinfom_mco;
USE cbinfom_mco;

CREATE TABLE account (
  name varchar(64),
  email varchar(100),
  phone_number numeric(10,0),
  account_id numeric (8,0),
  primary key (account_id)
  );

CREATE TABLE operational_staff (
  staff_password varchar(30),
  staff_id numeric (8,0),
  primary key (staff_id)
  );

CREATE TABLE system_user(
  profession varchar(32),
  user_id numeric (8,0),
  primary key (user_id )
);

CREATE TABLE ticket(
  ticket_id numeric(16,0),
  ticket_type ENUM ('ELECTRONICS', 'BOTTLES', 'MISCENLLANEOUS'),
  item_color varchar (60),
  item_size varchar(60),
  item_height varchar(60),
  item_shape varchar(60),
  primary key (ticket_id)
);

