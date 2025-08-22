package K5;

import D7.c;
import D8.a;
import I0.C0044a;
import I0.F;
import I0.I;
import I0.Y;
import I4.w;
import L5.f;
import L5.g;
import L5.j;
import L5.l;
import V.O;
import V2.n;
import V3.b;
import a0.C0253a;
import a8.C0271a;
import a8.C0272b;
import android.content.Context;
import android.graphics.Color;
import android.os.Build;
import android.os.Bundle;
import android.os.IBinder;
import android.os.Parcel;
import android.os.Parcelable;
import android.text.TextUtils;
import android.util.TypedValue;
import android.view.View;
import android.view.Window;
import androidx.work.impl.WorkDatabase;
import androidx.work.impl.background.systemalarm.SystemAlarmService;
import androidx.work.impl.background.systemjob.SystemJobService;
import c1.C0433b;
import c1.G;
import c5.C0459a;
import d1.C0835b;
import d1.C0836c;
import d1.C0837d;
import d1.C0838e;
import d1.h;
import d1.o;
import d1.r;
import d1.s;
import e1.C0862c;
import f1.i;
import g1.d;
import h7.C1061b;
import id.masook.personal.kotabaru.R;
import io.sentry.ILogger;
import io.sentry.S1;
import java.io.File;
import java.time.DayOfWeek;
import java.time.LocalDate;
import java.time.YearMonth;
import java.time.temporal.TemporalField;
import java.time.temporal.WeekFields;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.ListIterator;
import java.util.RandomAccess;
import java.util.Set;
import k4.u0;
import kotlin.jvm.internal.k;
import p.e1;
import p.g1;
import w5.C1829b;

public final class e {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ int f3553a;

    public /* synthetic */ e(int i6) {
        this.f3553a = i6;
    }

    public static void A(Parcel parcel, int i6, Parcelable parcelable, int i9) {
        if (parcelable != null) {
            int E9 = E(parcel, i6);
            parcelable.writeToParcel(parcel, i9);
            F(parcel, E9);
        }
    }

    public static void B(Parcel parcel, int i6, String str) {
        if (str != null) {
            int E9 = E(parcel, i6);
            parcel.writeString(str);
            F(parcel, E9);
        }
    }

    public static void C(Parcel parcel, int i6, Parcelable[] parcelableArr, int i9) {
        if (parcelableArr != null) {
            int E9 = E(parcel, i6);
            parcel.writeInt(r0);
            for (Parcelable parcelable : parcelableArr) {
                if (parcelable == null) {
                    parcel.writeInt(0);
                } else {
                    int dataPosition = parcel.dataPosition();
                    parcel.writeInt(1);
                    int dataPosition2 = parcel.dataPosition();
                    parcelable.writeToParcel(parcel, i9);
                    int dataPosition3 = parcel.dataPosition();
                    parcel.setDataPosition(dataPosition);
                    parcel.writeInt(dataPosition3 - dataPosition2);
                    parcel.setDataPosition(dataPosition3);
                }
            }
            F(parcel, E9);
        }
    }

    public static void D(Parcel parcel, int i6, List list) {
        if (list != null) {
            int E9 = E(parcel, i6);
            int size = list.size();
            parcel.writeInt(size);
            for (int i9 = 0; i9 < size; i9++) {
                Parcelable parcelable = (Parcelable) list.get(i9);
                if (parcelable == null) {
                    parcel.writeInt(0);
                } else {
                    int dataPosition = parcel.dataPosition();
                    parcel.writeInt(1);
                    int dataPosition2 = parcel.dataPosition();
                    parcelable.writeToParcel(parcel, 0);
                    int dataPosition3 = parcel.dataPosition();
                    parcel.setDataPosition(dataPosition);
                    parcel.writeInt(dataPosition3 - dataPosition2);
                    parcel.setDataPosition(dataPosition3);
                }
            }
            F(parcel, E9);
        }
    }

    public static int E(Parcel parcel, int i6) {
        parcel.writeInt(i6 | -65536);
        parcel.writeInt(0);
        return parcel.dataPosition();
    }

    public static void F(Parcel parcel, int i6) {
        int dataPosition = parcel.dataPosition();
        parcel.setDataPosition(i6 - 4);
        parcel.writeInt(dataPosition - i6);
        parcel.setDataPosition(dataPosition);
    }

    public static void G(Parcel parcel, int i6, int i9) {
        parcel.writeInt(i6 | (i9 << 16));
    }

    public static String a(String str, int i6, int i9) {
        if (i6 < 0) {
            return u0.q("%s (%s) must not be negative", str, Integer.valueOf(i6));
        } else if (i9 >= 0) {
            return u0.q("%s (%s) must not be greater than size (%s)", str, Integer.valueOf(i6), Integer.valueOf(i9));
        } else {
            StringBuilder sb = new StringBuilder(26);
            sb.append("negative size: ");
            sb.append(i9);
            throw new IllegalArgumentException(sb.toString());
        }
    }

    /* JADX WARNING: type inference failed for: r0v1, types: [L7.d, c8.g, java.lang.Object] */
    public static final void c(View view) {
        k.f(view, "<this>");
        ? obj = new Object();
        O o5 = new O(view, obj);
        o5.f5796d = obj;
        obj.f9198d = o5;
        while (obj.hasNext()) {
            View view2 = (View) obj.next();
            C0253a aVar = (C0253a) view2.getTag(R.id.pooling_container_listener_holder_tag);
            if (aVar == null) {
                aVar = new C0253a();
                view2.setTag(R.id.pooling_container_listener_holder_tag, aVar);
            }
            ArrayList arrayList = aVar.f6674a;
            int s3 = b.s(arrayList);
            if (-1 < s3) {
                arrayList.get(s3).getClass();
                throw new ClassCastException();
            }
        }
    }

    public static void d(int i6, int i9) {
        String str;
        if (i6 < 0 || i6 >= i9) {
            if (i6 < 0) {
                str = u0.q("%s (%s) must not be negative", "index", Integer.valueOf(i6));
            } else if (i9 >= 0) {
                str = u0.q("%s (%s) must be less than size (%s)", "index", Integer.valueOf(i6), Integer.valueOf(i9));
            } else {
                StringBuilder sb = new StringBuilder(26);
                sb.append("negative size: ");
                sb.append(i9);
                throw new IllegalArgumentException(sb.toString());
            }
            throw new IndexOutOfBoundsException(str);
        }
    }

    public static void e(Object obj, String str) {
        if (obj == null) {
            throw new NullPointerException(str);
        }
    }

    public static void f(C1829b bVar, String str, Class cls) {
        if (bVar != null) {
            return;
        }
        if (!str.contains("%s")) {
            throw new IllegalArgumentException("errorMessageTemplate has no format specifiers");
        } else if (str.indexOf("%s") == str.lastIndexOf("%s")) {
            throw new NullPointerException(str.replace("%s", String.valueOf(cls.getCanonicalName())));
        } else {
            throw new IllegalArgumentException("errorMessageTemplate has more than one format specifier");
        }
    }

    public static void g(int i6, int i9) {
        if (i6 < 0 || i6 > i9) {
            throw new IndexOutOfBoundsException(a("index", i6, i9));
        }
    }

    public static void h(int i6, int i9, int i10) {
        String str;
        if (i6 < 0 || i9 < i6 || i9 > i10) {
            if (i6 < 0 || i6 > i10) {
                str = a("start index", i6, i10);
            } else if (i9 < 0 || i9 > i10) {
                str = a("end index", i9, i10);
            } else {
                str = u0.q("end index (%s) must not be less than start index (%s)", Integer.valueOf(i9), Integer.valueOf(i6));
            }
            throw new IndexOutOfBoundsException(str);
        }
    }

    public static final r j(Context context, C0433b bVar) {
        I i6;
        C0838e eVar;
        C0838e iVar;
        Context context2 = context;
        C0433b bVar2 = bVar;
        k.f(context2, "context");
        w wVar = new w(bVar2.f9005c);
        Context applicationContext = context.getApplicationContext();
        k.e(applicationContext, "context.applicationContext");
        Y y8 = (Y) wVar.f2683b;
        k.e(y8, "workTaskExecutor.serialTaskExecutor");
        boolean z9 = context.getResources().getBoolean(R.bool.workmanager_test_configuration);
        G g5 = bVar2.f9006d;
        k.f(g5, "clock");
        C0838e eVar2 = null;
        Class<WorkDatabase> cls = WorkDatabase.class;
        if (z9) {
            i6 = new I(applicationContext, cls, (String) null);
            i6.f2183i = true;
        } else {
            i6 = u0.c(applicationContext, cls, "androidx.work.workdb");
            i6.f2182h = new o(applicationContext);
        }
        i6.f2180f = y8;
        i6.f2178d.add(new F(g5));
        i6.a(C0835b.f15582h);
        i6.a(new C0837d(applicationContext, 2, 3));
        i6.a(C0835b.f15583i);
        i6.a(C0835b.j);
        i6.a(new C0837d(applicationContext, 5, 6));
        i6.a(C0835b.f15584k);
        i6.a(C0835b.f15585l);
        i6.a(C0835b.f15586m);
        i6.a(new C0837d(applicationContext));
        i6.a(new C0837d(applicationContext, 10, 11));
        i6.a(C0835b.f15578d);
        i6.a(C0835b.f15579e);
        i6.a(C0835b.f15580f);
        i6.a(C0835b.f15581g);
        i6.a(new C0837d(applicationContext, 21, 22));
        i6.f2191r = false;
        i6.f2192s = true;
        WorkDatabase workDatabase = (WorkDatabase) i6.b();
        Context applicationContext2 = context.getApplicationContext();
        k.e(applicationContext2, "context.applicationContext");
        a aVar = new a(applicationContext2, wVar);
        C0836c cVar = new C0836c(context.getApplicationContext(), bVar2, wVar, workDatabase);
        int i9 = s.f15642a;
        int i10 = h.f15609a;
        if (Build.VERSION.SDK_INT >= 23) {
            iVar = new d(context2, workDatabase, bVar2);
            m1.h.a(context2, SystemJobService.class, true);
            G.b().getClass();
        } else {
            try {
                C0838e eVar3 = (C0838e) Class.forName("androidx.work.impl.background.gcm.GcmScheduler").getConstructor(new Class[]{Context.class, G.class}).newInstance(new Object[]{context2, g5});
                G.b().getClass();
                eVar2 = eVar3;
            } catch (Throwable unused) {
                G.b().getClass();
            }
            if (eVar2 == null) {
                iVar = new i(context2);
                m1.h.a(context2, SystemAlarmService.class, true);
                G.b().getClass();
            } else {
                eVar = eVar2;
                return new r(context.getApplicationContext(), bVar, wVar, workDatabase, b.G(eVar, new C0862c(context, bVar, aVar, cVar, new n(cVar, wVar), wVar)), cVar, aVar);
            }
        }
        eVar = iVar;
        return new r(context.getApplicationContext(), bVar, wVar, workDatabase, b.G(eVar, new C0862c(context, bVar, aVar, cVar, new n(cVar, wVar), wVar)), cVar, aVar);
    }

    /* JADX WARNING: Removed duplicated region for block: B:23:0x0054  */
    /* JADX WARNING: Removed duplicated region for block: B:37:0x0052 A[EDGE_INSN: B:37:0x0052->B:22:0x0052 ?: BREAK  , SYNTHETIC] */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public static final java.util.List k(I0.K r9, int r10, int r11) {
        /*
            java.lang.String r0 = "<this>"
            kotlin.jvm.internal.k.f(r9, r0)
            if (r10 != r11) goto L_0x000a
            I7.s r9 = I7.s.f2836a
            return r9
        L_0x000a:
            r0 = 1
            r1 = 0
            if (r11 <= r10) goto L_0x0010
            r2 = 1
            goto L_0x0011
        L_0x0010:
            r2 = 0
        L_0x0011:
            java.util.ArrayList r3 = new java.util.ArrayList
            r3.<init>()
        L_0x0016:
            if (r2 == 0) goto L_0x001b
            if (r10 >= r11) goto L_0x0092
            goto L_0x001d
        L_0x001b:
            if (r10 <= r11) goto L_0x0092
        L_0x001d:
            java.util.LinkedHashMap r4 = r9.f2198a
            r5 = 0
            if (r2 == 0) goto L_0x003a
            java.lang.Integer r6 = java.lang.Integer.valueOf(r10)
            java.lang.Object r4 = r4.get(r6)
            java.util.TreeMap r4 = (java.util.TreeMap) r4
            if (r4 != 0) goto L_0x0030
        L_0x002e:
            r7 = r5
            goto L_0x0050
        L_0x0030:
            java.util.NavigableSet r6 = r4.descendingKeySet()
            H7.g r7 = new H7.g
            r7.<init>(r4, r6)
            goto L_0x0050
        L_0x003a:
            java.lang.Integer r6 = java.lang.Integer.valueOf(r10)
            java.lang.Object r4 = r4.get(r6)
            java.util.TreeMap r4 = (java.util.TreeMap) r4
            if (r4 != 0) goto L_0x0047
            goto L_0x002e
        L_0x0047:
            java.util.Set r6 = r4.keySet()
            H7.g r7 = new H7.g
            r7.<init>(r4, r6)
        L_0x0050:
            if (r7 != 0) goto L_0x0054
        L_0x0052:
            r3 = r5
            goto L_0x0092
        L_0x0054:
            java.lang.Object r4 = r7.f2047a
            java.util.Map r4 = (java.util.Map) r4
            java.lang.Object r6 = r7.f2048b
            java.lang.Iterable r6 = (java.lang.Iterable) r6
            java.util.Iterator r6 = r6.iterator()
        L_0x0060:
            boolean r7 = r6.hasNext()
            if (r7 == 0) goto L_0x008e
            java.lang.Object r7 = r6.next()
            java.lang.Number r7 = (java.lang.Number) r7
            int r7 = r7.intValue()
            if (r2 == 0) goto L_0x0079
            int r8 = r10 + 1
            if (r8 > r7) goto L_0x0060
            if (r7 > r11) goto L_0x0060
            goto L_0x007d
        L_0x0079:
            if (r11 > r7) goto L_0x0060
            if (r7 >= r10) goto L_0x0060
        L_0x007d:
            java.lang.Integer r10 = java.lang.Integer.valueOf(r7)
            java.lang.Object r10 = r4.get(r10)
            kotlin.jvm.internal.k.c(r10)
            r3.add(r10)
            r10 = r7
            r4 = 1
            goto L_0x008f
        L_0x008e:
            r4 = 0
        L_0x008f:
            if (r4 != 0) goto L_0x0016
            goto L_0x0052
        L_0x0092:
            return r3
        */
        throw new UnsupportedOperationException("Method not decompiled: K5.e.k(I0.K, int, int):java.util.List");
    }

    public static final c l() {
        return new c(C1061b.f17144d, 1);
    }

    public static ArrayList m(YearMonth yearMonth, DayOfWeek dayOfWeek, boolean z9, c5.h hVar) {
        ArrayList arrayList;
        Iterable<Number> iterable;
        k.f(yearMonth, "yearMonth");
        k.f(dayOfWeek, "firstDayOfWeek");
        k.f(hVar, "outDateStyle");
        int A9 = yearMonth.getYear();
        int C2 = yearMonth.getMonthValue();
        C0271a aVar = new C0271a(1, yearMonth.lengthOfMonth(), 1);
        ArrayList arrayList2 = new ArrayList(I7.o.L(aVar));
        Iterator it = aVar.iterator();
        while (((C0272b) it).f6753c) {
            LocalDate l5 = LocalDate.of(A9, C2, ((C0272b) it).a());
            k.e(l5, "of(year, month, it)");
            arrayList2.add(new C0459a(l5, 2));
        }
        if (z9) {
            TemporalField q5 = WeekFields.of(dayOfWeek, 1).weekOfMonth();
            LinkedHashMap linkedHashMap = new LinkedHashMap();
            Iterator it2 = arrayList2.iterator();
            while (it2.hasNext()) {
                Object next = it2.next();
                Integer valueOf = Integer.valueOf(((C0459a) next).f9108a.get(q5));
                Object obj = linkedHashMap.get(valueOf);
                if (obj == null) {
                    obj = new ArrayList();
                    linkedHashMap.put(valueOf, obj);
                }
                ((List) obj).add(next);
            }
            arrayList = I7.n.q0(linkedHashMap.values());
            List list = (List) I7.n.Y(arrayList);
            if (list.size() < 7) {
                YearMonth q9 = yearMonth.minusMonths(1);
                List p02 = I7.n.p0(new C0271a(1, q9.lengthOfMonth(), 1));
                int size = 7 - list.size();
                if (size >= 0) {
                    if (size == 0) {
                        iterable = I7.s.f2836a;
                    } else {
                        int size2 = p02.size();
                        if (size >= size2) {
                            iterable = I7.n.p0(p02);
                        } else if (size == 1) {
                            iterable = b.F(I7.n.c0(p02));
                        } else {
                            ArrayList arrayList3 = new ArrayList(size);
                            if (p02 instanceof RandomAccess) {
                                for (int i6 = size2 - size; i6 < size2; i6++) {
                                    arrayList3.add(p02.get(i6));
                                }
                            } else {
                                ListIterator listIterator = p02.listIterator(size2 - size);
                                while (listIterator.hasNext()) {
                                    arrayList3.add(listIterator.next());
                                }
                            }
                            iterable = arrayList3;
                        }
                    }
                    ArrayList arrayList4 = new ArrayList(I7.o.L(iterable));
                    for (Number intValue : iterable) {
                        LocalDate m4 = LocalDate.of(q9.getYear(), q9.getMonth(), intValue.intValue());
                        k.e(m4, "of(previousMonth.year, previousMonth.month, it)");
                        arrayList4.add(new C0459a(m4, 1));
                    }
                    arrayList.set(0, I7.n.g0(arrayList4, list));
                } else {
                    throw new IllegalArgumentException(A1.c.g(size, "Requested element count ", " is less than zero.").toString());
                }
            }
        } else {
            arrayList = I7.n.q0(I7.n.S(arrayList2));
        }
        c5.h hVar2 = c5.h.f9131a;
        c5.h hVar3 = c5.h.f9132b;
        if (hVar == hVar2 || hVar == hVar3) {
            if (((List) I7.n.c0(arrayList)).size() < 7) {
                List list2 = (List) I7.n.c0(arrayList);
                C0459a aVar2 = (C0459a) I7.n.c0(list2);
                C0271a aVar3 = new C0271a(1, 7 - list2.size(), 1);
                ArrayList arrayList5 = new ArrayList(I7.o.L(aVar3));
                Iterator it3 = aVar3.iterator();
                while (((C0272b) it3).f6753c) {
                    LocalDate n5 = aVar2.f9108a.plusDays((long) ((C0272b) it3).a());
                    k.e(n5, "lastDay.date.plusDays(it.toLong())");
                    arrayList5.add(new C0459a(n5, 3));
                }
                arrayList.set(b.s(arrayList), I7.n.g0(list2, arrayList5));
            }
            if (hVar == hVar3) {
                while (arrayList.size() < 6) {
                    C0459a aVar4 = (C0459a) I7.n.c0((List) I7.n.c0(arrayList));
                    C0271a aVar5 = new C0271a(1, 7, 1);
                    ArrayList arrayList6 = new ArrayList(I7.o.L(aVar5));
                    Iterator it4 = aVar5.iterator();
                    while (((C0272b) it4).f6753c) {
                        LocalDate n9 = aVar4.f9108a.plusDays((long) ((C0272b) it4).a());
                        k.e(n9, "lastDay.date.plusDays(it.toLong())");
                        arrayList6.add(new C0459a(n9, 3));
                    }
                    arrayList.add(arrayList6);
                }
            }
        }
        return arrayList;
    }

    public static int n(Context context, int i6, int i9) {
        Integer num;
        int i10;
        TypedValue m4 = com.bumptech.glide.c.m(context, i6);
        if (m4 != null) {
            int i11 = m4.resourceId;
            if (i11 != 0) {
                i10 = K.e.c(context, i11);
            } else {
                i10 = m4.data;
            }
            num = Integer.valueOf(i10);
        } else {
            num = null;
        }
        if (num != null) {
            return num.intValue();
        }
        return i9;
    }

    public static int o(View view, int i6) {
        Context context = view.getContext();
        TypedValue o5 = com.bumptech.glide.c.o(view.getContext(), view.getClass().getCanonicalName(), i6);
        int i9 = o5.resourceId;
        if (i9 != 0) {
            return K.e.c(context, i9);
        }
        return o5.data;
    }

    public static boolean r(int i6) {
        double d9;
        double d10;
        double d11;
        if (i6 != 0) {
            ThreadLocal threadLocal = M.b.f3875a;
            double[] dArr = (double[]) threadLocal.get();
            if (dArr == null) {
                dArr = new double[3];
                threadLocal.set(dArr);
            }
            int red = Color.red(i6);
            int green = Color.green(i6);
            int blue = Color.blue(i6);
            if (dArr.length == 3) {
                double d12 = ((double) red) / 255.0d;
                if (d12 < 0.04045d) {
                    d9 = d12 / 12.92d;
                } else {
                    d9 = Math.pow((d12 + 0.055d) / 1.055d, 2.4d);
                }
                double d13 = ((double) green) / 255.0d;
                if (d13 < 0.04045d) {
                    d10 = d13 / 12.92d;
                } else {
                    d10 = Math.pow((d13 + 0.055d) / 1.055d, 2.4d);
                }
                double d14 = ((double) blue) / 255.0d;
                if (d14 < 0.04045d) {
                    d11 = d14 / 12.92d;
                } else {
                    d11 = Math.pow((d14 + 0.055d) / 1.055d, 2.4d);
                }
                dArr[0] = ((0.1805d * d11) + (0.3576d * d10) + (0.4124d * d9)) * 100.0d;
                double d15 = ((0.0722d * d11) + (0.7152d * d10) + (0.2126d * d9)) * 100.0d;
                dArr[1] = d15;
                double d16 = d11 * 0.9505d;
                dArr[2] = (d16 + (d10 * 0.1192d) + (d9 * 0.0193d)) * 100.0d;
                if (d15 / 100.0d > 0.5d) {
                    return true;
                }
            } else {
                throw new IllegalArgumentException("outXyz must have a length of 3.");
            }
        }
        return false;
    }

    public static final boolean s(C0044a aVar, int i6, int i9) {
        k.f(aVar, "<this>");
        if ((i6 > i9 && aVar.f2269l) || !aVar.f2268k) {
            return false;
        }
        Set set = aVar.f2270m;
        if (set == null || !set.contains(Integer.valueOf(i6))) {
            return true;
        }
        return false;
    }

    public static int t(float f9, int i6, int i9) {
        return M.b.b(M.b.d(i9, Math.round(((float) Color.alpha(i9)) * f9)), i6);
    }

    public static void u(Class cls, Object obj, ILogger iLogger) {
        String str;
        S1 s12 = S1.DEBUG;
        if (obj != null) {
            str = obj.getClass().getCanonicalName();
        } else {
            str = "Hint";
        }
        iLogger.h(s12, "%s is not %s", str, cls.getCanonicalName());
    }

    public static final File v(Context context, String str) {
        k.f(str, "name");
        String concat = str.concat(".preferences_pb");
        k.f(concat, "fileName");
        return new File(context.getApplicationContext().getFilesDir(), "datastore/".concat(concat));
    }

    public static void w(Window window, boolean z9) {
        int i6;
        int i9 = Build.VERSION.SDK_INT;
        if (i9 >= 35) {
            N.b.e(window, z9);
        } else if (i9 >= 30) {
            N.b.d(window, z9);
        } else {
            View decorView = window.getDecorView();
            int systemUiVisibility = decorView.getSystemUiVisibility();
            if (z9) {
                i6 = systemUiVisibility & -1793;
            } else {
                i6 = systemUiVisibility | 1792;
            }
            decorView.setSystemUiVisibility(i6);
        }
    }

    public static void x(View view, CharSequence charSequence) {
        if (Build.VERSION.SDK_INT >= 26) {
            e1.a(view, charSequence);
            return;
        }
        g1 g1Var = g1.f21794k;
        if (g1Var != null && g1Var.f21796a == view) {
            g1.b((g1) null);
        }
        if (TextUtils.isEmpty(charSequence)) {
            g1 g1Var2 = g1.f21795l;
            if (g1Var2 != null && g1Var2.f21796a == view) {
                g1Var2.a();
            }
            view.setOnLongClickListener((View.OnLongClickListener) null);
            view.setLongClickable(false);
            view.setOnHoverListener((View.OnHoverListener) null);
            return;
        }
        new g1(view, charSequence);
    }

    public static void y(Parcel parcel, int i6, Bundle bundle) {
        if (bundle != null) {
            int E9 = E(parcel, i6);
            parcel.writeBundle(bundle);
            F(parcel, E9);
        }
    }

    public static void z(Parcel parcel, int i6, IBinder iBinder) {
        if (iBinder != null) {
            int E9 = E(parcel, i6);
            parcel.writeStrongBinder(iBinder);
            F(parcel, E9);
        }
    }

    public final void b(R0.c cVar, Object obj) {
        Integer num;
        switch (this.f3553a) {
            case 0:
                L5.a aVar = (L5.a) obj;
                Long l5 = aVar.f3708a;
                if (l5 == null) {
                    cVar.i(1);
                } else {
                    cVar.l(1, l5.longValue());
                }
                String str = aVar.f3709b;
                if (str == null) {
                    cVar.i(2);
                } else {
                    cVar.v(2, str);
                }
                String str2 = aVar.f3710c;
                if (str2 == null) {
                    cVar.i(3);
                } else {
                    cVar.v(3, str2);
                }
                String str3 = aVar.f3711d;
                if (str3 == null) {
                    cVar.i(4);
                } else {
                    cVar.v(4, str3);
                }
                String str4 = aVar.f3712e;
                if (str4 == null) {
                    cVar.i(5);
                } else {
                    cVar.v(5, str4);
                }
                String str5 = aVar.f3713f;
                if (str5 == null) {
                    cVar.i(6);
                } else {
                    cVar.v(6, str5);
                }
                String str6 = aVar.f3714g;
                if (str6 == null) {
                    cVar.i(7);
                } else {
                    cVar.v(7, str6);
                }
                String str7 = aVar.f3715h;
                if (str7 == null) {
                    cVar.i(8);
                    return;
                } else {
                    cVar.v(8, str7);
                    return;
                }
            case 1:
                L5.b bVar = (L5.b) obj;
                Integer num2 = bVar.f3716a;
                if (num2 == null) {
                    cVar.i(1);
                } else {
                    cVar.l(1, (long) num2.intValue());
                }
                String str8 = bVar.f3717b;
                if (str8 == null) {
                    cVar.i(2);
                } else {
                    cVar.v(2, str8);
                }
                String str9 = bVar.f3718c;
                if (str9 == null) {
                    cVar.i(3);
                } else {
                    cVar.v(3, str9);
                }
                String str10 = bVar.f3719d;
                if (str10 == null) {
                    cVar.i(4);
                } else {
                    cVar.v(4, str10);
                }
                String str11 = bVar.f3720e;
                if (str11 == null) {
                    cVar.i(5);
                } else {
                    cVar.v(5, str11);
                }
                String str12 = bVar.f3721f;
                if (str12 == null) {
                    cVar.i(6);
                } else {
                    cVar.v(6, str12);
                }
                String str13 = bVar.f3722g;
                if (str13 == null) {
                    cVar.i(7);
                } else {
                    cVar.v(7, str13);
                }
                Integer num3 = bVar.f3723h;
                if (num3 == null) {
                    cVar.i(8);
                } else {
                    cVar.l(8, (long) num3.intValue());
                }
                String str14 = bVar.f3724i;
                if (str14 == null) {
                    cVar.i(9);
                } else {
                    cVar.v(9, str14);
                }
                String str15 = bVar.j;
                if (str15 == null) {
                    cVar.i(10);
                    return;
                } else {
                    cVar.v(10, str15);
                    return;
                }
            case 2:
                L5.d dVar = (L5.d) obj;
                Long l7 = dVar.f3725a;
                if (l7 == null) {
                    cVar.i(1);
                } else {
                    cVar.l(1, l7.longValue());
                }
                Long l8 = dVar.f3726b;
                if (l8 == null) {
                    cVar.i(2);
                } else {
                    cVar.l(2, l8.longValue());
                }
                String str16 = dVar.f3727c;
                if (str16 == null) {
                    cVar.i(3);
                } else {
                    cVar.v(3, str16);
                }
                String str17 = dVar.f3728d;
                if (str17 == null) {
                    cVar.i(4);
                } else {
                    cVar.v(4, str17);
                }
                String str18 = dVar.f3729e;
                if (str18 == null) {
                    cVar.i(5);
                } else {
                    cVar.v(5, str18);
                }
                String str19 = dVar.f3730f;
                if (str19 == null) {
                    cVar.i(6);
                } else {
                    cVar.v(6, str19);
                }
                String str20 = dVar.f3731g;
                if (str20 == null) {
                    cVar.i(7);
                } else {
                    cVar.v(7, str20);
                }
                String str21 = dVar.f3732h;
                if (str21 == null) {
                    cVar.i(8);
                } else {
                    cVar.v(8, str21);
                }
                String str22 = dVar.f3733i;
                if (str22 == null) {
                    cVar.i(9);
                } else {
                    cVar.v(9, str22);
                }
                String str23 = dVar.j;
                if (str23 == null) {
                    cVar.i(10);
                } else {
                    cVar.v(10, str23);
                }
                Integer num4 = dVar.f3734k;
                if (num4 == null) {
                    cVar.i(11);
                    return;
                } else {
                    cVar.l(11, (long) num4.intValue());
                    return;
                }
            case 3:
                f fVar = (f) obj;
                Long l9 = fVar.f3742a;
                if (l9 == null) {
                    cVar.i(1);
                } else {
                    cVar.l(1, l9.longValue());
                }
                Long l10 = fVar.f3743b;
                if (l10 == null) {
                    cVar.i(2);
                } else {
                    cVar.l(2, l10.longValue());
                }
                String str24 = fVar.f3744c;
                if (str24 == null) {
                    cVar.i(3);
                } else {
                    cVar.v(3, str24);
                }
                String str25 = fVar.f3745d;
                if (str25 == null) {
                    cVar.i(4);
                } else {
                    cVar.v(4, str25);
                }
                String str26 = fVar.f3746e;
                if (str26 == null) {
                    cVar.i(5);
                } else {
                    cVar.v(5, str26);
                }
                String str27 = fVar.f3747f;
                if (str27 == null) {
                    cVar.i(6);
                } else {
                    cVar.v(6, str27);
                }
                String str28 = fVar.f3748g;
                if (str28 == null) {
                    cVar.i(7);
                } else {
                    cVar.v(7, str28);
                }
                String str29 = fVar.f3749h;
                if (str29 == null) {
                    cVar.i(8);
                } else {
                    cVar.v(8, str29);
                }
                String str30 = fVar.f3750i;
                if (str30 == null) {
                    cVar.i(9);
                } else {
                    cVar.v(9, str30);
                }
                String str31 = fVar.j;
                if (str31 == null) {
                    cVar.i(10);
                } else {
                    cVar.v(10, str31);
                }
                Integer num5 = fVar.f3751k;
                if (num5 == null) {
                    cVar.i(11);
                } else {
                    cVar.l(11, (long) num5.intValue());
                }
                Integer num6 = fVar.f3752l;
                if (num6 == null) {
                    cVar.i(12);
                } else {
                    cVar.l(12, (long) num6.intValue());
                }
                Integer num7 = fVar.f3753m;
                if (num7 == null) {
                    cVar.i(13);
                } else {
                    cVar.l(13, (long) num7.intValue());
                }
                Integer num8 = fVar.f3754n;
                if (num8 == null) {
                    cVar.i(14);
                } else {
                    cVar.l(14, (long) num8.intValue());
                }
                String str32 = fVar.f3755o;
                if (str32 == null) {
                    cVar.i(15);
                } else {
                    cVar.v(15, str32);
                }
                String str33 = fVar.f3756p;
                if (str33 == null) {
                    cVar.i(16);
                } else {
                    cVar.v(16, str33);
                }
                String str34 = fVar.f3757q;
                if (str34 == null) {
                    cVar.i(17);
                } else {
                    cVar.v(17, str34);
                }
                String str35 = fVar.f3758r;
                if (str35 == null) {
                    cVar.i(18);
                } else {
                    cVar.v(18, str35);
                }
                String str36 = fVar.f3759s;
                if (str36 == null) {
                    cVar.i(19);
                } else {
                    cVar.v(19, str36);
                }
                String str37 = fVar.f3760t;
                if (str37 == null) {
                    cVar.i(20);
                } else {
                    cVar.v(20, str37);
                }
                String str38 = fVar.f3761u;
                if (str38 == null) {
                    cVar.i(21);
                } else {
                    cVar.v(21, str38);
                }
                String str39 = fVar.f3762v;
                if (str39 == null) {
                    cVar.i(22);
                } else {
                    cVar.v(22, str39);
                }
                Long l11 = fVar.f3763w;
                if (l11 == null) {
                    cVar.i(23);
                } else {
                    cVar.l(23, l11.longValue());
                }
                Integer num9 = fVar.x;
                if (num9 == null) {
                    cVar.i(24);
                } else {
                    cVar.l(24, (long) num9.intValue());
                }
                Long l12 = fVar.f3764y;
                if (l12 == null) {
                    cVar.i(25);
                } else {
                    cVar.l(25, l12.longValue());
                }
                Double d9 = fVar.f3765z;
                if (d9 == null) {
                    cVar.i(26);
                } else {
                    cVar.j(26, d9.doubleValue());
                }
                Double d10 = fVar.f3735A;
                if (d10 == null) {
                    cVar.i(27);
                } else {
                    cVar.j(27, d10.doubleValue());
                }
                Boolean bool = fVar.f3736B;
                if (bool == null) {
                    num = null;
                } else {
                    num = Integer.valueOf(bool.booleanValue() ? 1 : 0);
                }
                if (num == null) {
                    cVar.i(28);
                } else {
                    cVar.l(28, (long) num.intValue());
                }
                Double d11 = fVar.f3737C;
                if (d11 == null) {
                    cVar.i(29);
                } else {
                    cVar.j(29, d11.doubleValue());
                }
                String str40 = fVar.f3738D;
                if (str40 == null) {
                    cVar.i(30);
                } else {
                    cVar.v(30, str40);
                }
                String str41 = fVar.f3739E;
                if (str41 == null) {
                    cVar.i(31);
                } else {
                    cVar.v(31, str41);
                }
                Integer num10 = fVar.f3740F;
                if (num10 == null) {
                    cVar.i(32);
                } else {
                    cVar.l(32, (long) num10.intValue());
                }
                Integer num11 = fVar.f3741G;
                if (num11 == null) {
                    cVar.i(33);
                    return;
                } else {
                    cVar.l(33, (long) num11.intValue());
                    return;
                }
            case 4:
                g gVar = (g) obj;
                Long l13 = gVar.f3766a;
                if (l13 == null) {
                    cVar.i(1);
                } else {
                    cVar.l(1, l13.longValue());
                }
                String str42 = gVar.f3767b;
                if (str42 == null) {
                    cVar.i(2);
                } else {
                    cVar.v(2, str42);
                }
                Integer num12 = gVar.f3768c;
                if (num12 == null) {
                    cVar.i(3);
                } else {
                    cVar.l(3, (long) num12.intValue());
                }
                String str43 = gVar.f3769d;
                if (str43 == null) {
                    cVar.i(4);
                } else {
                    cVar.v(4, str43);
                }
                String str44 = gVar.f3770e;
                if (str44 == null) {
                    cVar.i(5);
                } else {
                    cVar.v(5, str44);
                }
                String str45 = gVar.f3771f;
                if (str45 == null) {
                    cVar.i(6);
                } else {
                    cVar.v(6, str45);
                }
                String str46 = gVar.f3772g;
                if (str46 == null) {
                    cVar.i(7);
                } else {
                    cVar.v(7, str46);
                }
                String str47 = gVar.f3773h;
                if (str47 == null) {
                    cVar.i(8);
                } else {
                    cVar.v(8, str47);
                }
                Integer num13 = gVar.f3774i;
                if (num13 == null) {
                    cVar.i(9);
                } else {
                    cVar.l(9, (long) num13.intValue());
                }
                Integer num14 = gVar.j;
                if (num14 == null) {
                    cVar.i(10);
                    return;
                } else {
                    cVar.l(10, (long) num14.intValue());
                    return;
                }
            case 5:
                L5.h hVar = (L5.h) obj;
                Long l14 = hVar.f3775a;
                if (l14 == null) {
                    cVar.i(1);
                } else {
                    cVar.l(1, l14.longValue());
                }
                Long l15 = hVar.f3776b;
                if (l15 == null) {
                    cVar.i(2);
                } else {
                    cVar.l(2, l15.longValue());
                }
                String str48 = hVar.f3777c;
                if (str48 == null) {
                    cVar.i(3);
                } else {
                    cVar.v(3, str48);
                }
                String str49 = hVar.f3778d;
                if (str49 == null) {
                    cVar.i(4);
                } else {
                    cVar.v(4, str49);
                }
                String str50 = hVar.f3779e;
                if (str50 == null) {
                    cVar.i(5);
                } else {
                    cVar.v(5, str50);
                }
                String str51 = hVar.f3780f;
                if (str51 == null) {
                    cVar.i(6);
                } else {
                    cVar.v(6, str51);
                }
                String str52 = hVar.f3781g;
                if (str52 == null) {
                    cVar.i(7);
                } else {
                    cVar.v(7, str52);
                }
                String str53 = hVar.f3782h;
                if (str53 == null) {
                    cVar.i(8);
                } else {
                    cVar.v(8, str53);
                }
                String str54 = hVar.f3783i;
                if (str54 == null) {
                    cVar.i(9);
                    return;
                } else {
                    cVar.v(9, str54);
                    return;
                }
            case 6:
                L5.i iVar = (L5.i) obj;
                Long l16 = iVar.f3784a;
                if (l16 == null) {
                    cVar.i(1);
                } else {
                    cVar.l(1, l16.longValue());
                }
                Long l17 = iVar.f3785b;
                if (l17 == null) {
                    cVar.i(2);
                } else {
                    cVar.l(2, l17.longValue());
                }
                String str55 = iVar.f3786c;
                if (str55 == null) {
                    cVar.i(3);
                } else {
                    cVar.v(3, str55);
                }
                String str56 = iVar.f3787d;
                if (str56 == null) {
                    cVar.i(4);
                } else {
                    cVar.v(4, str56);
                }
                Double d12 = iVar.f3788e;
                if (d12 == null) {
                    cVar.i(5);
                } else {
                    cVar.j(5, d12.doubleValue());
                }
                Double d13 = iVar.f3789f;
                if (d13 == null) {
                    cVar.i(6);
                } else {
                    cVar.j(6, d13.doubleValue());
                }
                String str57 = iVar.f3790g;
                if (str57 == null) {
                    cVar.i(7);
                } else {
                    cVar.v(7, str57);
                }
                String str58 = iVar.f3791h;
                if (str58 == null) {
                    cVar.i(8);
                } else {
                    cVar.v(8, str58);
                }
                String str59 = iVar.f3792i;
                if (str59 == null) {
                    cVar.i(9);
                } else {
                    cVar.v(9, str59);
                }
                String str60 = iVar.j;
                if (str60 == null) {
                    cVar.i(10);
                    return;
                } else {
                    cVar.v(10, str60);
                    return;
                }
            case 7:
                j jVar = (j) obj;
                Long l18 = jVar.f3793a;
                if (l18 == null) {
                    cVar.i(1);
                } else {
                    cVar.l(1, l18.longValue());
                }
                String str61 = jVar.f3794b;
                if (str61 == null) {
                    cVar.i(2);
                } else {
                    cVar.v(2, str61);
                }
                String str62 = jVar.f3795c;
                if (str62 == null) {
                    cVar.i(3);
                } else {
                    cVar.v(3, str62);
                }
                String str63 = jVar.f3796d;
                if (str63 == null) {
                    cVar.i(4);
                } else {
                    cVar.v(4, str63);
                }
                Double d14 = jVar.f3797e;
                if (d14 == null) {
                    cVar.i(5);
                } else {
                    cVar.j(5, d14.doubleValue());
                }
                Double d15 = jVar.f3798f;
                if (d15 == null) {
                    cVar.i(6);
                } else {
                    cVar.j(6, d15.doubleValue());
                }
                String str64 = jVar.f3799g;
                if (str64 == null) {
                    cVar.i(7);
                } else {
                    cVar.v(7, str64);
                }
                String str65 = jVar.f3800h;
                if (str65 == null) {
                    cVar.i(8);
                    return;
                } else {
                    cVar.v(8, str65);
                    return;
                }
            case 8:
                L5.k kVar = (L5.k) obj;
                Integer num15 = kVar.f3801a;
                if (num15 == null) {
                    cVar.i(1);
                } else {
                    cVar.l(1, (long) num15.intValue());
                }
                Integer num16 = kVar.f3802b;
                if (num16 == null) {
                    cVar.i(2);
                } else {
                    cVar.l(2, (long) num16.intValue());
                }
                Integer num17 = kVar.f3803c;
                if (num17 == null) {
                    cVar.i(3);
                } else {
                    cVar.l(3, (long) num17.intValue());
                }
                String str66 = kVar.f3804d;
                if (str66 == null) {
                    cVar.i(4);
                } else {
                    cVar.v(4, str66);
                }
                String str67 = kVar.f3805e;
                if (str67 == null) {
                    cVar.i(5);
                } else {
                    cVar.v(5, str67);
                }
                String str68 = kVar.f3806f;
                if (str68 == null) {
                    cVar.i(6);
                } else {
                    cVar.v(6, str68);
                }
                String str69 = kVar.f3807g;
                if (str69 == null) {
                    cVar.i(7);
                } else {
                    cVar.v(7, str69);
                }
                Integer num18 = kVar.f3808h;
                if (num18 == null) {
                    cVar.i(8);
                } else {
                    cVar.l(8, (long) num18.intValue());
                }
                Integer num19 = kVar.f3809i;
                if (num19 == null) {
                    cVar.i(9);
                } else {
                    cVar.l(9, (long) num19.intValue());
                }
                Integer num20 = kVar.j;
                if (num20 == null) {
                    cVar.i(10);
                    return;
                } else {
                    cVar.l(10, (long) num20.intValue());
                    return;
                }
            default:
                l lVar = (l) obj;
                Long l19 = lVar.f3810a;
                if (l19 == null) {
                    cVar.i(1);
                } else {
                    cVar.l(1, l19.longValue());
                }
                String str70 = lVar.f3811b;
                if (str70 == null) {
                    cVar.i(2);
                } else {
                    cVar.v(2, str70);
                }
                String str71 = lVar.f3812c;
                if (str71 == null) {
                    cVar.i(3);
                } else {
                    cVar.v(3, str71);
                }
                String str72 = lVar.f3813d;
                if (str72 == null) {
                    cVar.i(4);
                } else {
                    cVar.v(4, str72);
                }
                String str73 = lVar.f3814e;
                if (str73 == null) {
                    cVar.i(5);
                    return;
                } else {
                    cVar.v(5, str73);
                    return;
                }
        }
    }

    public final String i() {
        switch (this.f3553a) {
            case 0:
                return "INSERT OR ABORT INTO `aktivitas_manual` (`id`,`user_id`,`aktivitas`,`waktu`,`lokasi_presensi_id`,`presensi_id`,`presensi_manual_id`,`is_manual`) VALUES (?,?,?,?,?,?,?,?)";
            case 1:
                return "INSERT OR REPLACE INTO `daftar_cuti` (`cutiId`,`tglAkhir`,`tglAwal`,`keterangan`,`fileLampiran`,`nama`,`lampiran`,`kStatus`,`status`,`tingkat`) VALUES (?,?,?,?,?,?,?,?,?,?)";
            case 2:
                return "INSERT OR REPLACE INTO `history_presensi` (`id`,`presensi_id`,`waktu_scan`,`kode`,`label`,`latitude`,`longitude`,`nama_perangkat`,`nama_lokasi`,`alamat`,`is_manual`) VALUES (?,?,?,?,?,?,?,?,?,?,?)";
            case 3:
                return "INSERT OR REPLACE INTO `jadwal` (`id`,`jadwal_detail_id`,`version`,`hari`,`jam_datang`,`jam_pulang`,`jam_istirahat_mulai`,`jam_istirahat_selesai`,`jam_toleransi_datang`,`jam_toleransi_pulang`,`toleransi_datang`,`toleransi_pulang`,`toleransi_istirahat_mulai`,`toleransi_istirahat_selesai`,`batas_jam_datang_mulai`,`batas_jam_datang_akhir`,`batas_jam_pulang_mulai`,`batas_jam_pulang_akhir`,`batas_awal_jam_istirahat_mulai`,`batas_awal_jam_istirahat_selesai`,`batas_akhir_jam_istirahat_mulai`,`batas_akhir_jam_istirahat_selesai`,`konfigurasi_jadwal_id`,`k_tipe_jadwal`,`user_id`,`latitude`,`longitude`,`is_radius`,`radius`,`jam_toleransi_istirahat_mulai`,`jam_toleransi_istirahat_selesai`,`k_jenis_presensi`,`is_jadwal_disable`) VALUES (?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?)";
            case 4:
                return "INSERT OR REPLACE INTO `kuesioner` (`id`,`wkt_selesai`,`periode_id`,`nama`,`deskripsi`,`persentase`,`url`,`mode_kuesioner`,`is_required`,`is_sebelum_presensi`) VALUES (?,?,?,?,?,?,?,?,?,?)";
            case 5:
                return "INSERT OR REPLACE INTO `lokasi` (`id`,`lokasi_presensi_id`,`nama`,`alamat`,`organisasi_id`,`radius`,`latitude`,`longitude`,`area`) VALUES (?,?,?,?,?,?,?,?,?)";
            case 6:
                return "INSERT OR ABORT INTO `presensi_manual` (`id`,`user_id`,`lokasi_presensi_id`,`kode`,`latitude`,`longitude`,`nama_perangkat`,`nama`,`waktu_scan`,`photo_path`) VALUES (?,?,?,?,?,?,?,?,?,?)";
            case 7:
                return "INSERT OR IGNORE INTO `presensi_non_biometrik` (`id`,`user_id`,`waktu_scan`,`kode`,`latitude`,`longitude`,`nama_perangkat`,`percobaan_ke`) VALUES (?,?,?,?,?,?,?,?)";
            case 8:
                return "INSERT OR REPLACE INTO `saldo_cuti` (`cutiKategoriId`,`sisa`,`total`,`nama`,`singkat`,`tglMulai`,`tglSelesai`,`digunakan`,`maksAjuan`,`isSaldo`) VALUES (?,?,?,?,?,?,?,?,?,?)";
            default:
                return "INSERT OR REPLACE INTO `stat_presensi_today` (`id`,`user_id`,`organisasi_id`,`tanggal`,`status`) VALUES (?,?,?,?,?)";
        }
    }

    /* JADX WARNING: Code restructure failed: missing block: B:16:0x0032, code lost:
        r0 = move-exception;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:17:0x0033, code lost:
        android.support.v4.media.session.i.i(r2, r3);
     */
    /* JADX WARNING: Code restructure failed: missing block: B:18:0x0036, code lost:
        throw r0;
     */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public void p(R0.a r2, java.lang.Iterable r3) {
        /*
            r1 = this;
            java.lang.String r0 = "connection"
            kotlin.jvm.internal.k.f(r2, r0)
            if (r3 != 0) goto L_0x0008
            return
        L_0x0008:
            java.lang.String r0 = r1.i()
            R0.c r2 = r2.C(r0)
            java.util.Iterator r3 = r3.iterator()     // Catch:{ all -> 0x002a }
        L_0x0014:
            boolean r0 = r3.hasNext()     // Catch:{ all -> 0x002a }
            if (r0 == 0) goto L_0x002c
            java.lang.Object r0 = r3.next()     // Catch:{ all -> 0x002a }
            if (r0 == 0) goto L_0x0014
            r1.b(r2, r0)     // Catch:{ all -> 0x002a }
            r2.e0()     // Catch:{ all -> 0x002a }
            r2.reset()     // Catch:{ all -> 0x002a }
            goto L_0x0014
        L_0x002a:
            r3 = move-exception
            goto L_0x0031
        L_0x002c:
            r3 = 0
            android.support.v4.media.session.i.i(r2, r3)
            return
        L_0x0031:
            throw r3     // Catch:{ all -> 0x0032 }
        L_0x0032:
            r0 = move-exception
            android.support.v4.media.session.i.i(r2, r3)
            throw r0
        */
        throw new UnsupportedOperationException("Method not decompiled: K5.e.p(R0.a, java.lang.Iterable):void");
    }

    /* JADX WARNING: Code restructure failed: missing block: B:13:0x0035, code lost:
        r0 = move-exception;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:14:0x0036, code lost:
        android.support.v4.media.session.i.i(r3, r4);
     */
    /* JADX WARNING: Code restructure failed: missing block: B:15:0x0039, code lost:
        throw r0;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:19:0x003c, code lost:
        r4 = move-exception;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:20:0x003d, code lost:
        android.support.v4.media.session.i.i(r0, r3);
     */
    /* JADX WARNING: Code restructure failed: missing block: B:21:0x0040, code lost:
        throw r4;
     */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public long q(R0.a r3, java.lang.Object r4) {
        /*
            r2 = this;
            java.lang.String r0 = "connection"
            kotlin.jvm.internal.k.f(r3, r0)
            java.lang.String r0 = r2.i()
            R0.c r0 = r3.C(r0)
            r2.b(r0, r4)     // Catch:{ all -> 0x003a }
            r0.e0()     // Catch:{ all -> 0x003a }
            r4 = 0
            android.support.v4.media.session.i.i(r0, r4)
            int r0 = l1.C1393f.j(r3)
            if (r0 != 0) goto L_0x0020
            r3 = -1
            goto L_0x0032
        L_0x0020:
            java.lang.String r0 = "SELECT last_insert_rowid()"
            R0.c r3 = r3.C(r0)
            r3.e0()     // Catch:{ all -> 0x0033 }
            r0 = 0
            long r0 = r3.getLong(r0)     // Catch:{ all -> 0x0033 }
            android.support.v4.media.session.i.i(r3, r4)
            r3 = r0
        L_0x0032:
            return r3
        L_0x0033:
            r4 = move-exception
            throw r4     // Catch:{ all -> 0x0035 }
        L_0x0035:
            r0 = move-exception
            android.support.v4.media.session.i.i(r3, r4)
            throw r0
        L_0x003a:
            r3 = move-exception
            throw r3     // Catch:{ all -> 0x003c }
        L_0x003c:
            r4 = move-exception
            android.support.v4.media.session.i.i(r0, r3)
            throw r4
        */
        throw new UnsupportedOperationException("Method not decompiled: K5.e.q(R0.a, java.lang.Object):long");
    }
}
