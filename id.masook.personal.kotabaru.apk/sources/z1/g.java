package Z1;

import C.c;
import J1.n;
import J1.r;
import J1.v;
import J1.z;
import a2.C0260b;
import a2.C0261c;
import android.content.Context;
import android.graphics.drawable.Drawable;
import android.os.SystemClock;
import android.util.Log;
import b2.C0332a;
import com.bumptech.glide.d;
import com.bumptech.glide.e;
import com.google.android.gms.internal.measurement.C0540e2;
import d2.h;
import d2.m;
import e2.C0867e;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.Objects;
import java.util.concurrent.Executor;

public final class g implements c, C0260b {

    /* renamed from: B  reason: collision with root package name */
    public static final boolean f6609B = Log.isLoggable("GlideRequest", 2);

    /* renamed from: A  reason: collision with root package name */
    public int f6610A;

    /* renamed from: a  reason: collision with root package name */
    public final C0867e f6611a;

    /* renamed from: b  reason: collision with root package name */
    public final Object f6612b;

    /* renamed from: c  reason: collision with root package name */
    public final e f6613c;

    /* renamed from: d  reason: collision with root package name */
    public final Object f6614d;

    /* renamed from: e  reason: collision with root package name */
    public final Context f6615e;

    /* renamed from: f  reason: collision with root package name */
    public final e f6616f;

    /* renamed from: g  reason: collision with root package name */
    public final Object f6617g;

    /* renamed from: h  reason: collision with root package name */
    public final Class f6618h;

    /* renamed from: i  reason: collision with root package name */
    public final a f6619i;
    public final int j;

    /* renamed from: k  reason: collision with root package name */
    public final int f6620k;

    /* renamed from: l  reason: collision with root package name */
    public final com.bumptech.glide.g f6621l;

    /* renamed from: m  reason: collision with root package name */
    public final C0261c f6622m;

    /* renamed from: n  reason: collision with root package name */
    public final ArrayList f6623n;

    /* renamed from: o  reason: collision with root package name */
    public final C0332a f6624o;

    /* renamed from: p  reason: collision with root package name */
    public final Executor f6625p;

    /* renamed from: q  reason: collision with root package name */
    public z f6626q;

    /* renamed from: r  reason: collision with root package name */
    public c f6627r;

    /* renamed from: s  reason: collision with root package name */
    public volatile n f6628s;

    /* renamed from: t  reason: collision with root package name */
    public Drawable f6629t;

    /* renamed from: u  reason: collision with root package name */
    public Drawable f6630u;

    /* renamed from: v  reason: collision with root package name */
    public Drawable f6631v;

    /* renamed from: w  reason: collision with root package name */
    public int f6632w;
    public int x;

    /* renamed from: y  reason: collision with root package name */
    public boolean f6633y;

    /* renamed from: z  reason: collision with root package name */
    public final RuntimeException f6634z;

    /* JADX WARNING: type inference failed for: r2v1, types: [java.lang.Object, e2.e] */
    public g(Context context, e eVar, Object obj, Object obj2, Class cls, a aVar, int i6, int i9, com.bumptech.glide.g gVar, C0261c cVar, e eVar2, ArrayList arrayList, d dVar, n nVar, C0332a aVar2, Executor executor) {
        e eVar3 = eVar;
        if (f6609B) {
            String.valueOf(hashCode());
        }
        this.f6611a = new Object();
        this.f6612b = obj;
        this.f6615e = context;
        this.f6616f = eVar3;
        this.f6617g = obj2;
        this.f6618h = cls;
        this.f6619i = aVar;
        this.j = i6;
        this.f6620k = i9;
        this.f6621l = gVar;
        this.f6622m = cVar;
        this.f6613c = eVar2;
        this.f6623n = arrayList;
        this.f6614d = dVar;
        this.f6628s = nVar;
        this.f6624o = aVar2;
        this.f6625p = executor;
        this.f6610A = 1;
        if (this.f6634z == null && eVar3.f9240h.f9242a.containsKey(d.class)) {
            this.f6634z = new RuntimeException("Glide request origin trace");
        }
    }

    public final void a() {
        if (!this.f6633y) {
            this.f6611a.a();
            this.f6622m.j(this);
            c cVar = this.f6627r;
            if (cVar != null) {
                synchronized (((n) cVar.f465d)) {
                    ((r) cVar.f463b).j((g) cVar.f464c);
                }
                this.f6627r = null;
                return;
            }
            return;
        }
        throw new IllegalStateException("You can't start or clear loads in RequestListener or Target callbacks. If you're trying to start a fallback request when a load fails, use RequestBuilder#error(RequestBuilder). Otherwise consider posting your into() or clear() calls to the main thread using a Handler instead.");
    }

    public final void b() {
        synchronized (this.f6612b) {
            try {
                if (isRunning()) {
                    clear();
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public final boolean c() {
        boolean z9;
        synchronized (this.f6612b) {
            if (this.f6610A == 4) {
                z9 = true;
            } else {
                z9 = false;
            }
        }
        return z9;
    }

    /* JADX WARNING: type inference failed for: r3v1, types: [Z1.d, java.lang.Object] */
    /* JADX WARNING: Code restructure failed: missing block: B:22:0x0037, code lost:
        if (r1 == null) goto L_?;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:23:0x0039, code lost:
        r5.f6628s.getClass();
        J1.n.f(r1);
     */
    /* JADX WARNING: Code restructure failed: missing block: B:29:?, code lost:
        return;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:30:?, code lost:
        return;
     */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final void clear() {
        /*
            r5 = this;
            java.lang.Object r0 = r5.f6612b
            monitor-enter(r0)
            boolean r1 = r5.f6633y     // Catch:{ all -> 0x0013 }
            if (r1 != 0) goto L_0x0042
            e2.e r1 = r5.f6611a     // Catch:{ all -> 0x0013 }
            r1.a()     // Catch:{ all -> 0x0013 }
            int r1 = r5.f6610A     // Catch:{ all -> 0x0013 }
            r2 = 6
            if (r1 != r2) goto L_0x0015
            monitor-exit(r0)     // Catch:{ all -> 0x0013 }
            return
        L_0x0013:
            r1 = move-exception
            goto L_0x004a
        L_0x0015:
            r5.a()     // Catch:{ all -> 0x0013 }
            J1.z r1 = r5.f6626q     // Catch:{ all -> 0x0013 }
            r3 = 0
            if (r1 == 0) goto L_0x0020
            r5.f6626q = r3     // Catch:{ all -> 0x0013 }
            goto L_0x0021
        L_0x0020:
            r1 = r3
        L_0x0021:
            java.lang.Object r3 = r5.f6614d     // Catch:{ all -> 0x0013 }
            if (r3 == 0) goto L_0x002b
            boolean r3 = r3.f(r5)     // Catch:{ all -> 0x0013 }
            if (r3 == 0) goto L_0x0034
        L_0x002b:
            a2.c r3 = r5.f6622m     // Catch:{ all -> 0x0013 }
            android.graphics.drawable.Drawable r4 = r5.f()     // Catch:{ all -> 0x0013 }
            r3.l(r4)     // Catch:{ all -> 0x0013 }
        L_0x0034:
            r5.f6610A = r2     // Catch:{ all -> 0x0013 }
            monitor-exit(r0)     // Catch:{ all -> 0x0013 }
            if (r1 == 0) goto L_0x0041
            J1.n r0 = r5.f6628s
            r0.getClass()
            J1.n.f(r1)
        L_0x0041:
            return
        L_0x0042:
            java.lang.IllegalStateException r1 = new java.lang.IllegalStateException     // Catch:{ all -> 0x0013 }
            java.lang.String r2 = "You can't start or clear loads in RequestListener or Target callbacks. If you're trying to start a fallback request when a load fails, use RequestBuilder#error(RequestBuilder). Otherwise consider posting your into() or clear() calls to the main thread using a Handler instead."
            r1.<init>(r2)     // Catch:{ all -> 0x0013 }
            throw r1     // Catch:{ all -> 0x0013 }
        L_0x004a:
            monitor-exit(r0)     // Catch:{ all -> 0x0013 }
            throw r1
        */
        throw new UnsupportedOperationException("Method not decompiled: Z1.g.clear():void");
    }

    public final boolean d(c cVar) {
        int i6;
        int i9;
        Object obj;
        Class cls;
        a aVar;
        com.bumptech.glide.g gVar;
        int i10;
        int i11;
        int i12;
        Object obj2;
        Class cls2;
        a aVar2;
        com.bumptech.glide.g gVar2;
        int i13;
        boolean z9;
        boolean z10;
        c cVar2 = cVar;
        if (!(cVar2 instanceof g)) {
            return false;
        }
        synchronized (this.f6612b) {
            try {
                i6 = this.j;
                i9 = this.f6620k;
                obj = this.f6617g;
                cls = this.f6618h;
                aVar = this.f6619i;
                gVar = this.f6621l;
                ArrayList arrayList = this.f6623n;
                if (arrayList != null) {
                    i10 = arrayList.size();
                } else {
                    i10 = 0;
                }
            } finally {
                while (true) {
                }
            }
        }
        g gVar3 = (g) cVar2;
        synchronized (gVar3.f6612b) {
            try {
                i11 = gVar3.j;
                i12 = gVar3.f6620k;
                obj2 = gVar3.f6617g;
                cls2 = gVar3.f6618h;
                aVar2 = gVar3.f6619i;
                gVar2 = gVar3.f6621l;
                ArrayList arrayList2 = gVar3.f6623n;
                if (arrayList2 != null) {
                    i13 = arrayList2.size();
                } else {
                    i13 = 0;
                }
            } catch (Throwable th) {
                while (true) {
                    throw th;
                }
            }
        }
        if (i6 == i11 && i9 == i12) {
            char[] cArr = m.f15672a;
            if (obj != null) {
                z9 = obj.equals(obj2);
            } else if (obj2 == null) {
                z9 = true;
            } else {
                z9 = false;
            }
            if (z9 && cls.equals(cls2)) {
                if (aVar != null) {
                    z10 = aVar.h(aVar2);
                } else if (aVar2 == null) {
                    z10 = true;
                } else {
                    z10 = false;
                }
                if (z10 && gVar == gVar2 && i10 == i13) {
                    return true;
                }
                return false;
            }
        }
        return false;
    }

    public final boolean e() {
        boolean z9;
        synchronized (this.f6612b) {
            if (this.f6610A == 6) {
                z9 = true;
            } else {
                z9 = false;
            }
        }
        return z9;
    }

    public final Drawable f() {
        if (this.f6630u == null) {
            a aVar = this.f6619i;
            aVar.getClass();
            this.f6630u = null;
            int i6 = aVar.f6583e;
            if (i6 > 0) {
                aVar.getClass();
                Context context = this.f6615e;
                this.f6630u = C0540e2.q(context, context, i6, context.getTheme());
            }
        }
        return this.f6630u;
    }

    /* JADX WARNING: type inference failed for: r0v0, types: [Z1.d, java.lang.Object] */
    public final boolean g() {
        ? r02 = this.f6614d;
        if (r02 == 0 || !r02.h().c()) {
            return true;
        }
        return false;
    }

    /* JADX WARNING: type inference failed for: r1v3, types: [Z1.d, java.lang.Object] */
    /* JADX WARNING: type inference failed for: r6v3, types: [Z1.d, java.lang.Object] */
    public final void h(v vVar, int i6) {
        Drawable drawable;
        this.f6611a.a();
        synchronized (this.f6612b) {
            try {
                vVar.getClass();
                int i9 = this.f6616f.f9241i;
                if (i9 <= i6) {
                    Objects.toString(this.f6617g);
                    if (i9 <= 4) {
                        ArrayList arrayList = new ArrayList();
                        v.a(vVar, arrayList);
                        int size = arrayList.size();
                        int i10 = 0;
                        while (i10 < size) {
                            int i11 = i10 + 1;
                            Throwable th = (Throwable) arrayList.get(i10);
                            i10 = i11;
                        }
                    }
                }
                this.f6627r = null;
                this.f6610A = 5;
                ? r12 = this.f6614d;
                if (r12 != 0) {
                    r12.i(this);
                }
                boolean z9 = true;
                this.f6633y = true;
                ArrayList arrayList2 = this.f6623n;
                if (arrayList2 != null) {
                    Iterator it = arrayList2.iterator();
                    while (it.hasNext()) {
                        g();
                        ((e) it.next()).n(vVar);
                    }
                }
                e eVar = this.f6613c;
                if (eVar != null) {
                    g();
                    eVar.n(vVar);
                }
                ? r62 = this.f6614d;
                if (r62 != 0) {
                    if (!r62.l(this)) {
                        z9 = false;
                    }
                }
                if (z9) {
                    if (this.f6617g == null) {
                        if (this.f6631v == null) {
                            this.f6619i.getClass();
                            this.f6631v = null;
                        }
                        drawable = this.f6631v;
                    } else {
                        drawable = null;
                    }
                    if (drawable == null) {
                        if (this.f6629t == null) {
                            a aVar = this.f6619i;
                            aVar.getClass();
                            this.f6629t = null;
                            int i12 = aVar.f6582d;
                            if (i12 > 0) {
                                this.f6619i.getClass();
                                Context context = this.f6615e;
                                this.f6629t = C0540e2.q(context, context, i12, context.getTheme());
                            }
                        }
                        drawable = this.f6629t;
                    }
                    if (drawable == null) {
                        drawable = f();
                    }
                    this.f6622m.g(drawable);
                }
                this.f6633y = false;
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }

    /* JADX WARNING: type inference failed for: r9v14, types: [Z1.d, java.lang.Object] */
    public final void i(z zVar, int i6, boolean z9) {
        Object obj;
        String str;
        this.f6611a.a();
        z zVar2 = null;
        try {
            synchronized (this.f6612b) {
                this.f6627r = null;
                if (zVar == null) {
                    h(new v("Expected to receive a Resource<R> with an object of " + this.f6618h + " inside, but instead got null."), 5);
                    return;
                }
                Object obj2 = zVar.get();
                if (obj2 != null) {
                    if (this.f6618h.isAssignableFrom(obj2.getClass())) {
                        ? r9 = this.f6614d;
                        if (r9 == 0 || r9.g(this)) {
                            try {
                                l(zVar, obj2, i6);
                                return;
                            } catch (Throwable th) {
                                th = th;
                                throw th;
                            }
                        } else {
                            try {
                                this.f6626q = null;
                                this.f6610A = 4;
                                this.f6628s.getClass();
                                n.f(zVar);
                                return;
                            } catch (Throwable th2) {
                                zVar2 = zVar;
                                th = th2;
                                throw th;
                            }
                        }
                    }
                }
                this.f6626q = null;
                StringBuilder sb = new StringBuilder("Expected to receive an object of ");
                sb.append(this.f6618h);
                sb.append(" but instead got ");
                if (obj2 != null) {
                    obj = obj2.getClass();
                } else {
                    obj = "";
                }
                sb.append(obj);
                sb.append("{");
                sb.append(obj2);
                sb.append("} inside Resource{");
                sb.append(zVar);
                sb.append("}.");
                if (obj2 != null) {
                    str = "";
                } else {
                    str = " To indicate failure return a null Resource object, rather than a Resource object containing null data.";
                }
                sb.append(str);
                h(new v(sb.toString()), 5);
                this.f6628s.getClass();
                n.f(zVar);
            }
        } catch (Throwable th3) {
            if (zVar2 != null) {
                this.f6628s.getClass();
                n.f(zVar2);
            }
            throw th3;
        }
    }

    public final boolean isRunning() {
        boolean z9;
        synchronized (this.f6612b) {
            int i6 = this.f6610A;
            if (i6 != 2) {
                if (i6 != 3) {
                    z9 = false;
                }
            }
            z9 = true;
        }
        return z9;
    }

    /* JADX WARNING: type inference failed for: r1v13, types: [Z1.d, java.lang.Object] */
    /* JADX WARNING: Code restructure failed: missing block: B:53:0x00ad, code lost:
        return;
     */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final void j() {
        /*
            r7 = this;
            java.lang.Object r0 = r7.f6612b
            monitor-enter(r0)
            boolean r1 = r7.f6633y     // Catch:{ all -> 0x002a }
            if (r1 != 0) goto L_0x00b6
            e2.e r1 = r7.f6611a     // Catch:{ all -> 0x002a }
            r1.a()     // Catch:{ all -> 0x002a }
            int r1 = d2.h.f15662a     // Catch:{ all -> 0x002a }
            android.os.SystemClock.elapsedRealtimeNanos()     // Catch:{ all -> 0x002a }
            java.lang.Object r1 = r7.f6617g     // Catch:{ all -> 0x002a }
            r2 = 3
            r3 = 5
            if (r1 != 0) goto L_0x004a
            int r1 = r7.j     // Catch:{ all -> 0x002a }
            int r4 = r7.f6620k     // Catch:{ all -> 0x002a }
            boolean r1 = d2.m.i(r1, r4)     // Catch:{ all -> 0x002a }
            if (r1 == 0) goto L_0x002d
            int r1 = r7.j     // Catch:{ all -> 0x002a }
            r7.f6632w = r1     // Catch:{ all -> 0x002a }
            int r1 = r7.f6620k     // Catch:{ all -> 0x002a }
            r7.x = r1     // Catch:{ all -> 0x002a }
            goto L_0x002d
        L_0x002a:
            r1 = move-exception
            goto L_0x00be
        L_0x002d:
            android.graphics.drawable.Drawable r1 = r7.f6631v     // Catch:{ all -> 0x002a }
            if (r1 != 0) goto L_0x0039
            Z1.a r1 = r7.f6619i     // Catch:{ all -> 0x002a }
            r1.getClass()     // Catch:{ all -> 0x002a }
            r1 = 0
            r7.f6631v = r1     // Catch:{ all -> 0x002a }
        L_0x0039:
            android.graphics.drawable.Drawable r1 = r7.f6631v     // Catch:{ all -> 0x002a }
            if (r1 != 0) goto L_0x003e
            r2 = 5
        L_0x003e:
            J1.v r1 = new J1.v     // Catch:{ all -> 0x002a }
            java.lang.String r3 = "Received null model"
            r1.<init>(r3)     // Catch:{ all -> 0x002a }
            r7.h(r1, r2)     // Catch:{ all -> 0x002a }
            monitor-exit(r0)     // Catch:{ all -> 0x002a }
            return
        L_0x004a:
            int r1 = r7.f6610A     // Catch:{ all -> 0x002a }
            r4 = 2
            if (r1 == r4) goto L_0x00ae
            r5 = 0
            r6 = 4
            if (r1 != r6) goto L_0x005a
            J1.z r1 = r7.f6626q     // Catch:{ all -> 0x002a }
            r7.i(r1, r3, r5)     // Catch:{ all -> 0x002a }
            monitor-exit(r0)     // Catch:{ all -> 0x002a }
            return
        L_0x005a:
            java.util.ArrayList r1 = r7.f6623n     // Catch:{ all -> 0x002a }
            if (r1 != 0) goto L_0x005f
            goto L_0x0070
        L_0x005f:
            java.util.Iterator r1 = r1.iterator()     // Catch:{ all -> 0x002a }
        L_0x0063:
            boolean r3 = r1.hasNext()     // Catch:{ all -> 0x002a }
            if (r3 == 0) goto L_0x0070
            java.lang.Object r3 = r1.next()     // Catch:{ all -> 0x002a }
            Z1.e r3 = (Z1.e) r3     // Catch:{ all -> 0x002a }
            goto L_0x0063
        L_0x0070:
            r7.f6610A = r2     // Catch:{ all -> 0x002a }
            int r1 = r7.j     // Catch:{ all -> 0x002a }
            int r3 = r7.f6620k     // Catch:{ all -> 0x002a }
            boolean r1 = d2.m.i(r1, r3)     // Catch:{ all -> 0x002a }
            if (r1 == 0) goto L_0x0084
            int r1 = r7.j     // Catch:{ all -> 0x002a }
            int r3 = r7.f6620k     // Catch:{ all -> 0x002a }
            r7.m(r1, r3)     // Catch:{ all -> 0x002a }
            goto L_0x0089
        L_0x0084:
            a2.c r1 = r7.f6622m     // Catch:{ all -> 0x002a }
            r1.h(r7)     // Catch:{ all -> 0x002a }
        L_0x0089:
            int r1 = r7.f6610A     // Catch:{ all -> 0x002a }
            if (r1 == r4) goto L_0x008f
            if (r1 != r2) goto L_0x00a5
        L_0x008f:
            java.lang.Object r1 = r7.f6614d     // Catch:{ all -> 0x002a }
            if (r1 == 0) goto L_0x0099
            boolean r1 = r1.l(r7)     // Catch:{ all -> 0x002a }
            if (r1 == 0) goto L_0x009a
        L_0x0099:
            r5 = 1
        L_0x009a:
            if (r5 == 0) goto L_0x00a5
            a2.c r1 = r7.f6622m     // Catch:{ all -> 0x002a }
            android.graphics.drawable.Drawable r2 = r7.f()     // Catch:{ all -> 0x002a }
            r1.k(r2)     // Catch:{ all -> 0x002a }
        L_0x00a5:
            boolean r1 = f6609B     // Catch:{ all -> 0x002a }
            if (r1 == 0) goto L_0x00ac
            android.os.SystemClock.elapsedRealtimeNanos()     // Catch:{ all -> 0x002a }
        L_0x00ac:
            monitor-exit(r0)     // Catch:{ all -> 0x002a }
            return
        L_0x00ae:
            java.lang.IllegalArgumentException r1 = new java.lang.IllegalArgumentException     // Catch:{ all -> 0x002a }
            java.lang.String r2 = "Cannot restart a running request"
            r1.<init>(r2)     // Catch:{ all -> 0x002a }
            throw r1     // Catch:{ all -> 0x002a }
        L_0x00b6:
            java.lang.IllegalStateException r1 = new java.lang.IllegalStateException     // Catch:{ all -> 0x002a }
            java.lang.String r2 = "You can't start or clear loads in RequestListener or Target callbacks. If you're trying to start a fallback request when a load fails, use RequestBuilder#error(RequestBuilder). Otherwise consider posting your into() or clear() calls to the main thread using a Handler instead."
            r1.<init>(r2)     // Catch:{ all -> 0x002a }
            throw r1     // Catch:{ all -> 0x002a }
        L_0x00be:
            monitor-exit(r0)     // Catch:{ all -> 0x002a }
            throw r1
        */
        throw new UnsupportedOperationException("Method not decompiled: Z1.g.j():void");
    }

    public final boolean k() {
        boolean z9;
        synchronized (this.f6612b) {
            if (this.f6610A == 4) {
                z9 = true;
            } else {
                z9 = false;
            }
        }
        return z9;
    }

    /* JADX WARNING: type inference failed for: r2v3, types: [Z1.d, java.lang.Object] */
    public final void l(z zVar, Object obj, int i6) {
        g();
        this.f6610A = 4;
        this.f6626q = zVar;
        if (this.f6616f.f9241i <= 3) {
            Objects.toString(this.f6617g);
            int i9 = h.f15662a;
            SystemClock.elapsedRealtimeNanos();
        }
        ? r22 = this.f6614d;
        if (r22 != 0) {
            r22.a(this);
        }
        this.f6633y = true;
        try {
            ArrayList arrayList = this.f6623n;
            if (arrayList != null) {
                Iterator it = arrayList.iterator();
                while (it.hasNext()) {
                    ((e) it.next()).o(obj);
                }
            }
            e eVar = this.f6613c;
            if (eVar != null) {
                eVar.o(obj);
            }
            this.f6624o.getClass();
            this.f6622m.m(obj);
            this.f6633y = false;
        } catch (Throwable th) {
            this.f6633y = false;
            throw th;
        }
    }

    public final void m(int i6, int i9) {
        Object obj;
        int i10;
        int i11 = i6;
        int i12 = i9;
        this.f6611a.a();
        Object obj2 = this.f6612b;
        synchronized (obj2) {
            try {
                boolean z9 = f6609B;
                if (z9) {
                    int i13 = h.f15662a;
                    SystemClock.elapsedRealtimeNanos();
                }
                if (this.f6610A == 3) {
                    this.f6610A = 2;
                    this.f6619i.getClass();
                    if (i11 != Integer.MIN_VALUE) {
                        i11 = Math.round(((float) i11) * 1.0f);
                    }
                    this.f6632w = i11;
                    if (i12 == Integer.MIN_VALUE) {
                        i10 = i12;
                    } else {
                        i10 = Math.round(1.0f * ((float) i12));
                    }
                    this.x = i10;
                    if (z9) {
                        int i14 = h.f15662a;
                        SystemClock.elapsedRealtimeNanos();
                    }
                    n nVar = this.f6628s;
                    e eVar = this.f6616f;
                    Object obj3 = this.f6617g;
                    a aVar = this.f6619i;
                    H1.e eVar2 = aVar.f6587i;
                    int i15 = this.f6632w;
                    int i16 = this.x;
                    Class cls = aVar.f6590m;
                    Class cls2 = this.f6618h;
                    com.bumptech.glide.g gVar = this.f6621l;
                    J1.m mVar = aVar.f6580b;
                    d2.c cVar = aVar.f6589l;
                    boolean z10 = aVar.j;
                    boolean z11 = aVar.f6593p;
                    H1.h hVar = aVar.f6588k;
                    Object obj4 = obj2;
                    try {
                        boolean z12 = aVar.f6584f;
                        H1.h hVar2 = hVar;
                        obj = obj4;
                        try {
                            c a3 = nVar.a(eVar, obj3, eVar2, i15, i16, cls, cls2, gVar, mVar, cVar, z10, z11, hVar2, z12, aVar.f6594q, this, this.f6625p);
                            this.f6627r = a3;
                            if (this.f6610A != 2) {
                                this.f6627r = null;
                            }
                            if (z9) {
                                int i17 = h.f15662a;
                                SystemClock.elapsedRealtimeNanos();
                            }
                        } catch (Throwable th) {
                            th = th;
                            throw th;
                        }
                    } catch (Throwable th2) {
                        th = th2;
                        obj = obj4;
                        throw th;
                    }
                }
            } catch (Throwable th3) {
                th = th3;
                obj = obj2;
                throw th;
            }
        }
    }

    public final String toString() {
        Object obj;
        Class cls;
        synchronized (this.f6612b) {
            obj = this.f6617g;
            cls = this.f6618h;
        }
        return super.toString() + "[model=" + obj + ", transcodeClass=" + cls + "]";
    }
}
