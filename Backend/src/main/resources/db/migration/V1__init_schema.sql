CREATE TABLE users (
    id BIGINT IDENTITY(1,1) PRIMARY KEY,
    email NVARCHAR(255) NOT NULL UNIQUE,
    password_hash NVARCHAR(255) NOT NULL,
    full_name NVARCHAR(255) NOT NULL,
    role NVARCHAR(50) NOT NULL,
    status NVARCHAR(50) NOT NULL,
    email_verified BIT NOT NULL DEFAULT 0,
    created_at DATETIME2 NOT NULL DEFAULT SYSUTCDATETIME(),
    updated_at DATETIME2 NOT NULL DEFAULT SYSUTCDATETIME()
);

CREATE TABLE plans (
    id BIGINT IDENTITY(1,1) PRIMARY KEY,
    name NVARCHAR(100) NOT NULL UNIQUE,
    price DECIMAL(18,2) NOT NULL,
    monthly_credits INT NOT NULL,
    max_file_size BIGINT NOT NULL,
    max_pages_per_file INT NOT NULL,
    created_at DATETIME2 NOT NULL DEFAULT SYSUTCDATETIME(),
    updated_at DATETIME2 NOT NULL DEFAULT SYSUTCDATETIME()
);

CREATE TABLE subscriptions (
    id BIGINT IDENTITY(1,1) PRIMARY KEY,
    user_id BIGINT NOT NULL,
    plan_id BIGINT NOT NULL,
    status NVARCHAR(50) NOT NULL,
    start_date DATE NULL,
    end_date DATE NULL,
    auto_renew BIT NOT NULL DEFAULT 0,
    created_at DATETIME2 NOT NULL DEFAULT SYSUTCDATETIME(),
    updated_at DATETIME2 NOT NULL DEFAULT SYSUTCDATETIME(),
    CONSTRAINT fk_subscriptions_user FOREIGN KEY (user_id) REFERENCES users(id),
    CONSTRAINT fk_subscriptions_plan FOREIGN KEY (plan_id) REFERENCES plans(id)
);

CREATE TABLE credit_transactions (
    id BIGINT IDENTITY(1,1) PRIMARY KEY,
    user_id BIGINT NOT NULL,
    type NVARCHAR(50) NOT NULL,
    amount INT NOT NULL,
    balance_after INT NOT NULL,
    reason NVARCHAR(500) NULL,
    job_id BIGINT NULL,
    payment_id BIGINT NULL,
    created_at DATETIME2 NOT NULL DEFAULT SYSUTCDATETIME(),
    CONSTRAINT fk_credit_transactions_user FOREIGN KEY (user_id) REFERENCES users(id)
);

CREATE TABLE uploaded_files (
    id BIGINT IDENTITY(1,1) PRIMARY KEY,
    user_id BIGINT NOT NULL,
    original_name NVARCHAR(255) NOT NULL,
    file_type NVARCHAR(20) NOT NULL,
    file_size BIGINT NOT NULL,
    page_count INT NULL,
    storage_url NVARCHAR(500) NOT NULL,
    status NVARCHAR(50) NOT NULL,
    created_at DATETIME2 NOT NULL DEFAULT SYSUTCDATETIME(),
    updated_at DATETIME2 NOT NULL DEFAULT SYSUTCDATETIME(),
    CONSTRAINT fk_uploaded_files_user FOREIGN KEY (user_id) REFERENCES users(id)
);

CREATE TABLE conversion_jobs (
    id BIGINT IDENTITY(1,1) PRIMARY KEY,
    user_id BIGINT NOT NULL,
    file_id BIGINT NOT NULL,
    template_id BIGINT NULL,
    status NVARCHAR(50) NOT NULL,
    mode NVARCHAR(50) NULL,
    credit_cost INT NULL,
    error_message NVARCHAR(1000) NULL,
    started_at DATETIME2 NULL,
    finished_at DATETIME2 NULL,
    created_at DATETIME2 NOT NULL DEFAULT SYSUTCDATETIME(),
    updated_at DATETIME2 NOT NULL DEFAULT SYSUTCDATETIME(),
    CONSTRAINT fk_conversion_jobs_user FOREIGN KEY (user_id) REFERENCES users(id),
    CONSTRAINT fk_conversion_jobs_file FOREIGN KEY (file_id) REFERENCES uploaded_files(id)
);

CREATE TABLE output_files (
    id BIGINT IDENTITY(1,1) PRIMARY KEY,
    job_id BIGINT NOT NULL,
    type NVARCHAR(50) NOT NULL,
    file_name NVARCHAR(255) NOT NULL,
    storage_url NVARCHAR(500) NOT NULL,
    created_at DATETIME2 NOT NULL DEFAULT SYSUTCDATETIME(),
    CONSTRAINT fk_output_files_job FOREIGN KEY (job_id) REFERENCES conversion_jobs(id)
);

CREATE TABLE templates (
    id BIGINT IDENTITY(1,1) PRIMARY KEY,
    user_id BIGINT NULL,
    name NVARCHAR(255) NOT NULL,
    description NVARCHAR(500) NULL,
    sty_file_url NVARCHAR(500) NULL,
    template_content NVARCHAR(MAX) NULL,
    is_public BIT NOT NULL DEFAULT 0,
    created_at DATETIME2 NOT NULL DEFAULT SYSUTCDATETIME(),
    updated_at DATETIME2 NOT NULL DEFAULT SYSUTCDATETIME()
);
