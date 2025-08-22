package com.facetec.sdk;

import android.os.Process;

/* renamed from: com.facetec.sdk.j  reason: case insensitive filesystem */
final class C0483j<T> {

    /* renamed from: d  reason: collision with root package name */
    public static int f11904d;

    /* renamed from: e  reason: collision with root package name */
    public static int f11905e;

    /* renamed from: a  reason: collision with root package name */
    private T f11906a = null;

    @FunctionalInterface
    /* renamed from: com.facetec.sdk.j$b */
    public interface b {
        Object create();
    }

    public static int a() {
        int i6 = f11905e;
        int i9 = i6 % 8619328;
        f11905e = i6 + 1;
        if (i9 != 0) {
            return f11904d;
        }
        int myTid = Process.myTid();
        f11904d = myTid;
        return myTid;
    }

    public final synchronized T b() {
        return this.f11906a;
    }

    public final synchronized void d() {
        this.f11906a = null;
    }

    public final synchronized T e(b bVar) {
        try {
            if (this.f11906a == null) {
                this.f11906a = bVar.create();
            }
        } catch (Throwable th) {
            while (true) {
                throw th;
            }
        }
        return this.f11906a;
    }
}
