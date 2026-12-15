1. Problem statement
- Design a system that allows users to resume watching a movie from where they previously stopped.
- A user can watch the same movie across multiple devices.
- We need to handle concurrent playback sessions and unexpected device disconnections.


2. Functional requirements (What we assumed)
- Pause and resume playback
- Periodically save playback progress
- History,Mark movies as completed.

3. Non-functional requirements 
- High availability.
- Horizontal scalability.
- Eventual consistency is acceptable for periodic checkpoint 

4. Capacity estimation (Back of the envelope calculation) Start with assumptions. For example:
- 100 million daily active users.
- 10 million concurrent playback sessions.
- One checkpoint every 10 seconds.
  - Post request 10M/10 = 1M requests/sec 
  - Get request 

5. Decide database
 - high write TPS + Eventual consistency is acceptable
 - cassandra

6. High-level architecture 
- Post API working 
  - App/TV/Mobile → playbackAPI → Kafka → Processor → update in Cassandra
- GET API working  
  - App/TV/Mobile → ResumeAPI → RedisCache → Cassandra fallback

7. Design models
 - Playback payload
   - userId
   - contentId
   - currentTimestamp
   - sequenceNumber
   - sessionId
   - EventType : Pause, SwitchToOtherContent, Offline
 - playbackTime table
   - userId
   - contentId
   - currentTimestamp
   - sequenceNumber
   - sessionId
   - PK (userId, contentId) -- sharding on PK
 - Kafka
   - maintain sequence of events for PK
   - push in queue based on userId, contentId
   

8. Processor
 - validate dedupe
 - write to Cassandra
 - Update Redis if final event
 - session managing -- app send heartbeat in 30 sec if not then mark session inactive  
 - the session is marked inactive - Send update Event to cache







