
Examples:

For 1M QPS : 1 database is sufficient  (with replica in passive mode)
For 1B QPS : 1 database is not sufficient -- need multiple shards (with replica in passive mode for each shard)
if any shard went offline → complete user set belongs to that shards go offline
Action → bring passive replica in active mode and resume service
Availability is not granted


So solution is- To go with active-active replica
All the replicas are in near real time synced and can we used at a time or promote as a leader automatically in case of any shard go offline


//Cases -- multiple active-active replica
//Think only when network failure happens in node intercommunication
//Think one node iss not able to connect others for 5 mins

//1. If write on single replica and return acknowledgement --> writing at a one place and reading also, makes system available
but consistency sacrifices. Failed node return stale data

//2. If write all on all nodes and then return acknowledgement---> writing in 3 places for a single request. Reading from 3 places
make system slightly not available for some requests in case of partition connectivity distorted. 

//3. Quorum-based write/read

// Write on All Nodes : highly consistent, less available
// Write on 1 node : highly available but less consistent
// Write using quorum-based : best choice


CAP theorem only applies, if we have distributed system.
Network partition ==> network communication disrupt between replicas although node is receiving traffic from application
(App-->DB , working fine), (Replica-->Replica, communication failure)