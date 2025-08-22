package a;

import H7.g;
import I2.D;
import L5.f;
import N8.c;
import P8.b;
import Q8.C0157a;
import S.j;
import U8.a;
import V2.d;
import W6.e;
import a8.C0273c;
import android.app.AlarmManager;
import android.app.PendingIntent;
import android.content.Context;
import android.content.SharedPreferences;
import android.content.res.Resources;
import android.graphics.Typeface;
import android.location.Location;
import android.os.Build;
import android.os.Looper;
import android.support.v4.media.session.i;
import b3.C0367k1;
import com.google.android.gms.common.api.Status;
import com.google.android.gms.internal.measurement.Y1;
import com.google.android.gms.internal.measurement.Z1;
import d4.C0846b;
import d8.h;
import d8.l;
import f3.C0926c;
import f3.C0933j;
import f3.C0934k;
import f3.C0935l;
import f3.C0937n;
import f3.C0939p;
import id.masook.masookpersonal.util.alarm.AlarmBroadcastReceiver;
import id.masook.personal.kotabaru.R;
import java.io.File;
import java.io.InputStream;
import java.util.ArrayList;
import java.util.Date;
import java.util.Iterator;
import java.util.List;
import java.util.Locale;
import java.util.Objects;
import java.util.concurrent.Callable;
import java.util.concurrent.CancellationException;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.CountDownLatch;
import java.util.concurrent.ExecutionException;
import java.util.concurrent.Executor;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.TimeoutException;
import java.util.concurrent.atomic.AtomicReference;
import kotlin.jvm.internal.k;
import n7.C1467a;
import org.joda.time.DateTime;
import org.joda.time.LocalDate;
import org.joda.time.chrono.BaseChronology;
import org.joda.time.chrono.ISOChronology;
import q8.C1659y;
import v7.C1806a;
import y1.C1867d;
import y1.C1868e;

/* renamed from: a.a  reason: case insensitive filesystem */
public abstract class C0252a implements b {

    /* renamed from: b  reason: collision with root package name */
    public static AlarmManager f6672b;

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ int f6673a;

    public /* synthetic */ C0252a(int i6) {
        this.f6673a = i6;
    }

    public static void A(Context context, f fVar) {
        PendingIntent pendingIntent;
        PendingIntent pendingIntent2;
        PendingIntent pendingIntent3;
        PendingIntent pendingIntent4;
        PendingIntent pendingIntent5;
        PendingIntent pendingIntent6;
        PendingIntent pendingIntent7;
        PendingIntent pendingIntent8;
        Context context2 = context;
        f fVar2 = fVar;
        k.f(fVar2, "jadwal");
        SharedPreferences sharedPreferences = context2.getSharedPreferences("masookPreferensiPengguna", 0);
        sharedPreferences.edit();
        boolean z9 = sharedPreferences.getBoolean("isAlarmEnabled", false);
        sharedPreferences.getBoolean("isAlarmScreenOn", false);
        sharedPreferences.getBoolean("isAlarmVibrate", false);
        sharedPreferences.getBoolean("isAlarmUseSound", false);
        Object systemService = context2.getSystemService("alarm");
        k.d(systemService, "null cannot be cast to non-null type android.app.AlarmManager");
        f6672b = (AlarmManager) systemService;
        l.D("kotabaruProduction", "kotaBaru", true);
        String str = fVar2.f3755o;
        Class<AlarmBroadcastReceiver> cls = AlarmBroadcastReceiver.class;
        if (str != null) {
            long c9 = e.c(str);
            if (Build.VERSION.SDK_INT >= 31) {
                pendingIntent8 = PendingIntent.getBroadcast(context2, 2111, V3.b.f(context2, cls, new g[]{new g("alarmTitle", context2.getString(R.string.app_name)), new g("alarmBody", context2.getString(R.string.alarm_content_batas_awal_datang)), new g("triggerRequestCode", 2111), new g("triggerTime", Long.valueOf(c9))}), 67108864);
            } else {
                pendingIntent8 = PendingIntent.getBroadcast(context2, 2111, V3.b.f(context2, cls, new g[]{new g("alarmTitle", context2.getString(R.string.app_name)), new g("alarmBody", context2.getString(R.string.alarm_content_batas_awal_datang)), new g("triggerRequestCode", 2111), new g("triggerTime", Long.valueOf(c9))}), 134217728);
            }
            AlarmManager alarmManager = f6672b;
            if (alarmManager != null) {
                alarmManager.cancel(pendingIntent8);
            }
            if (z9) {
                k.c(pendingIntent8);
                y(pendingIntent8, c9);
            }
        }
        String str2 = fVar2.f3746e;
        if (str2 != null) {
            long c10 = e.c(str2);
            if (Build.VERSION.SDK_INT >= 31) {
                pendingIntent7 = PendingIntent.getBroadcast(context2, 2112, V3.b.f(context2, cls, new g[]{new g("alarmTitle", context2.getString(R.string.app_name)), new g("alarmBody", context2.getString(R.string.alarm_content_jadwal_datang)), new g("triggerRequestCode", 2112), new g("triggerTime", Long.valueOf(c10))}), 67108864);
            } else {
                pendingIntent7 = PendingIntent.getBroadcast(context2, 2112, V3.b.f(context2, cls, new g[]{new g("alarmTitle", context2.getString(R.string.app_name)), new g("alarmBody", context2.getString(R.string.alarm_content_jadwal_datang)), new g("triggerRequestCode", 2112), new g("triggerTime", Long.valueOf(c10))}), 134217728);
            }
            AlarmManager alarmManager2 = f6672b;
            if (alarmManager2 != null) {
                alarmManager2.cancel(pendingIntent7);
            }
            if (z9) {
                k.c(pendingIntent7);
                y(pendingIntent7, c10);
            }
        }
        String str3 = fVar2.f3756p;
        if (str3 != null) {
            long c11 = e.c(str3);
            if (Build.VERSION.SDK_INT >= 31) {
                pendingIntent6 = PendingIntent.getBroadcast(context2, 2113, V3.b.f(context2, cls, new g[]{new g("alarmTitle", context2.getString(R.string.app_name)), new g("alarmBody", context2.getString(R.string.alarm_content_batas_akhir_datang)), new g("triggerRequestCode", 2113), new g("triggerTime", Long.valueOf(c11))}), 67108864);
            } else {
                pendingIntent6 = PendingIntent.getBroadcast(context2, 2113, V3.b.f(context2, cls, new g[]{new g("alarmTitle", context2.getString(R.string.app_name)), new g("alarmBody", context2.getString(R.string.alarm_content_batas_akhir_datang)), new g("triggerRequestCode", 2113), new g("triggerTime", Long.valueOf(c11))}), 134217728);
            }
            AlarmManager alarmManager3 = f6672b;
            if (alarmManager3 != null) {
                alarmManager3.cancel(pendingIntent6);
            }
            if (z9) {
                k.c(pendingIntent6);
                y(pendingIntent6, c11);
            }
        }
        String str4 = fVar2.f3748g;
        if (str4 != null) {
            long c12 = e.c(str4);
            if (Build.VERSION.SDK_INT >= 31) {
                pendingIntent5 = PendingIntent.getBroadcast(context2, 2114, V3.b.f(context2, cls, new g[]{new g("alarmTitle", context2.getString(R.string.app_name)), new g("alarmBody", context2.getString(R.string.alarm_content_jadwal_mulai_istirahat)), new g("triggerRequestCode", 2114), new g("triggerTime", Long.valueOf(c12))}), 67108864);
            } else {
                pendingIntent5 = PendingIntent.getBroadcast(context2, 2114, V3.b.f(context2, cls, new g[]{new g("alarmTitle", context2.getString(R.string.app_name)), new g("alarmBody", context2.getString(R.string.alarm_content_jadwal_mulai_istirahat)), new g("triggerRequestCode", 2114), new g("triggerTime", Long.valueOf(c12))}), 134217728);
            }
            AlarmManager alarmManager4 = f6672b;
            if (alarmManager4 != null) {
                alarmManager4.cancel(pendingIntent5);
            }
            if (z9) {
                k.c(pendingIntent5);
                y(pendingIntent5, c12);
            }
        }
        String str5 = fVar2.f3749h;
        if (str5 != null) {
            long c13 = e.c(str5);
            if (Build.VERSION.SDK_INT >= 31) {
                pendingIntent4 = PendingIntent.getBroadcast(context2, 2115, V3.b.f(context2, cls, new g[]{new g("alarmTitle", context2.getString(R.string.app_name)), new g("alarmBody", context2.getString(R.string.alarm_content_jadwal_selesai_istirahat)), new g("triggerRequestCode", 2115), new g("triggerTime", Long.valueOf(c13))}), 67108864);
            } else {
                pendingIntent4 = PendingIntent.getBroadcast(context2, 2115, V3.b.f(context2, cls, new g[]{new g("alarmTitle", context2.getString(R.string.app_name)), new g("alarmBody", context2.getString(R.string.alarm_content_jadwal_selesai_istirahat)), new g("triggerRequestCode", 2115), new g("triggerTime", Long.valueOf(c13))}), 134217728);
            }
            AlarmManager alarmManager5 = f6672b;
            if (alarmManager5 != null) {
                alarmManager5.cancel(pendingIntent4);
            }
            if (z9) {
                k.c(pendingIntent4);
                y(pendingIntent4, c13);
            }
        }
        String str6 = fVar2.f3757q;
        if (str6 != null) {
            long c14 = e.c(str6);
            if (Build.VERSION.SDK_INT >= 31) {
                pendingIntent3 = PendingIntent.getBroadcast(context2, 2116, V3.b.f(context2, cls, new g[]{new g("alarmTitle", context2.getString(R.string.app_name)), new g("alarmBody", context2.getString(R.string.alarm_content_batas_awal_pulang)), new g("triggerRequestCode", 2116), new g("triggerTime", Long.valueOf(c14))}), 67108864);
            } else {
                pendingIntent3 = PendingIntent.getBroadcast(context2, 2116, V3.b.f(context2, cls, new g[]{new g("alarmTitle", context2.getString(R.string.app_name)), new g("alarmBody", context2.getString(R.string.alarm_content_batas_awal_pulang)), new g("triggerRequestCode", 2116), new g("triggerTime", Long.valueOf(c14))}), 134217728);
            }
            AlarmManager alarmManager6 = f6672b;
            if (alarmManager6 != null) {
                alarmManager6.cancel(pendingIntent3);
            }
            if (z9) {
                k.c(pendingIntent3);
                y(pendingIntent3, c14);
            }
        }
        String str7 = fVar2.f3747f;
        if (str7 != null) {
            long c15 = e.c(str7);
            if (Build.VERSION.SDK_INT >= 31) {
                pendingIntent2 = PendingIntent.getBroadcast(context2, 2117, V3.b.f(context2, cls, new g[]{new g("alarmTitle", context2.getString(R.string.app_name)), new g("alarmBody", context2.getString(R.string.alarm_content_jadwal_pulang)), new g("triggerRequestCode", 2117), new g("triggerTime", Long.valueOf(c15))}), 67108864);
            } else {
                pendingIntent2 = PendingIntent.getBroadcast(context2, 2117, V3.b.f(context2, cls, new g[]{new g("alarmTitle", context2.getString(R.string.app_name)), new g("alarmBody", context2.getString(R.string.alarm_content_jadwal_pulang)), new g("triggerRequestCode", 2117), new g("triggerTime", Long.valueOf(c15))}), 134217728);
            }
            AlarmManager alarmManager7 = f6672b;
            if (alarmManager7 != null) {
                alarmManager7.cancel(pendingIntent2);
            }
            if (z9) {
                k.c(pendingIntent2);
                y(pendingIntent2, c15);
            }
        }
        String str8 = fVar2.f3758r;
        if (str8 != null) {
            long c16 = e.c(str8);
            if (Build.VERSION.SDK_INT >= 31) {
                pendingIntent = PendingIntent.getBroadcast(context2, 2118, V3.b.f(context2, cls, new g[]{new g("alarmTitle", context2.getString(R.string.app_name)), new g("alarmBody", context2.getString(R.string.alarm_content_batas_akhir_pulang)), new g("triggerRequestCode", 2118), new g("triggerTime", Long.valueOf(c16))}), 67108864);
            } else {
                pendingIntent = PendingIntent.getBroadcast(context2, 2118, V3.b.f(context2, cls, new g[]{new g("alarmTitle", context2.getString(R.string.app_name)), new g("alarmBody", context2.getString(R.string.alarm_content_batas_akhir_pulang)), new g("triggerRequestCode", 2118), new g("triggerTime", Long.valueOf(c16))}), 134217728);
            }
            AlarmManager alarmManager8 = f6672b;
            if (alarmManager8 != null) {
                alarmManager8.cancel(pendingIntent);
            }
            if (z9) {
                k.c(pendingIntent);
                y(pendingIntent, c16);
            }
        }
    }

    public static final boolean B(double d9, double d10, double d11, double d12, double d13, M5.b bVar) {
        try {
            Location location = new Location("Lokasi Organisasi");
            location.setLatitude(d9);
            location.setLongitude(d10);
            Location location2 = new Location("Scan Absen Organisasi");
            location2.setLatitude(d11);
            location2.setLongitude(d12);
            if (((double) location.distanceTo(location2)) > d13) {
                return false;
            }
            return true;
        } catch (Exception e9) {
            e9.printStackTrace();
        }
    }

    public static C0939p C(List list) {
        if (list == null || list.isEmpty()) {
            return q((Object) null);
        }
        Iterator it = list.iterator();
        while (it.hasNext()) {
            if (((C0939p) it.next()) == null) {
                throw new NullPointerException("null tasks are not accepted");
            }
        }
        C0939p pVar = new C0939p();
        C0935l lVar = new C0935l(list.size(), pVar);
        Iterator it2 = list.iterator();
        while (it2.hasNext()) {
            C0939p pVar2 = (C0939p) it2.next();
            d dVar = C0934k.f16153b;
            pVar2.d(dVar, lVar);
            pVar2.c(dVar, lVar);
            pVar2.f16171b.e(new C0937n(dVar, (C0926c) lVar));
            pVar2.q();
        }
        return pVar;
    }

    public static final Y1 D(Z1 z12, byte[] bArr) {
        if (z12.f13402g - z12.f13403h == 0) {
            return new Y1(bArr);
        }
        throw new IllegalStateException("Did not write as much data as expected.");
    }

    public static Object E(C0939p pVar) {
        if (pVar.j()) {
            return pVar.h();
        }
        if (pVar.f16173d) {
            throw new CancellationException("Task is already canceled");
        }
        throw new ExecutionException(pVar.g());
    }

    public static Object e(C0939p pVar) {
        D.f("Must not be called on the main application thread");
        Looper myLooper = Looper.myLooper();
        if (myLooper == null || !Objects.equals(myLooper.getThread().getName(), "GoogleApiHandler")) {
            D.h(pVar, "Task must not be null");
            if (pVar.i()) {
                return E(pVar);
            }
            C1867d dVar = new C1867d(25);
            d dVar2 = C0934k.f16153b;
            pVar.d(dVar2, dVar);
            pVar.c(dVar2, dVar);
            pVar.f16171b.e(new C0937n(dVar2, (C0926c) dVar));
            pVar.q();
            ((CountDownLatch) dVar.f24375b).await();
            return E(pVar);
        }
        throw new IllegalStateException("Must not be called on GoogleApiHandler thread.");
    }

    public static Object f(C0939p pVar, long j, TimeUnit timeUnit) {
        D.f("Must not be called on the main application thread");
        Looper myLooper = Looper.myLooper();
        if (myLooper == null || !Objects.equals(myLooper.getThread().getName(), "GoogleApiHandler")) {
            D.h(pVar, "Task must not be null");
            D.h(timeUnit, "TimeUnit must not be null");
            if (pVar.i()) {
                return E(pVar);
            }
            C1867d dVar = new C1867d(25);
            d dVar2 = C0934k.f16153b;
            pVar.d(dVar2, dVar);
            pVar.c(dVar2, dVar);
            pVar.f16171b.e(new C0937n(dVar2, (C0926c) dVar));
            pVar.q();
            if (((CountDownLatch) dVar.f24375b).await(j, timeUnit)) {
                return E(pVar);
            }
            throw new TimeoutException("Timed out waiting for Task");
        }
        throw new IllegalStateException("Must not be called on GoogleApiHandler thread.");
    }

    public static C0939p g(Executor executor, Callable callable) {
        D.h(executor, "Executor must not be null");
        C0939p pVar = new C0939p();
        executor.execute(new C0367k1(12, pVar, callable, false));
        return pVar;
    }

    public static void h(int i6, Object[] objArr) {
        int i9 = 0;
        while (i9 < i6) {
            if (objArr[i9] != null) {
                i9++;
            } else {
                StringBuilder sb = new StringBuilder(20);
                sb.append("at index ");
                sb.append(i9);
                throw new NullPointerException(sb.toString());
            }
        }
    }

    /* JADX WARNING: type inference failed for: r5v1, types: [n0.o, H0.J] */
    /* JADX WARNING: Removed duplicated region for block: B:24:0x0081  */
    /* JADX WARNING: Removed duplicated region for block: B:33:? A[RETURN, SYNTHETIC] */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public static n0.o i(android.content.Context r8) {
        /*
            int r0 = android.os.Build.VERSION.SDK_INT
            r1 = 28
            if (r0 < r1) goto L_0x000e
            n0.c r0 = new n0.c
            r1 = 25
            r0.<init>(r1)
            goto L_0x0015
        L_0x000e:
            b3.z r0 = new b3.z
            r1 = 25
            r0.<init>(r1)
        L_0x0015:
            android.content.pm.PackageManager r1 = r8.getPackageManager()
            java.lang.String r2 = "Package manager required to locate emoji font provider"
            c1.K.d(r1, r2)
            android.content.Intent r2 = new android.content.Intent
            java.lang.String r3 = "androidx.content.action.LOAD_EMOJI_FONT"
            r2.<init>(r3)
            r3 = 0
            java.util.List r2 = r1.queryIntentContentProviders(r2, r3)
            java.util.Iterator r2 = r2.iterator()
        L_0x002e:
            boolean r4 = r2.hasNext()
            r5 = 0
            if (r4 == 0) goto L_0x004a
            java.lang.Object r4 = r2.next()
            android.content.pm.ResolveInfo r4 = (android.content.pm.ResolveInfo) r4
            android.content.pm.ProviderInfo r4 = r4.providerInfo
            if (r4 == 0) goto L_0x002e
            android.content.pm.ApplicationInfo r6 = r4.applicationInfo
            if (r6 == 0) goto L_0x002e
            int r6 = r6.flags
            r7 = 1
            r6 = r6 & r7
            if (r6 != r7) goto L_0x002e
            goto L_0x004b
        L_0x004a:
            r4 = r5
        L_0x004b:
            if (r4 != 0) goto L_0x004f
        L_0x004d:
            r1 = r5
            goto L_0x007e
        L_0x004f:
            java.lang.String r2 = r4.authority     // Catch:{ NameNotFoundException -> 0x0077 }
            java.lang.String r4 = r4.packageName     // Catch:{ NameNotFoundException -> 0x0077 }
            android.content.pm.Signature[] r0 = r0.c(r1, r4)     // Catch:{ NameNotFoundException -> 0x0077 }
            java.util.ArrayList r1 = new java.util.ArrayList     // Catch:{ NameNotFoundException -> 0x0077 }
            r1.<init>()     // Catch:{ NameNotFoundException -> 0x0077 }
            int r6 = r0.length     // Catch:{ NameNotFoundException -> 0x0077 }
        L_0x005d:
            if (r3 >= r6) goto L_0x006b
            r7 = r0[r3]     // Catch:{ NameNotFoundException -> 0x0077 }
            byte[] r7 = r7.toByteArray()     // Catch:{ NameNotFoundException -> 0x0077 }
            r1.add(r7)     // Catch:{ NameNotFoundException -> 0x0077 }
            int r3 = r3 + 1
            goto L_0x005d
        L_0x006b:
            java.util.List r0 = java.util.Collections.singletonList(r1)     // Catch:{ NameNotFoundException -> 0x0077 }
            S.e r1 = new S.e     // Catch:{ NameNotFoundException -> 0x0077 }
            java.lang.String r3 = "emojicompat-emoji-font"
            r1.<init>(r2, r4, r3, r0)     // Catch:{ NameNotFoundException -> 0x0077 }
            goto L_0x007e
        L_0x0077:
            r0 = move-exception
            java.lang.String r1 = "emoji2.text.DefaultEmojiConfig"
            android.util.Log.wtf(r1, r0)
            goto L_0x004d
        L_0x007e:
            if (r1 != 0) goto L_0x0081
            goto L_0x008b
        L_0x0081:
            n0.o r5 = new n0.o
            n0.n r0 = new n0.n
            r0.<init>(r8, r1)
            r5.<init>((n0.C1437g) r0)
        L_0x008b:
            return r5
        */
        throw new UnsupportedOperationException("Method not decompiled: a.C0252a.i(android.content.Context):n0.o");
    }

    public static C0939p p(Exception exc) {
        C0939p pVar = new C0939p();
        pVar.l(exc);
        return pVar;
    }

    public static C0939p q(Object obj) {
        C0939p pVar = new C0939p();
        pVar.m(obj);
        return pVar;
    }

    public static C1659y r(String str) {
        String str2;
        k.f(str, "<this>");
        h c9 = C1659y.f22632e.c(0, str);
        if (c9 != null) {
            Locale locale = Locale.ROOT;
            String lowerCase = ((String) ((d8.f) c9.a()).get(1)).toLowerCase(locale);
            k.e(lowerCase, "toLowerCase(...)");
            String lowerCase2 = ((String) ((d8.f) c9.a()).get(2)).toLowerCase(locale);
            k.e(lowerCase2, "toLowerCase(...)");
            ArrayList arrayList = new ArrayList();
            int i6 = c9.b().f6749b;
            while (true) {
                int i9 = i6 + 1;
                if (i9 >= str.length()) {
                    return new C1659y(str, lowerCase, lowerCase2, (String[]) arrayList.toArray(new String[0]));
                }
                h c10 = C1659y.f22633f.c(i9, str);
                if (c10 != null) {
                    d8.g gVar = c10.f15797c;
                    d8.e b9 = gVar.b(1);
                    String str3 = null;
                    if (b9 != null) {
                        str2 = b9.f15791a;
                    } else {
                        str2 = null;
                    }
                    if (str2 == null) {
                        i6 = c10.b().f6749b;
                    } else {
                        d8.e b10 = gVar.b(2);
                        if (b10 != null) {
                            str3 = b10.f15791a;
                        }
                        if (str3 == null) {
                            d8.e b11 = gVar.b(3);
                            k.c(b11);
                            str3 = b11.f15791a;
                        } else if (str3.length() > 0 && C1806a.f(str3.charAt(0), '\'', false) && l.G(str3, '\'') && str3.length() > 2) {
                            str3 = str3.substring(1, str3.length() - 1);
                            k.e(str3, "substring(...)");
                        }
                        arrayList.add(str2);
                        arrayList.add(str3);
                        i6 = c10.b().f6749b;
                    }
                } else {
                    StringBuilder sb = new StringBuilder("Parameter is not formatted correctly: \"");
                    String substring = str.substring(i9);
                    k.e(substring, "substring(...)");
                    sb.append(substring);
                    sb.append("\" for: \"");
                    sb.append(str);
                    sb.append('\"');
                    throw new IllegalArgumentException(sb.toString().toString());
                }
            }
        } else {
            throw new IllegalArgumentException("No subtype found for: \"" + str + '\"');
        }
    }

    public static C1659y v(String str) {
        k.f(str, "<this>");
        try {
            return r(str);
        } catch (IllegalArgumentException unused) {
            return null;
        }
    }

    public static final void w(Context context, V7.l lVar) {
        if (Looper.getMainLooper() == Looper.myLooper()) {
            lVar.invoke(context);
        } else {
            B5.e.f419a.post(new B5.d((Object) lVar, (Object) context, 0));
        }
    }

    public static final int x(V7.l lVar, C0273c cVar) {
        Comparable comparable = (Comparable) lVar.invoke(cVar);
        if (comparable != null) {
            cVar.getClass();
            Number number = (Number) comparable;
            if (cVar.a(number.intValue())) {
                return number.intValue();
            }
            throw new C1467a((RuntimeException) null, "Integer configuration selector selected value " + comparable + ". However it's not in the supported set of values. Supported parameters from: " + Integer.valueOf(cVar.f6748a) + " to " + Integer.valueOf(cVar.f6749b) + '.');
        }
        k.g(cVar, "supportedRange");
        throw new C1467a((RuntimeException) null, "Jpeg quality configuration selector couldn't select a value. Supported parameters from: " + Integer.valueOf(cVar.f6748a) + " to " + Integer.valueOf(cVar.f6749b) + '.');
    }

    public static void y(PendingIntent pendingIntent, long j) {
        AlarmManager alarmManager;
        C1868e eVar = a.f5785a;
        new DateTime(j).g("HH:mm:ss");
        eVar.getClass();
        C1868e.g(new Object[0]);
        int i6 = Build.VERSION.SDK_INT;
        if (i6 < 23) {
            AlarmManager alarmManager2 = f6672b;
            if (alarmManager2 != null) {
                alarmManager2.setExact(0, j, pendingIntent);
            }
        } else if (i6 >= 31) {
            AlarmManager alarmManager3 = f6672b;
            if (alarmManager3 != null && alarmManager3.canScheduleExactAlarms() && (alarmManager = f6672b) != null) {
                alarmManager.setExactAndAllowWhileIdle(0, j, pendingIntent);
            }
        } else {
            AlarmManager alarmManager4 = f6672b;
            if (alarmManager4 != null) {
                alarmManager4.setExactAndAllowWhileIdle(0, j, pendingIntent);
            }
        }
    }

    public static void z(Status status, Object obj, C0933j jVar) {
        G2.d dVar;
        if (status.f13187a <= 0) {
            jVar.a(obj);
            return;
        }
        if (status.f13189c != null) {
            dVar = new G2.d(status);
        } else {
            dVar = new G2.d(status);
        }
        jVar.f16151a.l(dVar);
    }

    public N8.a a(Object obj) {
        AtomicReference atomicReference = c.f4379a;
        return ISOChronology.U();
    }

    public int[] c(LocalDate localDate, Date date, N8.a aVar, C0157a aVar2) {
        return s(localDate, date, aVar);
    }

    public long d(Object obj, N8.a aVar) {
        AtomicReference atomicReference = c.f4379a;
        return System.currentTimeMillis();
    }

    public abstract Typeface j(Context context, L.e eVar, Resources resources, int i6);

    public abstract Typeface k(Context context, j[] jVarArr, int i6);

    public Typeface l(Context context, List list, int i6) {
        throw new IllegalStateException("createFromFontInfoWithFallback must only be called on API 29+");
    }

    public Typeface m(Context context, InputStream inputStream) {
        File q5 = i.q(context);
        if (q5 == null) {
            return null;
        }
        try {
            if (!i.l(q5, inputStream)) {
                return null;
            }
            Typeface createFromFile = Typeface.createFromFile(q5.getPath());
            q5.delete();
            return createFromFile;
        } catch (RuntimeException unused) {
            return null;
        } finally {
            q5.delete();
        }
    }

    public Typeface n(Context context, Resources resources, int i6, String str, int i9) {
        File q5 = i.q(context);
        if (q5 == null) {
            return null;
        }
        try {
            if (!i.k(q5, resources, i6)) {
                return null;
            }
            Typeface createFromFile = Typeface.createFromFile(q5.getPath());
            q5.delete();
            return createFromFile;
        } catch (RuntimeException unused) {
            return null;
        } finally {
            q5.delete();
        }
    }

    public j o(j[] jVarArr, int i6) {
        int i9;
        boolean z9;
        int i10;
        new C0846b(9);
        if ((i6 & 1) == 0) {
            i9 = 400;
        } else {
            i9 = 700;
        }
        if ((i6 & 2) != 0) {
            z9 = true;
        } else {
            z9 = false;
        }
        j jVar = null;
        int i11 = Integer.MAX_VALUE;
        for (j jVar2 : jVarArr) {
            int abs = Math.abs(jVar2.f5253c - i9) * 2;
            if (jVar2.f5254d == z9) {
                i10 = 0;
            } else {
                i10 = 1;
            }
            int i12 = abs + i10;
            if (jVar == null || i11 > i12) {
                jVar = jVar2;
                i11 = i12;
            }
        }
        return jVar;
    }

    public int[] s(LocalDate localDate, Date date, N8.a aVar) {
        long d9 = d(date, aVar);
        BaseChronology baseChronology = (BaseChronology) aVar;
        int[] iArr = new int[3];
        for (int i6 = 0; i6 < 3; i6++) {
            iArr[i6] = localDate.e(i6).b(baseChronology).c(d9);
        }
        return iArr;
    }

    public abstract int t();

    public String toString() {
        String str;
        switch (this.f6673a) {
            case 5:
                StringBuilder sb = new StringBuilder("Converter[");
                if (b() == null) {
                    str = "null";
                } else {
                    str = b().getName();
                }
                return A1.c.n(sb, str, "]");
            default:
                return super.toString();
        }
    }

    public abstract boolean u();

    public C0252a() {
        this.f6673a = 4;
        new ConcurrentHashMap();
    }
}
