package com.google.android.gms.internal.measurement;

import java.util.concurrent.Callable;

/* renamed from: com.google.android.gms.internal.measurement.a  reason: case insensitive filesystem */
public final /* synthetic */ class C0517a implements Callable {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ int f13406a;

    /* renamed from: b  reason: collision with root package name */
    public final /* synthetic */ D f13407b;

    public /* synthetic */ C0517a(D d9, int i6) {
        this.f13406a = i6;
        this.f13407b = d9;
    }

    public final /* synthetic */ Object call() {
        switch (this.f13406a) {
            case 0:
                return new L1(this.f13407b.f13215c);
            default:
                return new L1(this.f13407b.f13216d);
        }
    }
}
