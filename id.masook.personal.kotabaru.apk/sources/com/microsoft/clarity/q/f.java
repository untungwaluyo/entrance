package com.microsoft.clarity.q;

import V7.a;
import kotlin.jvm.internal.l;

public final class f extends l implements a {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ l f15412a;

    /* renamed from: b  reason: collision with root package name */
    public final /* synthetic */ boolean f15413b;

    /* renamed from: c  reason: collision with root package name */
    public final /* synthetic */ V7.l f15414c;

    /* renamed from: d  reason: collision with root package name */
    public final /* synthetic */ a f15415d;

    /* JADX INFO: super call moved to the top of the method (can break code semantics) */
    public f(a aVar, boolean z9, V7.l lVar, a aVar2) {
        super(0);
        this.f15412a = (l) aVar;
        this.f15413b = z9;
        this.f15414c = lVar;
        this.f15415d = aVar2;
    }

    /* JADX WARNING: type inference failed for: r0v0, types: [V7.a, kotlin.jvm.internal.l] */
    public final Object invoke() {
        return Boolean.valueOf(g.a((a) this.f15412a, this.f15413b, this.f15414c, this.f15415d));
    }
}
