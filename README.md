# Ethora

**Ethora** is a security-first Ethereum wallet prototype for Android, built with **Kotlin**, **web3j**, and **TrustWalletCore**.  
It focuses on correct key management, clean architecture, and direct on-chain data access rather than feature completeness.

Ethora is intentionally scoped as a foundation for a production-grade Web3 wallet, not a consumer-ready product.

---

## Overview

The goal of Ethora is to explore how a modern Android wallet can be designed with a strong emphasis on:

- Secure key handling
- Explicit architectural boundaries
- Minimal abstraction over blockchain access
- Long-term maintainability

Instead of shipping many features quickly, Ethora prioritizes correctness, readability, and extensibility.

---

## Core Principles

- **Security first**  
  Private keys and mnemonics never leave the device and are handled through encrypted storage.

- **Explicit architecture**  
  Clear separation between domain logic, blockchain access, and UI.

- **Minimal magic**  
  Direct use of web3j APIs where possible, avoiding unnecessary wrappers.

- **Incremental delivery**  
  Features are added only when they can be implemented correctly and safely.

---

## Current Features

- HD wallet creation and mnemonic import (BIP-39)
- Secure key storage and encryption
- Ethereum native balance retrieval via **web3j**
- ERC-20 token balance retrieval using smart contract calls
- Receive screen with QR code generation
- Modular architecture suitable for testing and extension

---

## Architecture Overview

Ethora follows a layered architecture:

- **Domain layer**  
  Core wallet models, use cases, and business rules.

- **Data layer**  
  Blockchain access via **web3j**, token contracts, and persistence abstractions.

- **UI layer**  
  Jetpack Compose screens for dashboard and wallet interactions.

**TrustWalletCore** is used for wallet generation and mnemonic handling, while **web3j** is used for all Ethereum RPC interactions.

This separation allows blockchain logic to evolve independently from UI concerns.

---

## Tech Stack

- Kotlin
- Jetpack Compose
- web3j
- TrustWalletCore
- Kotlin Coroutines & Flow
- Android Keystore / encrypted storage

---

## What Ethora Is Not

- Not a full multi-chain wallet
- No transaction history indexing yet
- No fiat on-ramps, swaps, or staking
- No backend services — all data is fetched directly from the chain

---

## Roadmap / TODO

- [ ] Transaction sending (gas estimation, nonce management)
- [ ] Transaction history via indexer or explorer APIs
- [ ] Token discovery and auto-detection
- [ ] Multi-network support (mainnet + testnets)
- [ ] Unit and integration tests
- [ ] Security review and hardening

---

## Security Notice

⚠️ **Important**

Ethora is an experimental project and has **not** been independently audited.  
Do **not** use it to store real funds or private keys associated with valuable assets.

---

## Getting Started

1. Clone the repository
2. Open the project in Android Studio
3. Build and run on an emulator or device

No additional backend or services are required.

---

## Project Status

Ethora is under active development and is intended as a learning and portfolio project focused on Android and Web3 engineering.

---

## License

This project is licensed under the Apache License 2.0.