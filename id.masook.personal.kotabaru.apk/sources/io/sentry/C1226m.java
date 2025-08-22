package io.sentry;

/* renamed from: io.sentry.m  reason: case insensitive filesystem */
public enum C1226m {
    All("__all__"),
    Default("default"),
    Error("error"),
    Feedback("feedback"),
    Session("session"),
    Attachment("attachment"),
    LogItem("log_item"),
    Monitor("monitor"),
    Profile("profile"),
    ProfileChunkUi("profile_chunk_ui"),
    Transaction("transaction"),
    Replay("replay"),
    Span("span"),
    Security("security"),
    UserReport("user_report"),
    Unknown("unknown");
    
    private final String category;

    private C1226m(String str) {
        this.category = str;
    }

    public String getCategory() {
        return this.category;
    }
}
