package com.nijat.designpatternstasks.structural.proxy;

public class QuotaAwareTranslationProxy implements TranslationService {
    private final TranslationService realTranslationService;
    private final String calledServiceName;
    private final static int MONTHLY_LIMIT = 200;
    private final static int WARNING_PERCENT_LIMIT = 80;
    private static boolean warningSent = false;
    private static int currentUsage = 0;
    private static int successfullCalls = 0;
    private static int failedCalls = 0;

    public QuotaAwareTranslationProxy(TranslationService realTranslationService, String calledServiceName) {
        this.realTranslationService = realTranslationService;
        this.calledServiceName = calledServiceName;
    }

    public int getMonthlyLimit() {
        return MONTHLY_LIMIT;
    }

    @Override
    public String translate(String text, String targetLanguage) {
        int textLength = text.length();
        int total = currentUsage + textLength;

        String notification = String.format("[PROXY] %-20s → %d chars → %s", calledServiceName, textLength, targetLanguage);

        if(total > MONTHLY_LIMIT) {
            notification += "     | total: would exceed " + MONTHLY_LIMIT;
            System.out.println(notification);
            System.out.println("❌ BLOCKED: Monthly quota of " + MONTHLY_LIMIT + " chars exceeded. Used: " + currentUsage + ", Requested: " + textLength);

            failedCalls++;
            throw new QuotaExceededException(MONTHLY_LIMIT, currentUsage, textLength);
        } else {
            int currentUsagePercent = (total * 100/MONTHLY_LIMIT);
            notification += "     | total: " + total + "/" + MONTHLY_LIMIT + " (" + currentUsagePercent + "%)";

            System.out.println(notification);

            if(!warningSent && currentUsagePercent > WARNING_PERCENT_LIMIT) {
                System.out.println("⚠  WARNING: Translation quota at " + currentUsagePercent + "% (" + total + "/" + MONTHLY_LIMIT + " chars used)");
                warningSent = true;
            }

            successfullCalls++;
            currentUsage = total;
        }

        return realTranslationService.translate(text, targetLanguage);
    }

    @Override
    public String getServiceName() {
        return "QuotaAwareTranslationProxy";
    }

    public void printUsageReport() {
        int currentUsagePercent = Math.round(currentUsage * 100/MONTHLY_LIMIT);
        System.out.println("=== Usage Report ===\n" +
                "Service      : RealTranslationService\n" +
                "Quota        : " + MONTHLY_LIMIT + " chars/month\n" +
                "Used         : " + currentUsage + " chars\n" +
                "Remaining    : " + (MONTHLY_LIMIT - currentUsage) + " chars\n" +
                "Usage        : " + currentUsagePercent + "%\n" +
                "Calls made   : " + successfullCalls + " successful, " + failedCalls + " blocked");
    }
}
