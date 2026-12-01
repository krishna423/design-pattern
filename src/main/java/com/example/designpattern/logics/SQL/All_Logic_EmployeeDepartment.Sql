-- SQL interview practice questions
-- We'll use these common tables:
--
-- Employee
-- id	name	department_id	salary	manager_id
-- 1	Rahul	10	90000	3
-- 2	Amit	10	70000	3
-- 3	Priya	20	120000	NULL
-- 4	Neha	20	100000	3
-- 5	Raj	30	80000	1
--
-- Department
-- id	name
-- 10	Engineering
-- 20	HR
-- 30	Finance


/*
1. Find the second-highest salary from Employee.
 */

SELECT MAX(salary) AS second_highest_salary
FROM Employee
WHERE salary < (
    SELECT MAX(salary)
    FROM Employee
);


/*
 Q2. Find employees earning more than the average salary.
 */
SELECT id, name, salary
FROM Employee
WHERE salary > (
    SELECT AVG(salary)
    FROM Employee
);

/*
 Q3. Find the number of employees in each department.
 */

SELECT dept.name, temp.employee_count
FROM Department dept
    JOIN (
        SELECT department_id, COUNT(*) AS employee_count
        FROM Employee
        GROUP BY department_id
    ) temp ON dept.id = temp.department_id;

/*
 Q4. Find departments having more than 3 employees.
 */


SELECT dept.name, temp.employee_count
FROM Department dept
    JOIN (
        SELECT department_id, COUNT(*) AS employee_count
        FROM Employee
        GROUP BY department_id HAVING COUNT(*) > 3
    ) temp ON dept.id = temp.department_id;


/*
Q5. Find employees who don't belong to any department.
 */

select emp.name
from Employee emp
where emp.department_id is NULL

/*if we wanted to fetch those employee where invalid department are assigned Need join query
example - department desn't exist
 */

select emp.name
from Employee emp
    Left Join Department dept on dept.id = emp.department_id
where dept.id is NULL
/*
Here left join works as a Left outer join ==> left full table (including matched rows)
 */



/*
  Q6.1. Find the highest paying by each department Name.
 */
select dept.name, max(emp.salary)
from Employee emp
         Join Department dept on dept.id = emp.department_id
group by dept.name


/*
 Q6. Find the highest-paid employee in each department.
 Working -- find highestSalary---> dept_id,highestSalary then jon highestSalary with existing table
 */


SELECT dept.name,emp.id,emp.name,emp.salary
from Department dept
     JOin Employee emp on emp.department_id = dept.id
     JOIN
            (
                 select department_id, MAX(salary) as highestSalary
                 from Employee
                 group by department_id
            ) highestSalariedEmp on dept.id = highestSalariedEmp.department_id
where highestSalariedEmp.highestSalary = emp.salary


/*
Q7. Find the top 2 highest-paid employees in each department.
DENSE_RANK() includes all same elements with same rank.
If you need exactly two employees per department, use ROW_NUMBER() instead.
 */

select * from
        (
          select department_id,
                 name,
                 salary,
                 DENSE_RANK() over (partition by department_id order by salary DESC) rank
          from Employee
        ) ranked where rank <= 2;



/*
 Q8. Find employees earning more than their department's average salary.
 */
SELECT dept.name,emp.id,emp.name,emp.salary, avgSalariedEmp.avgSalary
from Department dept
     JOin Employee emp on emp.department_id = dept.id
     JOIN
         (
             select department_id, AVG(salary) as avgSalary
             from Employee
             group by department_id
         ) avgSalariedEmp on emp.department_id = avgSalariedEmp.department_id
where  emp.salary > avgSalariedEmp.avgSalary


/*
 Most Asked
 Q9. Find employees who earn more than their managers.
 */

Select * from Employee emp
    Join Employee mgr on emp.manager_id = mgr.id
where emp.salary> mgr.salary


/*
 Q10. Find duplicate employee records based on name.
    Find Actual records -- using nested query or self join
 */

Select name, count(*) from Employee
group by name having COUNT(*)>1;



SELECT * from Employee emp
    Join
        (
        Select name from Employee
            group by name having COUNT(*)>1
        ) dupEmp on emp.name = dupEmp.name;


/*
 Q11. Find the Nth highest distinct salary without LIMIT.
 3rd highest salary
 */

SELECT salary
FROM (
         SELECT
             salary,
             DENSE_RANK() OVER ( ORDER BY salary DESC ) AS rnk
         FROM Employee
     ) ranked
WHERE rnk = 3;


/*
 Q12. Find departments where every employee earns more than 50K.
 */
SELECT department_id
FROM Employee
    GROUP BY department_id
    HAVING MIN(salary) > 50000;






