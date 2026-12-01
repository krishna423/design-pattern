/*

Students (1000) - Id, name
Subjects (10)- Id, name
Scorecards ()- Id, student_id, subject_id, marks

        We need to find toppers marks and name for each subject
 */

select sub.name, st.name, sc.marks
from Scorecards sc
    JOIN Subjects sub on sub.id = sc.subject_id
    JOIN Students st on st.id = sc.student_id
    JOIN (
            select subject_id, MAX(marks) AS max_marks from Scorecards
            group by subject_id
        ) topper on topper.max_marks = sc.marks and topper.subject_id = sc.subject_id



