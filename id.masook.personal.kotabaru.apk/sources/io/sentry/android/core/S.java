package io.sentry.android.core;

import I2.C0075g;
import W6.c;
import io.sentry.C1158a1;
import io.sentry.C1226m;
import io.sentry.C1245q;
import io.sentry.C1255t1;
import io.sentry.K;
import io.sentry.M;
import io.sentry.S1;
import io.sentry.X;
import io.sentry.Z0;
import io.sentry.m2;
import io.sentry.transport.o;
import java.util.ArrayList;
import java.util.Iterator;

public final /* synthetic */ class S implements Runnable {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ int f18331a;

    /* renamed from: b  reason: collision with root package name */
    public final /* synthetic */ Object f18332b;

    /* renamed from: c  reason: collision with root package name */
    public final /* synthetic */ Object f18333c;

    /* renamed from: d  reason: collision with root package name */
    public final /* synthetic */ Object f18334d;

    public /* synthetic */ S(Object obj, Object obj2, Object obj3, int i6) {
        this.f18331a = i6;
        this.f18332b = obj;
        this.f18333c = obj2;
        this.f18334d = obj3;
    }

    public final void run() {
        switch (this.f18331a) {
            case 0:
                SentryAndroidOptions sentryAndroidOptions = (SentryAndroidOptions) this.f18333c;
                SendCachedEnvelopeIntegration sendCachedEnvelopeIntegration = (SendCachedEnvelopeIntegration) this.f18332b;
                sendCachedEnvelopeIntegration.getClass();
                try {
                    if (sendCachedEnvelopeIntegration.f18346i.get()) {
                        sentryAndroidOptions.getLogger().h(S1.INFO, "SendCachedEnvelopeIntegration, not trying to send after closing.", new Object[0]);
                        return;
                    }
                    boolean andSet = sendCachedEnvelopeIntegration.f18345h.getAndSet(true);
                    C1255t1 t1Var = (C1255t1) this.f18334d;
                    if (!andSet) {
                        M connectionStatusProvider = sentryAndroidOptions.getConnectionStatusProvider();
                        sendCachedEnvelopeIntegration.f18341d = connectionStatusProvider;
                        connectionStatusProvider.b(sendCachedEnvelopeIntegration);
                        sendCachedEnvelopeIntegration.f18344g = sendCachedEnvelopeIntegration.f18338a.b(t1Var, sentryAndroidOptions);
                    }
                    M m4 = sendCachedEnvelopeIntegration.f18341d;
                    if (m4 == null || m4.a() != K.DISCONNECTED) {
                        o A9 = t1Var.A();
                        if (A9 == null || !A9.b(C1226m.All)) {
                            c cVar = sendCachedEnvelopeIntegration.f18344g;
                            if (cVar == null) {
                                sentryAndroidOptions.getLogger().h(S1.ERROR, "SendCachedEnvelopeIntegration factory is null.", new Object[0]);
                                return;
                            } else {
                                cVar.a();
                                return;
                            }
                        } else {
                            sentryAndroidOptions.getLogger().h(S1.INFO, "SendCachedEnvelopeIntegration, rate limiting active.", new Object[0]);
                            return;
                        }
                    } else {
                        sentryAndroidOptions.getLogger().h(S1.INFO, "SendCachedEnvelopeIntegration, no connection.", new Object[0]);
                        return;
                    }
                } catch (Throwable th) {
                    sentryAndroidOptions.getLogger().q(S1.ERROR, "Failed trying to send cached events.", th);
                    return;
                }
            case 1:
                Runnable runnable = (Runnable) this.f18333c;
                C0075g gVar = (C0075g) this.f18332b;
                gVar.getClass();
                try {
                    runnable.run();
                    return;
                } catch (Throwable unused) {
                    String str = (String) this.f18334d;
                    if (str != null) {
                        ((SentryAndroidOptions) gVar.f2500b).getLogger().h(S1.WARNING, "Failed to execute ".concat(str), new Object[0]);
                        return;
                    }
                    return;
                }
            case 2:
                m2 m2Var = (m2) this.f18333c;
                C1167h hVar = (C1167h) this.f18332b;
                if (!hVar.f18444p.get()) {
                    ArrayList arrayList = hVar.f18441m;
                    ArrayList arrayList2 = new ArrayList(arrayList.size());
                    C1245q a3 = hVar.f18451w.a();
                    try {
                        Iterator it = arrayList.iterator();
                        while (it.hasNext()) {
                            Z0 z0 = (Z0) it.next();
                            arrayList2.add(new C1158a1(z0.f18188a, z0.f18189b, z0.f18191d, z0.f18190c, Double.valueOf(z0.f18192e), m2Var));
                        }
                        arrayList.clear();
                        a3.close();
                        Iterator it2 = arrayList2.iterator();
                        while (it2.hasNext()) {
                            ((X) this.f18334d).F((C1158a1) it2.next());
                        }
                        return;
                    } catch (Throwable th2) {
                        th.addSuppressed(th2);
                        break;
                    }
                } else {
                    return;
                }
            default:
                m2 m2Var2 = (m2) this.f18333c;
                String str2 = (String) this.f18334d;
                EnvelopeFileObserverIntegration envelopeFileObserverIntegration = (EnvelopeFileObserverIntegration) this.f18332b;
                C1245q a7 = envelopeFileObserverIntegration.f18274d.a();
                try {
                    if (!envelopeFileObserverIntegration.f18273c) {
                        envelopeFileObserverIntegration.c(m2Var2, str2);
                    }
                    a7.close();
                    return;
                } catch (Throwable th3) {
                    th.addSuppressed(th3);
                    break;
                }
        }
        throw th;
        throw th;
    }
}
