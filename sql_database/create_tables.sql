CREATE DATABASE cbinfom_mco;
USE cbinfom_mco;

CREATE TABLE account (
  name varchar(64),
  email varchar(100),
  phone_number numeric (10,0),
  account_id numeric (8,0),
  primary key (account_id)
  );

CREATE TABLE operational_staff (
  staff_password varchar(30),
  account_id numeric (8,0),
  primary key (account_id)
  );

CREATE TABLE user (
  profession varchar(32),
  account_id numeric (8,0),
  primary key (account_id)
);

INSERT INTO account values ('the goat', 'the_goat@dlsu.edu.ph', '1112223333', '12522333');
INSERT INTO account values ('jerry dela cruz', 'jerry_dela_cruz@dlsu.edu.ph', '3332221111', '12599361');
INSERT INTO account values ('kotlin batumbakal', 'kotlin_batumbakal@dlsu.edu.ph', '9509506767', '12578787');
