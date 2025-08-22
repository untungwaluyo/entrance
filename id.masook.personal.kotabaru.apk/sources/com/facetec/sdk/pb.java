package com.facetec.sdk;

import java.io.IOException;

public final class pb extends RuntimeException {

    /* renamed from: d  reason: collision with root package name */
    public static int f12435d;

    /* renamed from: e  reason: collision with root package name */
    public static int f12436e;

    /* renamed from: a  reason: collision with root package name */
    public IOException f12437a;

    /* renamed from: c  reason: collision with root package name */
    public IOException f12438c;

    public pb(IOException iOException) {
        super(iOException);
        this.f12438c = iOException;
        this.f12437a = iOException;
    }

    public static int b() {
        int i6 = f12436e;
        int i9 = i6 % 6041606;
        f12436e = i6 + 1;
        if (i9 != 0) {
            return f12435d;
        }
        int priority = Thread.currentThread().getPriority();
        f12435d = priority;
        return priority;
    }
}
