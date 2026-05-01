package com.nijat.designpatternstasks.structural.proxy;

public interface TranslationService {
    String translate(String text, String targetLanguage);
    String getServiceName();
}
