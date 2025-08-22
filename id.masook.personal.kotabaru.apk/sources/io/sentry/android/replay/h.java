package io.sentry.android.replay;

import io.sentry.S1;
import io.sentry.m2;
import io.sentry.o2;
import java.io.File;
import java.io.Serializable;
import kotlin.jvm.internal.k;
import kotlin.jvm.internal.l;
import kotlin.jvm.internal.q;
import kotlin.jvm.internal.t;

public final class h extends l implements V7.l {

    /* renamed from: h  reason: collision with root package name */
    public final /* synthetic */ int f18741h;

    /* renamed from: i  reason: collision with root package name */
    public final /* synthetic */ long f18742i;
    public final /* synthetic */ Object j;

    /* renamed from: k  reason: collision with root package name */
    public final /* synthetic */ Serializable f18743k;

    /* JADX INFO: super call moved to the top of the method (can break code semantics) */
    public /* synthetic */ h(long j5, Object obj, Serializable serializable, int i6) {
        super(1);
        this.f18741h = i6;
        this.f18742i = j5;
        this.j = obj;
        this.f18743k = serializable;
    }

    public final Object invoke(Object obj) {
        Serializable serializable = this.f18743k;
        Object obj2 = this.j;
        long j5 = this.f18742i;
        switch (this.f18741h) {
            case 0:
                j jVar = (j) obj;
                k.f(jVar, "it");
                if (jVar.f18754b < j5) {
                    ((i) obj2).a(jVar.f18753a);
                    return Boolean.TRUE;
                }
                t tVar = (t) serializable;
                if (tVar.f20330a == null) {
                    tVar.f20330a = jVar.f18755c;
                }
                return Boolean.FALSE;
            default:
                io.sentry.android.replay.capture.k kVar = (io.sentry.android.replay.capture.k) obj;
                k.f(kVar, "it");
                o2 o2Var = kVar.f18711a;
                if (o2Var.f19061u.getTime() >= j5) {
                    return Boolean.FALSE;
                }
                io.sentry.android.replay.capture.h hVar = (io.sentry.android.replay.capture.h) obj2;
                hVar.m(hVar.k() - 1);
                File file = o2Var.f19056p;
                m2 m2Var = hVar.f18706r;
                if (file != null) {
                    try {
                        if (!file.delete()) {
                            m2Var.getLogger().h(S1.ERROR, "Failed to delete replay segment: %s", file.getAbsolutePath());
                        }
                    } catch (Throwable th) {
                        m2Var.getLogger().m(S1.ERROR, th, "Failed to delete replay segment: %s", file.getAbsolutePath());
                    }
                }
                ((q) serializable).f20327a = true;
                return Boolean.TRUE;
        }
    }
}
