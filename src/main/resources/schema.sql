-- Run once against the target schema. spring.sql.init.mode is left commented
-- out below since Oracle CREATE TABLE has no IF NOT EXISTS and would fail
-- on every restart once the table exists.
CREATE TABLE item (
    id   NUMBER GENERATED ALWAYS AS IDENTITY PRIMARY KEY,
    name VARCHAR2(255)
);

CREATE TABLE item2 (
    id   NUMBER GENERATED ALWAYS AS IDENTITY PRIMARY KEY,
    name VARCHAR2(255)
);

-- item3, item4, item5 are @Entity-mapped and created by Hibernate
-- (spring.jpa.hibernate.ddl-auto=update) - no manual DDL needed for those.
