# Write your MySQL query statement below
with cte1 as (
    select e.name,d.name as Dept_name,e.salary from employee e join Department d on e.departmentid=d.id
),

 cte2 as(
    select  *, max(salary) over (partition by Dept_name order by salary desc) as Max_Salary from cte1

)

select  Dept_name as Department,name as Employee,salary as Salary from cte2 where salary=Max_Salary;