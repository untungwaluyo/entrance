package com.microsoft.clarity.i;

import H7.r;
import V7.a;
import com.microsoft.clarity.g.C0742t;
import com.microsoft.clarity.g.L;
import com.microsoft.clarity.models.observers.FramePicture;
import kotlin.jvm.internal.k;
import kotlin.jvm.internal.l;

/* renamed from: com.microsoft.clarity.i.h  reason: case insensitive filesystem */
public final class C0756h extends l implements a {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ r f14984a;

    /* renamed from: b  reason: collision with root package name */
    public final /* synthetic */ FramePicture f14985b;

    /* renamed from: c  reason: collision with root package name */
    public final /* synthetic */ C0742t f14986c;

    /* JADX INFO: super call moved to the top of the method (can break code semantics) */
    public C0756h(C0742t tVar, r rVar, FramePicture framePicture) {
        super(0);
        this.f14984a = rVar;
        this.f14985b = framePicture;
        this.f14986c = tVar;
    }

    public final Object invoke() {
        L l5 = this.f14984a.f15031p;
        FramePicture framePicture = this.f14985b;
        k.e(framePicture, "event");
        l5.a(framePicture, new C0755g(this.f14986c, this.f14984a, this.f14985b));
        return r.f2055a;
    }
}
