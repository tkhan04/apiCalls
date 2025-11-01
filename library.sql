
create table Book(

Book_ID int not null,
Title varchar(32) not null,
Publisher_Name varchar(128) not null,
PRIMARY KEY(Book_ID)

);


create table Book_Authors(

Book_ID int not null,
Author_name varchar(15) not null,
primary key(Book_ID, Author_name)

);

create table Publisher(

Name varchar(15) not null,
Address varchar(32),
Phone int,
primary key(Name)

);


insert into Book values
(1,"The Giver","Houghton Mifflin"),
(2,"Wonder","Knopf Books"),
(3,"Flyy Girl","Simon & Schuster"),
(4,"The Fault in Our Stars", "Dutton Books"),
(5,"Six Ideas that Shaped Physics","McGraw Hill LLC")
;

insert into Book_Authors values
(1,"Lois Lowry"),
(2,"R. J. Palacio"),
(3,"Omar Tyree"),
(4,"John Green"),
(5,"Thomas Moore");

insert into Publisher values
("Houghton Mifflin","125 High Street, Boston, MA 02110",1-800-225-5425),
("Knopf Books","1745 Broadway, New York, NY 10019", null),
("Simon & Schuster","1230 6th Ave, New York, NY 10020",1-800-223-2336),
("Dutton Books","1745 Broadway, New York, NY 10019",1-800-733-3000 ),
("McGraw Hill LLC","Avenue of the Americas, New York, NY 10019",1-800-338-3987);

set foreign_key_checks = 0;

alter table Book add foreign key (Publisher_name) references Publisher(Name);
alter table Book_Authors add foreign key (Book_id) references Book(Book_id);

set foreign_key_checks = 1;


-- just a little clean up comment, I set the character length of each one to longer than it actually is,
-- i just deleted the other alter table commans











