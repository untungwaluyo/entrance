package com.facetec.sdk;

import android.animation.AnimatorSet;
import android.content.Context;
import android.graphics.Rect;
import android.hardware.Sensor;
import android.view.View;
import android.view.ViewGroup;
import com.facebook.stetho.server.http.HttpStatus;
import com.facetec.sdk.aq;
import com.facetec.sdk.bu;
import com.facetec.sdk.dy;

public final /* synthetic */ class D implements Runnable {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ int f9330a;

    /* renamed from: b  reason: collision with root package name */
    public final /* synthetic */ Object f9331b;

    /* renamed from: c  reason: collision with root package name */
    public final /* synthetic */ Object f9332c;

    public /* synthetic */ D(Object obj, Object obj2, int i6) {
        this.f9330a = i6;
        this.f9331b = obj;
        this.f9332c = obj2;
    }

    public final void run() {
        switch (this.f9330a) {
            case 0:
                ((ab) this.f9331b).b((Runnable) this.f9332c);
                return;
            case 1:
                ((ak) this.f9331b).c((ViewGroup) this.f9332c);
                return;
            case 2:
                ((ak) this.f9331b).c((StackTraceElement[]) this.f9332c);
                return;
            case 3:
                ((ak) this.f9331b).e((Rect) this.f9332c);
                return;
            case 4:
                ((bf) this.f9331b).a((cw) this.f9332c);
                return;
            case 5:
                ((bf) this.f9331b).e((View) this.f9332c);
                return;
            case 6:
                ((br) this.f9331b).a((Runnable) this.f9332c);
                return;
            case 7:
                ((bx) this.f9331b).e((FaceTecSessionActivity) this.f9332c);
                return;
            case 8:
                ((by) this.f9331b).d((String) this.f9332c);
                return;
            case 9:
                ((cb) this.f9331b).a((cb) this.f9332c);
                return;
            case 10:
                ((cb) this.f9331b).b((Sensor) this.f9332c);
                return;
            case 11:
                ((ce) this.f9331b).a((aq.c) this.f9332c);
                return;
            case 12:
                ((ch) this.f9331b).b((Context) this.f9332c);
                return;
            case 13:
                ((ch) this.f9331b).a((byte[]) this.f9332c);
                return;
            case 14:
                ((cx) this.f9331b).a((AnimatorSet) this.f9332c);
                return;
            case 15:
                C0497q.d((Context) this.f9331b, (C0489m) this.f9332c);
                return;
            case 16:
                ((bn) this.f9331b).c((View) this.f9332c);
                return;
            case 17:
                ((bt) this.f9331b).e((Runnable) this.f9332c);
                return;
            case 18:
                bu.c((bu.a) this.f9331b, (Context) this.f9332c);
                return;
            case 19:
                ((cu) this.f9331b).c((String) this.f9332c);
                return;
            case 20:
                ((cz) this.f9331b).a(HttpStatus.HTTP_INTERNAL_SERVER_ERROR, 300, (Runnable) this.f9332c);
                return;
            case 21:
                ((dy.c) this.f9331b).a((dy.a) this.f9332c);
                return;
            default:
                ((dy) this.f9331b).d((dy.c) this.f9332c);
                return;
        }
    }
}
