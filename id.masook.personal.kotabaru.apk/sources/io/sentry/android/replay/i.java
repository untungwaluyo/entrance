package io.sentry.android.replay;

import H7.j;
import com.google.android.material.datepicker.C0648c;
import io.sentry.C1245q;
import io.sentry.S1;
import io.sentry.m2;
import io.sentry.protocol.t;
import io.sentry.util.a;
import java.io.Closeable;
import java.io.File;
import java.util.ArrayList;
import java.util.LinkedHashMap;
import java.util.concurrent.atomic.AtomicBoolean;
import java.util.concurrent.locks.ReentrantLock;
import kotlin.jvm.internal.k;

public final class i implements Closeable {

    /* renamed from: a  reason: collision with root package name */
    public final m2 f18744a;

    /* renamed from: b  reason: collision with root package name */
    public final t f18745b;

    /* renamed from: c  reason: collision with root package name */
    public final AtomicBoolean f18746c = new AtomicBoolean(false);

    /* renamed from: d  reason: collision with root package name */
    public final a f18747d = new ReentrantLock();

    /* renamed from: e  reason: collision with root package name */
    public final a f18748e = new ReentrantLock();

    /* renamed from: f  reason: collision with root package name */
    public C0648c f18749f;

    /* renamed from: g  reason: collision with root package name */
    public final j f18750g = new j(new f(this, 1));

    /* renamed from: h  reason: collision with root package name */
    public final ArrayList f18751h = new ArrayList();

    /* renamed from: i  reason: collision with root package name */
    public final LinkedHashMap f18752i = new LinkedHashMap();
    public final j j = new j(new f(this, 0));

    /* JADX WARNING: type inference failed for: r2v2, types: [java.util.concurrent.locks.ReentrantLock, io.sentry.util.a] */
    /* JADX WARNING: type inference failed for: r2v3, types: [java.util.concurrent.locks.ReentrantLock, io.sentry.util.a] */
    public i(m2 m2Var, t tVar) {
        k.f(m2Var, "options");
        k.f(tVar, "replayId");
        this.f18744a = m2Var;
        this.f18745b = tVar;
    }

    public final void a(File file) {
        m2 m2Var = this.f18744a;
        try {
            if (!file.delete()) {
                m2Var.getLogger().h(S1.ERROR, "Failed to delete replay frame: %s", file.getAbsolutePath());
            }
        } catch (Throwable th) {
            m2Var.getLogger().m(S1.ERROR, th, "Failed to delete replay frame: %s", file.getAbsolutePath());
        }
    }

    public final File b() {
        return (File) this.f18750g.getValue();
    }

    /* JADX WARNING: Code restructure failed: missing block: B:35:0x0095, code lost:
        r12 = move-exception;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:37:?, code lost:
        w.C1807a.d(r5, r11);
     */
    /* JADX WARNING: Code restructure failed: missing block: B:38:0x0099, code lost:
        throw r12;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:52:0x00da, code lost:
        r12 = move-exception;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:54:?, code lost:
        w.C1807a.d(r2, r11);
     */
    /* JADX WARNING: Code restructure failed: missing block: B:55:0x00de, code lost:
        throw r12;
     */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final void c(java.lang.String r11, java.lang.String r12) {
        /*
            r10 = this;
            H7.j r0 = r10.j
            io.sentry.util.a r1 = r10.f18748e
            io.sentry.q r1 = r1.a()
            java.util.concurrent.atomic.AtomicBoolean r2 = r10.f18746c     // Catch:{ all -> 0x0025 }
            boolean r2 = r2.get()     // Catch:{ all -> 0x0025 }
            r3 = 0
            if (r2 == 0) goto L_0x0015
            android.support.v4.media.session.i.i(r1, r3)
            return
        L_0x0015:
            java.lang.Object r2 = r0.getValue()     // Catch:{ all -> 0x0025 }
            java.io.File r2 = (java.io.File) r2     // Catch:{ all -> 0x0025 }
            r4 = 1
            if (r2 == 0) goto L_0x0028
            boolean r2 = r2.exists()     // Catch:{ all -> 0x0025 }
            if (r2 != r4) goto L_0x0028
            goto L_0x0033
        L_0x0025:
            r11 = move-exception
            goto L_0x00e3
        L_0x0028:
            java.lang.Object r2 = r0.getValue()     // Catch:{ all -> 0x0025 }
            java.io.File r2 = (java.io.File) r2     // Catch:{ all -> 0x0025 }
            if (r2 == 0) goto L_0x0033
            r2.createNewFile()     // Catch:{ all -> 0x0025 }
        L_0x0033:
            java.util.LinkedHashMap r2 = r10.f18752i
            boolean r5 = r2.isEmpty()     // Catch:{ all -> 0x0025 }
            if (r5 == 0) goto L_0x009a
            java.lang.Object r5 = r0.getValue()     // Catch:{ all -> 0x0025 }
            java.io.File r5 = (java.io.File) r5     // Catch:{ all -> 0x0025 }
            if (r5 == 0) goto L_0x009a
            java.nio.charset.Charset r6 = d8.C0857a.f15772a     // Catch:{ all -> 0x0025 }
            java.io.InputStreamReader r7 = new java.io.InputStreamReader     // Catch:{ all -> 0x0025 }
            java.io.FileInputStream r8 = new java.io.FileInputStream     // Catch:{ all -> 0x0025 }
            r8.<init>(r5)     // Catch:{ all -> 0x0025 }
            r7.<init>(r8, r6)     // Catch:{ all -> 0x0025 }
            java.io.BufferedReader r5 = new java.io.BufferedReader     // Catch:{ all -> 0x0025 }
            r6 = 8192(0x2000, float:1.14794E-41)
            r5.<init>(r7, r6)     // Catch:{ all -> 0x0025 }
            I7.l r6 = new I7.l     // Catch:{ all -> 0x008e }
            r7 = 2
            r6.<init>(r5, r7)     // Catch:{ all -> 0x008e }
            c8.f r6 = c8.h.q(r6)     // Catch:{ all -> 0x008e }
            c8.a r6 = (c8.C0464a) r6     // Catch:{ all -> 0x008e }
            java.util.Iterator r6 = r6.iterator()     // Catch:{ all -> 0x008e }
        L_0x0066:
            boolean r7 = r6.hasNext()     // Catch:{ all -> 0x008e }
            if (r7 == 0) goto L_0x0090
            java.lang.Object r7 = r6.next()     // Catch:{ all -> 0x008e }
            java.lang.String r7 = (java.lang.String) r7     // Catch:{ all -> 0x008e }
            java.lang.String r8 = "="
            java.lang.String[] r8 = new java.lang.String[]{r8}     // Catch:{ all -> 0x008e }
            r9 = 2
            java.util.List r7 = d8.l.X(r7, r8, r9)     // Catch:{ all -> 0x008e }
            r8 = 0
            java.lang.Object r8 = r7.get(r8)     // Catch:{ all -> 0x008e }
            java.lang.String r8 = (java.lang.String) r8     // Catch:{ all -> 0x008e }
            java.lang.Object r7 = r7.get(r4)     // Catch:{ all -> 0x008e }
            java.lang.String r7 = (java.lang.String) r7     // Catch:{ all -> 0x008e }
            r2.put(r8, r7)     // Catch:{ all -> 0x008e }
            goto L_0x0066
        L_0x008e:
            r11 = move-exception
            goto L_0x0094
        L_0x0090:
            w.C1807a.d(r5, r3)     // Catch:{ all -> 0x0025 }
            goto L_0x009a
        L_0x0094:
            throw r11     // Catch:{ all -> 0x0095 }
        L_0x0095:
            r12 = move-exception
            w.C1807a.d(r5, r11)     // Catch:{ all -> 0x0025 }
            throw r12     // Catch:{ all -> 0x0025 }
        L_0x009a:
            if (r12 != 0) goto L_0x00a0
            r2.remove(r11)     // Catch:{ all -> 0x0025 }
            goto L_0x00a3
        L_0x00a0:
            r2.put(r11, r12)     // Catch:{ all -> 0x0025 }
        L_0x00a3:
            java.lang.Object r11 = r0.getValue()     // Catch:{ all -> 0x0025 }
            java.io.File r11 = (java.io.File) r11     // Catch:{ all -> 0x0025 }
            if (r11 == 0) goto L_0x00df
            java.util.Set r4 = r2.entrySet()     // Catch:{ all -> 0x0025 }
            java.lang.String r12 = "ongoingSegment.entries"
            kotlin.jvm.internal.k.e(r4, r12)     // Catch:{ all -> 0x0025 }
            java.lang.String r5 = "\n"
            io.sentry.android.replay.g r8 = io.sentry.android.replay.g.f18733h     // Catch:{ all -> 0x0025 }
            r9 = 30
            r6 = 0
            r7 = 0
            java.lang.String r12 = I7.n.b0(r4, r5, r6, r7, r8, r9)     // Catch:{ all -> 0x0025 }
            java.nio.charset.Charset r0 = d8.C0857a.f15772a     // Catch:{ all -> 0x0025 }
            java.lang.String r2 = "text"
            kotlin.jvm.internal.k.f(r12, r2)     // Catch:{ all -> 0x0025 }
            java.lang.String r2 = "charset"
            kotlin.jvm.internal.k.f(r0, r2)     // Catch:{ all -> 0x0025 }
            java.io.FileOutputStream r2 = new java.io.FileOutputStream     // Catch:{ all -> 0x0025 }
            r2.<init>(r11)     // Catch:{ all -> 0x0025 }
            B8.g.z(r2, r12, r0)     // Catch:{ all -> 0x00d8 }
            w.C1807a.d(r2, r3)     // Catch:{ all -> 0x0025 }
            goto L_0x00df
        L_0x00d8:
            r11 = move-exception
            throw r11     // Catch:{ all -> 0x00da }
        L_0x00da:
            r12 = move-exception
            w.C1807a.d(r2, r11)     // Catch:{ all -> 0x0025 }
            throw r12     // Catch:{ all -> 0x0025 }
        L_0x00df:
            android.support.v4.media.session.i.i(r1, r3)
            return
        L_0x00e3:
            throw r11     // Catch:{ all -> 0x00e4 }
        L_0x00e4:
            r12 = move-exception
            android.support.v4.media.session.i.i(r1, r11)
            throw r12
        */
        throw new UnsupportedOperationException("Method not decompiled: io.sentry.android.replay.i.c(java.lang.String, java.lang.String):void");
    }

    public final void close() {
        C1245q a3 = this.f18747d.a();
        try {
            C0648c cVar = this.f18749f;
            if (cVar != null) {
                cVar.c();
            }
            this.f18749f = null;
            android.support.v4.media.session.i.i(a3, (Throwable) null);
            this.f18746c.set(true);
        } catch (Throwable th) {
            android.support.v4.media.session.i.i(a3, th);
            throw th;
        }
    }
}
