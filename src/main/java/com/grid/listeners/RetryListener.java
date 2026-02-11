package com.grid.listeners;

import com.grid.config.ConfigReader;
import org.aeonbits.owner.ConfigFactory;
import org.testng.IAnnotationTransformer;
import org.testng.IRetryAnalyzer;
import org.testng.ITestResult;
import org.testng.annotations.ITestAnnotation;

import java.lang.reflect.Constructor;
import java.lang.reflect.Method;

public class RetryListener implements IAnnotationTransformer {

    @Override
    public void transform(ITestAnnotation annotation, Class testClass, Constructor testConstructor, Method testMethod) {
        annotation.setRetryAnalyzer(RetryAnalyzer.class);
    }

    public static class RetryAnalyzer implements IRetryAnalyzer {
        private int retryCount = 0;
        private static final ConfigReader config = ConfigFactory.create(ConfigReader.class);

        @Override
        public boolean retry(ITestResult result) {
            if (retryCount < config.retryCount()) {
                retryCount++;
                return true;
            }
            return false;
        }
    }
}
