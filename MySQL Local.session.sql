CREATE TABLE test (
    id INT PRIMARY KEY,
    name VARCHAR(50)
);
INSERT INTO test (id, name) VALUES (1, 'Alice');
INSERT INTO test (id, name) VALUES (2, 'Bob');
SELECT * FROM test;
