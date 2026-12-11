CREATE DATABASE lnf_schema;
USE lnf_schema;

CREATE TABLE account (
  name varchar(64) NOT NULL,
  email varchar(100) NOT NULL UNIQUE,
  phone_number numeric(10,0),
  account_id numeric (8,0),
  primary key (account_id)
);

CREATE TABLE operational_staff (
  staff_password varchar(30) NOT NULL,
  account_id numeric (8,0),
  foreign key (account_id) references account(account_id),
  primary key (account_id)
);

CREATE TABLE system_user(
  profession varchar(32) NOT NULL,
  account_id numeric (8,0),
  foreign key (account_id) references account(account_id),
  primary key (account_id )
);


CREATE TABLE location(
  location_id varchar(5),
  building ENUM ('EKR', 'MRR') NOT NULL,
  primary key (location_id)
);


CREATE TABLE room(
  location_id varchar(5),
  room_number varchar(3) NOT NULL,
  foreign key (location_id) references location(location_id),
  primary key (location_id)
);

CREATE TABLE public_space(
  location_id varchar(5),
  name varchar(15) NOT NULL,
  foreign key (location_id) references location(location_id),
  primary key (location_id)
);

CREATE TABLE ticket(
  ticket_id numeric(10,0),
  submission_date DATE NOT NULL,
  is_resolved boolean DEFAULT FALSE,
  ticket_type ENUM ('ELECTRONICS', 'BOTTLES', 'MISCELLANEOUS', 'JEWELRY', 'WALLET', 'CLOTHING', 'UMBRELLA') NOT NULL,
  item_color varchar (60),
  item_size varchar(60),
  item_height varchar(60),
  item_shape varchar(60),
  item_description varchar(60),
  account_id numeric(8,0),
  location_id varchar(5),
  foreign key (location_id) references location(location_id),
  foreign key (account_id) references account(account_id),
  primary key (ticket_id)
);

CREATE TABLE managed_ticket(
  ticket_id numeric(16,0),
  staff_id numeric(8,0),
  foreign key(ticket_id) references ticket(ticket_id),
  foreign key (staff_id) references operational_staff(account_id),
);

CREATE TABLE item(
  item_id numeric(12,0),
  submission_date DATE NOT NULL,
  is_found boolean DEFAULT FALSE,
  item_name varchar(30),
  item_type ENUM ('ELECTRONICS', 'BOTTLES', 'MISCELLANEOUS', 'JEWELRY', 'WALLET', 'CLOTHING', 'UMBRELLA'),
  item_color varchar (60),
  item_size varchar(60),
  item_height varchar(60),
  item_shape varchar(60),
  item_description varchar(100),
  provided_name varchar(60),
  location_id varchar(5),
  foreign key (location_id) references location(location_id),
  primary key (item_id)
);




