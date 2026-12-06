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
  is_resolved boolean DEFAULT FALSE,
  ticket_type ENUM ('ELECTRONICS', 'BOTTLES', 'MISCENLLANEOUS'),
  item_color varchar (60),
  item_size varchar(60),
  item_height varchar(60),
  item_shape varchar(60),
  item_description varchar(60),
  location_id numeric(4,0),
  foreign key (location_id) references location(location_id),
  primary key (ticket_id)
);

CREATE TABLE item(
  item_id numeric(12,0),
  is_found boolean DEFAULT FALSE,
  item_name varchar(30),
  item_type ENUM ('ELECTRONICS', 'BOTTLES', 'MISCENLLANEOUS'),
  item_color varchar (60),
  item_size varchar(60),
  item_height varchar(60),
  item_shape varchar(60),
  item_description varchar(60),
  provided_name varchar(60),
  location_id numeric(4,0),
  foreign key (location_id) references location(location_id),
  primary key (item_id)
);

CREATE TABLE location(
  location_id numeric(4,0),
  building ENUM ('EKR', 'MRR'),
  primary key (location_id)
);

CREATE TABLE room(
  location_id numeric(4,0),
  foreign key (location_id) references location(location_id),
  room_number varChar(10),
  primary key (location_id)
);

CREATE TABLE public_space(
  location_id numeric(4,0),
  foreign key (location_id) references location(location_id),
  name varChar(15),
  primary key (location_id)
);

CREATE TABLE session(
  session_id numeric(16,0),
  start_time time(3),
  end_time time(3),
  primary key (session_id)
);

CREATE TABLE reservation(
  session_id numeric(16,0),
  foreign key (session_id) references session(session_id),
  event_name varchar(50),
  date date,
  primary key (session_id)
);

CREATE TABLE class(
  session_id numeric(16,0),
  foreign key (session_id) references session(session_id),
  weekday enum ('MONDAY', 'TUESDAY', 'WEDNESDAY', 'THURSDAY', 'FRIDAY', 'SATURDAY', 'SUNDAY'),
  course varchar(10),
  primary key (session_id)
);

CREATE TABLE submitted_ticket(
  ticket_id numeric(16,0),
  staff_id numeric(8,0) default null,
  user_id numeric(8,0),
  foreign key (ticket_id) references ticket(ticket_id),
  foreign key (staff_id) references operational_staff(staff_id),
  foreign key (user_id) references system_user(user_id)
);

CREATE TABLE item_owner(
  item_id numeric(12,0),
  user_id numeric(8,0),
  foreign key (item_id) references item(item_id),
  foreign key (user_id) references system_user(user_id)
);

CREATE TABLE ticket_user(
  ticket_id numeric(16,0),
  user_id numeric(8,0),
  foreign key (ticket_id) references ticket(ticket_id),
  foreign key (user_id) references system_user(user_id)
);

CREATE TABLE item_location(
  item_id numeric(12,0),
  location_id numeric(4,0),
  foreign key (item_id) references item(item_id),
  foreign key (location_id) references location(location_id)
);

CREATE TABLE ticket_location(
  ticket_id numeric(16,0),
  location_id numeric(4,0),
  foreign key (ticket_id) references ticket(ticket_id),
  foreign key (location_id) references location(location_id)
);

CREATE TABLE session_location(
  session_id numeric(16,0),
  location_id numeric(4,0),
  foreign key (session_id) references session(session_id),
  foreign key (location_id) references location(location_id)
);
