create table users (
    id    bigserial,
    email varchar unique,
    CONSTRAINT users_id_pk PRIMARY KEY (id)
);

create table posts (
    id      bigserial,
    content varchar,
    user_id int,
    CONSTRAINT posts_id_pk PRIMARY KEY (id)
);

ALTER TABLE posts ADD CONSTRAINT users_fk FOREIGN KEY (user_id) REFERENCES users (id);

create table groups (
    id   bigserial,
    name varchar,
    CONSTRAINT groups_id_pk PRIMARY KEY (id)
);

create table users_groups (
    user_id  int,
    group_id int,
    constraint users_groups_pk PRIMARY KEY (user_id, group_id),
    FOREIGN KEY (user_id) REFERENCES users(id),
    FOREIGN KEY (group_id) REFERENCES groups(id)
);
