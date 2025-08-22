package io.sentry;

import I4.C0095i;
import io.sentry.protocol.F;

/* renamed from: io.sentry.a  reason: case insensitive filesystem */
public final class C1156a {

    /* renamed from: a  reason: collision with root package name */
    public final byte[] f18193a;

    /* renamed from: b  reason: collision with root package name */
    public final F f18194b;

    /* renamed from: c  reason: collision with root package name */
    public final C0095i f18195c;

    /* renamed from: d  reason: collision with root package name */
    public final String f18196d;

    /* renamed from: e  reason: collision with root package name */
    public final String f18197e;

    /* renamed from: f  reason: collision with root package name */
    public final String f18198f;

    public C1156a(byte[] bArr) {
        this.f18193a = bArr;
        this.f18194b = null;
        this.f18195c = null;
        this.f18196d = "thread-dump.txt";
        this.f18197e = "text/plain";
        this.f18198f = "event.attachment";
    }

    public C1156a(F f9) {
        this.f18193a = null;
        this.f18194b = f9;
        this.f18195c = null;
        this.f18196d = "view-hierarchy.json";
        this.f18197e = "application/json";
        this.f18198f = "event.view_hierarchy";
    }

    public C1156a(C0095i iVar) {
        this.f18193a = null;
        this.f18194b = null;
        this.f18195c = iVar;
        this.f18196d = "screenshot.png";
        this.f18197e = "image/png";
        this.f18198f = "event.attachment";
    }
}
