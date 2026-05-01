# Task 23: Bank Transaction Manager

## Problem Statement

You are building a **banking application** where users can deposit, withdraw, and transfer money between accounts. Currently the `BankAccount` class exposes its operations directly and there is no transaction history, no undo support, and no way to queue a batch of operations and commit or roll them back as a unit.

## The Problem

```java
public class BankAccount {
    private double balance;

    public void deposit(double amount)  { balance += amount; }
    public void withdraw(double amount) {
        if (amount > balance) throw new IllegalStateException("Insufficient funds");
        balance -= amount;
    }
    // No history. No undo. No batch commit.
    // A failed transfer mid-way leaves accounts in inconsistent state.
}

// A transfer between two accounts:
accountA.withdraw(500);
accountB.deposit(500);
// If deposit throws — money is already gone from A. No rollback.
```

There is no central point to track what happened, undo a mistake, or roll back a failed batch.

## Requirements

### 1. `Command` interface:

```java
public interface Command {
    void execute();
    void undo();
    String getDescription();
}
```

### 2. `BankAccount` (Receiver):

```java
public class BankAccount {
    private final String owner;
    private double balance;

    public BankAccount(String owner, double initialBalance) { ... }

    public void deposit(double amount)  { ... }  // prints log line
    public void withdraw(double amount) { ... }  // throws InsufficientFundsException if balance < amount
    public double getBalance()          { ... }
    public String getOwner()            { ... }
}
```

### 3. `InsufficientFundsException`:

A custom unchecked exception thrown by `withdraw()` when the requested amount exceeds the balance.

### 4. Concrete commands:

| Command | `execute()` | `undo()` |
|---|---|---|
| `DepositCommand` | deposits amount into account | withdraws same amount |
| `WithdrawCommand` | withdraws amount from account | deposits same amount |
| `TransferCommand` | withdraws from source, deposits to target | deposits back to source, withdraws from target |

### 5. `TransactionManager` (Invoker):

```java
public class TransactionManager {
    public void addCommand(Command command) { ... }  // queues command, does NOT execute yet
    public void commit() { ... }                     // executes all queued commands in order
                                                     // on failure: rolls back all executed ones in reverse
    public void undo() { ... }                       // undoes the last committed command
    public void printHistory() { ... }               // prints all successfully committed commands
}
```

Rules:
- `addCommand()` only queues — nothing executes until `commit()` is called
- If any command in a batch fails during `commit()`, all already-executed commands in that batch are rolled back in reverse order
- `undo()` reverses only the last committed command
- `printHistory()` shows only successfully committed commands (not rolled-back ones)

## Expected Output

```
=== Bank Transaction Manager ===

[ACCOUNT] Alice created | balance: 1000.00
[ACCOUNT] Bob   created | balance:  500.00

--- Batch 1: normal operations ---
[QUEUE] DepositCommand     → Alice +200.00
[QUEUE] WithdrawCommand    → Bob   -100.00
[QUEUE] TransferCommand    → Alice -300.00 → Bob

[COMMIT] Executing batch of 3 commands...
[EXECUTE] Alice deposited  200.00 | balance: 1200.00
[EXECUTE] Bob   withdrew   100.00 | balance:  400.00
[EXECUTE] Alice withdrew   300.00 | balance:  900.00
[EXECUTE] Bob   deposited  300.00 | balance:  700.00
[COMMIT] Batch committed successfully.

--- Undo last command ---
[UNDO] TransferCommand reversed
[EXECUTE] Alice deposited  300.00 | balance: 1200.00
[EXECUTE] Bob   withdrew   300.00 | balance:  400.00

--- Batch 2: failed batch (rollback) ---
[QUEUE] WithdrawCommand    → Alice -1500.00
[QUEUE] DepositCommand     → Bob   +1500.00

[COMMIT] Executing batch of 2 commands...
[EXECUTE] Alice withdrew  1500.00 | balance: ???
❌ InsufficientFundsException: Alice has 1200.00, requested 1500.00
[ROLLBACK] Rolling back 0 completed commands...
[COMMIT] Batch failed and rolled back.

=== Transaction History ===
1. DepositCommand     → Alice +200.00
2. WithdrawCommand    → Bob   -100.00
3. TransferCommand    → Alice -300.00 → Bob

=== Final Balances ===
Alice : 1200.00
Bob   :  400.00
```

## Success Criteria

- `TransactionManager` holds only `Command` references — no knowledge of `BankAccount`
- `addCommand()` never executes — execution happens only on `commit()`
- A failed `commit()` rolls back all commands already executed in that batch, in reverse order
- `undo()` reverses the last successfully committed command
- `printHistory()` shows only committed (not rolled-back) commands
- `TransferCommand` is atomic: if the deposit fails after the withdraw succeeds, the withdraw is reversed

Identify the pattern and implement it!
