-- Inward items: weight on the vendor invoice, next to the actual weight received (net_weight)
-- and the theoretical weight. Variance = actual - invoice. Existing rows stay NULL.
-- Safe to re-run: the column is added only if missing.

SET @ddl = IF((SELECT COUNT(*) FROM information_schema.COLUMNS WHERE TABLE_SCHEMA = DATABASE() AND TABLE_NAME = 'trading_inward_items' AND COLUMN_NAME = 'invoice_weight') = 0,
    'ALTER TABLE trading_inward_items ADD COLUMN invoice_weight DECIMAL(19,3) NULL', 'SELECT 1');
PREPARE stmt FROM @ddl; EXECUTE stmt; DEALLOCATE PREPARE stmt;
