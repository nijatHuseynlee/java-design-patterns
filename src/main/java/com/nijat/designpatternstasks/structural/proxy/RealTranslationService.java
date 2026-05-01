package com.nijat.designpatternstasks.structural.proxy;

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
