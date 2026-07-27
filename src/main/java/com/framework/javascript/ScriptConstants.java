package com.framework.javascript;

public final class ScriptConstants {

    private ScriptConstants() {
    }

    public static final String CLICK =
            "arguments[0].click();";

    public static final String SCROLL_TO_ELEMENT =
            "arguments[0].scrollIntoView({behavior:'instant',block:'center'});";

    public static final String SCROLL_TOP =
            "window.scrollTo(0,0);";

    public static final String SCROLL_BOTTOM =
            "window.scrollTo(0,document.body.scrollHeight);";

    public static final String SET_VALUE =
            "arguments[0].value=arguments[1];";

    public static final String PAGE_READY =
            "return document.readyState";

    public static final String GET_INNER_TEXT =
            "return arguments[0].innerText;";

    public static final String GET_TEXT_CONTENT =
            "return arguments[0].textContent;";

    public static final String HIGHLIGHT =
            "arguments[0].style.border='3px solid red';";

    public static final String REMOVE_HIGHLIGHT =
            "arguments[0].style.border='';";
}