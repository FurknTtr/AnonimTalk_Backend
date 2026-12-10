# AnonimTalk – Backend

AnonimTalk is an anonymous one-to-one chat app. A user enters a nickname and email, waits in a matchmaking queue, gets paired with a random stranger, and the two chat in real time in their own room. This repository is the Spring Boot backend. The Vue frontend is here: [AnonimTalk_Frontend](https://github.com/FurknTtr/AnonimTalk_Frontend).

## How it works

1. **Joining the queue:** the frontend sends the user to `PUT /mainPage/matchPage`. The user is saved to the database and added to an in-memory matchmaking queue.
2. **Matchmaking:** a scheduled task runs every 5 seconds. While there are at least two users in the queue, it takes two of them, creates a chat room for them in the database, and notifies each user on their own WebSocket topic (`/topic/match-notify/{userId}`) with the room id.
3. **Chatting:** both users subscribe to `/topic/chat/{roomId}`. Messages are sent over STOMP to `/app/chat/sendMessage/{roomId}`, saved to PostgreSQL with the sender and time, and broadcast to everyone in the room.
4. **Joining and leaving:** join and leave events (`/app/chat/addUser/{roomId}`, `/app/chat/leaveUser/{roomId}`) are broadcast to the room so the other person sees when someone enters or leaves. Messages carry a type: `CHAT`, `JOIN` or `LEAVE`.
5. **Leaving the queue:** `DELETE /mainPage/matchPage/{id}` removes a user from the queue before they are matched.

## Tech stack

Java, Spring Boot, Spring WebSocket with STOMP and SockJS, Spring Data JPA, PostgreSQL

## Structure

```
config/       WebSocket/STOMP setup, CORS, the matchmaking queue bean
controller/   REST and STOMP message controllers (interface + implementation)
service/      matchmaking and chat logic (interface + implementation)
repository/   Spring Data JPA repositories
model/        entities (user, room, message) and DTOs
```

## Running locally

Create a PostgreSQL database and set these environment variables:

```
DB_URL=jdbc:postgresql://localhost:5432/talk_db
DB_USERNAME=
DB_PASSWORD=
```

Then start the app:

```
./mvnw spring-boot:run
```

The backend runs on http://localhost:8080 and the WebSocket endpoint is `/ws`.

## 📌 How this project was written

I wrote this project by hand while learning Spring Boot and WebSockets, before I started using AI coding tools in my work. I asked an AI chat for help with parts of the WebSocket setup, and I read every line of what it gave me. I'd say about 95% of the code is my own.

---

## 📌 Bu proje nasıl yazıldı

Bu projeyi Spring Boot ve WebSocket öğrenirken, yapay zeka kodlama araçlarını kullanmaya başlamadan önce elle yazdım. WebSocket kurulumunun bazı kısımlarında yapay zekadan yardım aldım ve verdiği kodun her satırını okudum. Kodun yaklaşık %95'inin bana ait olduğunu söyleyebilirim.
