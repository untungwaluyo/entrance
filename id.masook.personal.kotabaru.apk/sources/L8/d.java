package L8;

import B1.l;
import F3.e;
import K5.h;
import U3.a;
import android.os.Looper;
import java.lang.reflect.InvocationTargetException;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.CopyOnWriteArrayList;
import java.util.concurrent.ExecutorService;
import java.util.logging.Level;
import org.greenrobot.eventbus.android.AndroidComponentsImpl;

public final class d {

    /* renamed from: q  reason: collision with root package name */
    public static volatile d f3831q;

    /* renamed from: r  reason: collision with root package name */
    public static final e f3832r;

    /* renamed from: s  reason: collision with root package name */
    public static final HashMap f3833s = new HashMap();

    /* renamed from: a  reason: collision with root package name */
    public final HashMap f3834a;

    /* renamed from: b  reason: collision with root package name */
    public final HashMap f3835b;

    /* renamed from: c  reason: collision with root package name */
    public final ConcurrentHashMap f3836c;

    /* renamed from: d  reason: collision with root package name */
    public final l f3837d = new l(4);

    /* renamed from: e  reason: collision with root package name */
    public final z4.d f3838e;

    /* renamed from: f  reason: collision with root package name */
    public final f f3839f;

    /* renamed from: g  reason: collision with root package name */
    public final a f3840g;

    /* renamed from: h  reason: collision with root package name */
    public final a f3841h;

    /* renamed from: i  reason: collision with root package name */
    public final m f3842i;
    public final ExecutorService j;

    /* renamed from: k  reason: collision with root package name */
    public final boolean f3843k;

    /* renamed from: l  reason: collision with root package name */
    public final boolean f3844l;

    /* renamed from: m  reason: collision with root package name */
    public final boolean f3845m;

    /* renamed from: n  reason: collision with root package name */
    public final boolean f3846n;

    /* renamed from: o  reason: collision with root package name */
    public final boolean f3847o;

    /* renamed from: p  reason: collision with root package name */
    public final g f3848p;

    /* JADX WARNING: type inference failed for: r0v0, types: [L8.e, java.lang.Object] */
    static {
        ? obj = new Object();
        obj.f3850a = e.f3849b;
        f3832r = obj;
    }

    /* JADX WARNING: type inference failed for: r1v5, types: [L8.m, java.lang.Object] */
    public d() {
        g gVar;
        boolean z9;
        z4.d dVar;
        e eVar = f3832r;
        eVar.getClass();
        AndroidComponentsImpl androidComponentsImpl = AndroidComponentsImpl.f21361c;
        if (androidComponentsImpl != null) {
            gVar = androidComponentsImpl.f21362a;
        } else {
            gVar = new e(9);
        }
        this.f3848p = gVar;
        this.f3834a = new HashMap();
        this.f3835b = new HashMap();
        this.f3836c = new ConcurrentHashMap();
        if (androidComponentsImpl != null) {
            z9 = true;
        } else {
            z9 = false;
        }
        f fVar = null;
        if (z9) {
            dVar = androidComponentsImpl.f21363b;
        } else {
            dVar = null;
        }
        this.f3838e = dVar;
        this.f3839f = dVar != null ? new f(this, Looper.getMainLooper()) : fVar;
        this.f3840g = new a(this);
        this.f3841h = new a(this);
        this.f3842i = new Object();
        this.f3843k = true;
        this.f3844l = true;
        this.f3845m = true;
        this.f3846n = true;
        this.f3847o = true;
        this.j = eVar.f3850a;
    }

    public static void a(ArrayList arrayList, Class[] clsArr) {
        for (Class cls : clsArr) {
            if (!arrayList.contains(cls)) {
                arrayList.add(cls);
                a(arrayList, cls.getInterfaces());
            }
        }
    }

    public static d b() {
        d dVar = f3831q;
        if (dVar == null) {
            synchronized (d.class) {
                try {
                    dVar = f3831q;
                    if (dVar == null) {
                        dVar = new d();
                        f3831q = dVar;
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
        }
        return dVar;
    }

    public final void c(i iVar) {
        Object obj = iVar.f3858a;
        n nVar = iVar.f3859b;
        iVar.f3858a = null;
        iVar.f3859b = null;
        iVar.f3860c = null;
        ArrayList arrayList = i.f3857d;
        synchronized (arrayList) {
            if (arrayList.size() < 10000) {
                arrayList.add(iVar);
            }
        }
        if (nVar.f3874c) {
            d(nVar, obj);
        }
    }

    public final void d(n nVar, Object obj) {
        try {
            nVar.f3873b.f3864a.invoke(nVar.f3872a, new Object[]{obj});
        } catch (InvocationTargetException e9) {
            Throwable cause = e9.getCause();
            boolean z9 = obj instanceof k;
            boolean z10 = this.f3843k;
            g gVar = this.f3848p;
            if (!z9) {
                if (z10) {
                    Level level = Level.SEVERE;
                    gVar.q(level, "Could not dispatch event: " + obj.getClass() + " to subscribing class " + nVar.f3872a.getClass(), cause);
                }
                if (this.f3845m) {
                    e(new k(cause, obj, nVar.f3872a));
                }
            } else if (z10) {
                Level level2 = Level.SEVERE;
                gVar.q(level2, "SubscriberExceptionEvent subscriber " + nVar.f3872a.getClass() + " threw an exception", cause);
                k kVar = (k) obj;
                gVar.q(level2, "Initial event " + kVar.f3862b + " caused exception in " + kVar.f3863c, kVar.f3861a);
            }
        } catch (IllegalAccessException e10) {
            throw new IllegalStateException("Unexpected exception", e10);
        }
    }

    public final void e(Object obj) {
        boolean z9;
        c cVar = (c) this.f3837d.get();
        ArrayList arrayList = cVar.f3827a;
        arrayList.add(obj);
        if (!cVar.f3828b) {
            if (this.f3838e == null || Looper.getMainLooper() == Looper.myLooper()) {
                z9 = true;
            } else {
                z9 = false;
            }
            cVar.f3829c = z9;
            cVar.f3828b = true;
            while (!arrayList.isEmpty()) {
                try {
                    f(arrayList.remove(0), cVar);
                } finally {
                    cVar.f3828b = false;
                    cVar.f3829c = false;
                }
            }
        }
    }

    public final void f(Object obj, c cVar) {
        boolean z9;
        ArrayList arrayList;
        Class<?> cls = obj.getClass();
        if (this.f3847o) {
            HashMap hashMap = f3833s;
            synchronized (hashMap) {
                try {
                    List list = (List) hashMap.get(cls);
                    arrayList = list;
                    if (list == null) {
                        ArrayList arrayList2 = new ArrayList();
                        for (Class<?> cls2 = cls; cls2 != null; cls2 = cls2.getSuperclass()) {
                            arrayList2.add(cls2);
                            a(arrayList2, cls2.getInterfaces());
                        }
                        f3833s.put(cls, arrayList2);
                        arrayList = arrayList2;
                    }
                } catch (Throwable th) {
                    while (true) {
                        throw th;
                    }
                }
            }
            int size = arrayList.size();
            z9 = false;
            for (int i6 = 0; i6 < size; i6++) {
                z9 |= g(obj, cVar, (Class) arrayList.get(i6));
            }
        } else {
            z9 = g(obj, cVar, cls);
        }
        if (!z9) {
            if (this.f3844l) {
                g gVar = this.f3848p;
                Level level = Level.FINE;
                gVar.c(level, "No subscribers registered for event " + cls);
            }
            if (this.f3846n && cls != h.class && cls != k.class) {
                e(new h(obj, 0));
            }
        }
    }

    public final boolean g(Object obj, c cVar, Class cls) {
        CopyOnWriteArrayList copyOnWriteArrayList;
        synchronized (this) {
            copyOnWriteArrayList = (CopyOnWriteArrayList) this.f3834a.get(cls);
        }
        if (copyOnWriteArrayList == null || copyOnWriteArrayList.isEmpty()) {
            return false;
        }
        Iterator it = copyOnWriteArrayList.iterator();
        while (it.hasNext()) {
            cVar.f3830d = obj;
            h((n) it.next(), obj, cVar.f3829c);
        }
        return true;
    }

    public final void h(n nVar, Object obj, boolean z9) {
        int i6 = b.f3826a[nVar.f3873b.f3865b.ordinal()];
        if (i6 != 1) {
            f fVar = this.f3839f;
            if (i6 != 2) {
                if (i6 != 3) {
                    if (i6 != 4) {
                        if (i6 == 5) {
                            a aVar = this.f3841h;
                            aVar.getClass();
                            ((h) aVar.f5570b).v(i.a(nVar, obj));
                            ((d) aVar.f5571c).j.execute(aVar);
                            return;
                        }
                        throw new IllegalStateException("Unknown thread mode: " + nVar.f3873b.f3865b);
                    } else if (z9) {
                        a aVar2 = this.f3840g;
                        aVar2.getClass();
                        i a3 = i.a(nVar, obj);
                        synchronized (aVar2) {
                            try {
                                aVar2.f3823a.v(a3);
                                if (!aVar2.f3825c) {
                                    aVar2.f3825c = true;
                                    aVar2.f3824b.j.execute(aVar2);
                                }
                            } catch (Throwable th) {
                                throw th;
                            }
                        }
                    } else {
                        d(nVar, obj);
                    }
                } else if (fVar != null) {
                    fVar.a(nVar, obj);
                } else {
                    d(nVar, obj);
                }
            } else if (z9) {
                d(nVar, obj);
            } else {
                fVar.a(nVar, obj);
            }
        } else {
            d(nVar, obj);
        }
    }

    /* JADX WARNING: Can't wrap try/catch for region: R(3:14|15|16) */
    /* JADX WARNING: Code restructure failed: missing block: B:15:?, code lost:
        r6 = ((java.lang.Class) r4.f1953f).getMethods();
     */
    /* JADX WARNING: Code restructure failed: missing block: B:16:0x0045, code lost:
        r4.f1948a = true;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:54:0x00f3, code lost:
        r0 = move-exception;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:56:0x010d, code lost:
        throw new java.lang.RuntimeException(kotlin.jvm.internal.j.f("Could not inspect methods of ".concat(((java.lang.Class) r4.f1953f).getName()), ". Please make this class visible to EventBus annotation processor to avoid reflection."), r0);
     */
    /* JADX WARNING: Failed to process nested try/catch */
    /* JADX WARNING: Missing exception handler attribute for start block: B:14:0x003d */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final void i(java.lang.Object r19) {
        /*
            r18 = this;
            r1 = r18
            r0 = 1
            boolean r2 = com.bumptech.glide.c.i()
            if (r2 == 0) goto L_0x0014
            org.greenrobot.eventbus.android.AndroidComponentsImpl r2 = org.greenrobot.eventbus.android.AndroidComponentsImpl.f21361c     // Catch:{ ClassNotFoundException -> 0x000c }
            goto L_0x0014
        L_0x000c:
            java.lang.RuntimeException r0 = new java.lang.RuntimeException
            java.lang.String r2 = "It looks like you are using EventBus on Android, make sure to add the \"eventbus\" Android library to your dependencies."
            r0.<init>(r2)
            throw r0
        L_0x0014:
            java.lang.Class r2 = r19.getClass()
            L8.m r3 = r1.f3842i
            r3.getClass()
            java.util.concurrent.ConcurrentHashMap r3 = L8.m.f3870a
            java.lang.Object r4 = r3.get(r2)
            java.util.List r4 = (java.util.List) r4
            if (r4 == 0) goto L_0x0029
            goto L_0x011b
        L_0x0029:
            H2.q r4 = L8.m.b()
            r4.f1953f = r2
            r5 = 0
            r4.f1948a = r5
        L_0x0032:
            java.lang.Object r6 = r4.f1953f
            java.lang.Class r6 = (java.lang.Class) r6
            if (r6 == 0) goto L_0x010e
            java.lang.reflect.Method[] r6 = r6.getDeclaredMethods()     // Catch:{ all -> 0x003d }
            goto L_0x0047
        L_0x003d:
            java.lang.Object r6 = r4.f1953f     // Catch:{ LinkageError -> 0x00f3 }
            java.lang.Class r6 = (java.lang.Class) r6     // Catch:{ LinkageError -> 0x00f3 }
            java.lang.reflect.Method[] r6 = r6.getMethods()     // Catch:{ LinkageError -> 0x00f3 }
            r4.f1948a = r0
        L_0x0047:
            int r7 = r6.length
            r8 = 0
        L_0x0049:
            if (r8 >= r7) goto L_0x00b8
            r10 = r6[r8]
            int r9 = r10.getModifiers()
            r11 = r9 & 1
            if (r11 == 0) goto L_0x00b5
            r9 = r9 & 5192(0x1448, float:7.276E-42)
            if (r9 != 0) goto L_0x00b5
            java.lang.Class[] r9 = r10.getParameterTypes()
            int r11 = r9.length
            if (r11 != r0) goto L_0x00b5
            java.lang.Class<L8.j> r11 = L8.j.class
            java.lang.annotation.Annotation r11 = r10.getAnnotation(r11)
            L8.j r11 = (L8.j) r11
            if (r11 == 0) goto L_0x00b5
            r12 = r9[r5]
            java.lang.Object r9 = r4.f1950c
            java.util.HashMap r9 = (java.util.HashMap) r9
            java.lang.Object r13 = r9.put(r12, r10)
            if (r13 != 0) goto L_0x0078
            r9 = 1
            goto L_0x0092
        L_0x0078:
            boolean r14 = r13 instanceof java.lang.reflect.Method
            if (r14 == 0) goto L_0x008e
            java.lang.reflect.Method r13 = (java.lang.reflect.Method) r13
            boolean r13 = r4.b(r13, r12)
            if (r13 == 0) goto L_0x0088
            r9.put(r12, r4)
            goto L_0x008e
        L_0x0088:
            java.lang.IllegalStateException r0 = new java.lang.IllegalStateException
            r0.<init>()
            throw r0
        L_0x008e:
            boolean r9 = r4.b(r10, r12)
        L_0x0092:
            if (r9 == 0) goto L_0x00b5
            org.greenrobot.eventbus.ThreadMode r13 = r11.threadMode()
            java.lang.Object r9 = r4.f1949b
            r15 = r9
            java.util.ArrayList r15 = (java.util.ArrayList) r15
            L8.l r14 = new L8.l
            int r16 = r11.priority()
            boolean r17 = r11.sticky()
            r9 = r14
            r11 = r12
            r12 = r13
            r13 = r16
            r5 = r14
            r14 = r17
            r9.<init>(r10, r11, r12, r13, r14)
            r15.add(r5)
        L_0x00b5:
            int r8 = r8 + r0
            r5 = 0
            goto L_0x0049
        L_0x00b8:
            boolean r5 = r4.f1948a
            r6 = 0
            if (r5 == 0) goto L_0x00c0
            r4.f1953f = r6
            goto L_0x00f0
        L_0x00c0:
            java.lang.Object r5 = r4.f1953f
            java.lang.Class r5 = (java.lang.Class) r5
            java.lang.Class r5 = r5.getSuperclass()
            r4.f1953f = r5
            java.lang.String r5 = r5.getName()
            java.lang.String r7 = "java."
            boolean r7 = r5.startsWith(r7)
            if (r7 != 0) goto L_0x00ee
            java.lang.String r7 = "javax."
            boolean r7 = r5.startsWith(r7)
            if (r7 != 0) goto L_0x00ee
            java.lang.String r7 = "android."
            boolean r7 = r5.startsWith(r7)
            if (r7 != 0) goto L_0x00ee
            java.lang.String r7 = "androidx."
            boolean r5 = r5.startsWith(r7)
            if (r5 == 0) goto L_0x00f0
        L_0x00ee:
            r4.f1953f = r6
        L_0x00f0:
            r5 = 0
            goto L_0x0032
        L_0x00f3:
            r0 = move-exception
            java.lang.Object r2 = r4.f1953f
            java.lang.Class r2 = (java.lang.Class) r2
            java.lang.String r2 = r2.getName()
            java.lang.String r3 = "Could not inspect methods of "
            java.lang.String r2 = r3.concat(r2)
            java.lang.String r3 = ". Please make this class visible to EventBus annotation processor to avoid reflection."
            java.lang.String r2 = kotlin.jvm.internal.j.f(r2, r3)
            A1.a r3 = new A1.a
            r3.<init>(r2, r0)
            throw r3
        L_0x010e:
            java.util.ArrayList r4 = L8.m.a(r4)
            boolean r0 = r4.isEmpty()
            if (r0 != 0) goto L_0x0138
            r3.put(r2, r4)
        L_0x011b:
            monitor-enter(r18)
            java.util.Iterator r0 = r4.iterator()     // Catch:{ all -> 0x0132 }
        L_0x0120:
            boolean r2 = r0.hasNext()     // Catch:{ all -> 0x0132 }
            if (r2 == 0) goto L_0x0134
            java.lang.Object r2 = r0.next()     // Catch:{ all -> 0x0132 }
            L8.l r2 = (L8.l) r2     // Catch:{ all -> 0x0132 }
            r3 = r19
            r1.j(r3, r2)     // Catch:{ all -> 0x0132 }
            goto L_0x0120
        L_0x0132:
            r0 = move-exception
            goto L_0x0136
        L_0x0134:
            monitor-exit(r18)     // Catch:{ all -> 0x0132 }
            return
        L_0x0136:
            monitor-exit(r18)     // Catch:{ all -> 0x0132 }
            throw r0
        L_0x0138:
            A1.a r0 = new A1.a
            java.lang.StringBuilder r3 = new java.lang.StringBuilder
            java.lang.String r4 = "Subscriber "
            r3.<init>(r4)
            r3.append(r2)
            java.lang.String r2 = " and its super classes have no public methods with the @Subscribe annotation"
            r3.append(r2)
            java.lang.String r2 = r3.toString()
            r0.<init>(r2)
            throw r0
        */
        throw new UnsupportedOperationException("Method not decompiled: L8.d.i(java.lang.Object):void");
    }

    public final void j(Object obj, l lVar) {
        Object value;
        boolean z9;
        Class cls = lVar.f3866c;
        n nVar = new n(obj, lVar);
        HashMap hashMap = this.f3834a;
        CopyOnWriteArrayList copyOnWriteArrayList = (CopyOnWriteArrayList) hashMap.get(cls);
        if (copyOnWriteArrayList == null) {
            copyOnWriteArrayList = new CopyOnWriteArrayList();
            hashMap.put(cls, copyOnWriteArrayList);
        } else if (copyOnWriteArrayList.contains(nVar)) {
            throw new RuntimeException("Subscriber " + obj.getClass() + " already registered to event " + cls);
        }
        int size = copyOnWriteArrayList.size();
        boolean z10 = false;
        int i6 = 0;
        while (true) {
            if (i6 > size) {
                break;
            } else if (i6 == size || lVar.f3867d > ((n) copyOnWriteArrayList.get(i6)).f3873b.f3867d) {
                copyOnWriteArrayList.add(i6, nVar);
            } else {
                i6++;
            }
        }
        copyOnWriteArrayList.add(i6, nVar);
        HashMap hashMap2 = this.f3835b;
        List list = (List) hashMap2.get(obj);
        if (list == null) {
            list = new ArrayList();
            hashMap2.put(obj, list);
        }
        list.add(cls);
        if (lVar.f3868e) {
            ConcurrentHashMap concurrentHashMap = this.f3836c;
            z4.d dVar = this.f3838e;
            if (this.f3847o) {
                for (Map.Entry entry : concurrentHashMap.entrySet()) {
                    if (cls.isAssignableFrom((Class) entry.getKey()) && (value = entry.getValue()) != null) {
                        if (dVar == null || Looper.getMainLooper() == Looper.myLooper()) {
                            z9 = true;
                        } else {
                            z9 = false;
                        }
                        h(nVar, value, z9);
                    }
                }
                return;
            }
            Object obj2 = concurrentHashMap.get(cls);
            if (obj2 != null) {
                if (dVar == null || Looper.getMainLooper() == Looper.myLooper()) {
                    z10 = true;
                }
                h(nVar, obj2, z10);
            }
        }
    }

    public final synchronized void k(Object obj) {
        try {
            List<Class> list = (List) this.f3835b.get(obj);
            if (list != null) {
                for (Class cls : list) {
                    List list2 = (List) this.f3834a.get(cls);
                    if (list2 != null) {
                        int size = list2.size();
                        int i6 = 0;
                        while (i6 < size) {
                            n nVar = (n) list2.get(i6);
                            if (nVar.f3872a == obj) {
                                nVar.f3874c = false;
                                list2.remove(i6);
                                i6--;
                                size--;
                            }
                            i6++;
                        }
                    }
                }
                this.f3835b.remove(obj);
            } else {
                this.f3848p.c(Level.WARNING, "Subscriber to unregister was not registered before: " + obj.getClass());
            }
        } catch (Throwable th) {
            while (true) {
                throw th;
            }
        }
    }

    public final String toString() {
        return "EventBus[indexCount=0, eventInheritance=" + this.f3847o + "]";
    }
}
