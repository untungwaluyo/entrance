package io.sentry.android.replay.capture;

import io.sentry.android.replay.v;
import io.sentry.protocol.t;
import java.util.Date;
import kotlin.jvm.internal.k;
import kotlin.jvm.internal.l;

public final /* synthetic */ class e implements Runnable {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ int f18694a = 0;

    /* renamed from: b  reason: collision with root package name */
    public final /* synthetic */ long f18695b;

    /* renamed from: c  reason: collision with root package name */
    public final /* synthetic */ Date f18696c;

    /* renamed from: d  reason: collision with root package name */
    public final /* synthetic */ t f18697d;

    /* renamed from: e  reason: collision with root package name */
    public final /* synthetic */ v f18698e;

    /* renamed from: f  reason: collision with root package name */
    public final /* synthetic */ l f18699f;

    /* renamed from: g  reason: collision with root package name */
    public final /* synthetic */ d f18700g;

    public /* synthetic */ e(h hVar, long j, Date date, t tVar, v vVar, V7.l lVar) {
        this.f18700g = hVar;
        this.f18695b = j;
        this.f18696c = date;
        this.f18697d = tVar;
        this.f18698e = vVar;
        this.f18699f = (l) lVar;
    }

    /* JADX WARNING: type inference failed for: r0v4, types: [V7.l, kotlin.jvm.internal.l] */
    /* JADX WARNING: type inference failed for: r0v8, types: [V7.l, kotlin.jvm.internal.l] */
    public final void run() {
        switch (this.f18694a) {
            case 0:
                h hVar = (h) this.f18700g;
                k.f(hVar, "this$0");
                Date date = this.f18696c;
                t tVar = this.f18697d;
                k.f(tVar, "$replayId");
                ? r02 = this.f18699f;
                int k2 = hVar.k();
                v vVar = this.f18698e;
                int i6 = vVar.f18793e;
                int i9 = vVar.f18794f;
                r02.invoke(d.i(hVar, this.f18695b, date, tVar, k2, vVar.f18790b, vVar.f18789a, i6, i9));
                return;
            default:
                q qVar = (q) this.f18700g;
                k.f(qVar, "this$0");
                Date date2 = this.f18696c;
                t tVar2 = this.f18697d;
                k.f(tVar2, "$replayId");
                ? r03 = this.f18699f;
                int k5 = qVar.k();
                v vVar2 = this.f18698e;
                int i10 = vVar2.f18793e;
                int i11 = vVar2.f18794f;
                r03.invoke(d.i(qVar, this.f18695b, date2, tVar2, k5, vVar2.f18790b, vVar2.f18789a, i10, i11));
                return;
        }
    }

    public /* synthetic */ e(q qVar, long j, Date date, t tVar, v vVar, V7.l lVar) {
        this.f18700g = qVar;
        this.f18695b = j;
        this.f18696c = date;
        this.f18697d = tVar;
        this.f18698e = vVar;
        this.f18699f = (l) lVar;
    }
}
