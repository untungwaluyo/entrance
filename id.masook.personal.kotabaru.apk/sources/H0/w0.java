package H0;

import I0.K;
import android.view.View;
import androidx.recyclerview.widget.StaggeredGridLayoutManager;
import b3.C0334A;
import java.util.ArrayList;
import kotlin.jvm.internal.k;
import v.C1781a;

public class w0 {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ int f1840a = 1;

    /* renamed from: b  reason: collision with root package name */
    public int f1841b;

    /* renamed from: c  reason: collision with root package name */
    public int f1842c;

    /* renamed from: d  reason: collision with root package name */
    public int f1843d;

    /* renamed from: e  reason: collision with root package name */
    public int f1844e;

    /* renamed from: f  reason: collision with root package name */
    public final Object f1845f;

    /* renamed from: g  reason: collision with root package name */
    public final Object f1846g;

    public w0(int i6) {
        this.f1841b = i6;
        if (i6 > 0) {
            this.f1845f = new K(1);
            this.f1846g = new C0334A(29);
            return;
        }
        C1781a.c("maxSize <= 0");
        throw null;
    }

    public static void l(Object obj, Object obj2) {
        k.f(obj, "key");
        k.f(obj2, "value");
    }

    public void a() {
        ArrayList arrayList = (ArrayList) this.f1845f;
        View view = (View) arrayList.get(arrayList.size() - 1);
        this.f1842c = ((StaggeredGridLayoutManager) this.f1846g).f7802r.d(view);
        ((t0) view.getLayoutParams()).getClass();
    }

    public void b() {
        ((ArrayList) this.f1845f).clear();
        this.f1841b = Integer.MIN_VALUE;
        this.f1842c = Integer.MIN_VALUE;
        this.f1843d = 0;
    }

    public Object c(Object obj) {
        k.f(obj, "key");
        return null;
    }

    public int d() {
        boolean z9 = ((StaggeredGridLayoutManager) this.f1846g).f7807w;
        ArrayList arrayList = (ArrayList) this.f1845f;
        if (z9) {
            return f(arrayList.size() - 1, -1);
        }
        return f(0, arrayList.size());
    }

    public int e() {
        boolean z9 = ((StaggeredGridLayoutManager) this.f1846g).f7807w;
        ArrayList arrayList = (ArrayList) this.f1845f;
        if (z9) {
            return f(0, arrayList.size());
        }
        return f(arrayList.size() - 1, -1);
    }

    public int f(int i6, int i9) {
        int i10;
        boolean z9;
        StaggeredGridLayoutManager staggeredGridLayoutManager = (StaggeredGridLayoutManager) this.f1846g;
        int m4 = staggeredGridLayoutManager.f7802r.m();
        int i11 = staggeredGridLayoutManager.f7802r.i();
        if (i9 > i6) {
            i10 = 1;
        } else {
            i10 = -1;
        }
        while (i6 != i9) {
            View view = (View) ((ArrayList) this.f1845f).get(i6);
            int g5 = staggeredGridLayoutManager.f7802r.g(view);
            int d9 = staggeredGridLayoutManager.f7802r.d(view);
            boolean z10 = false;
            if (g5 <= i11) {
                z9 = true;
            } else {
                z9 = false;
            }
            if (d9 >= m4) {
                z10 = true;
            }
            if (z9 && z10 && (g5 < m4 || d9 > i11)) {
                return Y.G(view);
            }
            i6 += i10;
        }
        return -1;
    }

    /* JADX WARNING: Code restructure failed: missing block: B:12:0x002a, code lost:
        r0 = c(r5);
     */
    /* JADX WARNING: Code restructure failed: missing block: B:13:0x002e, code lost:
        if (r0 != null) goto L_0x0032;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:14:0x0030, code lost:
        return null;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:15:0x0032, code lost:
        r1 = (b3.C0334A) r4.f1846g;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:16:0x0036, code lost:
        monitor-enter(r1);
     */
    /* JADX WARNING: Code restructure failed: missing block: B:18:?, code lost:
        r2 = (I0.K) r4.f1845f;
        r2.getClass();
        r2 = r2.f2198a.put(r5, r0);
     */
    /* JADX WARNING: Code restructure failed: missing block: B:19:0x0044, code lost:
        if (r2 == null) goto L_0x0053;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:20:0x0046, code lost:
        r3 = (I0.K) r4.f1845f;
        r3.getClass();
        r3.f2198a.put(r5, r2);
     */
    /* JADX WARNING: Code restructure failed: missing block: B:21:0x0053, code lost:
        r3 = r4.f1842c;
        l(r5, r0);
        r4.f1842c = r3 + 1;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:22:0x005c, code lost:
        monitor-exit(r1);
     */
    /* JADX WARNING: Code restructure failed: missing block: B:23:0x005d, code lost:
        if (r2 == null) goto L_0x0061;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:25:0x0061, code lost:
        m(r4.f1841b);
     */
    /* JADX WARNING: Code restructure failed: missing block: B:31:?, code lost:
        return r0;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:32:?, code lost:
        return r2;
     */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public java.lang.Object g(java.lang.Object r5) {
        /*
            r4 = this;
            java.lang.String r0 = "key"
            kotlin.jvm.internal.k.f(r5, r0)
            java.lang.Object r0 = r4.f1846g
            b3.A r0 = (b3.C0334A) r0
            monitor-enter(r0)
            java.lang.Object r1 = r4.f1845f     // Catch:{ all -> 0x0021 }
            I0.K r1 = (I0.K) r1     // Catch:{ all -> 0x0021 }
            r1.getClass()     // Catch:{ all -> 0x0021 }
            java.util.LinkedHashMap r1 = r1.f2198a     // Catch:{ all -> 0x0021 }
            java.lang.Object r1 = r1.get(r5)     // Catch:{ all -> 0x0021 }
            if (r1 == 0) goto L_0x0023
            int r5 = r4.f1843d     // Catch:{ all -> 0x0021 }
            int r5 = r5 + 1
            r4.f1843d = r5     // Catch:{ all -> 0x0021 }
            monitor-exit(r0)
            return r1
        L_0x0021:
            r5 = move-exception
            goto L_0x006a
        L_0x0023:
            int r1 = r4.f1844e     // Catch:{ all -> 0x0021 }
            int r1 = r1 + 1
            r4.f1844e = r1     // Catch:{ all -> 0x0021 }
            monitor-exit(r0)
            java.lang.Object r0 = r4.c(r5)
            if (r0 != 0) goto L_0x0032
            r5 = 0
            return r5
        L_0x0032:
            java.lang.Object r1 = r4.f1846g
            b3.A r1 = (b3.C0334A) r1
            monitor-enter(r1)
            java.lang.Object r2 = r4.f1845f     // Catch:{ all -> 0x0067 }
            I0.K r2 = (I0.K) r2     // Catch:{ all -> 0x0067 }
            r2.getClass()     // Catch:{ all -> 0x0067 }
            java.util.LinkedHashMap r2 = r2.f2198a     // Catch:{ all -> 0x0067 }
            java.lang.Object r2 = r2.put(r5, r0)     // Catch:{ all -> 0x0067 }
            if (r2 == 0) goto L_0x0053
            java.lang.Object r3 = r4.f1845f     // Catch:{ all -> 0x0067 }
            I0.K r3 = (I0.K) r3     // Catch:{ all -> 0x0067 }
            r3.getClass()     // Catch:{ all -> 0x0067 }
            java.util.LinkedHashMap r3 = r3.f2198a     // Catch:{ all -> 0x0067 }
            r3.put(r5, r2)     // Catch:{ all -> 0x0067 }
            goto L_0x005c
        L_0x0053:
            int r3 = r4.f1842c     // Catch:{ all -> 0x0067 }
            l(r5, r0)     // Catch:{ all -> 0x0067 }
            int r3 = r3 + 1
            r4.f1842c = r3     // Catch:{ all -> 0x0067 }
        L_0x005c:
            monitor-exit(r1)
            if (r2 == 0) goto L_0x0061
            r0 = r2
            goto L_0x0066
        L_0x0061:
            int r5 = r4.f1841b
            r4.m(r5)
        L_0x0066:
            return r0
        L_0x0067:
            r5 = move-exception
            monitor-exit(r1)
            throw r5
        L_0x006a:
            monitor-exit(r0)
            throw r5
        */
        throw new UnsupportedOperationException("Method not decompiled: H0.w0.g(java.lang.Object):java.lang.Object");
    }

    public int h(int i6) {
        int i9 = this.f1842c;
        if (i9 != Integer.MIN_VALUE) {
            return i9;
        }
        if (((ArrayList) this.f1845f).size() == 0) {
            return i6;
        }
        a();
        return this.f1842c;
    }

    public View i(int i6, int i9) {
        StaggeredGridLayoutManager staggeredGridLayoutManager = (StaggeredGridLayoutManager) this.f1846g;
        ArrayList arrayList = (ArrayList) this.f1845f;
        View view = null;
        if (i9 != -1) {
            int size = arrayList.size() - 1;
            while (size >= 0) {
                View view2 = (View) arrayList.get(size);
                if ((staggeredGridLayoutManager.f7807w && Y.G(view2) >= i6) || ((!staggeredGridLayoutManager.f7807w && Y.G(view2) <= i6) || !view2.hasFocusable())) {
                    break;
                }
                size--;
                view = view2;
            }
        } else {
            int size2 = arrayList.size();
            int i10 = 0;
            while (i10 < size2) {
                View view3 = (View) arrayList.get(i10);
                if ((staggeredGridLayoutManager.f7807w && Y.G(view3) <= i6) || ((!staggeredGridLayoutManager.f7807w && Y.G(view3) >= i6) || !view3.hasFocusable())) {
                    break;
                }
                i10++;
                view = view3;
            }
        }
        return view;
    }

    public int j(int i6) {
        int i9 = this.f1841b;
        if (i9 != Integer.MIN_VALUE) {
            return i9;
        }
        if (((ArrayList) this.f1845f).size() == 0) {
            return i6;
        }
        View view = (View) ((ArrayList) this.f1845f).get(0);
        this.f1841b = ((StaggeredGridLayoutManager) this.f1846g).f7802r.g(view);
        ((t0) view.getLayoutParams()).getClass();
        return this.f1841b;
    }

    public Object k(Object obj, Object obj2) {
        Object put;
        k.f(obj, "key");
        k.f(obj2, "value");
        synchronized (((C0334A) this.f1846g)) {
            int i6 = this.f1842c;
            l(obj, obj2);
            this.f1842c = i6 + 1;
            K k2 = (K) this.f1845f;
            k2.getClass();
            put = k2.f2198a.put(obj, obj2);
            if (put != null) {
                int i9 = this.f1842c;
                l(obj, put);
                this.f1842c = i9 - 1;
            }
        }
        m(this.f1841b);
        return put;
    }

    /* JADX WARNING: Removed duplicated region for block: B:15:0x0024 A[Catch:{ all -> 0x001c }] */
    /* JADX WARNING: Removed duplicated region for block: B:46:0x0097 A[SYNTHETIC] */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public void m(int r7) {
        /*
            r6 = this;
        L_0x0000:
            java.lang.Object r0 = r6.f1846g
            b3.A r0 = (b3.C0334A) r0
            monitor-enter(r0)
            int r1 = r6.f1842c     // Catch:{ all -> 0x001c }
            r2 = 0
            r3 = 1
            if (r1 < 0) goto L_0x0021
            java.lang.Object r1 = r6.f1845f     // Catch:{ all -> 0x001c }
            I0.K r1 = (I0.K) r1     // Catch:{ all -> 0x001c }
            java.util.LinkedHashMap r1 = r1.f2198a     // Catch:{ all -> 0x001c }
            boolean r1 = r1.isEmpty()     // Catch:{ all -> 0x001c }
            if (r1 == 0) goto L_0x001f
            int r1 = r6.f1842c     // Catch:{ all -> 0x001c }
            if (r1 != 0) goto L_0x0021
            goto L_0x001f
        L_0x001c:
            r7 = move-exception
            goto L_0x009f
        L_0x001f:
            r1 = 1
            goto L_0x0022
        L_0x0021:
            r1 = 0
        L_0x0022:
            if (r1 == 0) goto L_0x0097
            int r1 = r6.f1842c     // Catch:{ all -> 0x001c }
            if (r1 <= r7) goto L_0x0095
            java.lang.Object r1 = r6.f1845f     // Catch:{ all -> 0x001c }
            I0.K r1 = (I0.K) r1     // Catch:{ all -> 0x001c }
            java.util.LinkedHashMap r1 = r1.f2198a     // Catch:{ all -> 0x001c }
            boolean r1 = r1.isEmpty()     // Catch:{ all -> 0x001c }
            if (r1 == 0) goto L_0x0035
            goto L_0x0095
        L_0x0035:
            java.lang.Object r1 = r6.f1845f     // Catch:{ all -> 0x001c }
            I0.K r1 = (I0.K) r1     // Catch:{ all -> 0x001c }
            java.util.LinkedHashMap r1 = r1.f2198a     // Catch:{ all -> 0x001c }
            java.util.Set r1 = r1.entrySet()     // Catch:{ all -> 0x001c }
            java.lang.String r4 = "map.entries"
            kotlin.jvm.internal.k.e(r1, r4)     // Catch:{ all -> 0x001c }
            boolean r4 = r1 instanceof java.util.List     // Catch:{ all -> 0x001c }
            r5 = 0
            if (r4 == 0) goto L_0x0057
            java.util.List r1 = (java.util.List) r1     // Catch:{ all -> 0x001c }
            boolean r4 = r1.isEmpty()     // Catch:{ all -> 0x001c }
            if (r4 == 0) goto L_0x0052
            goto L_0x0066
        L_0x0052:
            java.lang.Object r5 = r1.get(r2)     // Catch:{ all -> 0x001c }
            goto L_0x0066
        L_0x0057:
            java.util.Iterator r1 = r1.iterator()     // Catch:{ all -> 0x001c }
            boolean r2 = r1.hasNext()     // Catch:{ all -> 0x001c }
            if (r2 != 0) goto L_0x0062
            goto L_0x0066
        L_0x0062:
            java.lang.Object r5 = r1.next()     // Catch:{ all -> 0x001c }
        L_0x0066:
            java.util.Map$Entry r5 = (java.util.Map.Entry) r5     // Catch:{ all -> 0x001c }
            if (r5 != 0) goto L_0x006c
            monitor-exit(r0)
            return
        L_0x006c:
            java.lang.Object r1 = r5.getKey()     // Catch:{ all -> 0x001c }
            java.lang.Object r2 = r5.getValue()     // Catch:{ all -> 0x001c }
            java.lang.Object r4 = r6.f1845f     // Catch:{ all -> 0x001c }
            I0.K r4 = (I0.K) r4     // Catch:{ all -> 0x001c }
            r4.getClass()     // Catch:{ all -> 0x001c }
            java.lang.String r5 = "key"
            kotlin.jvm.internal.k.f(r1, r5)     // Catch:{ all -> 0x001c }
            java.util.LinkedHashMap r4 = r4.f2198a     // Catch:{ all -> 0x001c }
            r4.remove(r1)     // Catch:{ all -> 0x001c }
            int r4 = r6.f1842c     // Catch:{ all -> 0x001c }
            l(r1, r2)     // Catch:{ all -> 0x001c }
            int r4 = r4 - r3
            r6.f1842c = r4     // Catch:{ all -> 0x001c }
            monitor-exit(r0)
            java.lang.String r0 = "oldValue"
            kotlin.jvm.internal.k.f(r2, r0)
            goto L_0x0000
        L_0x0095:
            monitor-exit(r0)
            return
        L_0x0097:
            java.lang.String r7 = "LruCache.sizeOf() is reporting inconsistent results!"
            java.lang.IllegalStateException r1 = new java.lang.IllegalStateException     // Catch:{ all -> 0x001c }
            r1.<init>(r7)     // Catch:{ all -> 0x001c }
            throw r1     // Catch:{ all -> 0x001c }
        L_0x009f:
            monitor-exit(r0)
            throw r7
        */
        throw new UnsupportedOperationException("Method not decompiled: H0.w0.m(int):void");
    }

    public String toString() {
        int i6;
        String str;
        switch (this.f1840a) {
            case 1:
                synchronized (((C0334A) this.f1846g)) {
                    try {
                        int i9 = this.f1843d;
                        int i10 = this.f1844e + i9;
                        if (i10 != 0) {
                            i6 = (i9 * 100) / i10;
                        } else {
                            i6 = 0;
                        }
                        str = "LruCache[maxSize=" + this.f1841b + ",hits=" + this.f1843d + ",misses=" + this.f1844e + ",hitRate=" + i6 + "%]";
                    } catch (Throwable th) {
                        throw th;
                    }
                }
                return str;
            default:
                return super.toString();
        }
    }

    public w0(StaggeredGridLayoutManager staggeredGridLayoutManager, int i6) {
        this.f1846g = staggeredGridLayoutManager;
        this.f1845f = new ArrayList();
        this.f1841b = Integer.MIN_VALUE;
        this.f1842c = Integer.MIN_VALUE;
        this.f1843d = 0;
        this.f1844e = i6;
    }
}
