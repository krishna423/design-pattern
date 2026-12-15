CAP Theorem --> only for distributed system (/database)


Data distribution
Mysql sharding === cassandra partitioning
Mysql replica === cassandra replica


Mysql standalone-- Not apply
Mysql Master-slave--Not apply (manual intervention)
Mysql group replication-- applies (all replica can be used for read/write)


The CAP theorem describes three properties of a distributed system:
- Consistency (C): Every read (from different replica) returns the latest write.
- Availability (A): Every request received by a NON FAILING NODE receives a response.
- Network Partition Tolerance (P): The system continues operating despite network communication failures between replica.
  

Conclusion : When a network partition occurs ( communication failure between replica ),
a distributed system cannot guarantee both consistency and availability for every request at the same time.





//Use-case
Transactional : ACID
Mysql, PostgreSQL


Cassandra - Wide-column / column-family databases
peer-to-peer replica communication
ScyllaDB,HBase,Keyspaces

Required : document-oriented data and needs different ways to query it. Required filtering and secondary index
MongoDB - Document databases


Sharding :
Mysql -- Manual on application/middleware layer
Cassandra -- partitioning --> With the PK - generate ring token and save data in specific node that behaves as a sharding.
MongoDB- define on mongos --> query routing automatically , Rebalancing automatically


