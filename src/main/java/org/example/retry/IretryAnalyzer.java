package org.example.retry;

import org.testng.IRetryAnalyzer;
import org.testng.ITestResult;

public class IretryAnalyzer implements IRetryAnalyzer {

    int count=0;

    @Override
    public boolean retry(ITestResult iTestResult) {
        Throwable throwable= new Throwable();
        throwable = iTestResult.getThrowable();

        if(throwable instanceof AssertionError) return false;
        if(count <0){
            count++;
            return true;
        }
        return false;
    }
}
