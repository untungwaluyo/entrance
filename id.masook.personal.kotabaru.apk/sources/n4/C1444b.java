package n4;

import E1.c;
import I4.w;
import M1.d;
import android.content.Context;
import android.util.Log;
import androidx.work.impl.WorkDatabase;
import c1.C0433b;
import d1.C0836c;
import e2.C0866d;
import e4.C0872d;
import h4.g;
import i4.C1120d;
import j4.n;
import java.io.File;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.List;
import java.util.concurrent.atomic.AtomicMarkableReference;
import k4.C1326a0;
import kotlin.jvm.internal.k;
import l1.q;
import y1.C1868e;

/* renamed from: n4.b  reason: case insensitive filesystem */
public final class C1444b {

    /* renamed from: a  reason: collision with root package name */
    public Object f20835a;

    /* renamed from: b  reason: collision with root package name */
    public final Object f20836b;

    /* renamed from: c  reason: collision with root package name */
    public final Object f20837c;

    /* renamed from: d  reason: collision with root package name */
    public final Object f20838d;

    /* renamed from: e  reason: collision with root package name */
    public final Object f20839e;

    /* renamed from: f  reason: collision with root package name */
    public final Object f20840f;

    /* renamed from: g  reason: collision with root package name */
    public final Object f20841g;

    public C1444b(Context context) {
        String str;
        String str2;
        String str3 = ((C1326a0) C0872d.f15876b.d(context)).f20036a;
        this.f20835a = str3;
        File filesDir = context.getFilesDir();
        this.f20836b = filesDir;
        if (!str3.isEmpty()) {
            StringBuilder sb = new StringBuilder(".crashlytics.v3");
            sb.append(File.separator);
            if (str3.length() > 40) {
                str2 = g.h(str3);
            } else {
                str2 = str3.replaceAll("[^a-zA-Z0-9.]", "_");
            }
            sb.append(str2);
            str = sb.toString();
        } else {
            str = ".com.google.firebase.crashlytics.files.v1";
        }
        File file = new File(filesDir, str);
        c(file);
        this.f20837c = file;
        File file2 = new File(file, "open-sessions");
        c(file2);
        this.f20838d = file2;
        File file3 = new File(file, "reports");
        c(file3);
        this.f20839e = file3;
        File file4 = new File(file, "priority-reports");
        c(file4);
        this.f20840f = file4;
        File file5 = new File(file, "native-reports");
        c(file5);
        this.f20841g = file5;
    }

    /* JADX WARNING: Code restructure failed: missing block: B:17:0x002a, code lost:
        return;
     */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public static synchronized void c(java.io.File r3) {
        /*
            java.lang.Class<n4.b> r0 = n4.C1444b.class
            monitor-enter(r0)
            boolean r1 = r3.exists()     // Catch:{ all -> 0x001e }
            if (r1 == 0) goto L_0x0020
            boolean r1 = r3.isDirectory()     // Catch:{ all -> 0x001e }
            if (r1 == 0) goto L_0x0011
            monitor-exit(r0)
            return
        L_0x0011:
            r3.toString()     // Catch:{ all -> 0x001e }
            java.lang.String r1 = "FirebaseCrashlytics"
            r2 = 3
            android.util.Log.isLoggable(r1, r2)     // Catch:{ all -> 0x001e }
            r3.delete()     // Catch:{ all -> 0x001e }
            goto L_0x0020
        L_0x001e:
            r3 = move-exception
            goto L_0x002b
        L_0x0020:
            boolean r1 = r3.mkdirs()     // Catch:{ all -> 0x001e }
            if (r1 != 0) goto L_0x0029
            r3.toString()     // Catch:{ all -> 0x001e }
        L_0x0029:
            monitor-exit(r0)
            return
        L_0x002b:
            monitor-exit(r0)     // Catch:{ all -> 0x001e }
            throw r3
        */
        throw new UnsupportedOperationException("Method not decompiled: n4.C1444b.c(java.io.File):void");
    }

    public static boolean d(File file) {
        File[] listFiles = file.listFiles();
        if (listFiles != null) {
            for (File d9 : listFiles) {
                d(d9);
            }
        }
        return file.delete();
    }

    public static List e(Object[] objArr) {
        if (objArr == null) {
            return Collections.emptyList();
        }
        return Arrays.asList(objArr);
    }

    public void a(String str) {
        File file = new File((File) this.f20836b, str);
        if (file.exists() && d(file)) {
            file.getPath();
            Log.isLoggable("FirebaseCrashlytics", 3);
        }
    }

    public File b(String str, String str2) {
        File file = new File((File) this.f20838d, str);
        file.mkdirs();
        return new File(file, str2);
    }

    /* JADX WARNING: Code restructure failed: missing block: B:11:0x0028, code lost:
        r4 = new io.sentry.android.core.Z(r0, 8);
        r1 = (java.util.concurrent.atomic.AtomicReference) r0.f906b;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:13:0x0038, code lost:
        if (r1.compareAndSet((java.lang.Object) null, r4) == false) goto L_0x0048;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:14:0x003a, code lost:
        ((i4.C1120d) ((n4.C1444b) r0.f909e).f20837c).f17439b.a(r4);
     */
    /* JADX WARNING: Code restructure failed: missing block: B:16:0x004c, code lost:
        if (r1.get() == null) goto L_0x0033;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:26:?, code lost:
        return;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:27:?, code lost:
        return;
     */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public void f(java.lang.String r4) {
        /*
            r3 = this;
            java.lang.Object r0 = r3.f20839e
            E1.c r0 = (E1.c) r0
            monitor-enter(r0)
            java.lang.Object r1 = r0.f908d     // Catch:{ all -> 0x0017 }
            java.util.concurrent.atomic.AtomicMarkableReference r1 = (java.util.concurrent.atomic.AtomicMarkableReference) r1     // Catch:{ all -> 0x0017 }
            java.lang.Object r1 = r1.getReference()     // Catch:{ all -> 0x0017 }
            j4.d r1 = (j4.C1294d) r1     // Catch:{ all -> 0x0017 }
            boolean r4 = r1.c(r4)     // Catch:{ all -> 0x0017 }
            if (r4 != 0) goto L_0x0019
            monitor-exit(r0)     // Catch:{ all -> 0x0017 }
            goto L_0x004e
        L_0x0017:
            r4 = move-exception
            goto L_0x004f
        L_0x0019:
            java.lang.Object r4 = r0.f908d     // Catch:{ all -> 0x0017 }
            java.util.concurrent.atomic.AtomicMarkableReference r4 = (java.util.concurrent.atomic.AtomicMarkableReference) r4     // Catch:{ all -> 0x0017 }
            java.lang.Object r1 = r4.getReference()     // Catch:{ all -> 0x0017 }
            j4.d r1 = (j4.C1294d) r1     // Catch:{ all -> 0x0017 }
            r2 = 1
            r4.set(r1, r2)     // Catch:{ all -> 0x0017 }
            monitor-exit(r0)     // Catch:{ all -> 0x0017 }
            io.sentry.android.core.Z r4 = new io.sentry.android.core.Z
            r1 = 8
            r4.<init>(r0, r1)
            java.lang.Object r1 = r0.f906b
            java.util.concurrent.atomic.AtomicReference r1 = (java.util.concurrent.atomic.AtomicReference) r1
        L_0x0033:
            r2 = 0
            boolean r2 = r1.compareAndSet(r2, r4)
            if (r2 == 0) goto L_0x0048
            java.lang.Object r0 = r0.f909e
            n4.b r0 = (n4.C1444b) r0
            java.lang.Object r0 = r0.f20837c
            i4.d r0 = (i4.C1120d) r0
            i4.b r0 = r0.f17439b
            r0.a(r4)
            goto L_0x004e
        L_0x0048:
            java.lang.Object r2 = r1.get()
            if (r2 == 0) goto L_0x0033
        L_0x004e:
            return
        L_0x004f:
            monitor-exit(r0)     // Catch:{ all -> 0x0017 }
            throw r4
        */
        throw new UnsupportedOperationException("Method not decompiled: n4.C1444b.f(java.lang.String):void");
    }

    public C1444b(String str, C1444b bVar, C1120d dVar) {
        this.f20838d = new c(this, false);
        this.f20839e = new c(this, true);
        this.f20840f = new n();
        this.f20841g = new AtomicMarkableReference((Object) null, false);
        this.f20835a = str;
        this.f20836b = new j4.g(bVar);
        this.f20837c = dVar;
    }

    public C1444b(Context context, C0433b bVar, w wVar, C0836c cVar, WorkDatabase workDatabase, q qVar, ArrayList arrayList) {
        k.f(context, "context");
        this.f20835a = bVar;
        this.f20836b = wVar;
        this.f20837c = cVar;
        this.f20838d = workDatabase;
        this.f20839e = qVar;
        this.f20840f = arrayList;
        Context applicationContext = context.getApplicationContext();
        k.e(applicationContext, "context.applicationContext");
        this.f20841g = applicationContext;
        new V2.n(11);
    }

    public C1444b(d dVar, d dVar2, d dVar3, d dVar4, J1.n nVar, J1.n nVar2) {
        this.f20841g = C0866d.a(150, new C1868e(this, 8));
        this.f20835a = dVar;
        this.f20836b = dVar2;
        this.f20837c = dVar3;
        this.f20838d = dVar4;
        this.f20839e = nVar;
        this.f20840f = nVar2;
    }
}
