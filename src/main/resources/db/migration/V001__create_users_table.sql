create sequence user_id_seq start with 100 increment by 50;

create table users
(
    id         bigint    not null default nextval('user_id_seq'),
    email      text      not null,
    password   text      not null,
    name       text      not null,
    role       text      not null,
    created_at timestamp not null default CURRENT_TIMESTAMP,
    updated_at timestamp,
    version    bigint       not null default 0,
    primary key (id),
    constraint user_email_unique unique (email)
);

insert into users(id, email, password, name, role, created_at) values
(1, 'admin@gmail.com', '$2y$10$6i.e9EsysY0iyku3Q9V.fOfoK4DneCti7wdRvbKpZ4KFwZFRCmCdu', 'Administrator', 'ROLE_ADMIN', CURRENT_TIMESTAMP),
(2, 'demouser@gmail.com', '$2y$10$Z0DWis26i8i5fbm2w.nCC./gDHZyBk/iLXvaKaj8r4YyyYdXZwBBe', 'Demo User','ROLE_USER', CURRENT_TIMESTAMP);