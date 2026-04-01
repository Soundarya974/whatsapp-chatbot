package com.example.whatsappchatbot.model;

public class OutgoingMessage {
    private String to;
    private String reply;

    public OutgoingMessage(String to, String reply) {
        this.to = to;
        this.reply = reply;
    }

    public String getTo() { return to; }
    public String getReply() { return reply; }
}