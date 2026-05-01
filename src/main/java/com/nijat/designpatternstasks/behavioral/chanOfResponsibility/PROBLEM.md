# Task 15: Expense Approval System

## Problem

You are building an expense approval system for a company. Different expense amounts require approval from different management levels. Currently, the code uses nested if-else statements:

```java
public class ExpenseApprovalService {

    public String approveExpense(String employeeName, double amount, String description) {
        if (amount <= 100) {
            // Team Lead can approve
            return "Team Lead approved $" + amount + " for " + description;
        } else if (amount <= 1000) {
            // Manager can approve
            return "Manager approved $" + amount + " for " + description;
        } else if (amount <= 10000) {
            // Director can approve
            return "Director approved $" + amount + " for " + description;
        } else if (amount <= 50000) {
            // VP can approve
            return "VP approved $" + amount + " for " + description;
        } else {
            // CEO must approve
            return "CEO approved $" + amount + " for " + description;
        }
    }
}
```

**Problems:**
- Adding new approval level requires modifying existing code
- Cannot dynamically change approval chain
- Tight coupling between approval levels
- Hard to test individual approvers
- Cannot skip or reorder approval levels

## Requirements

Design an expense approval system where:

1. Each approver has a spending limit they can authorize
2. If an approver cannot handle the request, it passes to the next approver
3. The chain can be configured dynamically at runtime
4. Each approver works independently without knowing about others
5. Adding new approver = adding new class (no modification to existing)

## Approval Limits

| Approver   | Max Amount |
|------------|------------|
| Team Lead  | $100       |
| Manager    | $1,000     |
| Director   | $10,000    |
| VP         | $50,000    |
| CEO        | Unlimited  |

## Expected Components

- `ExpenseRequest`: Contains employee name, amount, and description
- `Approver` (abstract): Base handler with reference to next approver
- `TeamLead`, `Manager`, `Director`, `VP`, `CEO`: Concrete approvers

## Expected Usage

```java
// Create approvers
Approver teamLead = new TeamLead();
Approver manager = new Manager();
Approver director = new Director();
Approver vp = new VP();
Approver ceo = new CEO();

// Build the chain
teamLead.setNext(manager);
manager.setNext(director);
director.setNext(vp);
vp.setNext(ceo);

// Process expense requests - always start from teamLead
ExpenseRequest lunch = new ExpenseRequest("John", 50, "Team lunch");
teamLead.approve(lunch);
// Output: [TeamLead] Approved $50.0 for 'Team lunch' requested by John

ExpenseRequest software = new ExpenseRequest("Alice", 5000, "Software license");
teamLead.approve(software);
// Output: [Director] Approved $5000.0 for 'Software license' requested by Alice

ExpenseRequest server = new ExpenseRequest("Bob", 75000, "New server infrastructure");
teamLead.approve(server);
// Output: [CEO] Approved $75000.0 for 'New server infrastructure' requested by Bob

// Dynamic chain - skip some levels for urgent requests
Approver urgentChain = new Director();
urgentChain.setNext(ceo);

ExpenseRequest urgent = new ExpenseRequest("Eve", 8000, "Emergency repair");
urgentChain.approve(urgent);
// Output: [Director] Approved $8000.0 for 'Emergency repair' requested by Eve
```

## Constraints

- Each approver only knows about the next approver (not the whole chain)
- Request must be passed along until handled or chain ends
- If no one can handle (chain ends without approval), print: "No approver available for this request"
- Each approver should only approve if amount <= their limit

## Hints

None - identify the appropriate behavioral pattern yourself.
