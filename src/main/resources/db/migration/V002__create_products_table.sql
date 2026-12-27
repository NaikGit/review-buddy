create sequence product_id_seq start with 100 increment by 50;

create table products
(
    id          bigint    not null default nextval('product_id_seq'),
    name        text      not null,
    tagline     text      not null,
    description text      not null,
    category    text      not null,
    image_url   text,
    created_by  bigint    not null references users (id),
    created_at  timestamp not null default CURRENT_TIMESTAMP,
    updated_at  timestamp,
    version     bigint    not null default 0,
    primary key (id)
);

create index products_created_at_idx on products (created_at desc, id desc);

insert into products(id, name, tagline, description, category, image_url, created_by, created_at) values
(1, 'Tallyboard', 'One calm dashboard for your side project''s numbers.',
 'Tallyboard pulls signups, traffic and revenue into a single page, with a weekly email that tells you what changed.',
 'Analytics', 'https://images.unsplash.com/photo-1460925895917-afdab827c52f?w=600&q=80&fit=crop', 2, CURRENT_TIMESTAMP - interval '1 day'),
(2, 'Tickwise', 'A to-do list that limits you to five things a day.',
 'Pick five tasks each morning. Anything unfinished is reviewed, not silently carried over.',
 'Productivity', 'https://images.unsplash.com/photo-1484480974693-6ca0a78fb36b?w=600&q=80&fit=crop', 2, CURRENT_TIMESTAMP - interval '2 days'),
(3, 'Shipnote', 'Turn merged pull requests into readable changelogs.',
 'Shipnote drafts release notes from your merged pull requests. You edit, then publish to a hosted page.',
 'Developer tools', 'https://images.unsplash.com/photo-1498050108023-c5249f4df085?w=600&q=80&fit=crop', 1, CURRENT_TIMESTAMP - interval '3 days'),
(4, 'Platewise', 'Weekly meal plans from what is already in your fridge.',
 'List what you have and Platewise suggests a week of meals with a short shopping list.',
 'Health', 'https://images.unsplash.com/photo-1490645935967-10de6ba17061?w=600&q=80&fit=crop', 2, CURRENT_TIMESTAMP - interval '4 days'),
(5, 'Repmate', 'Short home workouts that adapt to how you feel.',
 'Rate your energy and Repmate builds a 15 minute routine with no equipment.',
 'Health', 'https://images.unsplash.com/photo-1571019613454-1cb2f99b2d8b?w=600&q=80&fit=crop', 1, CURRENT_TIMESTAMP - interval '5 days'),
(6, 'Receiptly', 'Snap receipts and get tax-ready categories.',
 'For freelancers who would rather not spend a weekend sorting paper.',
 'Finance', 'https://images.unsplash.com/photo-1554224155-6726b3ff858f?w=600&q=80&fit=crop', 2, CURRENT_TIMESTAMP - interval '6 days'),
(7, 'Marginalia', 'Keep the notes from every book in one searchable place.',
 'Type or photograph highlights, tag them, and resurface one each morning.',
 'Productivity', 'https://images.unsplash.com/photo-1456513080510-7bf3a84b82f8?w=600&q=80&fit=crop', 1, CURRENT_TIMESTAMP - interval '7 days'),
(8, 'Sprout Log', 'Watering reminders that learn your plants.',
 'Log when you water and Sprout Log adjusts its reminders for each plant and season.',
 'Lifestyle', 'https://images.unsplash.com/photo-1416879595882-3373a0480b5b?w=600&q=80&fit=crop', 2, CURRENT_TIMESTAMP - interval '8 days');
