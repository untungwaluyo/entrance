package com.facetec.sdk;

import com.facebook.stetho.server.http.HttpStatus;

public final /* synthetic */ class a1 implements Runnable {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ int f9559a;

    /* renamed from: b  reason: collision with root package name */
    public final /* synthetic */ cr f9560b;

    public /* synthetic */ a1(cr crVar, int i6) {
        this.f9559a = i6;
        this.f9560b = crVar;
    }

    public final void run() {
        switch (this.f9559a) {
            case 0:
                this.f9560b.d((int) HttpStatus.HTTP_INTERNAL_SERVER_ERROR);
                return;
            case 1:
                this.f9560b.e();
                return;
            default:
                this.f9560b.a();
                return;
        }
    }
}
