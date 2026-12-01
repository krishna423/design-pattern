
/*
Problem: Find students who scored more than 80% average across all subjects.
 */

SELECT st.id, st.name, temp.avg_marks
FROM Students st
    JOIN (
        SELECT student_id, AVG(marks) AS avg_marks
        FROM Scorecards
        GROUP BY student_id HAVING AVG(marks) > 80
    ) temp ON st.id = temp.student_id;