# Mood Tracker — Backend (Spring Boot + MySQL)

Backend service for the React Mood Tracker app. Exposes REST endpoints for CRUD over mood entries, date‑range filtering, favorites, weekly stats, and random tips. Uses **Spring Boot**, **Spring Data JPA**, and **MySQL**.

---

## 📌 Features

* CRUD for mood entries (`mood` ∈ 1..5, `note`, `date`, `favorite`)
* Date‑range filtering (`from`, `to`)
* Mark/Unmark **favorite** (boolean)
* Weekly statistics endpoint (aggregate last 7 days)
* Random advice endpoint (local list or DB)

---

## 🛠️ Tech Stack

* Java **17**, **Spring Boot 3.5.5**
* **MySQL**
* **Maven**

---

## 📚 API Reference

Base path: `/api`

### Advice

* `GET /api/advice/random`

### Favorite

* `GET /api/favorite`
* `PATCH /api/favorite/{id}`

### Filter

* `POST /api/filter`

### Random Advice

* `POST /api/mood`
* `GET /api/mood`
* `GET /api/mood/{id}`
* `DELETE /api/mood`
* `PATCH /api/mood/{id}`

---

## 🧩 Project Structure (suggested)

```
src/
├─ main/java/com/metropolitan/moodTracker
│  ├─ configuration/   # REST configuration file, allows HTTP methods
│  ├─ controller/      # REST controllers (AdviceController, FavoriteMoodController, FilterMoodController, MoodController, ReportController)
│  ├─ service/         # business logic (AdviceService, FavoriteMoodService, FilterMoodService, MoodEntryService, ReportService)
│  ├─ repository/      # Spring Data JPA (AdviseRepository, MoodRepository)
│  ├─ dto/             # records for requests/responses
│  ├─ model/           # Spring models for database (Advice, Mood)
```
