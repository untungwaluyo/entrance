package com.microsoft.clarity.k;

import V7.a;
import V7.l;
import android.webkit.WebMessage;
import android.webkit.WebMessagePort;
import com.microsoft.clarity.q.g;

public final class I extends WebMessagePort.WebMessageCallback {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ L f15067a;

    /* renamed from: b  reason: collision with root package name */
    public final /* synthetic */ z f15068b;

    /* renamed from: c  reason: collision with root package name */
    public final /* synthetic */ int f15069c;

    public I(L l5, z zVar, int i6) {
        this.f15067a = l5;
        this.f15068b = zVar;
        this.f15069c = i6;
    }

    public final void onMessage(WebMessagePort webMessagePort, WebMessage webMessage) {
        g.a((a) new G(this.f15067a, webMessage, this.f15068b, this.f15069c), (l) new H(this.f15067a), (a) null, 10);
    }
}
