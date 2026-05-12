USE latexconverter_saas;
GO

IF OBJECT_ID('plans', 'U') IS NOT NULL
BEGIN
    IF NOT EXISTS (SELECT 1 FROM plans WHERE name = 'Free')
        INSERT INTO plans(name, price, monthly_credits, max_file_size, max_pages_per_file, created_at, updated_at)
        VALUES ('Free', 0, 10, 10485760, 10, SYSUTCDATETIME(), SYSUTCDATETIME());

    IF NOT EXISTS (SELECT 1 FROM plans WHERE name = 'Basic')
        INSERT INTO plans(name, price, monthly_credits, max_file_size, max_pages_per_file, created_at, updated_at)
        VALUES ('Basic', 99000, 300, 52428800, 50, SYSUTCDATETIME(), SYSUTCDATETIME());

    IF NOT EXISTS (SELECT 1 FROM plans WHERE name = 'Pro')
        INSERT INTO plans(name, price, monthly_credits, max_file_size, max_pages_per_file, created_at, updated_at)
        VALUES ('Pro', 249000, 1000, 209715200, 300, SYSUTCDATETIME(), SYSUTCDATETIME());

    IF NOT EXISTS (SELECT 1 FROM plans WHERE name = 'Team')
        INSERT INTO plans(name, price, monthly_credits, max_file_size, max_pages_per_file, created_at, updated_at)
        VALUES ('Team', 599000, 3000, 1073741824, 1000, SYSUTCDATETIME(), SYSUTCDATETIME());
END;
GO
