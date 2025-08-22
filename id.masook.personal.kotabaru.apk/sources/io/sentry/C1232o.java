package io.sentry;

import java.util.Iterator;
import java.util.List;
import java.util.TimerTask;

/* renamed from: io.sentry.o  reason: case insensitive filesystem */
public final class C1232o extends TimerTask {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ int f19054a;

    /* renamed from: b  reason: collision with root package name */
    public final /* synthetic */ C1235p f19055b;

    public /* synthetic */ C1232o(C1235p pVar, int i6) {
        this.f19054a = i6;
        this.f19055b = pVar;
    }

    /* JADX WARNING: type inference failed for: r0v5, types: [io.sentry.X0, java.lang.Object] */
    public final void run() {
        switch (this.f19054a) {
            case 0:
                Iterator it = this.f19055b.f19069d.iterator();
                while (it.hasNext()) {
                    ((U) it.next()).b();
                }
                return;
            default:
                long currentTimeMillis = System.currentTimeMillis();
                C1235p pVar = this.f19055b;
                if (currentTimeMillis - pVar.f19074i > 10) {
                    pVar.f19074i = currentTimeMillis;
                    ? obj = new Object();
                    obj.f18181a = null;
                    obj.f18182b = null;
                    Iterator it2 = pVar.f19069d.iterator();
                    while (it2.hasNext()) {
                        ((U) it2.next()).a(obj);
                    }
                    for (List add : pVar.f19068c.values()) {
                        add.add(obj);
                    }
                    return;
                }
                return;
        }
    }
}
