CREATE TABLE IF NOT EXISTS category (
    id BIGSERIAL PRIMARY KEY,
    code VARCHAR(32) UNIQUE NOT NULL,
    name VARCHAR(128) NOT NULL,
    updated_at TIMESTAMP NOT NULL DEFAULT NOW()
);

CREATE TABLE IF NOT EXISTS item (
    id BIGSERIAL PRIMARY KEY,
    sku VARCHAR(64) UNIQUE NOT NULL,
    name VARCHAR(128) NOT NULL,
    price NUMERIC(10,2) NOT NULL,
    stock INT NOT NULL,
    category_id BIGINT NOT NULL REFERENCES category(id),
    updated_at TIMESTAMP NOT NULL DEFAULT NOW()
);

CREATE INDEX IF NOT EXISTS idx_item_category ON item(category_id);
CREATE INDEX IF NOT EXISTS idx_item_updated_at ON item(updated_at);

-- Génération du dataset : 2 000 catégories et 100 000 items
INSERT INTO category (code, name)
SELECT 'CAT-' || g, 'Catégorie ' || g
FROM generate_series(1, 2000) AS g
ON CONFLICT (code) DO NOTHING;

INSERT INTO item (sku, name, price, stock, category_id)
SELECT
    'SKU-' || g,
    'Produit ' || g,
    ROUND((10 + random() * 990)::numeric, 2),
    (1 + floor(random() * 500))::int,
    ((g - 1) % 2000) + 1
FROM generate_series(1, 100000) AS g
ON CONFLICT (sku) DO NOTHING;
