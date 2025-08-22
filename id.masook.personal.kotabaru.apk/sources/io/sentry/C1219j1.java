package io.sentry;

import I0.Q;
import I6.B;
import R.b;
import V.C0204n;
import a.C0252a;
import a1.C0254a;
import android.animation.Animator;
import android.content.Context;
import android.content.SharedPreferences;
import android.database.Cursor;
import android.graphics.Rect;
import android.text.Spannable;
import android.text.SpannableString;
import android.util.Log;
import android.view.View;
import androidx.cardview.widget.CardView;
import androidx.core.view.WindowInsetsCompat;
import androidx.fragment.app.FragmentActivity;
import androidx.viewpager.widget.ViewPager;
import androidx.work.impl.WorkDatabase_Impl;
import b3.C;
import b3.C0334A;
import b3.C0392t0;
import com.google.android.gms.internal.measurement.C0540e2;
import f3.C0932i;
import f3.C0933j;
import f3.C0939p;
import g6.C1000p;
import g6.C1006w;
import h0.C1015a;
import h4.g;
import h4.o;
import i4.C1120d;
import io.sentry.clientreport.c;
import io.sentry.clientreport.e;
import io.sentry.clientreport.f;
import io.sentry.internal.debugmeta.a;
import io.sentry.protocol.r;
import io.sentry.protocol.y;
import io.sentry.util.d;
import java.io.BufferedInputStream;
import java.io.File;
import java.io.FileInputStream;
import java.io.FileNotFoundException;
import java.io.FileWriter;
import java.io.IOException;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Date;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.Objects;
import java.util.Properties;
import java.util.concurrent.Callable;
import java.util.concurrent.CopyOnWriteArrayList;
import java.util.concurrent.Executors;
import java.util.concurrent.Future;
import java.util.concurrent.ScheduledExecutorService;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.atomic.AtomicLong;
import java.util.concurrent.atomic.AtomicReference;
import java.util.concurrent.locks.ReentrantLock;
import k4.u0;
import l1.C1388a;
import l1.C1389b;
import l1.C1390c;
import l1.C1391d;
import l1.C1392e;
import l1.k;
import l1.l;
import n0.s;
import n0.t;
import n0.v;
import org.json.JSONObject;
import p4.C1586a;
import p4.C1587b;
import p4.C1588c;
import q4.C1612a;
import s0.C1689E;
import s0.C1709q;
import s0.P;
import u5.C1770b;
import y3.F;
import y3.G;

/* renamed from: io.sentry.j1  reason: case insensitive filesystem */
public final class C1219j1 implements C1157a0, a, f, C1389b, C1392e, l, n0.l, C0932i, C1612a, b, C1770b, C0204n {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ int f19014a;

    /* renamed from: b  reason: collision with root package name */
    public Object f19015b;

    /* renamed from: c  reason: collision with root package name */
    public Object f19016c;

    public /* synthetic */ C1219j1(int i6, Object obj, Object obj2, boolean z9) {
        this.f19014a = i6;
        this.f19015b = obj;
        this.f19016c = obj2;
    }

    public static C1226m m(R1 r12) {
        if (R1.Event.equals(r12)) {
            return C1226m.Error;
        }
        if (R1.Session.equals(r12)) {
            return C1226m.Session;
        }
        if (R1.Transaction.equals(r12)) {
            return C1226m.Transaction;
        }
        if (R1.UserFeedback.equals(r12)) {
            return C1226m.UserReport;
        }
        if (R1.Feedback.equals(r12)) {
            return C1226m.Feedback;
        }
        if (R1.Profile.equals(r12)) {
            return C1226m.Profile;
        }
        if (R1.ProfileChunk.equals(r12)) {
            return C1226m.ProfileChunkUi;
        }
        if (R1.Attachment.equals(r12)) {
            return C1226m.Attachment;
        }
        if (R1.CheckIn.equals(r12)) {
            return C1226m.Monitor;
        }
        if (R1.ReplayVideo.equals(r12)) {
            return C1226m.Replay;
        }
        if (R1.Log.equals(r12)) {
            return C1226m.LogItem;
        }
        return C1226m.Default;
    }

    public void A(boolean z9) {
        C1709q qVar = ((C1689E) this.f19016c).f22928v;
        if (qVar != null) {
            qVar.p().f22918l.A(true);
        }
        Iterator it = ((CopyOnWriteArrayList) this.f19015b).iterator();
        if (!it.hasNext()) {
            return;
        }
        if (it.next() != null) {
            throw new ClassCastException();
        } else if (z9) {
            throw null;
        } else {
            throw null;
        }
    }

    public void B(boolean z9) {
        C1709q qVar = ((C1689E) this.f19016c).f22928v;
        if (qVar != null) {
            qVar.p().f22918l.B(true);
        }
        Iterator it = ((CopyOnWriteArrayList) this.f19015b).iterator();
        if (!it.hasNext()) {
            return;
        }
        if (it.next() != null) {
            throw new ClassCastException();
        } else if (z9) {
            throw null;
        } else {
            throw null;
        }
    }

    public void C(boolean z9) {
        C1709q qVar = ((C1689E) this.f19016c).f22928v;
        if (qVar != null) {
            qVar.p().f22918l.C(true);
        }
        Iterator it = ((CopyOnWriteArrayList) this.f19015b).iterator();
        if (!it.hasNext()) {
            return;
        }
        if (it.next() != null) {
            throw new ClassCastException();
        } else if (z9) {
            throw null;
        } else {
            throw null;
        }
    }

    /* JADX WARNING: Removed duplicated region for block: B:13:0x002f  */
    /* JADX WARNING: Removed duplicated region for block: B:14:0x0034  */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public com.google.android.datatransport.cct.CctBackendFactory D(java.lang.String r14) {
        /*
            r13 = this;
            java.lang.String r0 = "."
            java.lang.String r1 = "Could not instantiate "
            java.lang.Object r2 = r13.f19016c
            java.util.Map r2 = (java.util.Map) r2
            r3 = 0
            r4 = 0
            if (r2 != 0) goto L_0x0086
            java.lang.Object r2 = r13.f19015b
            android.content.Context r2 = (android.content.Context) r2
            android.content.pm.PackageManager r5 = r2.getPackageManager()     // Catch:{ NameNotFoundException -> 0x002b }
            if (r5 != 0) goto L_0x0018
        L_0x0016:
            r2 = r4
            goto L_0x002d
        L_0x0018:
            android.content.ComponentName r6 = new android.content.ComponentName     // Catch:{ NameNotFoundException -> 0x002b }
            java.lang.Class<com.google.android.datatransport.runtime.backends.TransportBackendDiscovery> r7 = com.google.android.datatransport.runtime.backends.TransportBackendDiscovery.class
            r6.<init>(r2, r7)     // Catch:{ NameNotFoundException -> 0x002b }
            r2 = 128(0x80, float:1.794E-43)
            android.content.pm.ServiceInfo r2 = r5.getServiceInfo(r6, r2)     // Catch:{ NameNotFoundException -> 0x002b }
            if (r2 != 0) goto L_0x0028
            goto L_0x0016
        L_0x0028:
            android.os.Bundle r2 = r2.metaData     // Catch:{ NameNotFoundException -> 0x002b }
            goto L_0x002d
        L_0x002b:
            goto L_0x0016
        L_0x002d:
            if (r2 != 0) goto L_0x0034
            java.util.Map r2 = java.util.Collections.emptyMap()
            goto L_0x0084
        L_0x0034:
            java.util.HashMap r5 = new java.util.HashMap
            r5.<init>()
            java.util.Set r6 = r2.keySet()
            java.util.Iterator r6 = r6.iterator()
        L_0x0041:
            boolean r7 = r6.hasNext()
            if (r7 == 0) goto L_0x0083
            java.lang.Object r7 = r6.next()
            java.lang.String r7 = (java.lang.String) r7
            java.lang.Object r8 = r2.get(r7)
            boolean r9 = r8 instanceof java.lang.String
            if (r9 == 0) goto L_0x0041
            java.lang.String r9 = "backend:"
            boolean r9 = r7.startsWith(r9)
            if (r9 == 0) goto L_0x0041
            java.lang.String r8 = (java.lang.String) r8
            java.lang.String r9 = ","
            r10 = -1
            java.lang.String[] r8 = r8.split(r9, r10)
            int r9 = r8.length
            r10 = 0
        L_0x0068:
            if (r10 >= r9) goto L_0x0041
            r11 = r8[r10]
            java.lang.String r11 = r11.trim()
            boolean r12 = r11.isEmpty()
            if (r12 == 0) goto L_0x0077
            goto L_0x0080
        L_0x0077:
            r12 = 8
            java.lang.String r12 = r7.substring(r12)
            r5.put(r11, r12)
        L_0x0080:
            int r10 = r10 + 1
            goto L_0x0068
        L_0x0083:
            r2 = r5
        L_0x0084:
            r13.f19016c = r2
        L_0x0086:
            java.lang.Object r2 = r13.f19016c
            java.util.Map r2 = (java.util.Map) r2
            java.lang.Object r14 = r2.get(r14)
            java.lang.String r14 = (java.lang.String) r14
            if (r14 != 0) goto L_0x0093
            return r4
        L_0x0093:
            java.lang.Class r2 = java.lang.Class.forName(r14)     // Catch:{ ClassNotFoundException -> 0x00cc, IllegalAccessException -> 0x00c0, InstantiationException -> 0x00b4, NoSuchMethodException -> 0x00b0, InvocationTargetException -> 0x00ac }
            java.lang.Class<com.google.android.datatransport.cct.CctBackendFactory> r5 = com.google.android.datatransport.cct.CctBackendFactory.class
            java.lang.Class r2 = r2.asSubclass(r5)     // Catch:{ ClassNotFoundException -> 0x00cc, IllegalAccessException -> 0x00c0, InstantiationException -> 0x00b4, NoSuchMethodException -> 0x00b0, InvocationTargetException -> 0x00ac }
            java.lang.Class[] r5 = new java.lang.Class[r3]     // Catch:{ ClassNotFoundException -> 0x00cc, IllegalAccessException -> 0x00c0, InstantiationException -> 0x00b4, NoSuchMethodException -> 0x00b0, InvocationTargetException -> 0x00ac }
            java.lang.reflect.Constructor r2 = r2.getDeclaredConstructor(r5)     // Catch:{ ClassNotFoundException -> 0x00cc, IllegalAccessException -> 0x00c0, InstantiationException -> 0x00b4, NoSuchMethodException -> 0x00b0, InvocationTargetException -> 0x00ac }
            java.lang.Object[] r3 = new java.lang.Object[r3]     // Catch:{ ClassNotFoundException -> 0x00cc, IllegalAccessException -> 0x00c0, InstantiationException -> 0x00b4, NoSuchMethodException -> 0x00b0, InvocationTargetException -> 0x00ac }
            java.lang.Object r2 = r2.newInstance(r3)     // Catch:{ ClassNotFoundException -> 0x00cc, IllegalAccessException -> 0x00c0, InstantiationException -> 0x00b4, NoSuchMethodException -> 0x00b0, InvocationTargetException -> 0x00ac }
            com.google.android.datatransport.cct.CctBackendFactory r2 = (com.google.android.datatransport.cct.CctBackendFactory) r2     // Catch:{ ClassNotFoundException -> 0x00cc, IllegalAccessException -> 0x00c0, InstantiationException -> 0x00b4, NoSuchMethodException -> 0x00b0, InvocationTargetException -> 0x00ac }
            return r2
        L_0x00ac:
            r1.concat(r14)
            goto L_0x00db
        L_0x00b0:
            r1.concat(r14)
            goto L_0x00db
        L_0x00b4:
            java.lang.StringBuilder r2 = new java.lang.StringBuilder
            r2.<init>(r1)
            r2.append(r14)
            r2.append(r0)
            goto L_0x00db
        L_0x00c0:
            java.lang.StringBuilder r2 = new java.lang.StringBuilder
            r2.<init>(r1)
            r2.append(r14)
            r2.append(r0)
            goto L_0x00db
        L_0x00cc:
            java.lang.StringBuilder r0 = new java.lang.StringBuilder
            java.lang.String r1 = "Class "
            r0.<init>(r1)
            r0.append(r14)
            java.lang.String r14 = " is not found."
            r0.append(r14)
        L_0x00db:
            return r4
        */
        throw new UnsupportedOperationException("Method not decompiled: io.sentry.C1219j1.D(java.lang.String):com.google.android.datatransport.cct.CctBackendFactory");
    }

    public byte[] E() {
        Callable callable;
        if (((byte[]) this.f19015b) == null && (callable = (Callable) this.f19016c) != null) {
            this.f19015b = (byte[]) callable.call();
        }
        byte[] bArr = (byte[]) this.f19015b;
        if (bArr != null) {
            return bArr;
        }
        return new byte[0];
    }

    public int F() {
        C0254a adapter = ((ViewPager) this.f19016c).getAdapter();
        if (adapter != null) {
            return ((B) adapter).f2703g.size();
        }
        return 0;
    }

    /* JADX WARNING: type inference failed for: r6v0, types: [io.sentry.protocol.z, java.lang.Object] */
    public ArrayList G(Map map, ArrayList arrayList, boolean z9) {
        boolean z10;
        Thread currentThread = Thread.currentThread();
        if (map.isEmpty()) {
            return null;
        }
        ArrayList arrayList2 = new ArrayList();
        if (!map.containsKey(currentThread)) {
            map.put(currentThread, currentThread.getStackTrace());
        }
        for (Map.Entry entry : map.entrySet()) {
            Thread thread = (Thread) entry.getKey();
            if ((thread != currentThread || z9) && (arrayList == null || !arrayList.contains(Long.valueOf(thread.getId())) || z9)) {
                z10 = false;
            } else {
                z10 = true;
            }
            Thread thread2 = (Thread) entry.getKey();
            ? obj = new Object();
            obj.f19296c = thread2.getName();
            obj.f19295b = Integer.valueOf(thread2.getPriority());
            obj.f19294a = Long.valueOf(thread2.getId());
            obj.f19300g = Boolean.valueOf(thread2.isDaemon());
            obj.f19297d = thread2.getState().name();
            obj.f19298e = Boolean.valueOf(z10);
            ArrayList b9 = ((B0) this.f19015b).b((StackTraceElement[]) entry.getValue(), false);
            if (((m2) this.f19016c).isAttachStacktrace() && b9 != null && !b9.isEmpty()) {
                y yVar = new y(b9);
                yVar.f19292c = Boolean.TRUE;
                obj.f19302i = yVar;
            }
            arrayList2.add(obj);
        }
        return arrayList2;
    }

    public Properties H() {
        BufferedInputStream bufferedInputStream;
        String str = (String) this.f19015b;
        try {
            File file = new File(str);
            if (!file.isFile() || !file.canRead()) {
                return null;
            }
            bufferedInputStream = new BufferedInputStream(new FileInputStream(file));
            Properties properties = new Properties();
            properties.load(bufferedInputStream);
            bufferedInputStream.close();
            return properties;
        } catch (IOException e9) {
            ((G0) this.f19016c).m(S1.ERROR, e9, "Failed to load Sentry configuration from file: %s", str);
            return null;
        } catch (Throwable th) {
            th.addSuppressed(th);
        }
        throw th;
    }

    public void I(String str, String str2, Long l5) {
        AtomicLong atomicLong = (AtomicLong) ((Map) ((d) ((C1015a) this.f19015b).f16829a).a()).get(new c(str, str2));
        if (atomicLong != null) {
            atomicLong.addAndGet(l5.longValue());
        }
    }

    public void J(io.sentry.clientreport.b bVar) {
        if (bVar != null) {
            Iterator it = bVar.f18889b.iterator();
            while (it.hasNext()) {
                e eVar = (e) it.next();
                I(eVar.f18893a, eVar.f18894b, eVar.f18895c);
            }
        }
    }

    public void K(int i6, int i9, int i10, int i11) {
        CardView cardView = (CardView) this.f19016c;
        cardView.f7160d.set(i6, i9, i10, i11);
        Rect rect = cardView.f7159c;
        C1219j1.super.setPadding(i6 + rect.left, i9 + rect.top, i10 + rect.right, i11 + rect.bottom);
    }

    public Object a() {
        return (v) this.f19015b;
    }

    public List b() {
        BufferedInputStream bufferedInputStream;
        ILogger iLogger = (ILogger) this.f19016c;
        try {
            bufferedInputStream = new BufferedInputStream(((Context) this.f19015b).getAssets().open("sentry-debug-meta.properties"));
            Properties properties = new Properties();
            properties.load(bufferedInputStream);
            List singletonList = Collections.singletonList(properties);
            bufferedInputStream.close();
            return singletonList;
        } catch (FileNotFoundException unused) {
            iLogger.h(S1.INFO, "%s file was not found.", "sentry-debug-meta.properties");
            return null;
        } catch (IOException e9) {
            iLogger.q(S1.ERROR, "Error getting Proguard UUIDs.", e9);
            return null;
        } catch (RuntimeException e10) {
            iLogger.m(S1.ERROR, e10, "%s file is malformed.", "sentry-debug-meta.properties");
            return null;
        } catch (Throwable th) {
            th.addSuppressed(th);
        }
        throw th;
    }

    public void c() {
        ((Animator) this.f19015b).end();
        if (Log.isLoggable("FragmentManager", 2)) {
            Objects.toString((P) this.f19016c);
        }
    }

    public void d(io.sentry.clientreport.d dVar, C1226m mVar) {
        g(dVar, mVar, 1);
    }

    public boolean e(CharSequence charSequence, int i6, int i9, s sVar) {
        Spannable spannable;
        if ((sVar.f20778c & 4) > 0) {
            return true;
        }
        if (((v) this.f19015b) == null) {
            if (charSequence instanceof Spannable) {
                spannable = (Spannable) charSequence;
            } else {
                spannable = new SpannableString(charSequence);
            }
            this.f19015b = new v(spannable);
        }
        ((C0334A) this.f19016c).getClass();
        ((v) this.f19015b).setSpan(new t(sVar), i6, i9, 33);
        return true;
    }

    public StackTraceElement[] f(StackTraceElement[] stackTraceElementArr) {
        if (stackTraceElementArr.length <= 1024) {
            return stackTraceElementArr;
        }
        C1612a[] aVarArr = (C1612a[]) this.f19015b;
        StackTraceElement[] stackTraceElementArr2 = stackTraceElementArr;
        for (int i6 = 0; i6 < 1; i6++) {
            C1612a aVar = aVarArr[i6];
            if (stackTraceElementArr2.length <= 1024) {
                break;
            }
            stackTraceElementArr2 = aVar.f(stackTraceElementArr);
        }
        if (stackTraceElementArr2.length > 1024) {
            return ((C) this.f19016c).f(stackTraceElementArr2);
        }
        return stackTraceElementArr2;
    }

    public void g(io.sentry.clientreport.d dVar, C1226m mVar, long j) {
        try {
            I(dVar.getReason(), mVar.getCategory(), Long.valueOf(j));
        } catch (Throwable th) {
            ((m2) this.f19016c).getLogger().m(S1.ERROR, th, "Unable to record lost event.", new Object[0]);
        }
    }

    public List getDependentWorkIds(String str) {
        Q a3 = Q.a(1, "SELECT work_spec_id FROM dependency WHERE prerequisite_id=?");
        a3.g(1, str);
        WorkDatabase_Impl workDatabase_Impl = (WorkDatabase_Impl) this.f19015b;
        workDatabase_Impl.b();
        Cursor z9 = C0540e2.z(workDatabase_Impl, a3, false);
        try {
            ArrayList arrayList = new ArrayList(z9.getCount());
            while (z9.moveToNext()) {
                arrayList.add(z9.getString(0));
            }
            return arrayList;
        } finally {
            z9.close();
            a3.b();
        }
    }

    public Long getLongValue(String str) {
        Q a3 = Q.a(1, "SELECT long_value FROM Preference where `key`=?");
        a3.g(1, str);
        WorkDatabase_Impl workDatabase_Impl = (WorkDatabase_Impl) this.f19015b;
        workDatabase_Impl.b();
        Cursor z9 = C0540e2.z(workDatabase_Impl, a3, false);
        try {
            Long l5 = null;
            if (z9.moveToFirst()) {
                if (!z9.isNull(0)) {
                    l5 = Long.valueOf(z9.getLong(0));
                }
            }
            return l5;
        } finally {
            z9.close();
            a3.b();
        }
    }

    public List getNamesForWorkSpecId(String str) {
        Q a3 = Q.a(1, "SELECT name FROM workname WHERE work_spec_id=?");
        a3.g(1, str);
        WorkDatabase_Impl workDatabase_Impl = (WorkDatabase_Impl) this.f19015b;
        workDatabase_Impl.b();
        Cursor z9 = C0540e2.z(workDatabase_Impl, a3, false);
        try {
            ArrayList arrayList = new ArrayList(z9.getCount());
            while (z9.moveToNext()) {
                arrayList.add(z9.getString(0));
            }
            return arrayList;
        } finally {
            z9.close();
            a3.b();
        }
    }

    public androidx.lifecycle.C getObservableLongValue(String str) {
        Q a3 = Q.a(1, "SELECT long_value FROM Preference where `key`=?");
        a3.g(1, str);
        return ((WorkDatabase_Impl) this.f19015b).j().c(new String[]{"Preference"}, false, new C0392t0(this, a3));
    }

    public List getPrerequisites(String str) {
        Q a3 = Q.a(1, "SELECT prerequisite_id FROM dependency WHERE work_spec_id=?");
        a3.g(1, str);
        WorkDatabase_Impl workDatabase_Impl = (WorkDatabase_Impl) this.f19015b;
        workDatabase_Impl.b();
        Cursor z9 = C0540e2.z(workDatabase_Impl, a3, false);
        try {
            ArrayList arrayList = new ArrayList(z9.getCount());
            while (z9.moveToNext()) {
                arrayList.add(z9.getString(0));
            }
            return arrayList;
        } finally {
            z9.close();
            a3.b();
        }
    }

    public List getWorkSpecIdsWithName(String str) {
        Q a3 = Q.a(1, "SELECT work_spec_id FROM workname WHERE name=?");
        a3.g(1, str);
        WorkDatabase_Impl workDatabase_Impl = (WorkDatabase_Impl) this.f19015b;
        workDatabase_Impl.b();
        Cursor z9 = C0540e2.z(workDatabase_Impl, a3, false);
        try {
            ArrayList arrayList = new ArrayList(z9.getCount());
            while (z9.moveToNext()) {
                arrayList.add(z9.getString(0));
            }
            return arrayList;
        } finally {
            z9.close();
            a3.b();
        }
    }

    /* JADX WARNING: Can't wrap try/catch for region: R(5:7|8|10|11|20) */
    /* JADX WARNING: Code restructure failed: missing block: B:21:?, code lost:
        return;
     */
    /* JADX WARNING: Missing exception handler attribute for start block: B:10:0x0022 */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public void h(io.sentry.clientreport.d r10, io.sentry.K1 r11) {
        /*
            r9 = this;
            java.lang.Object r0 = r9.f19016c
            io.sentry.m2 r0 = (io.sentry.m2) r0
            if (r11 != 0) goto L_0x0007
            return
        L_0x0007:
            r1 = 0
            io.sentry.L1 r2 = r11.f18105a     // Catch:{ all -> 0x0020 }
            io.sentry.R1 r2 = r2.f18113e     // Catch:{ all -> 0x0020 }
            io.sentry.R1 r3 = io.sentry.R1.ClientReport     // Catch:{ all -> 0x0020 }
            boolean r3 = r3.equals(r2)     // Catch:{ all -> 0x0020 }
            if (r3 == 0) goto L_0x0030
            io.sentry.c0 r10 = r0.getSerializer()     // Catch:{ Exception -> 0x0022 }
            io.sentry.clientreport.b r10 = r11.e(r10)     // Catch:{ Exception -> 0x0022 }
            r9.J(r10)     // Catch:{ Exception -> 0x0022 }
            goto L_0x007e
        L_0x0020:
            r10 = move-exception
            goto L_0x0071
        L_0x0022:
            io.sentry.ILogger r10 = r0.getLogger()     // Catch:{ all -> 0x0020 }
            io.sentry.S1 r11 = io.sentry.S1.ERROR     // Catch:{ all -> 0x0020 }
            java.lang.String r2 = "Unable to restore counts from previous client report."
            java.lang.Object[] r3 = new java.lang.Object[r1]     // Catch:{ all -> 0x0020 }
            r10.h(r11, r2, r3)     // Catch:{ all -> 0x0020 }
            goto L_0x007e
        L_0x0030:
            io.sentry.m r2 = m(r2)     // Catch:{ all -> 0x0020 }
            io.sentry.m r3 = io.sentry.C1226m.Transaction     // Catch:{ all -> 0x0020 }
            boolean r3 = r2.equals(r3)     // Catch:{ all -> 0x0020 }
            r4 = 1
            if (r3 == 0) goto L_0x0061
            io.sentry.c0 r3 = r0.getSerializer()     // Catch:{ all -> 0x0020 }
            io.sentry.protocol.A r11 = r11.g(r3)     // Catch:{ all -> 0x0020 }
            if (r11 == 0) goto L_0x0061
            java.util.ArrayList r11 = r11.f19087s     // Catch:{ all -> 0x0020 }
            java.lang.String r3 = r10.getReason()     // Catch:{ all -> 0x0020 }
            io.sentry.m r6 = io.sentry.C1226m.Span     // Catch:{ all -> 0x0020 }
            java.lang.String r6 = r6.getCategory()     // Catch:{ all -> 0x0020 }
            int r11 = r11.size()     // Catch:{ all -> 0x0020 }
            long r7 = (long) r11     // Catch:{ all -> 0x0020 }
            long r7 = r7 + r4
            java.lang.Long r11 = java.lang.Long.valueOf(r7)     // Catch:{ all -> 0x0020 }
            r9.I(r3, r6, r11)     // Catch:{ all -> 0x0020 }
        L_0x0061:
            java.lang.String r10 = r10.getReason()     // Catch:{ all -> 0x0020 }
            java.lang.String r11 = r2.getCategory()     // Catch:{ all -> 0x0020 }
            java.lang.Long r2 = java.lang.Long.valueOf(r4)     // Catch:{ all -> 0x0020 }
            r9.I(r10, r11, r2)     // Catch:{ all -> 0x0020 }
            goto L_0x007e
        L_0x0071:
            io.sentry.ILogger r11 = r0.getLogger()
            io.sentry.S1 r0 = io.sentry.S1.ERROR
            java.lang.String r2 = "Unable to record lost envelope item."
            java.lang.Object[] r1 = new java.lang.Object[r1]
            r11.m(r0, r10, r2, r1)
        L_0x007e:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: io.sentry.C1219j1.h(io.sentry.clientreport.d, io.sentry.K1):void");
    }

    public boolean hasCompletedAllPrerequisites(String str) {
        boolean z9 = true;
        Q a3 = Q.a(1, "SELECT COUNT(*)=0 FROM dependency WHERE work_spec_id=? AND prerequisite_id IN (SELECT id FROM workspec WHERE state!=2)");
        a3.g(1, str);
        WorkDatabase_Impl workDatabase_Impl = (WorkDatabase_Impl) this.f19015b;
        workDatabase_Impl.b();
        boolean z10 = false;
        Cursor z11 = C0540e2.z(workDatabase_Impl, a3, false);
        try {
            if (z11.moveToFirst()) {
                if (z11.getInt(0) == 0) {
                    z9 = false;
                }
                z10 = z9;
            }
            return z10;
        } finally {
            z11.close();
            a3.b();
        }
    }

    public boolean hasDependents(String str) {
        boolean z9 = true;
        Q a3 = Q.a(1, "SELECT COUNT(*)>0 FROM dependency WHERE prerequisite_id=?");
        a3.g(1, str);
        WorkDatabase_Impl workDatabase_Impl = (WorkDatabase_Impl) this.f19015b;
        workDatabase_Impl.b();
        boolean z10 = false;
        Cursor z11 = C0540e2.z(workDatabase_Impl, a3, false);
        try {
            if (z11.moveToFirst()) {
                if (z11.getInt(0) == 0) {
                    z9 = false;
                }
                z10 = z9;
            }
            return z10;
        } finally {
            z11.close();
            a3.b();
        }
    }

    /* JADX WARNING: Can't wrap try/catch for region: R(2:10|11) */
    /* JADX WARNING: Code restructure failed: missing block: B:11:?, code lost:
        r0.shutdownNow();
        java.lang.Thread.currentThread().interrupt();
     */
    /* JADX WARNING: Missing exception handler attribute for start block: B:10:0x0023 */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public void i(long r4) {
        /*
            r3 = this;
            java.lang.Object r0 = r3.f19015b
            java.util.concurrent.ScheduledExecutorService r0 = (java.util.concurrent.ScheduledExecutorService) r0
            java.lang.Object r1 = r3.f19016c
            io.sentry.util.a r1 = (io.sentry.util.a) r1
            io.sentry.q r1 = r1.a()
            boolean r2 = r0.isShutdown()     // Catch:{ all -> 0x0021 }
            if (r2 != 0) goto L_0x002d
            r0.shutdown()     // Catch:{ all -> 0x0021 }
            java.util.concurrent.TimeUnit r2 = java.util.concurrent.TimeUnit.MILLISECONDS     // Catch:{ InterruptedException -> 0x0023 }
            boolean r4 = r0.awaitTermination(r4, r2)     // Catch:{ InterruptedException -> 0x0023 }
            if (r4 != 0) goto L_0x002d
            r0.shutdownNow()     // Catch:{ InterruptedException -> 0x0023 }
            goto L_0x002d
        L_0x0021:
            r4 = move-exception
            goto L_0x0031
        L_0x0023:
            r0.shutdownNow()     // Catch:{ all -> 0x0021 }
            java.lang.Thread r4 = java.lang.Thread.currentThread()     // Catch:{ all -> 0x0021 }
            r4.interrupt()     // Catch:{ all -> 0x0021 }
        L_0x002d:
            r1.close()
            return
        L_0x0031:
            r1.close()     // Catch:{ all -> 0x0035 }
            goto L_0x0039
        L_0x0035:
            r5 = move-exception
            r4.addSuppressed(r5)
        L_0x0039:
            throw r4
        */
        throw new UnsupportedOperationException("Method not decompiled: io.sentry.C1219j1.i(long):void");
    }

    public void insert(k kVar) {
        WorkDatabase_Impl workDatabase_Impl = (WorkDatabase_Impl) this.f19015b;
        workDatabase_Impl.b();
        workDatabase_Impl.c();
        try {
            ((C1390c) this.f19016c).h(kVar);
            workDatabase_Impl.t();
        } finally {
            workDatabase_Impl.g();
        }
    }

    public void insertDependency(C1388a aVar) {
        WorkDatabase_Impl workDatabase_Impl = (WorkDatabase_Impl) this.f19015b;
        workDatabase_Impl.b();
        workDatabase_Impl.c();
        try {
            ((C1390c) this.f19016c).h(aVar);
            workDatabase_Impl.t();
        } finally {
            workDatabase_Impl.g();
        }
    }

    public void insertPreference(C1391d dVar) {
        WorkDatabase_Impl workDatabase_Impl = (WorkDatabase_Impl) this.f19015b;
        workDatabase_Impl.b();
        workDatabase_Impl.c();
        try {
            ((C1390c) this.f19016c).h(dVar);
            workDatabase_Impl.t();
        } finally {
            workDatabase_Impl.g();
        }
    }

    public boolean isClosed() {
        C1245q a3 = ((io.sentry.util.a) this.f19016c).a();
        try {
            boolean isShutdown = ((ScheduledExecutorService) this.f19015b).isShutdown();
            a3.close();
            return isShutdown;
        } catch (Throwable th) {
            th.addSuppressed(th);
        }
        throw th;
    }

    public C1219j1 j(C1219j1 j1Var) {
        io.sentry.clientreport.b bVar;
        m2 m2Var = (m2) this.f19016c;
        Date f9 = u0.f();
        C1015a aVar = (C1015a) this.f19015b;
        aVar.getClass();
        ArrayList arrayList = new ArrayList();
        for (Map.Entry entry : ((Map) ((d) aVar.f16829a).a()).entrySet()) {
            long andSet = ((AtomicLong) entry.getValue()).getAndSet(0);
            Long valueOf = Long.valueOf(andSet);
            if (andSet > 0) {
                arrayList.add(new e(((c) entry.getKey()).f18891a, ((c) entry.getKey()).f18892b, valueOf));
            }
        }
        if (arrayList.isEmpty()) {
            bVar = null;
        } else {
            bVar = new io.sentry.clientreport.b(f9, arrayList);
        }
        if (bVar == null) {
            return j1Var;
        }
        try {
            m2Var.getLogger().h(S1.DEBUG, "Attaching client report to envelope.", new Object[0]);
            ArrayList arrayList2 = new ArrayList();
            for (K1 add : (List) j1Var.f19016c) {
                arrayList2.add(add);
            }
            arrayList2.add(K1.b(m2Var.getSerializer(), bVar));
            return new C1219j1((G1) j1Var.f19015b, (List) arrayList2);
        } catch (Throwable th) {
            m2Var.getLogger().m(S1.ERROR, th, "Unable to attach client report to envelope.", new Object[0]);
            return j1Var;
        }
    }

    public void k(io.sentry.clientreport.d dVar, C1219j1 j1Var) {
        if (j1Var != null) {
            try {
                for (K1 h5 : (List) j1Var.f19016c) {
                    h(dVar, h5);
                }
            } catch (Throwable th) {
                ((m2) this.f19016c).getLogger().m(S1.ERROR, th, "Unable to record lost envelope.", new Object[0]);
            }
        }
    }

    /* JADX WARNING: type inference failed for: r0v0, types: [y3.G, java.lang.Object] */
    public WindowInsetsCompat l(View view, WindowInsetsCompat windowInsetsCompat) {
        ? obj = new Object();
        G g5 = (G) this.f19016c;
        obj.f24395a = g5.f24395a;
        obj.f24396b = g5.f24396b;
        obj.f24397c = g5.f24397c;
        obj.f24398d = g5.f24398d;
        return ((F) this.f19015b).c(view, windowInsetsCompat, obj);
    }

    public void n(boolean z9) {
        C1709q qVar = ((C1689E) this.f19016c).f22928v;
        if (qVar != null) {
            qVar.p().f22918l.n(true);
        }
        Iterator it = ((CopyOnWriteArrayList) this.f19015b).iterator();
        if (!it.hasNext()) {
            return;
        }
        if (it.next() != null) {
            throw new ClassCastException();
        } else if (z9) {
            throw null;
        } else {
            throw null;
        }
    }

    public C0939p o(Object obj) {
        C1587b bVar;
        FileWriter fileWriter;
        Void voidR = (Void) obj;
        JSONObject jSONObject = (JSONObject) ((C1120d) this.f19015b).f17440c.f17434a.submit(new o(this, 4)).get();
        FileWriter fileWriter2 = null;
        if (jSONObject != null) {
            C1000p pVar = (C1000p) this.f19016c;
            C1006w wVar = (C1006w) pVar.f16682c;
            wVar.getClass();
            if (jSONObject.getInt("settings_version") != 3) {
                bVar = new C0334A(27);
            } else {
                bVar = new b3.B(27);
            }
            C1586a f9 = bVar.f((C) wVar.f16763a, jSONObject);
            long j = f9.f22192c;
            C1261v1 v1Var = (C1261v1) pVar.f16684e;
            v1Var.getClass();
            Log.isLoggable("FirebaseCrashlytics", 2);
            try {
                jSONObject.put("expires_at", j);
                fileWriter = new FileWriter((File) v1Var.f19476a);
                try {
                    fileWriter.write(jSONObject.toString());
                    fileWriter.flush();
                } catch (Exception unused) {
                } catch (Throwable th) {
                    th = th;
                    fileWriter2 = fileWriter;
                    g.b(fileWriter2);
                    throw th;
                }
            } catch (Exception unused2) {
                fileWriter = null;
            } catch (Throwable th2) {
                th = th2;
                g.b(fileWriter2);
                throw th;
            }
            g.b(fileWriter);
            jSONObject.toString();
            Log.isLoggable("FirebaseCrashlytics", 3);
            String str = ((C1588c) pVar.f16681b).f22201f;
            SharedPreferences.Editor edit = ((Context) pVar.f16680a).getSharedPreferences("com.google.firebase.crashlytics", 0).edit();
            edit.putString("existing_instance_identifier", str);
            edit.apply();
            ((AtomicReference) pVar.f16687h).set(f9);
            ((C0933j) ((AtomicReference) pVar.f16688i).get()).c(f9);
        }
        return C0252a.q((Object) null);
    }

    public Future p(Runnable runnable, long j) {
        return ((ScheduledExecutorService) this.f19015b).schedule(runnable, j, TimeUnit.MILLISECONDS);
    }

    public void q(boolean z9) {
        C1689E e9 = (C1689E) this.f19016c;
        FragmentActivity fragmentActivity = e9.f22926t.f23116b;
        C1709q qVar = e9.f22928v;
        if (qVar != null) {
            qVar.p().f22918l.q(true);
        }
        Iterator it = ((CopyOnWriteArrayList) this.f19015b).iterator();
        if (!it.hasNext()) {
            return;
        }
        if (it.next() != null) {
            throw new ClassCastException();
        } else if (z9) {
            throw null;
        } else {
            throw null;
        }
    }

    public void r(boolean z9) {
        C1709q qVar = ((C1689E) this.f19016c).f22928v;
        if (qVar != null) {
            qVar.p().f22918l.r(true);
        }
        Iterator it = ((CopyOnWriteArrayList) this.f19015b).iterator();
        if (!it.hasNext()) {
            return;
        }
        if (it.next() != null) {
            throw new ClassCastException();
        } else if (z9) {
            throw null;
        } else {
            throw null;
        }
    }

    public void s(boolean z9) {
        C1709q qVar = ((C1689E) this.f19016c).f22928v;
        if (qVar != null) {
            qVar.p().f22918l.s(true);
        }
        Iterator it = ((CopyOnWriteArrayList) this.f19015b).iterator();
        if (!it.hasNext()) {
            return;
        }
        if (it.next() != null) {
            throw new ClassCastException();
        } else if (z9) {
            throw null;
        } else {
            throw null;
        }
    }

    public Future submit(Runnable runnable) {
        return ((ScheduledExecutorService) this.f19015b).submit(runnable);
    }

    public void t(boolean z9) {
        C1709q qVar = ((C1689E) this.f19016c).f22928v;
        if (qVar != null) {
            qVar.p().f22918l.t(true);
        }
        Iterator it = ((CopyOnWriteArrayList) this.f19015b).iterator();
        if (!it.hasNext()) {
            return;
        }
        if (it.next() != null) {
            throw new ClassCastException();
        } else if (z9) {
            throw null;
        } else {
            throw null;
        }
    }

    public String toString() {
        switch (this.f19014a) {
            case 27:
                String str = "[ ";
                if (((z.f) this.f19015b) != null) {
                    for (int i6 = 0; i6 < 9; i6++) {
                        StringBuilder b9 = z.e.b(str);
                        b9.append(((z.f) this.f19015b).f24590h[i6]);
                        b9.append(" ");
                        str = b9.toString();
                    }
                }
                StringBuilder c9 = z.e.c(str, "] ");
                c9.append((z.f) this.f19015b);
                return c9.toString();
            default:
                return super.toString();
        }
    }

    public void u(boolean z9) {
        C1709q qVar = ((C1689E) this.f19016c).f22928v;
        if (qVar != null) {
            qVar.p().f22918l.u(true);
        }
        Iterator it = ((CopyOnWriteArrayList) this.f19015b).iterator();
        if (!it.hasNext()) {
            return;
        }
        if (it.next() != null) {
            throw new ClassCastException();
        } else if (z9) {
            throw null;
        } else {
            throw null;
        }
    }

    public void v(boolean z9) {
        C1689E e9 = (C1689E) this.f19016c;
        FragmentActivity fragmentActivity = e9.f22926t.f23116b;
        C1709q qVar = e9.f22928v;
        if (qVar != null) {
            qVar.p().f22918l.v(true);
        }
        Iterator it = ((CopyOnWriteArrayList) this.f19015b).iterator();
        if (!it.hasNext()) {
            return;
        }
        if (it.next() != null) {
            throw new ClassCastException();
        } else if (z9) {
            throw null;
        } else {
            throw null;
        }
    }

    public void w(boolean z9) {
        C1709q qVar = ((C1689E) this.f19016c).f22928v;
        if (qVar != null) {
            qVar.p().f22918l.w(true);
        }
        Iterator it = ((CopyOnWriteArrayList) this.f19015b).iterator();
        if (!it.hasNext()) {
            return;
        }
        if (it.next() != null) {
            throw new ClassCastException();
        } else if (z9) {
            throw null;
        } else {
            throw null;
        }
    }

    public void x(boolean z9) {
        C1709q qVar = ((C1689E) this.f19016c).f22928v;
        if (qVar != null) {
            qVar.p().f22918l.x(true);
        }
        Iterator it = ((CopyOnWriteArrayList) this.f19015b).iterator();
        if (!it.hasNext()) {
            return;
        }
        if (it.next() != null) {
            throw new ClassCastException();
        } else if (z9) {
            throw null;
        } else {
            throw null;
        }
    }

    public void y(boolean z9) {
        C1709q qVar = ((C1689E) this.f19016c).f22928v;
        if (qVar != null) {
            qVar.p().f22918l.y(true);
        }
        Iterator it = ((CopyOnWriteArrayList) this.f19015b).iterator();
        if (!it.hasNext()) {
            return;
        }
        if (it.next() != null) {
            throw new ClassCastException();
        } else if (z9) {
            throw null;
        } else {
            throw null;
        }
    }

    public void z(boolean z9) {
        C1709q qVar = ((C1689E) this.f19016c).f22928v;
        if (qVar != null) {
            qVar.p().f22918l.z(true);
        }
        Iterator it = ((CopyOnWriteArrayList) this.f19015b).iterator();
        if (!it.hasNext()) {
            return;
        }
        if (it.next() != null) {
            throw new ClassCastException();
        } else if (z9) {
            throw null;
        } else {
            throw null;
        }
    }

    public /* synthetic */ C1219j1(int i6, Object obj, boolean z9) {
        this.f19014a = i6;
        this.f19016c = null;
        this.f19015b = obj;
    }

    public /* synthetic */ C1219j1(Object obj, int i6) {
        this.f19014a = i6;
        this.f19016c = obj;
    }

    public /* synthetic */ C1219j1(Object obj, Object obj2, int i6) {
        this.f19014a = i6;
        this.f19016c = obj;
        this.f19015b = obj2;
    }

    public C1219j1(m2 m2Var) {
        this.f19014a = 7;
        this.f19016c = m2Var;
        this.f19015b = new C1015a(6);
    }

    public C1219j1(int i6) {
        this.f19014a = i6;
        switch (i6) {
            case 17:
                this.f19015b = new ArrayList();
                this.f19016c = new ArrayList();
                return;
            default:
                ScheduledExecutorService newSingleThreadScheduledExecutor = Executors.newSingleThreadScheduledExecutor(new H(1));
                this.f19016c = new ReentrantLock();
                this.f19015b = newSingleThreadScheduledExecutor;
                return;
        }
    }

    public C1219j1(WorkDatabase_Impl workDatabase_Impl, int i6) {
        this.f19014a = i6;
        switch (i6) {
            case 10:
                this.f19015b = workDatabase_Impl;
                this.f19016c = new C1390c(workDatabase_Impl, 1);
                return;
            case 11:
                this.f19015b = workDatabase_Impl;
                this.f19016c = new C1390c(workDatabase_Impl, 3);
                return;
            default:
                this.f19015b = workDatabase_Impl;
                this.f19016c = new C1390c(workDatabase_Impl, 0);
                return;
        }
    }

    public C1219j1(Context context, ILogger iLogger) {
        this.f19014a = 6;
        d dVar = io.sentry.android.core.C.f18259a;
        Context applicationContext = context.getApplicationContext();
        this.f19015b = applicationContext != null ? applicationContext : context;
        this.f19016c = iLogger;
    }

    public C1219j1(C1612a[] aVarArr) {
        this.f19014a = 16;
        this.f19015b = aVarArr;
        this.f19016c = new C(27);
    }

    public C1219j1(G1 g12, List list) {
        this.f19014a = 2;
        u0.y(g12, "SentryEnvelopeHeader is required.");
        this.f19015b = g12;
        u0.y(list, "SentryEnvelope items are required.");
        this.f19016c = list;
    }

    public C1219j1(B0 b02, m2 m2Var) {
        this.f19014a = 5;
        this.f19015b = b02;
        u0.y(m2Var, "The SentryOptions is required");
        this.f19016c = m2Var;
    }

    public C1219j1(E2 e22, Double d9) {
        this.f19014a = 0;
        this.f19015b = e22;
        this.f19016c = d9;
        Collections.emptyMap();
    }

    public C1219j1(io.sentry.protocol.t tVar, r rVar, K1 k12) {
        this.f19014a = 2;
        this.f19015b = new G1(tVar, rVar, (C2) null);
        ArrayList arrayList = new ArrayList(1);
        arrayList.add(k12);
        this.f19016c = arrayList;
    }

    public C1219j1(C1689E e9) {
        this.f19014a = 20;
        this.f19015b = new CopyOnWriteArrayList();
        this.f19016c = e9;
    }

    public C1219j1(Animator animator) {
        this.f19014a = 19;
        this.f19015b = null;
        this.f19016c = animator;
    }

    /* JADX WARNING: type inference failed for: r2v1, types: [p0.a, android.text.Editable$Factory] */
    /* JADX WARNING: Can't wrap try/catch for region: R(6:7|8|9|10|11|12) */
    /* JADX WARNING: Missing exception handler attribute for start block: B:11:0x0032 */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public C1219j1(android.widget.EditText r6) {
        /*
            r5 = this;
            r0 = 13
            r5.f19014a = r0
            r0 = 0
            r5.<init>()
            r5.f19015b = r6
            p0.h r1 = new p0.h
            r1.<init>(r6)
            r5.f19016c = r1
            r6.addTextChangedListener(r1)
            p0.a r1 = p0.C1564a.f21946b
            if (r1 != 0) goto L_0x003b
            java.lang.Object r1 = p0.C1564a.f21945a
            monitor-enter(r1)
            p0.a r2 = p0.C1564a.f21946b     // Catch:{ all -> 0x0035 }
            if (r2 != 0) goto L_0x0037
            p0.a r2 = new p0.a     // Catch:{ all -> 0x0035 }
            r2.<init>()     // Catch:{ all -> 0x0035 }
            java.lang.String r3 = "android.text.DynamicLayout$ChangeWatcher"
            java.lang.Class<p0.a> r4 = p0.C1564a.class
            java.lang.ClassLoader r4 = r4.getClassLoader()     // Catch:{ all -> 0x0032 }
            java.lang.Class r0 = java.lang.Class.forName(r3, r0, r4)     // Catch:{ all -> 0x0032 }
            p0.C1564a.f21947c = r0     // Catch:{ all -> 0x0032 }
        L_0x0032:
            p0.C1564a.f21946b = r2     // Catch:{ all -> 0x0035 }
            goto L_0x0037
        L_0x0035:
            r6 = move-exception
            goto L_0x0039
        L_0x0037:
            monitor-exit(r1)     // Catch:{ all -> 0x0035 }
            goto L_0x003b
        L_0x0039:
            monitor-exit(r1)     // Catch:{ all -> 0x0035 }
            throw r6
        L_0x003b:
            p0.a r0 = p0.C1564a.f21946b
            r6.setEditableFactory(r0)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: io.sentry.C1219j1.<init>(android.widget.EditText):void");
    }
}
