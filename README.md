# 🤖 Telegram Trading Signal Bot

A **Spring Boot-based Telegram Bot application** that processes trading signals sent via Telegram messages and provides real-time responses.

This project demonstrates **Telegram Bot integration, REST APIs, logging, and signal processing** using Java.

---

## 🚀 Features

* Receive messages from Telegram users
* Process trading signals (BUY/SELL format)
* Store and manage signals
* Respond to user commands
* Logging system for tracking signals
* REST API to fetch signals
* Health check endpoint

---

## 🛠️ Tech Stack

* **Backend:** Java, Spring Boot
* **Bot API:** Telegram Bot API (`TelegramLongPollingBot`)
* **Logging:** SLF4J (Lombok)
* **Storage:** In-memory (SignalStorage)
* **Build Tool:** Maven

---

## ⚙️ Configuration

```properties id="p9x2fr"
server.port=8080

telegram.bot.username=your_bot_username
telegram.bot.token=your_bot_token

logging.file.name=./logs/signals.log
logging.level.root=INFO
logging.level.com.trading.telegram=DEBUG
```

---

## 🤖 Bot Commands

| Command | Description                         |
| ------- | ----------------------------------- |
| /start  | Start bot and show instructions     |
| /help   | Show signal format                  |
| /status | Show system status and signal count |
| /list   | Show recent signals                 |

---

## 📩 Signal Format

```id="c1n8vx"
SYMBOL BUY/SELL @ PRICE
```

### ✅ Examples:

```id="x3k7op"
RELIANCE BUY @ 2450
TCS SELL @ 3500
HDFCBANK BUY @ 1650
```

---

## 🔗 REST API Endpoints

### 📊 Get All Signals

```id="z7m2qs"
GET /api/signals/all
```

### 🔢 Get Signal Count

```id="a4n9kd"
GET /api/signals/count
```

### ❤️ Health Check

```id="l2w8rm"
GET /api/signals/health
```

---

## 🔄 Application Flow

1. User sends message to Telegram bot
2. Bot receives update via `onUpdateReceived()`
3. If command → handled directly
4. If signal → processed by `SignalProcessor`
5. Signal stored in memory
6. User receives confirmation response

---

## 📂 Project Structure

```id="g5k3pd"
controller/
service/
storage/
config/
```

---

## ▶️ How to Run

1. Clone repository:

```id="q8z1rv"
git clone https://github.com/Vikasgabale9/your-repo-name.git
```

2. Configure bot credentials in `application.properties`

3. Run Spring Boot application

4. Start bot in Telegram and send:

```id="m7v2xn"
/start
```

---

## 📌 Logging

* Logs stored in:

```id="r2k9fj"
./logs/signals.log
```

* Tracks:

  * Incoming messages
  * Errors
  * Signal processing

---

## 🚀 Future Improvements

* Store signals in **database (MySQL/Oracle)**
* Add **JWT Authentication for APIs**
* Add **WebSocket for real-time dashboard**
* Deploy bot on cloud (AWS/Render)
* Add signal analytics (profit/loss tracking)

---

## ⚠️ Security Note

⚠️ Never expose your **Telegram Bot Token** publicly.
Use environment variables instead of hardcoding.

---

## 👨‍💻 Author

**Vikas Gabale**

---

## ⭐ Project Highlights

* Telegram Bot integration with Spring Boot
* Real-time message processing
* Clean command handling system
* Logging and monitoring support
* REST API + Bot combined system

---
