# 🏗 NamazTime3 Architecture

## Architecture

MVVM (Model View ViewModel)

---

# Data Flow

Internet

↓

Retrofit

↓

Prayer API

↓

Repository

↓

ViewModel

↓

Compose UI

↓

User

---

# Project Structure

app

↓

api

PrayerApi.kt

↓

network

RetrofitClient.kt

↓

repository

PrayerApiRepository.kt

↓

viewmodel

HomeViewModel.kt

↓

screen

HomeScreen.kt

↓

components

PrayerRow.kt

NextPrayerCard.kt

ProgressRing.kt

---

# GPS Flow

Location Permission

↓

LocationHelper

↓

Latitude

↓

Longitude

↓

City Name

↓

Prayer API

---

# Prayer Flow

Prayer API

↓

Repository

↓

ViewModel

↓

Home Screen

↓

Prayer List

↓

Next Prayer

↓

Countdown

---

# Future Flow

Prayer Notification

↓

Alarm Manager

↓

Notification Manager

↓

Azan

---

# Firebase

Google Login

↓

Firebase Authentication

↓

Firestore

↓

Prayer History

↓

Sync

---

# Rules

Repository only talks to API.

ViewModel only talks to Repository.

Screen never calls API directly.

Components only display UI.

---

# Current Status

Architecture Ready

Networking Ready

UI Ready

Prayer API Integration Pending

---

Developer

Project Owner

Faisal

AI Developer

ChatGPT