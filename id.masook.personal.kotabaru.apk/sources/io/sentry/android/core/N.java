package io.sentry.android.core;

public enum N {
    SENTRY_HANDLER_STRATEGY_DEFAULT(0),
    SENTRY_HANDLER_STRATEGY_CHAIN_AT_START(1);
    
    private final int value;

    private N(int i6) {
        this.value = i6;
    }

    public int getValue() {
        return this.value;
    }
}
