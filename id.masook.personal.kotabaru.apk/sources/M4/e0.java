package M4;

import L7.d;
import L7.i;
import V3.g;
import android.os.Bundle;
import android.os.DeadObjectException;
import android.os.Handler;
import android.os.Looper;
import android.os.Message;
import android.os.Messenger;
import f8.C0965v;
import f8.C0966w;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.Objects;
import kotlin.jvm.internal.k;

public final class e0 extends Handler {

    /* renamed from: a  reason: collision with root package name */
    public boolean f4047a;

    /* renamed from: b  reason: collision with root package name */
    public long f4048b;

    /* renamed from: c  reason: collision with root package name */
    public final ArrayList f4049c = new ArrayList();

    public e0(Looper looper) {
        super(looper);
    }

    public final void a() {
        Class<C0136s> cls = C0136s.class;
        Q q5 = (Q) ((C0127i) ((C0136s) g.c().b(cls))).f4081k.get();
        N n5 = ((W) ((C0127i) ((C0136s) g.c().b(cls))).f4083m.get()).f4001e;
        if (n5 != null) {
            U u9 = (U) q5;
            u9.getClass();
            C0966w.q(C0966w.b(u9.f3990e), (i) null, (C0965v) null, new S(u9, n5, (d) null), 3);
            Iterator it = new ArrayList(this.f4049c).iterator();
            while (it.hasNext()) {
                Messenger messenger = (Messenger) it.next();
                k.e(messenger, "it");
                b(messenger);
            }
            return;
        }
        k.m("currentSession");
        throw null;
    }

    public final void b(Messenger messenger) {
        try {
            String str = null;
            Class<C0136s> cls = C0136s.class;
            if (this.f4047a) {
                N n5 = ((W) ((C0127i) ((C0136s) g.c().b(cls))).f4083m.get()).f4001e;
                if (n5 != null) {
                    d(messenger, n5.f3964a);
                } else {
                    k.m("currentSession");
                    throw null;
                }
            } else {
                C0139v vVar = (C0139v) ((L) ((C0127i) ((C0136s) g.c().b(cls))).j.get()).f3959c.get();
                if (vVar != null) {
                    str = vVar.f4113a;
                }
                if (str != null) {
                    d(messenger, str);
                }
            }
        } catch (IllegalStateException unused) {
        }
    }

    public final void c() {
        String a3;
        Class<C0136s> cls = C0136s.class;
        try {
            W w7 = (W) ((C0127i) ((C0136s) g.c().b(cls))).f4083m.get();
            int i6 = w7.f4000d + 1;
            w7.f4000d = i6;
            if (i6 == 0) {
                a3 = w7.f3999c;
            } else {
                a3 = w7.a();
            }
            String str = a3;
            int i9 = w7.f4000d;
            w7.f3997a.getClass();
            w7.f4001e = new N(str, w7.f3999c, i9, 1000 * System.currentTimeMillis());
            a();
            L l5 = (L) ((C0127i) ((C0136s) g.c().b(cls))).j.get();
            N n5 = ((W) ((C0127i) ((C0136s) g.c().b(cls))).f4083m.get()).f4001e;
            if (n5 != null) {
                String str2 = n5.f3964a;
                l5.getClass();
                k.f(str2, "sessionId");
                C0966w.q(C0966w.b(l5.f3957a), (i) null, (C0965v) null, new K(l5, str2, (d) null), 3);
                return;
            }
            k.m("currentSession");
            throw null;
        } catch (IllegalStateException unused) {
        }
    }

    public final void d(Messenger messenger, String str) {
        try {
            Bundle bundle = new Bundle();
            bundle.putString("SessionUpdateExtra", str);
            Message obtain = Message.obtain((Handler) null, 3, 0, 0);
            obtain.setData(bundle);
            messenger.send(obtain);
        } catch (DeadObjectException unused) {
            Objects.toString(messenger);
            this.f4049c.remove(messenger);
        } catch (Exception unused2) {
            Objects.toString(messenger);
        }
    }

    /* JADX WARNING: Code restructure failed: missing block: B:21:0x0090, code lost:
        if (e8.C0879a.c(r7) == false) goto L_0x00b4;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:27:0x00a7, code lost:
        if (e8.C0879a.c(r7) == false) goto L_0x00b4;
     */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final void handleMessage(android.os.Message r10) {
        /*
            r9 = this;
            java.lang.String r0 = "msg"
            kotlin.jvm.internal.k.f(r10, r0)
            long r0 = r9.f4048b
            long r2 = r10.getWhen()
            int r4 = (r0 > r2 ? 1 : (r0 == r2 ? 0 : -1))
            if (r4 <= 0) goto L_0x0013
            r10.getWhen()
            return
        L_0x0013:
            int r0 = r10.what
            r1 = 1
            if (r0 == r1) goto L_0x004f
            r1 = 2
            if (r0 == r1) goto L_0x0044
            r1 = 4
            if (r0 == r1) goto L_0x0026
            r10.toString()
            super.handleMessage(r10)
            goto L_0x00d4
        L_0x0026:
            java.util.ArrayList r0 = r9.f4049c
            android.os.Messenger r1 = r10.replyTo
            r0.add(r1)
            android.os.Messenger r1 = r10.replyTo
            java.lang.String r2 = "msg.replyTo"
            kotlin.jvm.internal.k.e(r1, r2)
            r9.b(r1)
            android.os.Messenger r1 = r10.replyTo
            java.util.Objects.toString(r1)
            r10.getWhen()
            r0.size()
            goto L_0x00d4
        L_0x0044:
            r10.getWhen()
            long r0 = r10.getWhen()
            r9.f4048b = r0
            goto L_0x00d4
        L_0x004f:
            r10.getWhen()
            boolean r0 = r9.f4047a
            if (r0 != 0) goto L_0x005d
            r9.f4047a = r1
            r9.c()
            goto L_0x00ce
        L_0x005d:
            long r2 = r10.getWhen()
            long r4 = r9.f4048b
            long r2 = r2 - r4
            V3.g r0 = V3.g.c()
            java.lang.Class<M4.s> r4 = M4.C0136s.class
            java.lang.Object r0 = r0.b(r4)
            M4.s r0 = (M4.C0136s) r0
            M4.i r0 = (M4.C0127i) r0
            G7.a r0 = r0.f4079h
            java.lang.Object r0 = r0.get()
            Q4.j r0 = (Q4.j) r0
            Q4.o r4 = r0.f4800a
            e8.a r4 = r4.c()
            r5 = 0
            if (r4 == 0) goto L_0x0093
            int r7 = e8.C0879a.f15903d
            long r7 = r4.f15904a
            int r4 = (r7 > r5 ? 1 : (r7 == r5 ? 0 : -1))
            if (r4 <= 0) goto L_0x0093
            boolean r4 = e8.C0879a.c(r7)
            if (r4 != 0) goto L_0x0093
            goto L_0x00b4
        L_0x0093:
            Q4.o r0 = r0.f4801b
            e8.a r0 = r0.c()
            if (r0 == 0) goto L_0x00aa
            int r4 = e8.C0879a.f15903d
            long r7 = r0.f15904a
            int r0 = (r7 > r5 ? 1 : (r7 == r5 ? 0 : -1))
            if (r0 <= 0) goto L_0x00aa
            boolean r0 = e8.C0879a.c(r7)
            if (r0 != 0) goto L_0x00aa
            goto L_0x00b4
        L_0x00aa:
            int r0 = e8.C0879a.f15903d
            r0 = 30
            e8.c r4 = e8.C0881c.MINUTES
            long r7 = O2.a.m(r0, r4)
        L_0x00b4:
            int r0 = (int) r7
            r0 = r0 & r1
            if (r0 != r1) goto L_0x00c1
            boolean r0 = e8.C0879a.c(r7)
            if (r0 != 0) goto L_0x00c1
            long r0 = r7 >> r1
            goto L_0x00c7
        L_0x00c1:
            e8.c r0 = e8.C0881c.MILLISECONDS
            long r0 = e8.C0879a.d(r7, r0)
        L_0x00c7:
            int r4 = (r2 > r0 ? 1 : (r2 == r0 ? 0 : -1))
            if (r4 <= 0) goto L_0x00ce
            r9.c()
        L_0x00ce:
            long r0 = r10.getWhen()
            r9.f4048b = r0
        L_0x00d4:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: M4.e0.handleMessage(android.os.Message):void");
    }
}
