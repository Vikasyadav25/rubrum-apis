-- Quotation "Other condition" can now hold several conditions, saved together in
-- other_charges_method as "Condition A; Condition B; ...". Widen the column so a long list fits.
-- (trading_quote_revision_terms.other_charges_method is already TEXT.)
-- Safe to re-run: the column is changed only while it is not TEXT yet.

SET @ddl = IF((SELECT DATA_TYPE FROM information_schema.COLUMNS WHERE TABLE_SCHEMA = DATABASE()
        AND TABLE_NAME = 'trading_eqp_quote_terms' AND COLUMN_NAME = 'other_charges_method') <> 'text',
    'ALTER TABLE trading_eqp_quote_terms MODIFY COLUMN other_charges_method TEXT NULL', 'SELECT 1');
PREPARE stmt FROM @ddl; EXECUTE stmt; DEALLOCATE PREPARE stmt;
