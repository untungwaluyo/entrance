package O3;

import A1.c;
import H2.o;
import I2.C0075g;
import I4.C0094h;
import android.content.Context;
import android.os.Bundle;
import android.os.Looper;
import android.support.v4.media.session.h;
import b4.C0406b;
import b4.f;
import b4.g;
import b4.p;
import com.google.android.gms.internal.measurement.C0532d;
import com.google.android.gms.internal.measurement.C0537e;
import com.google.android.gms.internal.measurement.C0547g;
import com.google.android.gms.internal.measurement.C0567k;
import com.google.android.gms.internal.measurement.C0582n;
import com.google.android.gms.internal.measurement.C0587o;
import com.google.android.gms.internal.measurement.C0597q;
import com.google.android.gms.internal.measurement.C0633x1;
import d8.l;
import d8.s;
import e8.C0881c;
import io.sentry.S1;
import io.sentry.m2;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.GregorianCalendar;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import java.util.Set;
import java.util.concurrent.ExecutorService;
import java.util.regex.Matcher;
import java.util.regex.Pattern;
import kotlin.jvm.internal.k;
import l1.j;
import l1.q;
import q8.C1650p;
import r8.C1683e;
import y1.C1868e;

public abstract class b {

    /* renamed from: a  reason: collision with root package name */
    public static C1868e f4485a;

    public static float a(float f9) {
        if (f9 <= 0.04045f) {
            return f9 / 12.92f;
        }
        return (float) Math.pow((double) ((f9 + 0.055f) / 1.055f), 2.4000000953674316d);
    }

    public static float b(float f9) {
        if (f9 <= 0.0031308f) {
            return f9 * 12.92f;
        }
        return (float) ((Math.pow((double) f9, 0.4166666567325592d) * 1.0549999475479126d) - 0.054999999701976776d);
    }

    public static void e(Object obj, Object obj2) {
        if (obj == null) {
            String valueOf = String.valueOf(obj2);
            StringBuilder sb = new StringBuilder(valueOf.length() + 24);
            sb.append("null key in entry: null=");
            sb.append(valueOf);
            throw new NullPointerException(sb.toString());
        } else if (obj2 == null) {
            String valueOf2 = String.valueOf(obj);
            StringBuilder sb2 = new StringBuilder(valueOf2.length() + 26);
            sb2.append("null value in entry: ");
            sb2.append(valueOf2);
            sb2.append("=null");
            throw new NullPointerException(sb2.toString());
        }
    }

    public static void f(int i6, String str) {
        if (i6 < 0) {
            StringBuilder sb = new StringBuilder(str.length() + 40);
            sb.append(str);
            sb.append(" cannot be negative but was: ");
            sb.append(i6);
            throw new IllegalArgumentException(sb.toString());
        }
    }

    public static void g(int i6, int i9, int i10) {
        if (i6 < 0 || i9 > i10) {
            throw new IndexOutOfBoundsException("fromIndex: " + i6 + ", toIndex: " + i9 + ", size: " + i10);
        } else if (i6 > i9) {
            throw new IllegalArgumentException(h.m(i6, i9, "fromIndex: ", " > toIndex: "));
        }
    }

    public static final long h(long j, C0881c cVar, C0881c cVar2) {
        k.f(cVar, "sourceUnit");
        k.f(cVar2, "targetUnit");
        return cVar2.f15913a.convert(j, cVar.f15913a);
    }

    public static int i(String str, int i6, int i9, boolean z9) {
        boolean z10;
        while (i6 < i9) {
            char charAt = str.charAt(i6);
            if ((charAt >= ' ' || charAt == 9) && charAt < 127 && (('0' > charAt || charAt >= ':') && (('a' > charAt || charAt >= '{') && (('A' > charAt || charAt >= '[') && charAt != ':')))) {
                z10 = false;
            } else {
                z10 = true;
            }
            if (z10 == (!z9)) {
                return i6;
            }
            i6++;
        }
        return i9;
    }

    public static void j(ArrayList arrayList) {
        boolean z9;
        boolean z10;
        HashMap hashMap = new HashMap(arrayList.size());
        Iterator it = arrayList.iterator();
        while (true) {
            int i6 = 0;
            if (it.hasNext()) {
                C0406b bVar = (C0406b) it.next();
                f fVar = new f(bVar);
                Iterator it2 = bVar.f8850b.iterator();
                while (true) {
                    if (it2.hasNext()) {
                        p pVar = (p) it2.next();
                        if (bVar.f8853e == 0) {
                            z10 = true;
                        } else {
                            z10 = false;
                        }
                        g gVar = new g(pVar, !z10);
                        if (!hashMap.containsKey(gVar)) {
                            hashMap.put(gVar, new HashSet());
                        }
                        Set set = (Set) hashMap.get(gVar);
                        if (set.isEmpty() || !z10) {
                            set.add(fVar);
                        } else {
                            throw new IllegalArgumentException("Multiple components provide " + pVar + ".");
                        }
                    }
                }
            } else {
                for (Set<f> it3 : hashMap.values()) {
                    for (f fVar2 : it3) {
                        for (b4.h hVar : fVar2.f8864a.f8851c) {
                            if (hVar.f8871c == 0) {
                                if (hVar.f8870b == 2) {
                                    z9 = true;
                                } else {
                                    z9 = false;
                                }
                                Set<f> set2 = (Set) hashMap.get(new g(hVar.f8869a, z9));
                                if (set2 != null) {
                                    for (f fVar3 : set2) {
                                        fVar2.f8865b.add(fVar3);
                                        fVar3.f8866c.add(fVar2);
                                    }
                                }
                            }
                        }
                    }
                }
                HashSet hashSet = new HashSet();
                for (Set addAll : hashMap.values()) {
                    hashSet.addAll(addAll);
                }
                HashSet hashSet2 = new HashSet();
                Iterator it4 = hashSet.iterator();
                while (it4.hasNext()) {
                    f fVar4 = (f) it4.next();
                    if (fVar4.f8866c.isEmpty()) {
                        hashSet2.add(fVar4);
                    }
                }
                while (!hashSet2.isEmpty()) {
                    f fVar5 = (f) hashSet2.iterator().next();
                    hashSet2.remove(fVar5);
                    i6++;
                    Iterator it5 = fVar5.f8865b.iterator();
                    while (it5.hasNext()) {
                        f fVar6 = (f) it5.next();
                        fVar6.f8866c.remove(fVar5);
                        if (fVar6.f8866c.isEmpty()) {
                            hashSet2.add(fVar6);
                        }
                    }
                }
                if (i6 != arrayList.size()) {
                    ArrayList arrayList2 = new ArrayList();
                    Iterator it6 = hashSet.iterator();
                    while (it6.hasNext()) {
                        f fVar7 = (f) it6.next();
                        if (!fVar7.f8866c.isEmpty() && !fVar7.f8865b.isEmpty()) {
                            arrayList2.add(fVar7.f8864a);
                        }
                    }
                    throw new RuntimeException("Dependency cycle detected: " + Arrays.toString(arrayList2.toArray()));
                }
                return;
            }
        }
    }

    public static int k(float f9, int i6, int i9) {
        if (i6 == i9 || f9 <= 0.0f) {
            return i6;
        }
        if (f9 >= 1.0f) {
            return i9;
        }
        float f10 = ((float) ((i6 >> 24) & 255)) / 255.0f;
        float a3 = a(((float) ((i6 >> 16) & 255)) / 255.0f);
        float a7 = a(((float) ((i6 >> 8) & 255)) / 255.0f);
        float a9 = a(((float) (i6 & 255)) / 255.0f);
        float a10 = a(((float) ((i9 >> 16) & 255)) / 255.0f);
        float a11 = a(((float) ((i9 >> 8) & 255)) / 255.0f);
        float a12 = a(((float) (i9 & 255)) / 255.0f);
        float g5 = h.g(((float) ((i9 >> 24) & 255)) / 255.0f, f10, f9, f10);
        float g9 = h.g(a10, a3, f9, a3);
        float g10 = h.g(a11, a7, f9, a7);
        float g11 = h.g(a12, a9, f9, a9);
        int round = Math.round(b(g9) * 255.0f) << 16;
        return Math.round(b(g11) * 255.0f) | round | (Math.round(g5 * 255.0f) << 24) | (Math.round(b(g10) * 255.0f) << 8);
    }

    public static final j l(q qVar) {
        k.f(qVar, "<this>");
        return new j(qVar.f20384a, qVar.f20402t);
    }

    public static final Bundle m(String str, Bundle bundle) {
        Bundle bundle2 = bundle.getBundle(str);
        if (bundle2 != null) {
            return bundle2;
        }
        throw new IllegalArgumentException(c.k("No valid saved state was found for the key '", str, "'. It may be missing, null, or not of the expected type. This can occur if the value was saved with a different type or if the saved state was modified unexpectedly."));
    }

    /* JADX WARNING: Can't wrap try/catch for region: R(2:11|12) */
    /* JADX WARNING: Code restructure failed: missing block: B:12:?, code lost:
        r2.shutdownNow();
        java.lang.Thread.currentThread().interrupt();
     */
    /* JADX WARNING: Missing exception handler attribute for start block: B:11:0x0022 */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public static final void n(java.util.concurrent.ScheduledExecutorService r2, io.sentry.m2 r3) {
        /*
            java.lang.String r0 = "options"
            kotlin.jvm.internal.k.f(r3, r0)
            monitor-enter(r2)
            boolean r0 = r2.isShutdown()     // Catch:{ all -> 0x0010 }
            if (r0 != 0) goto L_0x0012
            r2.shutdown()     // Catch:{ all -> 0x0010 }
            goto L_0x0012
        L_0x0010:
            r3 = move-exception
            goto L_0x002e
        L_0x0012:
            long r0 = r3.getShutdownTimeoutMillis()     // Catch:{ InterruptedException -> 0x0022 }
            java.util.concurrent.TimeUnit r3 = java.util.concurrent.TimeUnit.MILLISECONDS     // Catch:{ InterruptedException -> 0x0022 }
            boolean r3 = r2.awaitTermination(r0, r3)     // Catch:{ InterruptedException -> 0x0022 }
            if (r3 != 0) goto L_0x002c
            r2.shutdownNow()     // Catch:{ InterruptedException -> 0x0022 }
            goto L_0x002c
        L_0x0022:
            r2.shutdownNow()     // Catch:{ all -> 0x0010 }
            java.lang.Thread r3 = java.lang.Thread.currentThread()     // Catch:{ all -> 0x0010 }
            r3.interrupt()     // Catch:{ all -> 0x0010 }
        L_0x002c:
            monitor-exit(r2)
            return
        L_0x002e:
            monitor-exit(r2)
            throw r3
        */
        throw new UnsupportedOperationException("Method not decompiled: O3.b.n(java.util.concurrent.ScheduledExecutorService, io.sentry.m2):void");
    }

    public static final boolean o(String str) {
        k.f(str, "method");
        if (str.equals("POST") || str.equals("PATCH") || str.equals("PUT") || str.equals("DELETE") || str.equals("MOVE")) {
            return true;
        }
        return false;
    }

    public static long p(int i6, String str) {
        int i9 = i(str, 0, i6, false);
        Matcher matcher = C1650p.f22594n.matcher(str);
        int i10 = -1;
        int i11 = -1;
        int i12 = -1;
        int i13 = -1;
        int i14 = -1;
        int i15 = -1;
        while (i9 < i6) {
            int i16 = i(str, i9 + 1, i6, true);
            matcher.region(i9, i16);
            if (i11 == -1 && matcher.usePattern(C1650p.f22594n).matches()) {
                String group = matcher.group(1);
                k.e(group, "group(...)");
                i11 = Integer.parseInt(group);
                String group2 = matcher.group(2);
                k.e(group2, "group(...)");
                i14 = Integer.parseInt(group2);
                String group3 = matcher.group(3);
                k.e(group3, "group(...)");
                i15 = Integer.parseInt(group3);
            } else if (i12 != -1 || !matcher.usePattern(C1650p.f22593m).matches()) {
                if (i13 == -1) {
                    Pattern pattern = C1650p.f22592l;
                    if (matcher.usePattern(pattern).matches()) {
                        String group4 = matcher.group(1);
                        k.e(group4, "group(...)");
                        Locale locale = Locale.US;
                        k.e(locale, "US");
                        String lowerCase = group4.toLowerCase(locale);
                        k.e(lowerCase, "toLowerCase(...)");
                        String pattern2 = pattern.pattern();
                        k.e(pattern2, "pattern(...)");
                        i13 = l.L(pattern2, lowerCase, 0, false, 6) / 4;
                    }
                }
                if (i10 == -1 && matcher.usePattern(C1650p.f22591k).matches()) {
                    String group5 = matcher.group(1);
                    k.e(group5, "group(...)");
                    i10 = Integer.parseInt(group5);
                }
            } else {
                String group6 = matcher.group(1);
                k.e(group6, "group(...)");
                i12 = Integer.parseInt(group6);
            }
            i9 = i(str, i16 + 1, i6, false);
        }
        if (70 <= i10 && i10 < 100) {
            i10 += 1900;
        }
        if (i10 >= 0 && i10 < 70) {
            i10 += 2000;
        }
        if (i10 < 1601) {
            throw new IllegalArgumentException("Failed requirement.");
        } else if (i13 == -1) {
            throw new IllegalArgumentException("Failed requirement.");
        } else if (1 > i12 || i12 >= 32) {
            throw new IllegalArgumentException("Failed requirement.");
        } else if (i11 < 0 || i11 >= 24) {
            throw new IllegalArgumentException("Failed requirement.");
        } else if (i14 < 0 || i14 >= 60) {
            throw new IllegalArgumentException("Failed requirement.");
        } else if (i15 < 0 || i15 >= 60) {
            throw new IllegalArgumentException("Failed requirement.");
        } else {
            GregorianCalendar gregorianCalendar = new GregorianCalendar(C1683e.f22887a);
            gregorianCalendar.setLenient(false);
            gregorianCalendar.set(1, i10);
            gregorianCalendar.set(2, i13 - 1);
            gregorianCalendar.set(5, i12);
            gregorianCalendar.set(11, i11);
            gregorianCalendar.set(12, i14);
            gregorianCalendar.set(13, i15);
            gregorianCalendar.set(14, 0);
            return gregorianCalendar.getTimeInMillis();
        }
    }

    public static final boolean q(String str) {
        k.f(str, "method");
        if (str.equals("GET") || str.equals("HEAD")) {
            return false;
        }
        return true;
    }

    public static String r(String str) {
        if (str == null) {
            return null;
        }
        if (str.startsWith("--")) {
            return str.substring(2, str.length());
        }
        if (str.startsWith("-")) {
            return str.substring(1, str.length());
        }
        return str;
    }

    public static final void s(ExecutorService executorService, m2 m2Var, String str, Runnable runnable) {
        k.f(m2Var, "options");
        k.f(str, "taskName");
        String name = Thread.currentThread().getName();
        k.e(name, "currentThread().name");
        if (s.A(name, "SentryReplayIntegration", false)) {
            runnable.run();
            return;
        }
        try {
            executorService.submit(new C0094h(runnable, m2Var, str, 10));
        } catch (Throwable th) {
            m2Var.getLogger().q(S1.ERROR, c.k("Failed to submit task ", str, " to executor"), th);
        }
    }

    public static C0582n t(Object obj) {
        if (obj == null) {
            return C0582n.g0;
        }
        if (obj instanceof String) {
            return new C0597q((String) obj);
        }
        if (obj instanceof Double) {
            return new C0547g((Double) obj);
        }
        if (obj instanceof Long) {
            return new C0547g(Double.valueOf(((Long) obj).doubleValue()));
        }
        if (obj instanceof Integer) {
            return new C0547g(Double.valueOf(((Integer) obj).doubleValue()));
        }
        if (obj instanceof Boolean) {
            return new C0537e((Boolean) obj);
        }
        if (obj instanceof Map) {
            C0567k kVar = new C0567k();
            Map map = (Map) obj;
            for (Object next : map.keySet()) {
                C0582n t2 = t(map.get(next));
                if (next != null) {
                    if (!(next instanceof String)) {
                        next = next.toString();
                    }
                    kVar.i((String) next, t2);
                }
            }
            return kVar;
        } else if (obj instanceof List) {
            C0532d dVar = new C0532d();
            for (Object t4 : (List) obj) {
                dVar.s(dVar.q(), t(t4));
            }
            return dVar;
        } else {
            throw new IllegalArgumentException("Invalid value type");
        }
    }

    public static C0582n u(C0633x1 x1Var) {
        if (x1Var == null) {
            return C0582n.f13587f0;
        }
        int x = x1Var.x() - 1;
        if (x != 1) {
            if (x != 2) {
                if (x != 3) {
                    if (x == 4) {
                        List<C0633x1> p5 = x1Var.p();
                        ArrayList arrayList = new ArrayList();
                        for (C0633x1 u9 : p5) {
                            arrayList.add(u(u9));
                        }
                        return new C0587o(x1Var.q(), arrayList);
                    }
                    throw new IllegalArgumentException("Unknown type found. Cannot convert entity");
                } else if (x1Var.t()) {
                    return new C0537e(Boolean.valueOf(x1Var.u()));
                } else {
                    return new C0537e((Boolean) null);
                }
            } else if (x1Var.v()) {
                return new C0547g(Double.valueOf(x1Var.w()));
            } else {
                return new C0547g((Double) null);
            }
        } else if (x1Var.r()) {
            return new C0597q(x1Var.s());
        } else {
            return C0582n.f13593m0;
        }
    }

    public G2.c c(Context context, Looper looper, C0075g gVar, Object obj, G2.g gVar2, G2.h hVar) {
        return d(context, looper, gVar, obj, (o) gVar2, (o) hVar);
    }

    public G2.c d(Context context, Looper looper, C0075g gVar, Object obj, o oVar, o oVar2) {
        throw new UnsupportedOperationException("buildClient must be implemented");
    }
}
