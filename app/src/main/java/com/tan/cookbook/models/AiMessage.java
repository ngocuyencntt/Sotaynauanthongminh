package com.tan.cookbook.models;

public class AiMessage {
    public static final int TYPE_USER = 0;
    public static final int TYPE_AI   = 1;

    private int type;
    private String text;
    private long timestamp;

    public AiMessage(int type, String text) {
        this.type = type;
        this.text = text;
        this.timestamp = System.currentTimeMillis();
    }

    public AiMessage(String text, int type) {
        this.type = type;
        this.text = text;
        this.timestamp = System.currentTimeMillis();
    }

    public int getType() { return type; }
    public String getText() { return text; }
    public long getTimestamp() { return timestamp; }
    public void setType(int type) { this.type = type; }
    public void setText(String text) { this.text = text; }
    public void setTimestamp(long timestamp) { this.timestamp = timestamp; }
}