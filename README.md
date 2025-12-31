# Affine Cipher and Rail Fence Cipher – Kotlin Implementation

## 📌 Overview
This project implements two classical cryptographic algorithms:

1. **Affine Cipher** – A monoalphabetic substitution cipher using mathematical functions.
2. **Rail Fence Cipher** – A transposition cipher that rearranges characters in a zigzag pattern.

Both encryption and decryption processes are implemented in **Kotlin**.

---

## 🔐 Affine Cipher

### Encryption Formula
E(x) = (a × x + b) mod 26

### Decryption Formula
D(y) = a⁻¹ × (y − b) mod 26

Where:
- `a` must be coprime with 26
- `b` is the shift key
- `a⁻¹` is the modular inverse of `a`

---

## 🚆 Rail Fence Cipher

### Concept
- Characters are written in a zigzag pattern across multiple rails.
- The encrypted text is read row by row.
- Decryption reconstructs the zigzag pattern to recover the original message.

---

## 🛠 How to Run

### Requirements
- Kotlin installed
- JVM environment

### Compile
```bash
kotlinc CipherAlgorithms.kt -include-runtime -d Cipher.jar
