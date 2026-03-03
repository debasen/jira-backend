-- Add issue_type column to tasks table
ALTER TABLE tasks ADD COLUMN issue_type VARCHAR(50) NOT NULL DEFAULT 'TASK';

-- Create index for efficient filtering by issue type
CREATE INDEX idx_tasks_issue_type ON tasks(issue_type);
