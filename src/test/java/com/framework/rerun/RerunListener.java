package com.framework.rerun;

import org.testng.ISuite;
import org.testng.ISuiteListener;

public class RerunListener
        implements ISuiteListener {

    @Override
    public void onFinish(ISuite suite) {

        RerunExecutor.execute();
    }
}