CREATE TABLE products (
                          id                  BIGINT GENERATED ALWAYS AS IDENTITY PRIMARY KEY,
                          name                VARCHAR(120)   NOT NULL,
                          description         TEXT,
                          price               NUMERIC(10, 2) NOT NULL CHECK (price > 0),
                          weight_grams        INTEGER        NOT NULL CHECK (weight_grams > 0),
                          print_time_minutes  INTEGER        NOT NULL CHECK (print_time_minutes > 0),
                          active              BOOLEAN        NOT NULL DEFAULT TRUE,
                          created_at          TIMESTAMPTZ    NOT NULL DEFAULT now()
);

CREATE TABLE product_images (
                                id             BIGINT GENERATED ALWAYS AS IDENTITY PRIMARY KEY,
                                product_id     BIGINT       NOT NULL REFERENCES products (id) ON DELETE CASCADE,
                                image_path     VARCHAR(255) NOT NULL,
                                display_order  INTEGER      NOT NULL CHECK (display_order BETWEEN 1 AND 5),
                                UNIQUE (product_id, display_order) DEFERRABLE INITIALLY DEFERRED
);

CREATE TABLE filaments (
                           id           BIGINT GENERATED ALWAYS AS IDENTITY PRIMARY KEY,
                           brand        VARCHAR(50) NOT NULL,
                           material     VARCHAR(30) NOT NULL,
                           color        VARCHAR(50) NOT NULL,
                           stock_grams  INTEGER     NOT NULL CHECK (stock_grams >= 0),
                           UNIQUE (brand, material, color)
);

CREATE TABLE product_filaments (
                                   product_id   BIGINT NOT NULL REFERENCES products (id) ON DELETE CASCADE,
                                   filament_id  BIGINT NOT NULL REFERENCES filaments (id),
                                   PRIMARY KEY (product_id, filament_id)
);

CREATE INDEX idx_product_filaments_filament ON product_filaments (filament_id);