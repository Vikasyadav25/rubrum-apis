-- Delivery challan: the quantities actually dispatched per item, edited on the DC screen.
-- qty1 / qty2 on trading_eqp_items stay as quoted; dc_qty1 / dc_qty2 hold the DC figures
-- (NULL = same as quoted). Stock availability deducts dc_qty1 when it is set.
-- Safe to re-run: columns are added only if missing.

SET @ddl = IF((SELECT COUNT(*) FROM information_schema.COLUMNS WHERE TABLE_SCHEMA = DATABASE() AND TABLE_NAME = 'trading_eqp_items' AND COLUMN_NAME = 'dc_qty1') = 0,
    'ALTER TABLE trading_eqp_items ADD COLUMN dc_qty1 DECIMAL(19,3) NULL', 'SELECT 1');
PREPARE stmt FROM @ddl; EXECUTE stmt; DEALLOCATE PREPARE stmt;

SET @ddl = IF((SELECT COUNT(*) FROM information_schema.COLUMNS WHERE TABLE_SCHEMA = DATABASE() AND TABLE_NAME = 'trading_eqp_items' AND COLUMN_NAME = 'dc_qty2') = 0,
    'ALTER TABLE trading_eqp_items ADD COLUMN dc_qty2 DECIMAL(19,3) NULL', 'SELECT 1');
PREPARE stmt FROM @ddl; EXECUTE stmt; DEALLOCATE PREPARE stmt;
