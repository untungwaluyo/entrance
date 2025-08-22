package com.facetec.sdk;

import android.os.Process;
import java.io.IOException;
import java.net.Proxy;
import java.net.ProxySelector;
import java.net.SocketAddress;
import java.net.URI;
import java.util.Collections;
import java.util.List;

public final class qo extends ProxySelector {

    /* renamed from: b  reason: collision with root package name */
    public static int f12887b;

    /* renamed from: c  reason: collision with root package name */
    public static int f12888c;

    public static int a() {
        int i6 = f12887b;
        int i9 = i6 % 9067298;
        f12887b = i6 + 1;
        if (i9 != 0) {
            return f12888c;
        }
        int elapsedCpuTime = (int) Process.getElapsedCpuTime();
        f12888c = elapsedCpuTime;
        return elapsedCpuTime;
    }

    public final void connectFailed(URI uri, SocketAddress socketAddress, IOException iOException) {
    }

    public final List<Proxy> select(URI uri) {
        if (uri != null) {
            return Collections.singletonList(Proxy.NO_PROXY);
        }
        throw new IllegalArgumentException("uri must not be null");
    }
}
