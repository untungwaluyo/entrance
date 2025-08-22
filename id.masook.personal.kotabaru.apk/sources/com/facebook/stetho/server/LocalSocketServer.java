package com.facebook.stetho.server;

import android.net.LocalServerSocket;
import android.net.LocalSocket;
import com.facebook.stetho.common.LogUtil;
import com.facebook.stetho.common.Util;
import java.io.IOException;
import java.io.InterruptedIOException;
import java.net.BindException;
import java.net.SocketException;
import java.util.concurrent.atomic.AtomicInteger;

public class LocalSocketServer {
    private static final int MAX_BIND_RETRIES = 2;
    private static final int TIME_BETWEEN_BIND_RETRIES_MS = 1000;
    private static final String WORKER_THREAD_NAME_PREFIX = "StethoWorker";
    private final String mAddress;
    private final String mFriendlyName;
    private Thread mListenerThread;
    private LocalServerSocket mServerSocket;
    private final SocketHandler mSocketHandler;
    private boolean mStopped;
    private final AtomicInteger mThreadId = new AtomicInteger();

    public static class WorkerThread extends Thread {
        private final LocalSocket mSocket;
        private final SocketHandler mSocketHandler;

        public WorkerThread(LocalSocket localSocket, SocketHandler socketHandler) {
            this.mSocket = localSocket;
            this.mSocketHandler = socketHandler;
        }

        public void run() {
            try {
                this.mSocketHandler.onAccepted(this.mSocket);
            } catch (IOException e9) {
                LogUtil.w("I/O error: %s", e9);
            } catch (Throwable th) {
                try {
                    this.mSocket.close();
                } catch (IOException unused) {
                }
                throw th;
            }
            try {
                this.mSocket.close();
            } catch (IOException unused2) {
            }
        }
    }

    public LocalSocketServer(String str, String str2, SocketHandler socketHandler) {
        this.mFriendlyName = (String) Util.throwIfNull(str);
        this.mAddress = (String) Util.throwIfNull(str2);
        this.mSocketHandler = socketHandler;
    }

    private static LocalServerSocket bindToSocket(String str) {
        int i6 = 2;
        BindException bindException = null;
        while (true) {
            try {
                if (LogUtil.isLoggable(3)) {
                    LogUtil.d("Trying to bind to @" + str);
                }
                return new LocalServerSocket(str);
            } catch (BindException e9) {
                LogUtil.w((Throwable) e9, "Binding error, sleep 1000 ms...");
                if (bindException == null) {
                    bindException = e9;
                }
                Util.sleepUninterruptibly(1000);
                int i9 = i6 - 1;
                if (i6 > 0) {
                    i6 = i9;
                } else {
                    throw bindException;
                }
            }
        }
    }

    private void listenOnAddress(String str) {
        this.mServerSocket = bindToSocket(str);
        LogUtil.i("Listening on @" + str);
        while (!Thread.interrupted()) {
            try {
                WorkerThread workerThread = new WorkerThread(this.mServerSocket.accept(), this.mSocketHandler);
                workerThread.setName("StethoWorker-" + this.mFriendlyName + "-" + this.mThreadId.incrementAndGet());
                workerThread.setDaemon(true);
                workerThread.start();
            } catch (SocketException e9) {
                if (Thread.interrupted()) {
                    break;
                }
                LogUtil.w((Throwable) e9, "I/O error");
            } catch (InterruptedIOException unused) {
            } catch (IOException e10) {
                LogUtil.w((Throwable) e10, "I/O error initialising connection thread");
            }
        }
        LogUtil.i("Server shutdown on @" + str);
    }

    public String getName() {
        return this.mFriendlyName;
    }

    public void run() {
        synchronized (this) {
            try {
                if (!this.mStopped) {
                    this.mListenerThread = Thread.currentThread();
                    listenOnAddress(this.mAddress);
                }
            } catch (Throwable th) {
                while (true) {
                    throw th;
                }
            }
        }
    }

    /* JADX WARNING: Code restructure failed: missing block: B:10:0x000d, code lost:
        r0.interrupt();
     */
    /* JADX WARNING: Code restructure failed: missing block: B:12:?, code lost:
        r0 = r1.mServerSocket;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:13:0x0012, code lost:
        if (r0 == null) goto L_?;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:14:0x0014, code lost:
        r0.close();
     */
    /* JADX WARNING: Code restructure failed: missing block: B:22:?, code lost:
        return;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:23:?, code lost:
        return;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:24:?, code lost:
        return;
     */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public void stop() {
        /*
            r1 = this;
            monitor-enter(r1)
            r0 = 1
            r1.mStopped = r0     // Catch:{ all -> 0x000a }
            java.lang.Thread r0 = r1.mListenerThread     // Catch:{ all -> 0x000a }
            if (r0 != 0) goto L_0x000c
            monitor-exit(r1)     // Catch:{ all -> 0x000a }
            return
        L_0x000a:
            r0 = move-exception
            goto L_0x0018
        L_0x000c:
            monitor-exit(r1)     // Catch:{ all -> 0x000a }
            r0.interrupt()
            android.net.LocalServerSocket r0 = r1.mServerSocket     // Catch:{ IOException -> 0x0017 }
            if (r0 == 0) goto L_0x0017
            r0.close()     // Catch:{ IOException -> 0x0017 }
        L_0x0017:
            return
        L_0x0018:
            monitor-exit(r1)     // Catch:{ all -> 0x000a }
            throw r0
        */
        throw new UnsupportedOperationException("Method not decompiled: com.facebook.stetho.server.LocalSocketServer.stop():void");
    }
}
