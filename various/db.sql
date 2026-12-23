create table position
(
    id   int auto_increment
        primary key,
    name varchar(24) not null
);

create table team
(
    id   int auto_increment
        primary key,
    name varchar(48) not null
);

create table player
(
    id          int auto_increment
        primary key,
    team_id     int         not null,
    position_id int         not null,
    given_name  varchar(24) not null,
    family_name varchar(24) not null,
    constraint player_position_fk
        foreign key (position_id) references position (id),
    constraint player_team_fk
        foreign key (team_id) references team (id)
);

create table user
(
    id       int auto_increment
        primary key,
    username varchar(24) not null,
    password varchar(72) null,
    constraint user_pk_2
        unique (username)
);

