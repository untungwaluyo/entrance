package I0;

import S0.f;
import S0.g;
import java.util.Iterator;
import java.util.Map;
import java.util.TreeMap;
import kotlin.jvm.internal.k;

public final class Q implements g, f {

    /* renamed from: i  reason: collision with root package name */
    public static final TreeMap f2226i = new TreeMap();

    /* renamed from: a  reason: collision with root package name */
    public final int f2227a;

    /* renamed from: b  reason: collision with root package name */
    public volatile String f2228b;

    /* renamed from: c  reason: collision with root package name */
    public final long[] f2229c;

    /* renamed from: d  reason: collision with root package name */
    public final double[] f2230d;

    /* renamed from: e  reason: collision with root package name */
    public final String[] f2231e;

    /* renamed from: f  reason: collision with root package name */
    public final byte[][] f2232f;

    /* renamed from: g  reason: collision with root package name */
    public final int[] f2233g;

    /* renamed from: h  reason: collision with root package name */
    public int f2234h;

    public Q(int i6) {
        this.f2227a = i6;
        int i9 = i6 + 1;
        this.f2233g = new int[i9];
        this.f2229c = new long[i9];
        this.f2230d = new double[i9];
        this.f2231e = new String[i9];
        this.f2232f = new byte[i9][];
    }

    public static final Q a(int i6, String str) {
        k.f(str, "query");
        TreeMap treeMap = f2226i;
        synchronized (treeMap) {
            Map.Entry ceilingEntry = treeMap.ceilingEntry(Integer.valueOf(i6));
            if (ceilingEntry != null) {
                treeMap.remove(ceilingEntry.getKey());
                Q q5 = (Q) ceilingEntry.getValue();
                q5.getClass();
                q5.f2228b = str;
                q5.f2234h = i6;
                return q5;
            }
            Q q9 = new Q(i6);
            q9.f2228b = str;
            q9.f2234h = i6;
            return q9;
        }
    }

    public final void B(byte[] bArr, int i6) {
        this.f2233g[i6] = 5;
        this.f2232f[i6] = bArr;
    }

    public final void b() {
        TreeMap treeMap = f2226i;
        synchronized (treeMap) {
            treeMap.put(Integer.valueOf(this.f2227a), this);
            if (treeMap.size() > 15) {
                int size = treeMap.size() - 10;
                Iterator it = treeMap.descendingKeySet().iterator();
                k.e(it, "iterator(...)");
                while (true) {
                    int i6 = size - 1;
                    if (size <= 0) {
                        break;
                    }
                    it.next();
                    it.remove();
                    size = i6;
                }
            }
        }
    }

    public final String e() {
        String str = this.f2228b;
        if (str != null) {
            return str;
        }
        throw new IllegalStateException("Required value was null.");
    }

    public final void g(int i6, String str) {
        k.f(str, "value");
        this.f2233g[i6] = 4;
        this.f2231e[i6] = str;
    }

    public final void i(int i6) {
        this.f2233g[i6] = 1;
    }

    public final void j(int i6, double d9) {
        this.f2233g[i6] = 3;
        this.f2230d[i6] = d9;
    }

    public final void l(int i6, long j) {
        this.f2233g[i6] = 2;
        this.f2229c[i6] = j;
    }

    public final void p(f fVar) {
        int i6 = this.f2234h;
        if (1 <= i6) {
            int i9 = 1;
            while (true) {
                int i10 = this.f2233g[i9];
                if (i10 == 1) {
                    fVar.i(i9);
                } else if (i10 == 2) {
                    fVar.l(i9, this.f2229c[i9]);
                } else if (i10 == 3) {
                    fVar.j(i9, this.f2230d[i9]);
                } else if (i10 == 4) {
                    String str = this.f2231e[i9];
                    if (str != null) {
                        fVar.g(i9, str);
                    } else {
                        throw new IllegalArgumentException("Required value was null.");
                    }
                } else if (i10 == 5) {
                    byte[] bArr = this.f2232f[i9];
                    if (bArr != null) {
                        fVar.B(bArr, i9);
                    } else {
                        throw new IllegalArgumentException("Required value was null.");
                    }
                }
                if (i9 != i6) {
                    i9++;
                } else {
                    return;
                }
            }
        }
    }

    public final void close() {
    }
}
