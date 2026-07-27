package com.tarun.demo.model;

public class WindowData {

    private int requestCount;
    private long windowStartTime;

    public WindowData(int requestCount, long windowStartTime) {
        this.requestCount = requestCount;
        this.windowStartTime = windowStartTime;
    }

    public int getRequestCount() {
        return requestCount;
    }

    public void incrementRequestCount() {
        requestCount++;
    }

    public long getWindowStartTime() {
        return windowStartTime;
    }

    public void reset(long currentTime) {
        this.requestCount = 1;
        this.windowStartTime = currentTime;
    }
}