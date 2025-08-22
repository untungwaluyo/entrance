package S4;

import U4.d;
import U4.h;
import U4.j;
import V4.C0220b;
import V4.C0222d;
import V4.C0226h;
import V4.C0230l;
import V4.C0231m;
import V4.C0233o;
import V4.C0234p;
import V4.C0235q;
import V4.C0240w;
import V4.V;
import V4.X;
import V4.f0;
import W1.u;
import Y4.f;
import Z4.a;
import a5.C0263a;
import a5.b;
import a5.c;
import java.io.EOFException;
import java.io.IOException;
import java.io.StringReader;
import java.io.StringWriter;
import java.io.Writer;
import java.math.BigDecimal;
import java.math.BigInteger;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.Objects;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.atomic.AtomicLong;
import java.util.concurrent.atomic.AtomicLongArray;

public final class n {

    /* renamed from: k  reason: collision with root package name */
    public static final i f5296k = i.f5288d;

    /* renamed from: l  reason: collision with root package name */
    public static final h f5297l = h.f5286a;

    /* renamed from: m  reason: collision with root package name */
    public static final z f5298m = z.f5326a;

    /* renamed from: n  reason: collision with root package name */
    public static final z f5299n = z.f5327b;

    /* renamed from: a  reason: collision with root package name */
    public final ThreadLocal f5300a;

    /* renamed from: b  reason: collision with root package name */
    public final ConcurrentHashMap f5301b;

    /* renamed from: c  reason: collision with root package name */
    public final u f5302c;

    /* renamed from: d  reason: collision with root package name */
    public final C0230l f5303d;

    /* renamed from: e  reason: collision with root package name */
    public final List f5304e;

    /* renamed from: f  reason: collision with root package name */
    public final boolean f5305f;

    /* renamed from: g  reason: collision with root package name */
    public final i f5306g;

    /* renamed from: h  reason: collision with root package name */
    public final List f5307h;

    /* renamed from: i  reason: collision with root package name */
    public final List f5308i;
    public final List j;

    /* JADX WARNING: Illegal instructions before constructor call */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public n() {
        /*
            r14 = this;
            U4.d r1 = U4.d.f5582c
            java.util.Map r3 = java.util.Collections.emptyMap()
            java.util.List r8 = java.util.Collections.emptyList()
            java.util.List r9 = java.util.Collections.emptyList()
            java.util.List r10 = java.util.Collections.emptyList()
            java.util.List r13 = java.util.Collections.emptyList()
            S4.i r5 = f5296k
            r6 = 1
            S4.h r2 = f5297l
            r4 = 1
            r7 = 1
            S4.z r11 = f5298m
            S4.z r12 = f5299n
            r0 = r14
            r0.<init>(r1, r2, r3, r4, r5, r6, r7, r8, r9, r10, r11, r12, r13)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: S4.n.<init>():void");
    }

    public static void a(double d9) {
        if (Double.isNaN(d9) || Double.isInfinite(d9)) {
            throw new IllegalArgumentException(d9 + " is not a valid double value as per JSON specification. To override this behavior, use GsonBuilder.serializeSpecialFloatingPointValues() method.");
        }
    }

    public final Object b(Class cls, String str) {
        a aVar = new a(cls);
        Object obj = null;
        if (str != null) {
            C0263a aVar2 = new C0263a(new StringReader(str));
            aVar2.C0(2);
            int i6 = aVar2.f6710o;
            boolean z9 = true;
            if (i6 == 2) {
                aVar2.f6710o = 1;
            }
            try {
                aVar2.z0();
                z9 = false;
                B c9 = c(aVar);
                Class cls2 = aVar.f6647a;
                Object b9 = c9.b(aVar2);
                Class m4 = h.m(cls2);
                if (b9 != null) {
                    if (!m4.isInstance(b9)) {
                        throw new ClassCastException("Type adapter '" + c9 + "' returned wrong type; requested " + cls2 + " but got instance of " + b9.getClass() + "\nVerify that the adapter was registered for the correct type.");
                    }
                }
                aVar2.C0(i6);
                obj = b9;
            } catch (EOFException e9) {
                if (z9) {
                    aVar2.C0(i6);
                } else {
                    throw new RuntimeException(e9);
                }
            } catch (IllegalStateException e10) {
                throw new RuntimeException(e10);
            } catch (IOException e11) {
                throw new RuntimeException(e11);
            } catch (AssertionError e12) {
                throw new AssertionError("AssertionError (GSON 2.13.1): " + e12.getMessage(), e12);
            } catch (Throwable th) {
                aVar2.C0(i6);
                throw th;
            }
            if (obj != null) {
                try {
                    if (aVar2.z0() != 10) {
                        throw new RuntimeException("JSON document was not fully consumed.");
                    }
                } catch (c e13) {
                    throw new RuntimeException(e13);
                } catch (IOException e14) {
                    throw new RuntimeException(e14);
                }
            }
        }
        return obj;
    }

    public final B c(a aVar) {
        boolean z9;
        Objects.requireNonNull(aVar, "type must not be null");
        ConcurrentHashMap concurrentHashMap = this.f5301b;
        B b9 = (B) concurrentHashMap.get(aVar);
        if (b9 != null) {
            return b9;
        }
        ThreadLocal threadLocal = this.f5300a;
        Map map = (Map) threadLocal.get();
        if (map == null) {
            map = new HashMap();
            threadLocal.set(map);
            z9 = true;
        } else {
            B b10 = (B) map.get(aVar);
            if (b10 != null) {
                return b10;
            }
            z9 = false;
        }
        try {
            m mVar = new m();
            map.put(aVar, mVar);
            Iterator it = this.f5304e.iterator();
            B b11 = null;
            while (true) {
                if (!it.hasNext()) {
                    break;
                }
                b11 = ((C) it.next()).a(this, aVar);
                if (b11 != null) {
                    if (mVar.f5295a == null) {
                        mVar.f5295a = b11;
                        map.put(aVar, b11);
                    } else {
                        throw new AssertionError("Delegate is already set");
                    }
                }
            }
            if (b11 != null) {
                if (z9) {
                    concurrentHashMap.putAll(map);
                }
                return b11;
            }
            throw new IllegalArgumentException("GSON (2.13.1) cannot handle " + aVar);
        } finally {
            if (z9) {
                threadLocal.remove();
            }
        }
    }

    /* JADX WARNING: Code restructure failed: missing block: B:12:0x0056, code lost:
        if (r4 == r8) goto L_0x0058;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:4:0x0021, code lost:
        if (r4 == r8) goto L_0x0058;
     */
    /* JADX WARNING: Removed duplicated region for block: B:17:0x0066  */
    /* JADX WARNING: Removed duplicated region for block: B:25:0x007b  */
    /* JADX WARNING: Removed duplicated region for block: B:27:0x0080  */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final S4.B d(S4.C r8, Z4.a r9) {
        /*
            r7 = this;
            java.lang.String r0 = "skipPast must not be null"
            java.util.Objects.requireNonNull(r8, r0)
            java.lang.String r0 = "type must not be null"
            java.util.Objects.requireNonNull(r9, r0)
            V4.l r0 = r7.f5303d
            r0.getClass()
            V4.k r1 = V4.C0230l.f6050c
            r2 = 1
            if (r8 != r1) goto L_0x0015
            goto L_0x0058
        L_0x0015:
            java.util.concurrent.ConcurrentHashMap r1 = r0.f6053b
            java.lang.Class r3 = r9.f6647a
            java.lang.Object r4 = r1.get(r3)
            S4.C r4 = (S4.C) r4
            if (r4 == 0) goto L_0x0024
            if (r4 != r8) goto L_0x0059
            goto L_0x0058
        L_0x0024:
            java.lang.Class<T4.a> r4 = T4.a.class
            java.lang.annotation.Annotation r4 = r3.getAnnotation(r4)
            T4.a r4 = (T4.a) r4
            if (r4 != 0) goto L_0x002f
            goto L_0x0059
        L_0x002f:
            java.lang.Class r4 = r4.value()
            java.lang.Class<S4.C> r5 = S4.C.class
            boolean r5 = r5.isAssignableFrom(r4)
            if (r5 != 0) goto L_0x003c
            goto L_0x0059
        L_0x003c:
            W1.u r5 = r0.f6052a
            Z4.a r6 = new Z4.a
            r6.<init>(r4)
            U4.o r4 = r5.c(r6, r2)
            java.lang.Object r4 = r4.d()
            S4.C r4 = (S4.C) r4
            java.lang.Object r1 = r1.putIfAbsent(r3, r4)
            S4.C r1 = (S4.C) r1
            if (r1 == 0) goto L_0x0056
            r4 = r1
        L_0x0056:
            if (r4 != r8) goto L_0x0059
        L_0x0058:
            r8 = r0
        L_0x0059:
            java.util.List r0 = r7.f5304e
            java.util.Iterator r0 = r0.iterator()
            r1 = 0
        L_0x0060:
            boolean r3 = r0.hasNext()
            if (r3 == 0) goto L_0x0079
            java.lang.Object r3 = r0.next()
            S4.C r3 = (S4.C) r3
            if (r1 != 0) goto L_0x0072
            if (r3 != r8) goto L_0x0060
            r1 = 1
            goto L_0x0060
        L_0x0072:
            S4.B r3 = r3.a(r7, r9)
            if (r3 == 0) goto L_0x0060
            return r3
        L_0x0079:
            if (r1 != 0) goto L_0x0080
            S4.B r8 = r7.c(r9)
            return r8
        L_0x0080:
            java.lang.IllegalArgumentException r8 = new java.lang.IllegalArgumentException
            java.lang.StringBuilder r0 = new java.lang.StringBuilder
            java.lang.String r1 = "GSON cannot serialize or deserialize "
            r0.<init>(r1)
            r0.append(r9)
            java.lang.String r9 = r0.toString()
            r8.<init>(r9)
            throw r8
        */
        throw new UnsupportedOperationException("Method not decompiled: S4.n.d(S4.C, Z4.a):S4.B");
    }

    public final b e(Writer writer) {
        b bVar = new b(writer);
        bVar.y(this.f5306g);
        bVar.f6722i = this.f5305f;
        bVar.n0(2);
        bVar.f6723k = false;
        return bVar;
    }

    public final String f(Object obj) {
        if (obj == null) {
            StringWriter stringWriter = new StringWriter();
            try {
                g(e(stringWriter));
                return stringWriter.toString();
            } catch (IOException e9) {
                throw new RuntimeException(e9);
            }
        } else {
            Class<?> cls = obj.getClass();
            StringWriter stringWriter2 = new StringWriter();
            try {
                h(obj, cls, e(stringWriter2));
                return stringWriter2.toString();
            } catch (IOException e10) {
                throw new RuntimeException(e10);
            }
        }
    }

    public final void g(b bVar) {
        s sVar = s.f5323a;
        int i6 = bVar.f6721h;
        boolean z9 = bVar.f6722i;
        boolean z10 = bVar.f6723k;
        bVar.f6722i = this.f5305f;
        bVar.f6723k = false;
        if (i6 == 2) {
            bVar.f6721h = 1;
        }
        try {
            f0.f6040z.getClass();
            C0231m.e(bVar, sVar);
            bVar.n0(i6);
            bVar.f6722i = z9;
            bVar.f6723k = z10;
        } catch (IOException e9) {
            throw new RuntimeException(e9);
        } catch (AssertionError e10) {
            throw new AssertionError("AssertionError (GSON 2.13.1): " + e10.getMessage(), e10);
        } catch (Throwable th) {
            bVar.n0(i6);
            bVar.f6722i = z9;
            bVar.f6723k = z10;
            throw th;
        }
    }

    public final void h(Object obj, Class cls, b bVar) {
        B c9 = c(new a(cls));
        int i6 = bVar.f6721h;
        if (i6 == 2) {
            bVar.f6721h = 1;
        }
        boolean z9 = bVar.f6722i;
        boolean z10 = bVar.f6723k;
        bVar.f6722i = this.f5305f;
        bVar.f6723k = false;
        try {
            c9.c(bVar, obj);
            bVar.n0(i6);
            bVar.f6722i = z9;
            bVar.f6723k = z10;
        } catch (IOException e9) {
            throw new RuntimeException(e9);
        } catch (AssertionError e10) {
            throw new AssertionError("AssertionError (GSON 2.13.1): " + e10.getMessage(), e10);
        } catch (Throwable th) {
            bVar.n0(i6);
            bVar.f6722i = z9;
            bVar.f6723k = z10;
            throw th;
        }
    }

    public final String toString() {
        return "{serializeNulls:false,factories:" + this.f5304e + ",instanceCreators:" + this.f5302c + "}";
    }

    public n(d dVar, h hVar, Map map, boolean z9, i iVar, boolean z10, int i6, List list, List list2, List list3, z zVar, z zVar2, List list4) {
        C0233o oVar;
        B b9;
        C0233o oVar2;
        this.f5300a = new ThreadLocal();
        this.f5301b = new ConcurrentHashMap();
        u uVar = new u(map, z10, list4);
        this.f5302c = uVar;
        this.f5305f = z9;
        this.f5306g = iVar;
        this.f5307h = list;
        this.f5308i = list2;
        this.j = list4;
        ArrayList arrayList = new ArrayList();
        arrayList.add(f0.f6015A);
        if (zVar == z.f5326a) {
            oVar = C0235q.f6063c;
        } else {
            oVar = new C0233o(zVar, 1);
        }
        arrayList.add(oVar);
        arrayList.add(dVar);
        arrayList.addAll(list3);
        arrayList.add(f0.f6031p);
        arrayList.add(f0.f6023g);
        arrayList.add(f0.f6020d);
        arrayList.add(f0.f6021e);
        arrayList.add(f0.f6022f);
        if (i6 == 1) {
            b9 = f0.f6026k;
        } else {
            b9 = new k();
        }
        arrayList.add(new X(Long.TYPE, Long.class, b9));
        arrayList.add(new X(Double.TYPE, Double.class, new j(0)));
        arrayList.add(new X(Float.TYPE, Float.class, new j(1)));
        if (zVar2 == z.f5327b) {
            oVar2 = C0234p.f6061b;
        } else {
            oVar2 = new C0233o(new C0234p(zVar2), 0);
        }
        arrayList.add(oVar2);
        arrayList.add(f0.f6024h);
        arrayList.add(f0.f6025i);
        arrayList.add(new V(AtomicLong.class, new l(b9, 0).a(), 0));
        arrayList.add(new V(AtomicLongArray.class, new l(b9, 1).a(), 0));
        arrayList.add(f0.j);
        arrayList.add(f0.f6027l);
        arrayList.add(f0.f6032q);
        arrayList.add(f0.f6033r);
        arrayList.add(new V(BigDecimal.class, f0.f6028m, 0));
        arrayList.add(new V(BigInteger.class, f0.f6029n, 0));
        arrayList.add(new V(j.class, f0.f6030o, 0));
        arrayList.add(f0.f6034s);
        arrayList.add(f0.f6035t);
        arrayList.add(f0.f6037v);
        arrayList.add(f0.f6038w);
        arrayList.add(f0.f6039y);
        arrayList.add(f0.f6036u);
        arrayList.add(f0.f6018b);
        arrayList.add(C0226h.f6043c);
        arrayList.add(f0.x);
        if (f.f6510a) {
            arrayList.add(f.f6514e);
            arrayList.add(f.f6513d);
            arrayList.add(f.f6515f);
        }
        arrayList.add(C0220b.f6007c);
        arrayList.add(f0.f6017a);
        arrayList.add(new C0222d(uVar, 0));
        arrayList.add(new C0222d(uVar, 1));
        C0230l lVar = new C0230l(uVar);
        this.f5303d = lVar;
        arrayList.add(lVar);
        arrayList.add(f0.f6016B);
        arrayList.add(new C0240w(uVar, hVar, dVar, lVar, list4));
        this.f5304e = Collections.unmodifiableList(arrayList);
    }
}
