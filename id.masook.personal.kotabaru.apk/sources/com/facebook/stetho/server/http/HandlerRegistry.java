package com.facebook.stetho.server.http;

import java.util.ArrayList;

public class HandlerRegistry {
    private final ArrayList<HttpHandler> mHttpHandlers = new ArrayList<>();
    private final ArrayList<PathMatcher> mPathMatchers = new ArrayList<>();

    public synchronized HttpHandler lookup(String str) {
        int size = this.mPathMatchers.size();
        for (int i6 = 0; i6 < size; i6++) {
            if (this.mPathMatchers.get(i6).match(str)) {
                return this.mHttpHandlers.get(i6);
            }
        }
        return null;
    }

    public synchronized void register(PathMatcher pathMatcher, HttpHandler httpHandler) {
        this.mPathMatchers.add(pathMatcher);
        this.mHttpHandlers.add(httpHandler);
    }

    /* JADX WARNING: Code restructure failed: missing block: B:11:0x0021, code lost:
        return false;
     */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public synchronized boolean unregister(com.facebook.stetho.server.http.PathMatcher r2, com.facebook.stetho.server.http.HttpHandler r3) {
        /*
            r1 = this;
            monitor-enter(r1)
            java.util.ArrayList<com.facebook.stetho.server.http.PathMatcher> r0 = r1.mPathMatchers     // Catch:{ all -> 0x001e }
            int r2 = r0.indexOf(r2)     // Catch:{ all -> 0x001e }
            if (r2 < 0) goto L_0x0020
            java.util.ArrayList<com.facebook.stetho.server.http.HttpHandler> r0 = r1.mHttpHandlers     // Catch:{ all -> 0x001e }
            java.lang.Object r0 = r0.get(r2)     // Catch:{ all -> 0x001e }
            if (r3 != r0) goto L_0x0020
            java.util.ArrayList<com.facebook.stetho.server.http.PathMatcher> r3 = r1.mPathMatchers     // Catch:{ all -> 0x001e }
            r3.remove(r2)     // Catch:{ all -> 0x001e }
            java.util.ArrayList<com.facebook.stetho.server.http.HttpHandler> r3 = r1.mHttpHandlers     // Catch:{ all -> 0x001e }
            r3.remove(r2)     // Catch:{ all -> 0x001e }
            monitor-exit(r1)
            r2 = 1
            return r2
        L_0x001e:
            r2 = move-exception
            goto L_0x0023
        L_0x0020:
            monitor-exit(r1)
            r2 = 0
            return r2
        L_0x0023:
            monitor-exit(r1)     // Catch:{ all -> 0x001e }
            throw r2
        */
        throw new UnsupportedOperationException("Method not decompiled: com.facebook.stetho.server.http.HandlerRegistry.unregister(com.facebook.stetho.server.http.PathMatcher, com.facebook.stetho.server.http.HttpHandler):boolean");
    }
}
