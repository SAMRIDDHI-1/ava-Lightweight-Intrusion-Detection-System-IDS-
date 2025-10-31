# Java Lightweight Intrusion Detection System (IDS)

## Overview
This project is a lightweight host-based Intrusion Detection System (IDS) implemented in Java. 
It monitors network connections, login attempts, and file integrity, logging suspicious activity for cybersecurity auditing.

## Features
- Detects suspicious IP connections and port access
- Monitors critical file integrity using SHA-256
- Real-time logging with optional encryption
- Modular and easily extendable for enterprise deployment

## Tech Stack
- Java 17+
- Core Java libraries (`java.net`, `java.io`, `java.nio.file`)

## How to Run
1. Clone the repository
2. Navigate to `src/` folder
3. Compile: `javac *.java`
4. Run: `java IDS`
5. Check `alerts.log` for any suspicious activity

## Notes
- Designed for educational and ethical cybersecurity research purposes only.
- Can be extended to full-scale IDS solutions.
