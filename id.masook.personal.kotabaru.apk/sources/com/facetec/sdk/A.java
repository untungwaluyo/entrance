package com.facetec.sdk;

import com.facetec.sdk.GuidanceCenterContentFragment;

public final /* synthetic */ class A implements Runnable {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ int f9317a;

    /* renamed from: b  reason: collision with root package name */
    public final /* synthetic */ GuidanceCenterContentFragment.AnonymousClass2 f9318b;

    public /* synthetic */ A(GuidanceCenterContentFragment.AnonymousClass2 r12, int i6) {
        this.f9317a = i6;
        this.f9318b = r12;
    }

    public final void run() {
        switch (this.f9317a) {
            case 0:
                this.f9318b.c();
                return;
            default:
                this.f9318b.e();
                return;
        }
    }
}
