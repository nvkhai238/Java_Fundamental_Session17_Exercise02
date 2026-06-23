-- tao bang tasks
CREATE TABLE tasks (
                       id SERIAL PRIMARY KEY,
                       task_name VARCHAR(255) NOT NULL,
                       status VARCHAR(50) NOT NULL
);

-- procedure them cong viec
CREATE OR REPLACE PROCEDURE add_task(p_name VARCHAR, p_status VARCHAR)
LANGUAGE plpgsql AS $$
BEGIN
INSERT INTO tasks (task_name, status) VALUES (p_name, p_status);
END;
$$;

-- function liet ke
CREATE OR REPLACE FUNCTION list_tasks()
RETURNS TABLE(id INT, task_name VARCHAR, status VARCHAR) LANGUAGE plpgsql AS $$
BEGIN
RETURN QUERY SELECT t.id, t.task_name, t.status FROM tasks t ORDER BY t.id;
END;
$$;

-- procedure cap nhat trang thai
CREATE OR REPLACE PROCEDURE update_task_status(p_id INT, p_status VARCHAR)
LANGUAGE plpgsql AS $$
BEGIN
UPDATE tasks SET status = p_status WHERE id = p_id;
END;
$$;

-- procedure xoa cong viec
CREATE OR REPLACE PROCEDURE delete_task(p_id INT)
LANGUAGE plpgsql AS $$
BEGIN
DELETE FROM tasks WHERE id = p_id;
END;
$$;

-- function tim kiem theo ten (dung ILIKE de khong phan biet hoa thuong)
CREATE OR REPLACE FUNCTION search_task_by_name(p_name VARCHAR)
RETURNS TABLE(id INT, task_name VARCHAR, status VARCHAR) LANGUAGE plpgsql AS $$
BEGIN
RETURN QUERY SELECT t.id, t.task_name, t.status
    FROM tasks t
    WHERE t.task_name ILIKE '%' || p_name || '%';
END;
$$;

-- function thong ke
CREATE OR REPLACE FUNCTION task_statistics()
RETURNS TABLE(done_count BIGINT, pending_count BIGINT) LANGUAGE plpgsql AS $$
BEGIN
RETURN QUERY SELECT
        COUNT(*) FILTER (WHERE status = 'đã hoàn thành') AS done_count,
        COUNT(*) FILTER (WHERE status = 'chưa hoàn thành') AS pending_count
    FROM tasks;
END;
$$;