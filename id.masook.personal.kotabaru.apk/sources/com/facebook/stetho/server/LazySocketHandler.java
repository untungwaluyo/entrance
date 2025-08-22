package com.facebook.stetho.server;

import android.net.LocalSocket;

public class LazySocketHandler implements SocketHandler {
    private SocketHandler mSocketHandler;
    private final SocketHandlerFactory mSocketHandlerFactory;

    public LazySocketHandler(SocketHandlerFactory socketHandlerFactory) {
        this.mSocketHandlerFactory = socketHandlerFactory;
    }

    private synchronized SocketHandler getSocketHandler() {
        try {
            if (this.mSocketHandler == null) {
                this.mSocketHandler = this.mSocketHandlerFactory.create();
            }
        } catch (Throwable th) {
            while (true) {
                throw th;
            }
        }
        return this.mSocketHandler;
    }

    public void onAccepted(LocalSocket localSocket) {
        getSocketHandler().onAccepted(localSocket);
    }
}
