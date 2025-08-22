package io.sentry;

import io.sentry.protocol.t;
import java.io.File;
import java.util.HashMap;
import java.util.concurrent.ConcurrentHashMap;

public final class Z0 {

    /* renamed from: a  reason: collision with root package name */
    public final t f18188a;

    /* renamed from: b  reason: collision with root package name */
    public final t f18189b;

    /* renamed from: c  reason: collision with root package name */
    public final ConcurrentHashMap f18190c;

    /* renamed from: d  reason: collision with root package name */
    public final File f18191d;

    /* renamed from: e  reason: collision with root package name */
    public final double f18192e;

    public Z0(t tVar, t tVar2, HashMap hashMap, File file, E1 e12) {
        this.f18188a = tVar;
        this.f18189b = tVar2;
        this.f18190c = new ConcurrentHashMap(hashMap);
        this.f18191d = file;
        this.f18192e = ((double) e12.d()) / 1.0E9d;
    }
}
