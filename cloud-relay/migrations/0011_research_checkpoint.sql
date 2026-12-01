-- Server-owned public research observations, reset on successful completion.
ALTER TABLE cloud_work_sessions ADD COLUMN research_checkpoint TEXT;
