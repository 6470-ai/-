-- 实验二、三使用的示例库
create database if not exists lab_demo default charset utf8mb4;
use lab_demo;

drop table if exists device;
create table device (
  id int primary key auto_increment,
  name varchar(60) not null,
  dept varchar(60) not null,
  owner varchar(40) not null,
  status tinyint not null default 0,
  create_time datetime not null
) engine=InnoDB default charset=utf8mb4;

insert into device(name, dept, owner, status, create_time) values
('示波器 DSO-01', '电子实验室', '张三', 0, '2026-11-10 09:20:00'),
('频谱仪 SA-02', '通信实验室', '李四', 1, '2026-11-10 10:05:00'),
('万用表 DM-03', '电子实验室', '王五', 0, '2026-11-11 14:30:00');
