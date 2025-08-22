package W1;

import F2.h;
import O3.f;
import Z1.c;
import android.content.Context;
import android.os.Build;
import f3.C0938o;
import java.lang.reflect.Modifier;
import java.util.ArrayDeque;
import java.util.Collection;
import java.util.Collections;
import java.util.HashSet;
import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.WeakHashMap;

public final class u {

    /* renamed from: e  reason: collision with root package name */
    public static volatile u f6189e;

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ int f6190a;

    /* renamed from: b  reason: collision with root package name */
    public boolean f6191b;

    /* renamed from: c  reason: collision with root package name */
    public final Object f6192c;

    /* renamed from: d  reason: collision with root package name */
    public Collection f6193d;

    public u(int i6) {
        this.f6190a = i6;
        switch (i6) {
            case 3:
                this.f6192c = new Object();
                return;
            default:
                this.f6192c = Collections.newSetFromMap(new WeakHashMap());
                this.f6193d = new HashSet();
                return;
        }
    }

    public static String a(Class cls) {
        int modifiers = cls.getModifiers();
        if (Modifier.isInterface(modifiers)) {
            return "Interfaces can't be instantiated! Register an InstanceCreator or a TypeAdapter for this type. Interface name: ".concat(cls.getName());
        }
        if (!Modifier.isAbstract(modifiers)) {
            return null;
        }
        return "Abstract classes can't be instantiated! Adjust the R8 configuration or register an InstanceCreator or a TypeAdapter for this type. Class name: " + cls.getName() + "\nSee " + "https://github.com/google/gson/blob/main/Troubleshooting.md#".concat("r8-abstract-class");
    }

    public static u d(Context context) {
        if (f6189e == null) {
            synchronized (u.class) {
                try {
                    if (f6189e == null) {
                        f6189e = new u(context.getApplicationContext());
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
        }
        return f6189e;
    }

    public boolean b(c cVar) {
        boolean z9 = true;
        if (cVar == null) {
            return true;
        }
        boolean remove = ((Set) this.f6192c).remove(cVar);
        if (!((HashSet) this.f6193d).remove(cVar) && !remove) {
            z9 = false;
        }
        if (z9) {
            cVar.clear();
        }
        return z9;
    }

    /* JADX WARNING: Code restructure failed: missing block: B:53:0x0101, code lost:
        if (U4.h.h(r0[0]) != java.lang.String.class) goto L_0x010b;
     */
    /* JADX WARNING: Removed duplicated region for block: B:29:0x008d A[RETURN] */
    /* JADX WARNING: Removed duplicated region for block: B:30:0x008e  */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public U4.o c(Z4.a r9, boolean r10) {
        /*
            r8 = this;
            r0 = 1
            r1 = 0
            java.lang.reflect.Type r2 = r9.f6648b
            java.lang.Object r3 = r8.f6192c
            java.util.Map r3 = (java.util.Map) r3
            java.lang.Object r4 = r3.get(r2)
            if (r4 != 0) goto L_0x01ad
            java.lang.Class r9 = r9.f6647a
            java.lang.Object r3 = r3.get(r9)
            if (r3 != 0) goto L_0x01a7
            java.lang.Class<java.util.EnumSet> r3 = java.util.EnumSet.class
            boolean r3 = r3.isAssignableFrom(r9)
            r4 = 0
            if (r3 == 0) goto L_0x0025
            U4.b r3 = new U4.b
            r3.<init>(r1, r2)
            goto L_0x0030
        L_0x0025:
            java.lang.Class<java.util.EnumMap> r3 = java.util.EnumMap.class
            if (r9 != r3) goto L_0x002f
            U4.b r3 = new U4.b
            r3.<init>(r0, r2)
            goto L_0x0030
        L_0x002f:
            r3 = r4
        L_0x0030:
            if (r3 == 0) goto L_0x0033
            return r3
        L_0x0033:
            java.util.Collection r3 = r8.f6193d
            java.util.List r3 = (java.util.List) r3
            U4.h.f(r3)
            int r3 = r9.getModifiers()
            boolean r3 = java.lang.reflect.Modifier.isAbstract(r3)
            if (r3 == 0) goto L_0x0046
        L_0x0044:
            r3 = r4
            goto L_0x008b
        L_0x0046:
            java.lang.Class[] r3 = new java.lang.Class[r1]     // Catch:{ NoSuchMethodException -> 0x0089 }
            java.lang.reflect.Constructor r3 = r9.getDeclaredConstructor(r3)     // Catch:{ NoSuchMethodException -> 0x0089 }
            V3.b r5 = X4.c.f6378a
            r3.setAccessible(r0)     // Catch:{ Exception -> 0x0053 }
            r5 = r4
            goto L_0x0079
        L_0x0053:
            r5 = move-exception
            java.lang.StringBuilder r6 = new java.lang.StringBuilder
            java.lang.String r7 = "Failed making constructor '"
            r6.<init>(r7)
            java.lang.String r7 = X4.c.b(r3)
            r6.append(r7)
            java.lang.String r7 = "' accessible; either increase its visibility or write a custom InstanceCreator or TypeAdapter for its declaring type: "
            r6.append(r7)
            java.lang.String r7 = r5.getMessage()
            r6.append(r7)
            java.lang.String r5 = X4.c.e(r5)
            r6.append(r5)
            java.lang.String r5 = r6.toString()
        L_0x0079:
            if (r5 == 0) goto L_0x0081
            U4.a r3 = new U4.a
            r3.<init>(r5, r0)
            goto L_0x008b
        L_0x0081:
            C0.a r0 = new C0.a
            r5 = 7
            r0.<init>(r3, r5)
            r3 = r0
            goto L_0x008b
        L_0x0089:
            goto L_0x0044
        L_0x008b:
            if (r3 == 0) goto L_0x008e
            return r3
        L_0x008e:
            java.lang.Class<java.util.Collection> r0 = java.util.Collection.class
            boolean r0 = r0.isAssignableFrom(r9)
            if (r0 == 0) goto L_0x00da
            java.lang.Class<java.util.ArrayList> r0 = java.util.ArrayList.class
            boolean r0 = r9.isAssignableFrom(r0)
            if (r0 == 0) goto L_0x00a7
            C4.g r4 = new C4.g
            r0 = 16
            r4.<init>(r0)
            goto L_0x014a
        L_0x00a7:
            java.lang.Class<java.util.LinkedHashSet> r0 = java.util.LinkedHashSet.class
            boolean r0 = r9.isAssignableFrom(r0)
            if (r0 == 0) goto L_0x00b8
            C4.g r4 = new C4.g
            r0 = 17
            r4.<init>(r0)
            goto L_0x014a
        L_0x00b8:
            java.lang.Class<java.util.TreeSet> r0 = java.util.TreeSet.class
            boolean r0 = r9.isAssignableFrom(r0)
            if (r0 == 0) goto L_0x00c9
            C4.g r4 = new C4.g
            r0 = 18
            r4.<init>(r0)
            goto L_0x014a
        L_0x00c9:
            java.lang.Class<java.util.ArrayDeque> r0 = java.util.ArrayDeque.class
            boolean r0 = r9.isAssignableFrom(r0)
            if (r0 == 0) goto L_0x014a
            C4.g r4 = new C4.g
            r0 = 19
            r4.<init>(r0)
            goto L_0x014a
        L_0x00da:
            java.lang.Class<java.util.Map> r0 = java.util.Map.class
            boolean r0 = r0.isAssignableFrom(r9)
            if (r0 == 0) goto L_0x014a
            java.lang.Class<U4.n> r0 = U4.n.class
            boolean r0 = r9.isAssignableFrom(r0)
            if (r0 == 0) goto L_0x010b
            boolean r0 = r2 instanceof java.lang.reflect.ParameterizedType
            if (r0 != 0) goto L_0x00ef
            goto L_0x0103
        L_0x00ef:
            java.lang.reflect.ParameterizedType r2 = (java.lang.reflect.ParameterizedType) r2
            java.lang.reflect.Type[] r0 = r2.getActualTypeArguments()
            int r2 = r0.length
            if (r2 != 0) goto L_0x00f9
            goto L_0x010b
        L_0x00f9:
            r0 = r0[r1]
            java.lang.Class r0 = U4.h.h(r0)
            java.lang.Class<java.lang.String> r2 = java.lang.String.class
            if (r0 != r2) goto L_0x010b
        L_0x0103:
            C4.g r4 = new C4.g
            r0 = 11
            r4.<init>(r0)
            goto L_0x014a
        L_0x010b:
            java.lang.Class<java.util.LinkedHashMap> r0 = java.util.LinkedHashMap.class
            boolean r0 = r9.isAssignableFrom(r0)
            if (r0 == 0) goto L_0x011b
            C4.g r4 = new C4.g
            r0 = 12
            r4.<init>(r0)
            goto L_0x014a
        L_0x011b:
            java.lang.Class<java.util.TreeMap> r0 = java.util.TreeMap.class
            boolean r0 = r9.isAssignableFrom(r0)
            if (r0 == 0) goto L_0x012b
            C4.g r4 = new C4.g
            r0 = 13
            r4.<init>(r0)
            goto L_0x014a
        L_0x012b:
            java.lang.Class<java.util.concurrent.ConcurrentHashMap> r0 = java.util.concurrent.ConcurrentHashMap.class
            boolean r0 = r9.isAssignableFrom(r0)
            if (r0 == 0) goto L_0x013b
            C4.g r4 = new C4.g
            r0 = 14
            r4.<init>(r0)
            goto L_0x014a
        L_0x013b:
            java.lang.Class<java.util.concurrent.ConcurrentSkipListMap> r0 = java.util.concurrent.ConcurrentSkipListMap.class
            boolean r0 = r9.isAssignableFrom(r0)
            if (r0 == 0) goto L_0x014a
            C4.g r4 = new C4.g
            r0 = 15
            r4.<init>(r0)
        L_0x014a:
            if (r4 == 0) goto L_0x014d
            return r4
        L_0x014d:
            java.lang.String r0 = a(r9)
            if (r0 == 0) goto L_0x0159
            U4.a r9 = new U4.a
            r9.<init>(r0, r1)
            return r9
        L_0x0159:
            java.lang.String r0 = "Unable to create instance of "
            if (r10 != 0) goto L_0x0175
            java.lang.StringBuilder r10 = new java.lang.StringBuilder
            r10.<init>(r0)
            r10.append(r9)
            java.lang.String r9 = "; Register an InstanceCreator or a TypeAdapter for this type."
            r10.append(r9)
            java.lang.String r9 = r10.toString()
            U4.a r10 = new U4.a
            r0 = 2
            r10.<init>(r9, r0)
            return r10
        L_0x0175:
            boolean r10 = r8.f6191b
            if (r10 == 0) goto L_0x0181
            C0.a r10 = new C0.a
            r0 = 8
            r10.<init>(r9, r0)
            goto L_0x01a6
        L_0x0181:
            java.lang.StringBuilder r10 = new java.lang.StringBuilder
            r10.<init>(r0)
            r10.append(r9)
            java.lang.String r0 = "; usage of JDK Unsafe is disabled. Registering an InstanceCreator or a TypeAdapter for this type, adding a no-args constructor, or enabling usage of JDK Unsafe may fix this problem."
            r10.append(r0)
            java.lang.String r10 = r10.toString()
            java.lang.reflect.Constructor[] r9 = r9.getDeclaredConstructors()
            int r9 = r9.length
            if (r9 != 0) goto L_0x019f
            java.lang.String r9 = " Or adjust your R8 configuration to keep the no-args constructor of the class."
            java.lang.String r10 = kotlin.jvm.internal.j.f(r10, r9)
        L_0x019f:
            U4.a r9 = new U4.a
            r0 = 3
            r9.<init>(r10, r0)
            r10 = r9
        L_0x01a6:
            return r10
        L_0x01a7:
            java.lang.ClassCastException r9 = new java.lang.ClassCastException
            r9.<init>()
            throw r9
        L_0x01ad:
            java.lang.ClassCastException r9 = new java.lang.ClassCastException
            r9.<init>()
            throw r9
        */
        throw new UnsupportedOperationException("Method not decompiled: W1.u.c(Z4.a, boolean):U4.o");
    }

    public void e(C0938o oVar) {
        synchronized (this.f6192c) {
            try {
                if (((ArrayDeque) this.f6193d) == null) {
                    this.f6193d = new ArrayDeque();
                }
                ((ArrayDeque) this.f6193d).add(oVar);
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    /* JADX WARNING: Code restructure failed: missing block: B:10:0x0012, code lost:
        r1 = r2.f6192c;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:11:0x0014, code lost:
        monitor-enter(r1);
     */
    /* JADX WARNING: Code restructure failed: missing block: B:13:?, code lost:
        r0 = (f3.C0938o) ((java.util.ArrayDeque) r2.f6193d).poll();
     */
    /* JADX WARNING: Code restructure failed: missing block: B:14:0x001f, code lost:
        if (r0 != null) goto L_0x0028;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:15:0x0021, code lost:
        r2.f6191b = false;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:16:0x0024, code lost:
        monitor-exit(r1);
     */
    /* JADX WARNING: Code restructure failed: missing block: B:17:0x0025, code lost:
        return;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:18:0x0026, code lost:
        r3 = move-exception;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:20:0x0028, code lost:
        monitor-exit(r1);
     */
    /* JADX WARNING: Code restructure failed: missing block: B:21:0x0029, code lost:
        r0.a(r3);
     */
    /* JADX WARNING: Code restructure failed: missing block: B:24:0x002e, code lost:
        throw r3;
     */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public void f(f3.C0939p r3) {
        /*
            r2 = this;
            java.lang.Object r0 = r2.f6192c
            monitor-enter(r0)
            java.util.Collection r1 = r2.f6193d     // Catch:{ all -> 0x002f }
            java.util.ArrayDeque r1 = (java.util.ArrayDeque) r1     // Catch:{ all -> 0x002f }
            if (r1 == 0) goto L_0x0031
            boolean r1 = r2.f6191b     // Catch:{ all -> 0x002f }
            if (r1 == 0) goto L_0x000e
            goto L_0x0031
        L_0x000e:
            r1 = 1
            r2.f6191b = r1     // Catch:{ all -> 0x002f }
            monitor-exit(r0)     // Catch:{ all -> 0x002f }
        L_0x0012:
            java.lang.Object r1 = r2.f6192c
            monitor-enter(r1)
            java.util.Collection r0 = r2.f6193d     // Catch:{ all -> 0x0026 }
            java.util.ArrayDeque r0 = (java.util.ArrayDeque) r0     // Catch:{ all -> 0x0026 }
            java.lang.Object r0 = r0.poll()     // Catch:{ all -> 0x0026 }
            f3.o r0 = (f3.C0938o) r0     // Catch:{ all -> 0x0026 }
            if (r0 != 0) goto L_0x0028
            r3 = 0
            r2.f6191b = r3     // Catch:{ all -> 0x0026 }
            monitor-exit(r1)     // Catch:{ all -> 0x0026 }
            return
        L_0x0026:
            r3 = move-exception
            goto L_0x002d
        L_0x0028:
            monitor-exit(r1)     // Catch:{ all -> 0x0026 }
            r0.a(r3)
            goto L_0x0012
        L_0x002d:
            monitor-exit(r1)     // Catch:{ all -> 0x0026 }
            throw r3
        L_0x002f:
            r3 = move-exception
            goto L_0x0033
        L_0x0031:
            monitor-exit(r0)     // Catch:{ all -> 0x002f }
            return
        L_0x0033:
            monitor-exit(r0)     // Catch:{ all -> 0x002f }
            throw r3
        */
        throw new UnsupportedOperationException("Method not decompiled: W1.u.f(f3.p):void");
    }

    public String toString() {
        switch (this.f6190a) {
            case 1:
                return ((Map) this.f6192c).toString();
            case 2:
                return super.toString() + "{numRequests=" + ((Set) this.f6192c).size() + ", isPaused=" + this.f6191b + "}";
            default:
                return super.toString();
        }
    }

    public u(Map map, boolean z9, List list) {
        this.f6190a = 1;
        this.f6192c = map;
        this.f6191b = z9;
        this.f6193d = list;
    }

    public u(Context context) {
        Object obj;
        this.f6190a = 0;
        this.f6193d = new HashSet();
        h hVar = new h((Object) new f(context, false));
        n nVar = new n(this);
        if (Build.VERSION.SDK_INT >= 24) {
            obj = new E1.c(hVar, nVar);
        } else {
            obj = new t(context, hVar, nVar);
        }
        this.f6192c = obj;
    }
}
