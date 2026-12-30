ALTER TABLE tasks
    ADD COLUMN priority VARCHAR(16) DEFAULT 'MEDIUM' NOT NULL;

ALTER TABLE tasks
    ADD CONSTRAINT chk_tasks_priority
    CHECK (priority IN ('HIGH', 'MEDIUM', 'LOW'));
