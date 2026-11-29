# Write your MySQL query statement below
with cte as (
    select id,email ,row_number() over (partition by email order by id) as row_num from Person
)
DELETE FROM Person
WHERE id IN (
    SELECT id FROM cte WHERE row_num > 1
);