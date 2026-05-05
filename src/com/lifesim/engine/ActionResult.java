package com.lifesim.engine;

import java.util.ArrayList;
import java.util.List;

public class ActionResult {
    private final boolean success;
    private final String message;
    private final List<String> details;

    public ActionResult(boolean success, String message) {
        this.success = success;
        this.message = message;
        this.details = new ArrayList<>();
    }

    public ActionResult(boolean success, String message, List<String> details) {
        this.success = success;
        this.message = message;
        this.details = details;
    }

    public static ActionResult success(String message) {
        return new ActionResult(true, message);
    }

    public static ActionResult failure(String message) {
        return new ActionResult(false, message);
    }

    public ActionResult addDetail(String detail) {
        details.add(detail);
        return this;
    }

    public boolean isSuccess() { return success; }
    public String getMessage() { return message; }
    public List<String> getDetails() { return details; }

    public String getFullMessage() {
        StringBuilder sb = new StringBuilder(message);
        for (String detail : details) {
            sb.append("\n  → ").append(detail);
        }
        return sb.toString();
    }
}
