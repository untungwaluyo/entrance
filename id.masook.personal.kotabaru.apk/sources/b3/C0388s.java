package b3;

import A1.c;
import I2.D;
import android.os.Bundle;
import android.text.TextUtils;
import java.io.Serializable;
import java.util.Iterator;
import java.util.concurrent.CopyOnWriteArrayList;
import java.util.concurrent.LinkedBlockingDeque;
import java.util.concurrent.TimeUnit;
import kotlin.jvm.internal.k;
import r8.C1683e;
import t8.C1745c;
import u8.e;
import u8.i;
import u8.j;
import u8.p;
import u8.t;
import u8.u;
import u8.v;

/* renamed from: b3.s  reason: case insensitive filesystem */
public final class C0388s implements i {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ int f8720a = 0;

    /* renamed from: b  reason: collision with root package name */
    public final long f8721b;

    /* renamed from: c  reason: collision with root package name */
    public long f8722c;

    /* renamed from: d  reason: collision with root package name */
    public final Object f8723d;

    /* renamed from: e  reason: collision with root package name */
    public final Object f8724e;

    /* renamed from: f  reason: collision with root package name */
    public final Serializable f8725f;

    /* renamed from: g  reason: collision with root package name */
    public final Iterable f8726g;

    public C0388s(C0389s0 s0Var, String str, String str2, String str3, long j, long j5, Bundle bundle) {
        C0395v vVar;
        D.d(str2);
        D.d(str3);
        this.f8723d = str2;
        this.f8724e = str3;
        this.f8725f = true == TextUtils.isEmpty(str) ? null : str;
        this.f8721b = j;
        this.f8722c = j5;
        if (j5 != 0 && j5 > j) {
            Y y8 = s0Var.f8737f;
            C0389s0.l(y8);
            y8.j.b(Y.u(str2), "Event created with reverse previous/current timestamps. appId");
        }
        if (bundle == null || bundle.isEmpty()) {
            vVar = new C0395v(new Bundle());
        } else {
            Bundle bundle2 = new Bundle(bundle);
            Iterator<String> it = bundle2.keySet().iterator();
            while (it.hasNext()) {
                String next = it.next();
                if (next == null) {
                    Y y9 = s0Var.f8737f;
                    C0389s0.l(y9);
                    y9.f8421g.a("Param name can't be null");
                    it.remove();
                } else {
                    P1 p12 = s0Var.f8740i;
                    C0389s0.j(p12);
                    Object t2 = p12.t(bundle2.get(next), next);
                    if (t2 == null) {
                        Y y10 = s0Var.f8737f;
                        C0389s0.l(y10);
                        y10.j.b(s0Var.j.b(next), "Param value can't be null");
                        it.remove();
                    } else {
                        P1 p13 = s0Var.f8740i;
                        C0389s0.j(p13);
                        p13.B(bundle2, next, t2);
                    }
                }
            }
            vVar = new C0395v(bundle2);
        }
        this.f8726g = vVar;
    }

    public void a() {
        CopyOnWriteArrayList copyOnWriteArrayList = (CopyOnWriteArrayList) this.f8725f;
        Iterator it = copyOnWriteArrayList.iterator();
        k.e(it, "iterator(...)");
        while (it.hasNext()) {
            u uVar = (u) it.next();
            uVar.cancel();
            u retry = uVar.retry();
            if (retry != null) {
                ((v) this.f8723d).f().addLast(retry);
            }
        }
        copyOnWriteArrayList.clear();
    }

    public t b() {
        u uVar;
        v vVar = (v) this.f8723d;
        if (vVar.j((p) null)) {
            try {
                uVar = vVar.g();
            } catch (Throwable th) {
                uVar = new j(th);
            }
            if (uVar.d()) {
                return new t(uVar, (e) null, (Throwable) null, 6);
            }
            if (uVar instanceof j) {
                return ((j) uVar).f23539a;
            }
            ((CopyOnWriteArrayList) this.f8725f).add(uVar);
            ((C1745c) this.f8724e).d().d(new u8.k(C1683e.f22888b + " connect " + vVar.i().f22518h.i(), uVar, this), 0);
        }
        return null;
    }

    /* JADX WARNING: Removed duplicated region for block: B:22:0x004b A[Catch:{ all -> 0x006a }] */
    /* JADX WARNING: Removed duplicated region for block: B:30:0x0069 A[Catch:{ all -> 0x006a }] */
    /* JADX WARNING: Removed duplicated region for block: B:37:0x0078 A[Catch:{ all -> 0x006a }] */
    /* JADX WARNING: Removed duplicated region for block: B:38:0x007a A[Catch:{ all -> 0x006a }] */
    /* JADX WARNING: Removed duplicated region for block: B:40:0x007d A[Catch:{ all -> 0x006a }] */
    /* JADX WARNING: Removed duplicated region for block: B:55:0x00a3 A[Catch:{ all -> 0x006a }] */
    /* JADX WARNING: Removed duplicated region for block: B:63:0x00b6 A[Catch:{ all -> 0x006a }] */
    /* JADX WARNING: Removed duplicated region for block: B:74:0x0002 A[SYNTHETIC] */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public u8.p c() {
        /*
            r11 = this;
            r0 = 0
            r1 = r0
        L_0x0002:
            java.io.Serializable r2 = r11.f8725f
            java.util.concurrent.CopyOnWriteArrayList r2 = (java.util.concurrent.CopyOnWriteArrayList) r2
            boolean r3 = r2.isEmpty()     // Catch:{ all -> 0x006a }
            java.lang.Object r4 = r11.f8723d
            u8.v r4 = (u8.v) r4
            if (r3 == 0) goto L_0x001e
            boolean r3 = r4.j(r0)     // Catch:{ all -> 0x006a }
            if (r3 == 0) goto L_0x0017
            goto L_0x001e
        L_0x0017:
            r11.a()
            kotlin.jvm.internal.k.c(r1)
            throw r1
        L_0x001e:
            boolean r3 = r4.u()     // Catch:{ all -> 0x006a }
            if (r3 != 0) goto L_0x00bf
            java.lang.Object r3 = r11.f8724e     // Catch:{ all -> 0x006a }
            t8.c r3 = (t8.C1745c) r3     // Catch:{ all -> 0x006a }
            i.w r3 = r3.f23374a     // Catch:{ all -> 0x006a }
            long r5 = java.lang.System.nanoTime()     // Catch:{ all -> 0x006a }
            long r7 = r11.f8722c     // Catch:{ all -> 0x006a }
            long r7 = r7 - r5
            boolean r3 = r2.isEmpty()     // Catch:{ all -> 0x006a }
            if (r3 != 0) goto L_0x0040
            r9 = 0
            int r3 = (r7 > r9 ? 1 : (r7 == r9 ? 0 : -1))
            if (r3 > 0) goto L_0x003e
            goto L_0x0040
        L_0x003e:
            r3 = r0
            goto L_0x0049
        L_0x0040:
            u8.t r3 = r11.b()     // Catch:{ all -> 0x006a }
            long r7 = r11.f8721b     // Catch:{ all -> 0x006a }
            long r5 = r5 + r7
            r11.f8722c = r5     // Catch:{ all -> 0x006a }
        L_0x0049:
            if (r3 != 0) goto L_0x006c
            java.util.concurrent.TimeUnit r3 = java.util.concurrent.TimeUnit.NANOSECONDS     // Catch:{ all -> 0x006a }
            boolean r5 = r2.isEmpty()     // Catch:{ all -> 0x006a }
            if (r5 == 0) goto L_0x0055
        L_0x0053:
            r3 = r0
            goto L_0x0067
        L_0x0055:
            java.lang.Iterable r5 = r11.f8726g     // Catch:{ all -> 0x006a }
            java.util.concurrent.LinkedBlockingDeque r5 = (java.util.concurrent.LinkedBlockingDeque) r5     // Catch:{ all -> 0x006a }
            java.lang.Object r3 = r5.poll(r7, r3)     // Catch:{ all -> 0x006a }
            u8.t r3 = (u8.t) r3     // Catch:{ all -> 0x006a }
            if (r3 != 0) goto L_0x0062
            goto L_0x0053
        L_0x0062:
            u8.u r5 = r3.f23600a     // Catch:{ all -> 0x006a }
            r2.remove(r5)     // Catch:{ all -> 0x006a }
        L_0x0067:
            if (r3 != 0) goto L_0x006c
            goto L_0x0002
        L_0x006a:
            r0 = move-exception
            goto L_0x00c7
        L_0x006c:
            u8.u r2 = r3.f23600a     // Catch:{ all -> 0x006a }
            u8.u r5 = r3.f23601b     // Catch:{ all -> 0x006a }
            r6 = 0
            r7 = 1
            if (r5 != 0) goto L_0x007a
            java.lang.Throwable r5 = r3.f23602c     // Catch:{ all -> 0x006a }
            if (r5 != 0) goto L_0x007a
            r5 = 1
            goto L_0x007b
        L_0x007a:
            r5 = 0
        L_0x007b:
            if (r5 == 0) goto L_0x009f
            r11.a()     // Catch:{ all -> 0x006a }
            boolean r5 = r2.d()     // Catch:{ all -> 0x006a }
            if (r5 != 0) goto L_0x008a
            u8.t r3 = r2.b()     // Catch:{ all -> 0x006a }
        L_0x008a:
            u8.u r2 = r3.f23601b     // Catch:{ all -> 0x006a }
            if (r2 != 0) goto L_0x0093
            java.lang.Throwable r2 = r3.f23602c     // Catch:{ all -> 0x006a }
            if (r2 != 0) goto L_0x0093
            r6 = 1
        L_0x0093:
            if (r6 == 0) goto L_0x009f
            u8.u r0 = r3.f23600a     // Catch:{ all -> 0x006a }
            u8.p r0 = r0.c()     // Catch:{ all -> 0x006a }
            r11.a()
            return r0
        L_0x009f:
            java.lang.Throwable r2 = r3.f23602c     // Catch:{ all -> 0x006a }
            if (r2 == 0) goto L_0x00b2
            boolean r5 = r2 instanceof java.io.IOException     // Catch:{ all -> 0x006a }
            if (r5 == 0) goto L_0x00b1
            if (r1 != 0) goto L_0x00ad
            java.io.IOException r2 = (java.io.IOException) r2     // Catch:{ all -> 0x006a }
            r1 = r2
            goto L_0x00b2
        L_0x00ad:
            android.support.v4.media.session.i.a(r1, r2)     // Catch:{ all -> 0x006a }
            goto L_0x00b2
        L_0x00b1:
            throw r2     // Catch:{ all -> 0x006a }
        L_0x00b2:
            u8.u r2 = r3.f23601b     // Catch:{ all -> 0x006a }
            if (r2 == 0) goto L_0x0002
            I7.j r3 = r4.f()     // Catch:{ all -> 0x006a }
            r3.addFirst(r2)     // Catch:{ all -> 0x006a }
            goto L_0x0002
        L_0x00bf:
            java.io.IOException r0 = new java.io.IOException     // Catch:{ all -> 0x006a }
            java.lang.String r1 = "Canceled"
            r0.<init>(r1)     // Catch:{ all -> 0x006a }
            throw r0     // Catch:{ all -> 0x006a }
        L_0x00c7:
            r11.a()
            throw r0
        */
        throw new UnsupportedOperationException("Method not decompiled: b3.C0388s.c():u8.p");
    }

    public v d() {
        return (v) this.f8723d;
    }

    public C0388s e(C0389s0 s0Var, long j) {
        return new C0388s(s0Var, (String) this.f8725f, (String) this.f8723d, (String) this.f8724e, this.f8721b, j, (C0395v) this.f8726g);
    }

    public String toString() {
        switch (this.f8720a) {
            case 0:
                String vVar = ((C0395v) this.f8726g).toString();
                String str = (String) this.f8723d;
                int length = String.valueOf(str).length();
                String str2 = (String) this.f8724e;
                StringBuilder sb = new StringBuilder(length + 22 + String.valueOf(str2).length() + 10 + vVar.length() + 1);
                c.p(sb, "Event{appId='", str, "', name='", str2);
                sb.append("', params=");
                sb.append(vVar);
                sb.append("}");
                return sb.toString();
            default:
                return super.toString();
        }
    }

    public C0388s(C0389s0 s0Var, String str, String str2, String str3, long j, long j5, C0395v vVar) {
        D.d(str2);
        D.d(str3);
        D.g(vVar);
        this.f8723d = str2;
        this.f8724e = str3;
        this.f8725f = true == TextUtils.isEmpty(str) ? null : str;
        this.f8721b = j;
        this.f8722c = j5;
        if (j5 != 0 && j5 > j) {
            Y y8 = s0Var.f8737f;
            C0389s0.l(y8);
            y8.j.c(Y.u(str2), Y.u(str3), "Event created with reverse previous/current timestamps. appId, name");
        }
        this.f8726g = vVar;
    }

    public C0388s(v vVar, C1745c cVar) {
        k.f(cVar, "taskRunner");
        this.f8723d = vVar;
        this.f8724e = cVar;
        this.f8721b = TimeUnit.MILLISECONDS.toNanos(250);
        this.f8722c = Long.MIN_VALUE;
        this.f8725f = new CopyOnWriteArrayList();
        this.f8726g = new LinkedBlockingDeque();
    }
}
