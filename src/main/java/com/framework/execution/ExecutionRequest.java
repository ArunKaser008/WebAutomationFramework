package com.framework.execution;

public record ExecutionRequest(

        BrowserType browser,

        ExecutionType executionType,

        boolean headless,

        boolean incognito,

        boolean guestMode

) {
}