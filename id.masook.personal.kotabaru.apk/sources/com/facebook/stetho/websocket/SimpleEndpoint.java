package com.facebook.stetho.websocket;

public interface SimpleEndpoint {
    void onClose(SimpleSession simpleSession, int i6, String str);

    void onError(SimpleSession simpleSession, Throwable th);

    void onMessage(SimpleSession simpleSession, String str);

    void onMessage(SimpleSession simpleSession, byte[] bArr, int i6);

    void onOpen(SimpleSession simpleSession);
}
