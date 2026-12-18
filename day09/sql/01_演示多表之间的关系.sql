USE db001;
-- 餐厅和菜的关系
create table restaurant (
    id int comment '餐厅id' primary key auto_increment,
    name varchar(25) comment '餐厅名称',
    address varchar(25) comment '餐厅地址'
);

create table dish (
    id int comment '菜id' primary key auto_increment,
    name varchar(25) comment '菜名称'
);
-- 中间表采用逻辑外键关联主表的主键
create table restaurant_dish (
    restaurant_id int comment '餐厅id',
    dish_id int comment '菜id',
    price int comment '价格',
    primary key (restaurant_id, dish_id)
/*    -- 物理外键，不推荐，因为查询效率很低！！！
    foreign key (restaurant_id) references restaurant(id),
    foreign key (dish_id) references dish(id)*/
);

insert into restaurant (id, name, address) values (1, '沙县小吃', '地址1');
insert into restaurant (id, name, address) values (2, '黄焖鸡', '地址2');
insert into restaurant (id, name, address) values (3, '兰州拉面', '地址3');

insert into dish (id, name) values (1, '小炒肉');
insert into dish (id, name) values (2, '宫保鸡丁');
insert into dish (id, name) values (3, '水煮肉片');
insert into dish (id, name) values (4, '小炒面');
insert into dish (id, name) values (5, '水');
insert into dish (id, name) values (6, '冰红茶');
insert into dish (id, name) values (7, '可乐');

insert into restaurant_dish (restaurant_id, dish_id, price) values (1, 1, 10);
insert into restaurant_dish (restaurant_id, dish_id, price) values (1, 2, 15);
insert into restaurant_dish (restaurant_id, dish_id, price) values (1, 3, 20);
insert into restaurant_dish (restaurant_id, dish_id, price) values (1, 4, 444);
insert into restaurant_dish (restaurant_id, dish_id, price) values (1, 5, 555);

insert into restaurant_dish (restaurant_id, dish_id, price) values (2, 4, 12);
insert into restaurant_dish (restaurant_id, dish_id, price) values (2, 2, 17);
insert into restaurant_dish (restaurant_id, dish_id, price) values (2, 6, 22);
insert into restaurant_dish (restaurant_id, dish_id, price) values (2, 5, 25);

insert into restaurant_dish (restaurant_id, dish_id, price) values (3, 1, 14);
insert into restaurant_dish (restaurant_id, dish_id, price) values (3, 3, 19);
insert into restaurant_dish (restaurant_id, dish_id, price) values (3, 5, 24);
