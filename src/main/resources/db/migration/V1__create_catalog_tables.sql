-- One row per groomer. The slug is the groomer's name in URLs: /api/paws-and-polish/services
CREATE TABLE businesses (
    id          BIGINT       NOT NULL AUTO_INCREMENT,
    slug        VARCHAR(60)  NOT NULL,
    name        VARCHAR(120) NOT NULL,
    active      BOOLEAN      NOT NULL DEFAULT TRUE,
    created_at  TIMESTAMP    NOT NULL DEFAULT CURRENT_TIMESTAMP,
    PRIMARY KEY (id),
    UNIQUE (slug)
);

-- What a groomer offers, e.g. "Full Groom". Every service belongs to one business.
CREATE TABLE services (
    id           BIGINT       NOT NULL AUTO_INCREMENT,
    business_id  BIGINT       NOT NULL,
    name         VARCHAR(120) NOT NULL,
    description  VARCHAR(500),
    active       BOOLEAN      NOT NULL DEFAULT TRUE,
    sort_order   INT          NOT NULL DEFAULT 0,
    PRIMARY KEY (id),
    UNIQUE (business_id, name),
    FOREIGN KEY (business_id) REFERENCES businesses (id)
);

-- The bookable versions of a service, e.g. "Small dog", $55.00, 60 minutes.
CREATE TABLE service_options (
    id                BIGINT       NOT NULL AUTO_INCREMENT,
    service_id        BIGINT       NOT NULL,
    name              VARCHAR(120) NOT NULL,
    price_cents       INT          NOT NULL,
    duration_minutes  INT          NOT NULL,
    active            BOOLEAN      NOT NULL DEFAULT TRUE,
    sort_order        INT          NOT NULL DEFAULT 0,
    PRIMARY KEY (id),
    UNIQUE (service_id, name),
    FOREIGN KEY (service_id) REFERENCES services (id),
    CHECK (price_cents >= 0),
    CHECK (duration_minutes > 0)
);