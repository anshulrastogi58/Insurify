Drop Database if Exists Insurify;

Create Database Insurify;

Use Insurify;

Create Table Policy(

id Integer Auto_Increment Primary Key,
policy_number varchar(100),
policy_status varchar(20),
user_id Integer,
policy_type varchar(50),
coverage_amount decimal,
premium_amount decimal,
frequency varchar(20),
policy_tenure Integer,
start_date Date,
end_date Date,
created_at DateTime(6));

Insert into Policy(policy_number,policy_status,user_id,policy_type,coverage_amount,premium_amount,frequency,policy_tenure,start_date,end_date,created_at)
values ('1POL-AU-001','ACTIVE',1,'AUTO',150000.0,300000.0,'MONTHLY',12,'2026-01-10','2026-12-31','2026-01-01 00:00:00');

Select * from policy;