ALTER TABLE booking_review
MODIFY booking_id BIGINT NOT NULL;

ALTER TABLE booking_review
ADD CONSTRAINT fk_booking_id FOREIGN KEY (booking_id) REFERENCES booking(id);
