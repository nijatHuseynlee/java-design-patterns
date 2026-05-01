package com.nijat.designpatternstasks.structural.proxy;

public class MainApp {
    public static void main(String[] args) {
        TranslationService realTranslationService = new RealTranslationService();

        //OrderTranslationService
        QuotaAwareTranslationProxy orderTranslationService = new QuotaAwareTranslationProxy(realTranslationService, "OrderService");

        //WelcomeEmailService
        QuotaAwareTranslationProxy emailTranslationService = new QuotaAwareTranslationProxy(realTranslationService, "WelcomeEmailService");

        //SupportService
        QuotaAwareTranslationProxy supportTranslationService = new QuotaAwareTranslationProxy(realTranslationService, "SupportService");

        //ReportService
        QuotaAwareTranslationProxy reportTranslationService = new QuotaAwareTranslationProxy(realTranslationService, "ReportService");

        //NotificationService
        QuotaAwareTranslationProxy notificationTranslationService = new QuotaAwareTranslationProxy(realTranslationService, "NotificationService");

        //BillingService
        QuotaAwareTranslationProxy billingTranslationService = new QuotaAwareTranslationProxy(realTranslationService, "BillingService");

        System.out.println("=== Translation Service Started (quota: " + orderTranslationService.getMonthlyLimit() + " chars/month) ===");
        System.out.println();

        //translate text
        try {
            orderTranslationService.translate("Real service is never called.", "Spanish");
        } catch (Exception e) {
            System.out.println(e.getMessage());
        }

        try {
            emailTranslationService.translate("Identify the pattern and implement it!", "French");
        } catch (Exception e) {
            System.out.println(e.getMessage());
        }

        try {
            supportTranslationService.translate("Count every character sent for translation", "German");
        } catch (Exception e) {
            System.out.println(e.getMessage());
        }

        try {
            reportTranslationService.translate("Print caller info (class name), text length, target language, and running total", "Japanese");
        } catch (Exception e) {
            System.out.println(e.getMessage());
        }

        try {
            notificationTranslationService.translate("Notify user", "Italian");
        } catch (Exception e) {
            System.out.println(e.getMessage());
        }

        try {
            billingTranslationService.translate("There is no central point that tracks how many characters have been sent, warns teams when approaching the limit, or blocks calls once the quota is spent.", "Korean");
        } catch (Exception e) {
            System.out.println(e.getMessage());
        }

        billingTranslationService.printUsageReport();

    }
}
