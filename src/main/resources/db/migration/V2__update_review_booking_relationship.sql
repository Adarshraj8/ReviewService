-- === V2__update_review_booking_relationship.sql ===

-- 1. Drop old foreign key constraint from booking → booking_review
ALTER TABLE booking DROP FOREIGN KEY fk_booking_review;

-- 2. Drop the review_id column from booking table
ALTER TABLE booking DROP COLUMN review_id;

-- 3. Add new column booking_id to booking_review
ALTER TABLE booking_review ADD COLUMN booking_id BIGINT;

-- 4. Make booking_id unique (1-1 relationship), not null if reviews must always be linked
ALTER TABLE booking_review
    ADD CONSTRAINT uq_booking_review_booking_id UNIQUE (booking_id),
    ADD CONSTRAINT fk_review_booking FOREIGN KEY (booking_id) REFERENCES booking(id);

-- Optionally, if you had data previously and want to migrate it:
-- UPDATE booking_review br
-- JOIN booking b ON br.id = b.review_id
-- SET br.booking_id = b.id;

