# ATM System - Low Level Design

## Table of Contents
1. [Overview](#overview)
2. [Core Components](#core-components)
3. [UML Diagrams](#uml-diagrams)
4. [Features](#features)

## Overview

This ATM (Automated Teller Machine) system is designed following **SOLID principles** and implements the **State Design Pattern** for managing different ATM operational states. The system is highly modular, extensible, and supports multiple banks through a pluggable architecture.

### Key Requirements Fulfilled:
- Card reader functionality
- PIN input interface (physical/digital)
- Cash dispenser with minimum notes optimization
- Transaction receipt printer
- Mini statement printing
- PIN change capability
- Multi-bank extensibility
- Cash deposit functionality

## Core Components

### Hardware Interfaces
- **CardReader**: Handles card insertion/ejection
- **PinInputInterface**: Manages PIN entry
- **CashDispenser**: Optimizes cash dispensing with minimum notes
- **Printer**: Handles receipts and mini statements

### Business Logic
- **ATMContext**: Central coordinator managing state transitions
- **Transaction**: Represents individual transactions
- **Account**: User account information and transaction history

### Service Layer
- **BankService**: Extensible interface for different bank integrations

## UML Diagrams

### 1. Class Diagram

```mermaid
classDiagram
    class ATMContext {
        -currentState: ATMStateInterface
        -currentCard: Card
        -bankService: BankService
        -cardReader: CardReader
        -pinInterface: PinInputInterface
        -cashDispenser: CashDispenser
        -printer: Printer
        +insertCard(card: Card)
        +enterPin(pin: String)
        +selectTransaction(type: TransactionType, amount: double)
        +dispenseCash()
        +printReceipt()
        +ejectCard()
    }

    class ATMStateInterface {
        <<interface>>
        +insertCard(context: ATMContext, card: Card)
        +enterPin(context: ATMContext, pin: String)
        +selectTransaction(context: ATMContext, type: TransactionType, amount: double)
        +dispenseCash(context: ATMContext)
        +printReceipt(context: ATMContext)
        +ejectCard(context: ATMContext)
        +cancel(context: ATMContext)
    }

    class BaseATMState {
        <<abstract>>
        +insertCard(context: ATMContext, card: Card)
        +enterPin(context: ATMContext, pin: String)
        +selectTransaction(context: ATMContext, type: TransactionType, amount: double)
        +dispenseCash(context: ATMContext)
        +printReceipt(context: ATMContext)
        +ejectCard(context: ATMContext)
        +cancel(context: ATMContext)
    }

    class IdleState {
        +insertCard(context: ATMContext, card: Card)
    }

    class CardInsertedState {
        +enterPin(context: ATMContext, pin: String)
    }

    class AuthenticatedState {
        +selectTransaction(context: ATMContext, type: TransactionType, amount: double)
        -processWithdrawal(context: ATMContext, amount: double)
        -processDeposit(context: ATMContext, amount: double)
        -processBalanceInquiry(context: ATMContext)
    }

    class DispensingCashState {
        +dispenseCash(context: ATMContext)
    }

    class PrintingReceiptState {
        +printReceipt(context: ATMContext)
    }

    class BankService {
        <<interface>>
        +validateCard(card: Card): boolean
        +validatePin(cardNumber: String, pin: String): boolean
        +getAccount(cardNumber: String): Account
        +updateAccount(account: Account): boolean
        +changePin(cardNumber: String, oldPin: String, newPin: String): boolean
        +deposit(cardNumber: String, amount: double): boolean
    }

    class GenericBankService {
        -accounts: Map<String, Account>
        +validateCard(card: Card): boolean
        +validatePin(cardNumber: String, pin: String): boolean
        +getAccount(cardNumber: String): Account
        +updateAccount(account: Account): boolean
        +changePin(cardNumber: String, oldPin: String, newPin: String): boolean
        +deposit(cardNumber: String, amount: double): boolean
    }

    class CardReader {
        <<interface>>
        +readCard(): Card
        +ejectCard()
    }

    class PhysicalCardReader {
        +readCard(): Card
        +ejectCard()
    }

    class CashDispenser {
        <<interface>>
        +dispenseCash(amount: double): Map<Integer, Integer>
        +hasSufficientCash(amount: double): boolean
        +loadCash(denominations: Map<Integer, Integer>)
    }

    class OptimizedCashDispenser {
        -denominations: Map<Integer, Integer>
        +dispenseCash(amount: double): Map<Integer, Integer>
        +hasSufficientCash(amount: double): boolean
        +loadCash(denominations: Map<Integer, Integer>)
    }

    class Printer {
        <<interface>>
        +printReceipt(content: String)
        +printMiniStatement(transactions: List<Transaction>)
        +isPaperAvailable(): boolean
    }

    class ReceiptPrinter {
        -paperAvailable: boolean
        +printReceipt(content: String)
        +printMiniStatement(transactions: List<Transaction>)
        +isPaperAvailable(): boolean
    }

    ATMContext --> ATMStateInterface
    ATMContext --> BankService
    ATMContext --> CardReader
    ATMContext --> CashDispenser
    ATMContext --> Printer
    
    ATMStateInterface <|.. BaseATMState
    BaseATMState <|-- IdleState
    BaseATMState <|-- CardInsertedState
    BaseATMState <|-- AuthenticatedState
    BaseATMState <|-- DispensingCashState
    BaseATMState <|-- PrintingReceiptState
    
    BankService <|.. GenericBankService
    CardReader <|.. PhysicalCardReader
    CashDispenser <|.. OptimizedCashDispenser
    Printer <|.. ReceiptPrinter
```


## Features

### Core Banking Operations
- **Cash Withdrawal**: Optimized dispensing with minimum number of notes
- **Cash Deposit**: Secure cash deposit with transaction recording
- **Balance Inquiry**: Real-time balance checking
- **Mini Statement**: Last 10 transactions printout
- **PIN Change**: Secure PIN modification

### Security Features
- **PIN Validation**: Three-attempt limit with card blocking
- **Card Validation**: Bank-specific card verification
- **Transaction Logging**: Complete audit trail

### Hardware Optimization
- **Minimum Notes Algorithm**: Reduces cash handling overhead
- **Paper Management**: Printer paper availability checking
- **Error Handling**: Comprehensive error recovery
