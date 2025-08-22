package com.facetec.sdk;

import android.content.Context;
import android.os.Process;
import android.os.SystemClock;
import com.facetec.sdk.bu;
import java.io.InvalidObjectException;
import java.io.ObjectInputStream;
import java.io.Serializable;
import java.lang.reflect.Method;
import java.util.AbstractMap;
import java.util.AbstractSet;
import java.util.Comparator;
import java.util.ConcurrentModificationException;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.Map;
import java.util.NoSuchElementException;
import java.util.Set;

public final class fh<K, V> extends AbstractMap<K, V> implements Serializable {

    /* renamed from: b  reason: collision with root package name */
    private static final Comparator<Comparable> f11293b = new Comparator<Comparable>() {

        /* renamed from: a  reason: collision with root package name */
        public static int f11302a;

        /* renamed from: e  reason: collision with root package name */
        public static int f11303e;

        public static int c() {
            int i6 = f11303e;
            int i9 = i6 % 8403693;
            f11303e = i6 + 1;
            if (i9 != 0) {
                return f11302a;
            }
            int elapsedCpuTime = (int) Process.getElapsedCpuTime();
            f11302a = elapsedCpuTime;
            return elapsedCpuTime;
        }

        public final /* synthetic */ int compare(Object obj, Object obj2) {
            return ((Comparable) obj).compareTo((Comparable) obj2);
        }
    };

    /* renamed from: h  reason: collision with root package name */
    private static /* synthetic */ boolean f11294h = true;

    /* renamed from: a  reason: collision with root package name */
    final b<K, V> f11295a;

    /* renamed from: c  reason: collision with root package name */
    int f11296c;

    /* renamed from: d  reason: collision with root package name */
    int f11297d;

    /* renamed from: e  reason: collision with root package name */
    private final Comparator<? super K> f11298e;

    /* renamed from: f  reason: collision with root package name */
    private final boolean f11299f;

    /* renamed from: g  reason: collision with root package name */
    private b<K, V> f11300g;

    /* renamed from: i  reason: collision with root package name */
    private fh<K, V>.d f11301i;
    private fh<K, V>.a j;

    public class a extends AbstractSet<Map.Entry<K, V>> {

        /* renamed from: c  reason: collision with root package name */
        public static int f11304c;

        /* renamed from: d  reason: collision with root package name */
        public static int f11305d;

        public a() {
        }

        public static int b() {
            int i6 = f11304c;
            int i9 = i6 % 8086691;
            f11304c = i6 + 1;
            if (i9 != 0) {
                return f11305d;
            }
            int activeCount = Thread.activeCount();
            f11305d = activeCount;
            return activeCount;
        }

        public final void clear() {
            fh.this.clear();
        }

        public final boolean contains(Object obj) {
            if (!(obj instanceof Map.Entry) || fh.this.c((Map.Entry<?, ?>) (Map.Entry) obj) == null) {
                return false;
            }
            return true;
        }

        public final Iterator<Map.Entry<K, V>> iterator() {
            return new fh<K, V>.c<Map.Entry<K, V>>() {

                /* renamed from: b  reason: collision with root package name */
                public static int f11307b;

                /* renamed from: e  reason: collision with root package name */
                public static int f11308e;

                {
                    fh fhVar = fh.this;
                }

                public static int e() {
                    int i6 = f11307b;
                    int i9 = i6 % 9797572;
                    f11307b = i6 + 1;
                    if (i9 != 0) {
                        return f11308e;
                    }
                    int myUid = Process.myUid();
                    f11308e = myUid;
                    return myUid;
                }

                public final /* synthetic */ Object next() {
                    return b();
                }
            };
        }

        public final boolean remove(Object obj) {
            b c9;
            if (!(obj instanceof Map.Entry) || (c9 = fh.this.c((Map.Entry<?, ?>) (Map.Entry) obj)) == null) {
                return false;
            }
            fh.this.b(c9, true);
            return true;
        }

        public final int size() {
            return fh.this.f11297d;
        }
    }

    public abstract class c<T> implements Iterator<T> {

        /* renamed from: c  reason: collision with root package name */
        public static int f11322c;

        /* renamed from: d  reason: collision with root package name */
        public static int f11323d;

        /* renamed from: a  reason: collision with root package name */
        private b<K, V> f11324a;

        /* renamed from: b  reason: collision with root package name */
        private b<K, V> f11325b = null;

        /* renamed from: e  reason: collision with root package name */
        private int f11326e;

        public c() {
            this.f11324a = fh.this.f11295a.f11313a;
            this.f11326e = fh.this.f11296c;
        }

        public static int c() {
            int i6 = f11323d;
            int i9 = i6 % 7344605;
            f11323d = i6 + 1;
            if (i9 != 0) {
                return f11322c;
            }
            int priority = Thread.currentThread().getPriority();
            f11322c = priority;
            return priority;
        }

        public final b<K, V> b() {
            b<K, V> bVar = this.f11324a;
            fh fhVar = fh.this;
            if (bVar == fhVar.f11295a) {
                throw new NoSuchElementException();
            } else if (fhVar.f11296c == this.f11326e) {
                this.f11324a = bVar.f11313a;
                this.f11325b = bVar;
                return bVar;
            } else {
                throw new ConcurrentModificationException();
            }
        }

        public final boolean hasNext() {
            if (this.f11324a != fh.this.f11295a) {
                return true;
            }
            return false;
        }

        public final void remove() {
            b<K, V> bVar = this.f11325b;
            if (bVar != null) {
                fh.this.b(bVar, true);
                this.f11325b = null;
                this.f11326e = fh.this.f11296c;
                return;
            }
            throw new IllegalStateException();
        }
    }

    public final class d extends AbstractSet<K> {

        /* renamed from: a  reason: collision with root package name */
        public static int f11328a;

        /* renamed from: c  reason: collision with root package name */
        public static int f11329c;

        public d() {
        }

        public static int d() {
            int i6 = f11328a;
            int i9 = i6 % 5533346;
            f11328a = i6 + 1;
            if (i9 != 0) {
                return f11329c;
            }
            int elapsedRealtime = (int) SystemClock.elapsedRealtime();
            f11329c = elapsedRealtime;
            return elapsedRealtime;
        }

        public final void clear() {
            fh.this.clear();
        }

        public final boolean contains(Object obj) {
            return fh.this.containsKey(obj);
        }

        public final Iterator<K> iterator() {
            return new fh<K, V>.c<K>() {

                /* renamed from: a  reason: collision with root package name */
                public static int f11331a;

                /* renamed from: e  reason: collision with root package name */
                public static int f11332e;

                {
                    fh fhVar = fh.this;
                }

                public static int a() {
                    int i6 = f11331a;
                    int i9 = i6 % 5093349;
                    f11331a = i6 + 1;
                    if (i9 != 0) {
                        return f11332e;
                    }
                    int i10 = (int) Runtime.getRuntime().totalMemory();
                    f11332e = i10;
                    return i10;
                }

                public final K next() {
                    return b().f11319h;
                }
            };
        }

        public final boolean remove(Object obj) {
            if (fh.this.d(obj) != null) {
                return true;
            }
            return false;
        }

        public final int size() {
            return fh.this.f11297d;
        }
    }

    public fh() {
        this(f11293b, true);
    }

    private b<K, V> b(K k2, boolean z9) {
        int i6;
        b<K, V> bVar;
        Comparator<? super K> comparator = this.f11298e;
        b<K, V> bVar2 = this.f11300g;
        if (bVar2 != null) {
            Comparable comparable = comparator == f11293b ? (Comparable) k2 : null;
            while (true) {
                if (comparable != null) {
                    i6 = comparable.compareTo(bVar2.f11319h);
                } else {
                    i6 = comparator.compare(k2, bVar2.f11319h);
                }
                if (i6 != 0) {
                    b<K, V> bVar3 = i6 < 0 ? bVar2.f11316d : bVar2.f11314b;
                    if (bVar3 == null) {
                        break;
                    }
                    bVar2 = bVar3;
                } else {
                    return bVar2;
                }
            }
        } else {
            i6 = 0;
        }
        if (!z9) {
            return null;
        }
        b<K, V> bVar4 = this.f11295a;
        if (bVar2 != null) {
            bVar = new b<>(this.f11299f, bVar2, k2, bVar4, bVar4.f11317e);
            if (i6 < 0) {
                bVar2.f11316d = bVar;
            } else {
                bVar2.f11314b = bVar;
            }
            d(bVar2, true);
        } else if (comparator != f11293b || (k2 instanceof Comparable)) {
            bVar = new b<>(this.f11299f, bVar2, k2, bVar4, bVar4.f11317e);
            this.f11300g = bVar;
        } else {
            throw new ClassCastException(k2.getClass().getName().concat(" is not Comparable"));
        }
        this.f11297d++;
        this.f11296c++;
        return bVar;
    }

    private b<K, V> c(Object obj) {
        if (obj != null) {
            try {
                return b(obj, false);
            } catch (ClassCastException unused) {
            }
        }
        return null;
    }

    private void e(b<K, V> bVar) {
        int i6;
        int i9;
        b<K, V> bVar2 = bVar.f11316d;
        b<K, V> bVar3 = bVar.f11314b;
        b<K, V> bVar4 = bVar3.f11316d;
        b<K, V> bVar5 = bVar3.f11314b;
        bVar.f11314b = bVar4;
        if (bVar4 != null) {
            bVar4.f11315c = bVar;
        }
        d(bVar, bVar3);
        bVar3.f11316d = bVar;
        bVar.f11315c = bVar3;
        int i10 = 0;
        if (bVar2 != null) {
            i6 = bVar2.f11320i;
        } else {
            i6 = 0;
        }
        if (bVar4 != null) {
            i9 = bVar4.f11320i;
        } else {
            i9 = 0;
        }
        int max = Math.max(i6, i9) + 1;
        bVar.f11320i = max;
        if (bVar5 != null) {
            i10 = bVar5.f11320i;
        }
        bVar3.f11320i = Math.max(max, i10) + 1;
    }

    private void readObject(ObjectInputStream objectInputStream) {
        throw new InvalidObjectException("Deserialization is unsupported");
    }

    private Object writeReplace() {
        return new LinkedHashMap(this);
    }

    public final void clear() {
        this.f11300g = null;
        this.f11297d = 0;
        this.f11296c++;
        b<K, V> bVar = this.f11295a;
        bVar.f11317e = bVar;
        bVar.f11313a = bVar;
    }

    public final boolean containsKey(Object obj) {
        if (c(obj) != null) {
            return true;
        }
        return false;
    }

    public final b<K, V> d(Object obj) {
        b<K, V> c9 = c(obj);
        if (c9 != null) {
            b(c9, true);
        }
        return c9;
    }

    public final Set<Map.Entry<K, V>> entrySet() {
        fh<K, V>.a aVar = this.j;
        if (aVar != null) {
            return aVar;
        }
        fh<K, V>.a aVar2 = new a();
        this.j = aVar2;
        return aVar2;
    }

    public final V get(Object obj) {
        b c9 = c(obj);
        if (c9 != null) {
            return c9.f11318f;
        }
        return null;
    }

    public final Set<K> keySet() {
        fh<K, V>.d dVar = this.f11301i;
        if (dVar != null) {
            return dVar;
        }
        fh<K, V>.d dVar2 = new d();
        this.f11301i = dVar2;
        return dVar2;
    }

    public final V put(K k2, V v9) {
        if (k2 == null) {
            throw new NullPointerException("key == null");
        } else if (v9 != null || this.f11299f) {
            b b9 = b(k2, true);
            V v10 = b9.f11318f;
            b9.f11318f = v9;
            return v10;
        } else {
            throw new NullPointerException("value == null");
        }
    }

    public final V remove(Object obj) {
        b d9 = d(obj);
        if (d9 != null) {
            return d9.f11318f;
        }
        return null;
    }

    public final int size() {
        return this.f11297d;
    }

    public fh(byte b9) {
        this(f11293b, false);
    }

    public final b<K, V> c(Map.Entry<?, ?> entry) {
        b<K, V> c9 = c((Object) entry.getKey());
        if (c9 == null) {
            return null;
        }
        V v9 = c9.f11318f;
        V value = entry.getValue();
        if (v9 == value || (v9 != null && v9.equals(value))) {
            return c9;
        }
        return null;
    }

    private fh(Comparator<? super K> comparator, boolean z9) {
        this.f11297d = 0;
        this.f11296c = 0;
        this.f11298e = comparator == null ? f11293b : comparator;
        this.f11299f = z9;
        this.f11295a = new b<>(z9);
    }

    private void d(b<K, V> bVar, b<K, V> bVar2) {
        b<K, V> bVar3 = bVar.f11315c;
        bVar.f11315c = null;
        if (bVar2 != null) {
            bVar2.f11315c = bVar3;
        }
        if (bVar3 == null) {
            this.f11300g = bVar2;
        } else if (bVar3.f11316d == bVar) {
            bVar3.f11316d = bVar2;
        } else if (f11294h || bVar3.f11314b == bVar) {
            bVar3.f11314b = bVar2;
        } else {
            throw new AssertionError();
        }
    }

    public static final class b<K, V> implements Map.Entry<K, V> {
        private static final byte[] $$a = null;
        private static final int $$b = 0;

        /* renamed from: g  reason: collision with root package name */
        public static int f11310g;
        public static int j;

        /* renamed from: k  reason: collision with root package name */
        private static int f11311k = 1;

        /* renamed from: n  reason: collision with root package name */
        private static int f11312n = 0;

        /* renamed from: a  reason: collision with root package name */
        b<K, V> f11313a;

        /* renamed from: b  reason: collision with root package name */
        b<K, V> f11314b;

        /* renamed from: c  reason: collision with root package name */
        b<K, V> f11315c;

        /* renamed from: d  reason: collision with root package name */
        b<K, V> f11316d;

        /* renamed from: e  reason: collision with root package name */
        b<K, V> f11317e;

        /* renamed from: f  reason: collision with root package name */
        V f11318f;

        /* renamed from: h  reason: collision with root package name */
        final K f11319h;

        /* renamed from: i  reason: collision with root package name */
        int f11320i;

        /* renamed from: l  reason: collision with root package name */
        private boolean f11321l;

        static {
            init$0();
        }

        public b(boolean z9) {
            this.f11319h = null;
            this.f11321l = z9;
            this.f11317e = this;
            this.f11313a = this;
        }

        public static int d() {
            int i6 = j;
            int i9 = i6 % 6866969;
            j = i6 + 1;
            if (i9 != 0) {
                return f11310g;
            }
            int id2 = (int) Thread.currentThread().getId();
            f11310g = id2;
            return id2;
        }

        public static void e(long j5, long j9) {
            int i6 = f11311k;
            int i9 = i6 & 27;
            int i10 = (((i6 ^ 27) | i9) << 1) - ((i6 | 27) & (~i9));
            f11312n = i10 % 128;
            Class<bu.a> cls = bu.a.class;
            if (i10 % 2 == 0) {
                Object obj = cls.getField("c").get((Object) null);
                int i11 = f11311k;
                f11312n = (((i11 | 11) << 1) - (i11 ^ 11)) % 128;
                try {
                    Object[] objArr = new Object[2];
                    objArr[1] = obj;
                    objArr[0] = null;
                    byte[] bArr = $$a;
                    byte b9 = (byte) (-bArr[9]);
                    byte b10 = (byte) (b9 - 1);
                    Object[] objArr2 = new Object[1];
                    m(b9, b10, (byte) b10, objArr2);
                    Class<?> cls2 = Class.forName((String) objArr2[0]);
                    byte b11 = bArr[9];
                    byte b12 = (byte) (-b11);
                    Object[] objArr3 = new Object[1];
                    m((byte) (b11 + 1), b12, (byte) b12, objArr3);
                    Method method = cls2.getMethod((String) objArr3[0], new Class[]{Context.class, cls});
                    method.setAccessible(true);
                    method.invoke((Object) null, objArr);
                    int i12 = f11311k;
                    int i13 = ((i12 ^ 47) | (i12 & 47)) << 1;
                    int i14 = -(((~i12) & 47) | (i12 & -48));
                    f11312n = ((i13 & i14) + (i14 | i13)) % 128;
                } catch (Throwable th) {
                    Throwable cause = th.getCause();
                    if (cause != null) {
                        throw cause;
                    }
                    throw th;
                }
            } else {
                cls.getField("c").get((Object) null);
                throw null;
            }
        }

        public static void init$0() {
            $$a = new byte[]{58, -68, -98, -33, 9, -5, -66, 53, -8, -1, -1, 12, -18, -5, -56, 66, -18, 4, -64, Framer.STDOUT_FRAME_PREFIX, 16};
            $$b = 206;
        }

        /* JADX WARNING: Removed duplicated region for block: B:8:0x002a  */
        /* Code decompiled incorrectly, please refer to instructions dump. */
        private static void m(int r6, int r7, int r8, java.lang.Object[] r9) {
            /*
                int r6 = r6 * 17
                int r6 = 20 - r6
                byte[] r0 = $$a
                int r8 = r8 * 17
                int r8 = 18 - r8
                int r7 = r7 * 2
                int r7 = 99 - r7
                byte[] r1 = new byte[r8]
                r2 = 0
                if (r0 != 0) goto L_0x0018
                r7 = r6
                r3 = r0
                r4 = 0
                r0 = r8
                goto L_0x0032
            L_0x0018:
                r3 = 0
            L_0x0019:
                byte r4 = (byte) r7
                int r6 = r6 + 1
                r1[r3] = r4
                int r3 = r3 + 1
                if (r3 != r8) goto L_0x002a
                java.lang.String r6 = new java.lang.String
                r6.<init>(r1, r2)
                r9[r2] = r6
                return
            L_0x002a:
                byte r4 = r0[r6]
                r5 = r7
                r7 = r6
                r6 = r4
                r4 = r3
                r3 = r0
                r0 = r5
            L_0x0032:
                int r0 = r0 + r6
                int r6 = r0 + 3
                r0 = r3
                r3 = r4
                r5 = r7
                r7 = r6
                r6 = r5
                goto L_0x0019
            */
            throw new UnsupportedOperationException("Method not decompiled: com.facetec.sdk.fh.b.m(int, int, int, java.lang.Object[]):void");
        }

        public final boolean equals(Object obj) {
            if (obj instanceof Map.Entry) {
                Map.Entry entry = (Map.Entry) obj;
                K k2 = this.f11319h;
                if (k2 != null ? k2.equals(entry.getKey()) : entry.getKey() == null) {
                    V v9 = this.f11318f;
                    if (v9 == null) {
                        if (entry.getValue() == null) {
                            return true;
                        }
                    } else if (v9.equals(entry.getValue())) {
                        return true;
                    }
                }
            }
            return false;
        }

        public final K getKey() {
            return this.f11319h;
        }

        public final V getValue() {
            return this.f11318f;
        }

        public final int hashCode() {
            int i6;
            K k2 = this.f11319h;
            int i9 = 0;
            if (k2 == null) {
                i6 = 0;
            } else {
                i6 = k2.hashCode();
            }
            V v9 = this.f11318f;
            if (v9 != null) {
                i9 = v9.hashCode();
            }
            return i6 ^ i9;
        }

        public final V setValue(V v9) {
            if (v9 != null || this.f11321l) {
                V v10 = this.f11318f;
                this.f11318f = v9;
                return v10;
            }
            throw new NullPointerException("value == null");
        }

        public final String toString() {
            StringBuilder sb = new StringBuilder();
            sb.append(this.f11319h);
            sb.append("=");
            sb.append(this.f11318f);
            return sb.toString();
        }

        public b(boolean z9, b<K, V> bVar, K k2, b<K, V> bVar2, b<K, V> bVar3) {
            this.f11315c = bVar;
            this.f11319h = k2;
            this.f11321l = z9;
            this.f11320i = 1;
            this.f11313a = bVar2;
            this.f11317e = bVar3;
            bVar3.f11313a = this;
            bVar2.f11317e = this;
        }
    }

    private void d(b<K, V> bVar, boolean z9) {
        while (bVar != null) {
            b<K, V> bVar2 = bVar.f11316d;
            b<K, V> bVar3 = bVar.f11314b;
            int i6 = 0;
            int i9 = bVar2 != null ? bVar2.f11320i : 0;
            int i10 = bVar3 != null ? bVar3.f11320i : 0;
            int i11 = i9 - i10;
            if (i11 == -2) {
                b<K, V> bVar4 = bVar3.f11316d;
                b<K, V> bVar5 = bVar3.f11314b;
                int i12 = bVar5 != null ? bVar5.f11320i : 0;
                if (bVar4 != null) {
                    i6 = bVar4.f11320i;
                }
                int i13 = i6 - i12;
                if (i13 == -1 || (i13 == 0 && !z9)) {
                    e(bVar);
                } else if (f11294h || i13 == 1) {
                    d(bVar3);
                    e(bVar);
                } else {
                    throw new AssertionError();
                }
                if (z9) {
                    return;
                }
            } else if (i11 == 2) {
                b<K, V> bVar6 = bVar2.f11316d;
                b<K, V> bVar7 = bVar2.f11314b;
                int i14 = bVar7 != null ? bVar7.f11320i : 0;
                if (bVar6 != null) {
                    i6 = bVar6.f11320i;
                }
                int i15 = i6 - i14;
                if (i15 == 1 || (i15 == 0 && !z9)) {
                    d(bVar);
                } else if (f11294h || i15 == -1) {
                    e(bVar2);
                    d(bVar);
                } else {
                    throw new AssertionError();
                }
                if (z9) {
                    return;
                }
            } else if (i11 == 0) {
                bVar.f11320i = i9 + 1;
                if (z9) {
                    return;
                }
            } else if (f11294h || i11 == -1 || i11 == 1) {
                bVar.f11320i = Math.max(i9, i10) + 1;
                if (!z9) {
                    return;
                }
            } else {
                throw new AssertionError();
            }
            bVar = bVar.f11315c;
        }
    }

    public final void b(b<K, V> bVar, boolean z9) {
        int i6;
        if (z9) {
            b<K, V> bVar2 = bVar.f11317e;
            bVar2.f11313a = bVar.f11313a;
            bVar.f11313a.f11317e = bVar2;
        }
        b<K, V> bVar3 = bVar.f11316d;
        b<K, V> bVar4 = bVar.f11314b;
        b<K, V> bVar5 = bVar.f11315c;
        int i9 = 0;
        if (bVar3 == null || bVar4 == null) {
            if (bVar3 != null) {
                d(bVar, bVar3);
                bVar.f11316d = null;
            } else if (bVar4 != null) {
                d(bVar, bVar4);
                bVar.f11314b = null;
            } else {
                d(bVar, (b<K, V>) null);
            }
            d(bVar5, false);
            this.f11297d--;
            this.f11296c++;
            return;
        }
        if (bVar3.f11320i > bVar4.f11320i) {
            b<K, V> bVar6 = bVar3.f11314b;
            while (true) {
                b<K, V> bVar7 = bVar6;
                bVar4 = bVar3;
                bVar3 = bVar7;
                if (bVar3 == null) {
                    break;
                }
                bVar6 = bVar3.f11314b;
            }
        } else {
            while (true) {
                b<K, V> bVar8 = bVar4.f11316d;
                if (bVar8 == null) {
                    break;
                }
                bVar4 = bVar8;
            }
        }
        b(bVar4, false);
        b<K, V> bVar9 = bVar.f11316d;
        if (bVar9 != null) {
            i6 = bVar9.f11320i;
            bVar4.f11316d = bVar9;
            bVar9.f11315c = bVar4;
            bVar.f11316d = null;
        } else {
            i6 = 0;
        }
        b<K, V> bVar10 = bVar.f11314b;
        if (bVar10 != null) {
            i9 = bVar10.f11320i;
            bVar4.f11314b = bVar10;
            bVar10.f11315c = bVar4;
            bVar.f11314b = null;
        }
        bVar4.f11320i = Math.max(i6, i9) + 1;
        d(bVar, bVar4);
    }

    private void d(b<K, V> bVar) {
        b<K, V> bVar2 = bVar.f11316d;
        b<K, V> bVar3 = bVar.f11314b;
        b<K, V> bVar4 = bVar2.f11316d;
        b<K, V> bVar5 = bVar2.f11314b;
        bVar.f11316d = bVar5;
        if (bVar5 != null) {
            bVar5.f11315c = bVar;
        }
        d(bVar, bVar2);
        bVar2.f11314b = bVar;
        bVar.f11315c = bVar2;
        int i6 = 0;
        int max = Math.max(bVar3 != null ? bVar3.f11320i : 0, bVar5 != null ? bVar5.f11320i : 0) + 1;
        bVar.f11320i = max;
        if (bVar4 != null) {
            i6 = bVar4.f11320i;
        }
        bVar2.f11320i = Math.max(max, i6) + 1;
    }
}
