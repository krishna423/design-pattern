/*
 SQL uses B tree to store data behind the scene

 B tree and  Red-black both are self-balancing tree
 1.B+/B- tree - Multinode tree - used for disk based indexing
 2.Red-Black - Binary tree - used for in-memory data structure


 A B+ Tree makes database reads faster by storing multiple sorted keys in a single disk page
 and reducing the number of disk I/O operations required to find a record

 rootPage(pointers) --> internalNode Pages (pointers) -> LeafNode Pages (Actual data) and also leaf node pages connected to each other
 rootNode (500 entries-> pointers,pages)  -> 500 pages -> internal(1) -> 500*500*(100 entries in a page) =250,000 -- internal 2 -- 250,000*500*100

 Primary Index : rootNode->internalPointers -> leaf nodes (Actual data)

 SecondaryIndex - same B+ tree with (SecondaryIndexColumn, PK)
 Once PK is find --> Search RootPage--> find internal pages --> find Leaf Nodes

 */




/*
Easy way to remember
1NF - One cell = One value
2NF - Every non-key attribute depends on the whole candidate key
3NF - Non-key attributes should not depend transitively on a candidate key

1NF
row - studentId, dept_id, course
    - 1            2       Java, Python

2NF
PK - studentId, courseId
student_id, course_id, course_name, student_name
1, 1, Java, krishna
1, 2, Python, Krishna
2, 1, Java, Saurabh
2, 2, Python, Saurabh

eliminates-partial dependency

3NF
student_id, dept_id, dept_name
1, 1, HR
2, 1 , HR

eliminates-transitive dependency
*/




