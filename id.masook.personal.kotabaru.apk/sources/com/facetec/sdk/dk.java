package com.facetec.sdk;

import java.util.TimerTask;

final class dk extends TimerTask {

    /* renamed from: a  reason: collision with root package name */
    public static int f10828a;

    /* renamed from: c  reason: collision with root package name */
    public static int f10829c;

    /* renamed from: d  reason: collision with root package name */
    private final Runnable f10830d;

    public dk(Runnable runnable) {
        this.f10830d = runnable;
    }

    public static int b() {
        int i6 = f10829c;
        int i9 = i6 % 6566255;
        f10829c = i6 + 1;
        if (i9 != 0) {
            return f10828a;
        }
        int activeCount = Thread.activeCount();
        f10828a = activeCount;
        return activeCount;
    }

    public final void run() {
        this.f10830d.run();
    }
}
