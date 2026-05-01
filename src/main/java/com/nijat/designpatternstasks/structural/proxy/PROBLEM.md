# Task 14: Translation API Quota Proxy

## Problem Statement

Your application uses a **third-party translation service** that charges per character translated and enforces a monthly quota. Developers across multiple teams call the translation service directly, with no visibility into how many characters have been consumed. At the end of the month, the bill is always a surprise — and sometimes the quota runs out mid-sprint, breaking features in production.

## The Problem

```java
// Teams call the real service freely — no tracking, no limits
TranslationService translator = new RealTranslationService();

translator.translate("Hello, welcome to our platform!", "Spanish");
translator.translate("Your order has been shipped.", "French");
translator.translate("Please verify your email address.", "German");

// ... 10 other teams doing the same thing ...

// Somewhere mid-month:
translator.translate("Reset your password here.", "Japanese");
// 💥 API returns 429: Monthly quota exceeded
// Feature is broken in production. No one saw it coming.
```

There is no central point that tracks how many characters have been sent, warns teams when approaching the limit, or blocks calls once the quota is spent.

## Requirements

### 1. `TranslationService` interface:

```java
public interface TranslationService {
    String translate(String text, String targetLanguage);
    String getServiceName();
}
```

### 2. `RealTranslationService` (already exists — do not change behavior):

```java
public class RealTranslationService implements TranslationService {
    public String translate(String text, String targetLanguage) {
        // Simulates calling the external API
        System.out.println("[API] Translating " + text.length()
                + " chars to " + targetLanguage);
        return "[" + targetLanguage + "] " + text; // simulated result
    }

    public String getServiceName() {
        return "RealTranslationService";
    }
}
```

### 3. Your task — build `QuotaAwareTranslationProxy`:

The proxy must sit between callers and the real service and enforce the following rules **without the callers changing any of their code**:

| Rule | Detail |
|------|--------|
| **Track usage** | Count every character sent for translation |
| **Warn at 80 %** | Print a warning the first time cumulative usage crosses 80 % of the quota |
| **Block at 100 %** | Throw `QuotaExceededException` instead of calling the real service |
| **Log every call** | Print caller info (class name), text length, target language, and running total |
| **Usage report** | Provide a `printUsageReport()` method showing consumed/remaining/percentage |

### 4. `QuotaExceededException`:

A custom unchecked exception that carries the quota limit and the amount that was attempted.

```java
throw new QuotaExceededException(monthlyLimit, currentUsage, text.length());
// Message: "Monthly quota of 500 chars exceeded. Used: 487, Requested: 30"
```

## Expected Output

```
=== Translation Service Started (quota: 200 chars/month) ===

[PROXY] OrderService        → 29 chars → Spanish   | total: 29/200 (14%)
[API] Translating 29 chars to Spanish
[PROXY] WelcomeEmailService → 31 chars → French     | total: 60/200 (30%)
[API] Translating 31 chars to French
[PROXY] SupportService      → 35 chars → German     | total: 95/200 (47%)
[API] Translating 35 chars to German
[PROXY] ReportService       → 72 chars → Japanese   | total: 167/200 (83%)
⚠  WARNING: Translation quota at 83% (167/200 chars used)
[API] Translating 72 chars to Japanese

[PROXY] NotificationService → 28 chars → Italian    | total: 195/200 (97%)
[API] Translating 28 chars to Italian

[PROXY] BillingService      → 30 chars → Korean     | total: would exceed 200
❌ BLOCKED: Monthly quota of 200 chars exceeded. Used: 195, Requested: 30

=== Usage Report ===
Service      : RealTranslationService
Quota        : 200 chars/month
Used         : 195 chars
Remaining    : 5 chars
Usage        : 97%
Calls made   : 5 successful, 1 blocked
```

## Success Criteria

- `QuotaAwareTranslationProxy` implements `TranslationService` so callers need zero changes
- Real service is never called when quota is exceeded
- Warning prints **exactly once** when usage first crosses 80 %
- `QuotaExceededException` is thrown (not swallowed) when quota is exceeded
- `printUsageReport()` shows accurate stats
- Quota limit is injected at construction time (not hardcoded)
- `MainApp` demonstrates all rules firing: normal calls, the 80 % warning, and a blocked call

Identify the pattern and implement it!
