package c1;

import B8.g;
import V7.a;
import android.os.Trace;
import android.view.View;
import androidx.lifecycle.F;
import io.sentry.ILogger;
import io.sentry.S1;
import io.sentry.android.core.ViewHierarchyEventProcessor;
import io.sentry.protocol.G;
import java.util.ArrayList;
import java.util.List;
import java.util.concurrent.CountDownLatch;
import java.util.concurrent.atomic.AtomicReference;
import kotlin.jvm.internal.k;
import y.C1857i;

public final /* synthetic */ class D implements Runnable {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ int f8957a;

    /* renamed from: b  reason: collision with root package name */
    public final /* synthetic */ Object f8958b;

    /* renamed from: c  reason: collision with root package name */
    public final /* synthetic */ Object f8959c;

    /* renamed from: d  reason: collision with root package name */
    public final /* synthetic */ Object f8960d;

    /* renamed from: e  reason: collision with root package name */
    public final /* synthetic */ Object f8961e;

    /* renamed from: f  reason: collision with root package name */
    public final /* synthetic */ Object f8962f;

    public /* synthetic */ D(Object obj, Object obj2, Object obj3, Object obj4, Object obj5, int i6) {
        this.f8957a = i6;
        this.f8958b = obj;
        this.f8959c = obj2;
        this.f8960d = obj3;
        this.f8961e = obj4;
        this.f8962f = obj5;
    }

    public final void run() {
        switch (this.f8957a) {
            case 0:
                String str = (String) this.f8959c;
                a aVar = (a) this.f8960d;
                F f9 = (F) this.f8961e;
                C1857i iVar = (C1857i) this.f8962f;
                ((G) this.f8958b).getClass();
                boolean k2 = g.k();
                if (k2) {
                    try {
                        k.f(str, "label");
                        Trace.beginSection(g.y(str));
                    } catch (Throwable th) {
                        if (k2) {
                            Trace.endSection();
                        }
                        throw th;
                    }
                }
                aVar.invoke();
                C0430B b9 = G.f8970e;
                f9.h(b9);
                iVar.a(b9);
                if (k2) {
                    Trace.endSection();
                    return;
                }
                return;
            default:
                AtomicReference atomicReference = (AtomicReference) this.f8958b;
                View view = (View) this.f8959c;
                List list = (List) this.f8960d;
                CountDownLatch countDownLatch = (CountDownLatch) this.f8961e;
                try {
                    ArrayList arrayList = new ArrayList(1);
                    io.sentry.protocol.F f10 = new io.sentry.protocol.F("android_view_system", arrayList);
                    G e9 = ViewHierarchyEventProcessor.e(view);
                    arrayList.add(e9);
                    ViewHierarchyEventProcessor.d(view, e9, list);
                    atomicReference.set(f10);
                    countDownLatch.countDown();
                    return;
                } catch (Throwable th2) {
                    ((ILogger) this.f8962f).q(S1.ERROR, "Failed to process view hierarchy.", th2);
                    return;
                }
        }
    }
}
