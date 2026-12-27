create sequence category_id_seq start with 100 increment by 50;

create table categories
(
    id         bigint    not null default nextval('category_id_seq'),
    name       text      not null,
    slug       text      not null,
    created_at timestamp not null default CURRENT_TIMESTAMP,
    updated_at timestamp,
    version    bigint    not null default 0,
    primary key (id),
    constraint category_name_unique unique (name),
    constraint category_slug_unique unique (slug),
    constraint category_slug_format check (slug ~ '^[a-z0-9]+(-[a-z0-9]+)*$')
);

-- One category per distinct value already on products; slug = lower-case words joined by hyphens.
insert into categories(id, name, slug)
select row_number() over (order by category),
       category,
       trim(both '-' from lower(regexp_replace(category, '[^a-zA-Z0-9]+', '-', 'g')))
from (select distinct category from products) c;

alter table products add column category_id bigint references categories (id);

update products p
set category_id = c.id
from categories c
where c.name = p.category;

alter table products alter column category_id set not null;
alter table products drop column category;

create index products_category_id_idx on products (category_id);
