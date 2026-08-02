package com.framework.listener;

import org.testng.IExecutionListener;

public class ParallelExecutionListener implements IExecutionListener {

    @Override
    public void onExecutionStart() {

        System.out.println("==========================================");
        System.out.println(" Parallel Execution Started ");
        System.out.println("==========================================");
    }

    @Override
    public void onExecutionFinish() {

        System.out.println("==========================================");
        System.out.println(" Parallel Execution Completed ");
        System.out.println("==========================================");
    }
}