package g6;

import V.C0204n;
import V2.n;
import android.app.Activity;
import android.content.pm.PackageManager;
import android.view.View;
import android.view.Window;
import androidx.appcompat.widget.AppCompatButton;
import androidx.appcompat.widget.LinearLayoutCompat;
import androidx.core.view.WindowInsetsCompat;
import androidx.core.view.accessibility.AccessibilityViewCommand;
import androidx.drawerlayout.widget.DrawerLayout;
import androidx.work.impl.WorkDatabase;
import com.google.android.material.bottomsheet.BottomSheetBehavior;
import f.b;
import i.C1097x;
import io.sentry.C1269y0;
import io.sentry.ILogger;
import io.sentry.S1;
import io.sentry.protocol.k;
import io.sentry.protocol.s;
import io.sentry.protocol.y;
import io.sentry.vendor.gson.stream.c;
import java.io.File;
import java.io.IOException;
import java.io.StringWriter;
import java.net.InetAddress;
import java.net.URI;
import java.nio.charset.Charset;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Calendar;
import java.util.Collection;
import java.util.Currency;
import java.util.Date;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import java.util.TimeZone;
import java.util.UUID;
import java.util.concurrent.atomic.AtomicBoolean;
import java.util.concurrent.atomic.AtomicIntegerArray;
import k4.u0;
import kotlin.jvm.internal.j;
import o.v;
import p.C1539n;
import s0.C1686B;
import s0.C1690F;
import s5.C1720a;
import u8.i;
import u8.p;
import u8.r;
import u8.t;
import u8.u;
import w.C1807a;
import w4.d;
import w4.e;

/* renamed from: g6.w  reason: case insensitive filesystem */
public final class C1006w implements v, AccessibilityViewCommand, C0204n, C1539n, b, i {

    /* renamed from: a  reason: collision with root package name */
    public final Object f16763a;

    public /* synthetic */ C1006w(Object obj) {
        this.f16763a = obj;
    }

    public static boolean f(String str) {
        boolean z9 = false;
        for (String str2 : C1720a.a()) {
            String f9 = j.f(str2, str);
            if (new File(str2, str).exists()) {
                StringBuilder sb = new StringBuilder();
                sb.append(f9);
                sb.append(" binary detected!");
                C1807a.o();
                z9 = true;
            }
        }
        return z9;
    }

    /* JADX WARNING: type inference failed for: r2v0, types: [io.sentry.protocol.s, java.lang.Object] */
    public static s j(Throwable th, k kVar, Long l5, List list, boolean z9) {
        String str;
        Package packageR = th.getClass().getPackage();
        String name = th.getClass().getName();
        ? obj = new Object();
        String message = th.getMessage();
        if (packageR != null) {
            name = name.replace(packageR.getName() + ".", "");
        }
        if (packageR != null) {
            str = packageR.getName();
        } else {
            str = null;
        }
        if (list != null && !list.isEmpty()) {
            y yVar = new y(list);
            if (z9) {
                yVar.f19292c = Boolean.TRUE;
            }
            obj.f19246e = yVar;
        }
        obj.f19245d = l5;
        obj.f19242a = name;
        obj.f19247f = kVar;
        obj.f19244c = str;
        obj.f19243b = message;
        return obj;
    }

    public boolean a(View view) {
        DrawerLayout drawerLayout = (DrawerLayout) this.f16763a;
        if (!DrawerLayout.n(view) || drawerLayout.i(view) == 2) {
            return false;
        }
        drawerLayout.c(view, true);
        return true;
    }

    public void b(o.k kVar, boolean z9) {
        ((C1097x) this.f16763a).p(kVar);
    }

    public p c() {
        u g5;
        boolean z9;
        IOException iOException = null;
        while (true) {
            r rVar = (r) this.f16763a;
            if (!rVar.f23594k.k()) {
                try {
                    g5 = rVar.g();
                    if (g5.d()) {
                        break;
                    }
                    t f9 = g5.f();
                    if (f9.f23601b == null && f9.f23602c == null) {
                        z9 = true;
                    } else {
                        z9 = false;
                    }
                    if (z9) {
                        f9 = g5.b();
                    }
                    u uVar = f9.f23601b;
                    Throwable th = f9.f23602c;
                    if (th == null) {
                        if (uVar == null) {
                            break;
                        }
                        rVar.f23598o.addFirst(uVar);
                    } else {
                        throw th;
                    }
                } catch (IOException e9) {
                    if (iOException == null) {
                        iOException = e9;
                    } else {
                        android.support.v4.media.session.i.a(iOException, e9);
                    }
                    if (!rVar.j((p) null)) {
                        throw iOException;
                    }
                }
            } else {
                throw new IOException("Canceled");
            }
        }
        return g5.c();
    }

    public u8.v d() {
        return (r) this.f16763a;
    }

    public void e(Object obj) {
        int i6;
        Map map = (Map) obj;
        String[] strArr = (String[]) map.keySet().toArray(new String[0]);
        ArrayList arrayList = new ArrayList(map.values());
        int[] iArr = new int[arrayList.size()];
        for (int i9 = 0; i9 < arrayList.size(); i9++) {
            if (((Boolean) arrayList.get(i9)).booleanValue()) {
                i6 = 0;
            } else {
                i6 = -1;
            }
            iArr[i9] = i6;
        }
        C1690F f9 = (C1690F) this.f16763a;
        C1686B b9 = (C1686B) f9.f22897C.pollFirst();
        if (b9 != null) {
            f9.f22910c.h(b9.f22891a);
        }
    }

    public String g(Object obj) {
        StringWriter stringWriter = new StringWriter();
        try {
            d dVar = (d) this.f16763a;
            e eVar = new e(stringWriter, dVar.f23916a, dVar.f23917b, dVar.f23918c, dVar.f23919d);
            eVar.h(obj);
            eVar.j();
            eVar.f23921b.flush();
        } catch (IOException unused) {
        }
        return stringWriter.toString();
    }

    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r3v0, resolved type: io.sentry.protocol.k} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r1v7, resolved type: java.lang.Object} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r3v2, resolved type: io.sentry.protocol.k} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r3v4, resolved type: io.sentry.protocol.k} */
    /* JADX WARNING: Multi-variable type inference failed */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public void h(java.lang.Throwable r11, java.util.concurrent.atomic.AtomicInteger r12, java.util.HashSet r13, java.util.ArrayDeque r14, java.lang.String r15) {
        /*
            r10 = this;
            int r0 = r12.get()
        L_0x0004:
            if (r11 == 0) goto L_0x008f
            boolean r1 = r13.add(r11)
            if (r1 == 0) goto L_0x008f
            if (r15 != 0) goto L_0x0010
            java.lang.String r15 = "chained"
        L_0x0010:
            boolean r1 = r11 instanceof io.sentry.exception.a
            r2 = 0
            if (r1 == 0) goto L_0x0024
            io.sentry.exception.a r11 = (io.sentry.exception.a) r11
            io.sentry.protocol.k r1 = r11.f18945a
            java.lang.Throwable r3 = r11.f18946b
            java.lang.Thread r4 = r11.f18947c
            boolean r11 = r11.f18948d
            r9 = r1
            r1 = r11
            r11 = r3
            r3 = r9
            goto L_0x002f
        L_0x0024:
            io.sentry.protocol.k r1 = new io.sentry.protocol.k
            r1.<init>()
            java.lang.Thread r4 = java.lang.Thread.currentThread()
            r3 = r1
            r1 = 0
        L_0x002f:
            java.lang.Boolean r5 = java.lang.Boolean.FALSE
            java.lang.Boolean r6 = r3.f19197d
            boolean r5 = r5.equals(r6)
            java.lang.StackTraceElement[] r6 = r11.getStackTrace()
            java.lang.Object r7 = r10.f16763a
            io.sentry.B0 r7 = (io.sentry.B0) r7
            java.util.ArrayList r5 = r7.b(r6, r5)
            long r6 = r4.getId()
            java.lang.Long r4 = java.lang.Long.valueOf(r6)
            io.sentry.protocol.s r1 = j(r11, r3, r4, r5, r1)
            r14.addFirst(r1)
            java.lang.String r1 = r3.f19194a
            if (r1 != 0) goto L_0x0058
            r3.f19194a = r15
        L_0x0058:
            int r15 = r12.get()
            if (r15 < 0) goto L_0x0064
            java.lang.Integer r15 = java.lang.Integer.valueOf(r0)
            r3.f19202i = r15
        L_0x0064:
            int r0 = r12.incrementAndGet()
            java.lang.Integer r15 = java.lang.Integer.valueOf(r0)
            r3.f19201h = r15
            java.lang.Throwable[] r15 = r11.getSuppressed()
            if (r15 == 0) goto L_0x0088
            int r1 = r15.length
            if (r1 <= 0) goto L_0x0088
            int r1 = r15.length
        L_0x0078:
            if (r2 >= r1) goto L_0x0088
            r4 = r15[r2]
            java.lang.String r8 = "suppressed"
            r3 = r10
            r5 = r12
            r6 = r13
            r7 = r14
            r3.h(r4, r5, r6, r7, r8)
            int r2 = r2 + 1
            goto L_0x0078
        L_0x0088:
            java.lang.Throwable r11 = r11.getCause()
            r15 = 0
            goto L_0x0004
        L_0x008f:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: g6.C1006w.h(java.lang.Throwable, java.util.concurrent.atomic.AtomicInteger, java.util.HashSet, java.util.ArrayDeque, java.lang.String):void");
    }

    public boolean i(o.k kVar) {
        Window.Callback callback = ((C1097x) this.f16763a).f17389l.getCallback();
        if (callback == null) {
            return true;
        }
        callback.onMenuOpened(108, kVar);
        return true;
    }

    public boolean k(ArrayList arrayList) {
        PackageManager packageManager = ((Activity) this.f16763a).getPackageManager();
        Iterator it = arrayList.iterator();
        boolean z9 = false;
        while (it.hasNext()) {
            String str = (String) it.next();
            try {
                packageManager.getPackageInfo(str, 0);
                C1807a.k(str + " ROOT management app detected!");
                z9 = true;
            } catch (PackageManager.NameNotFoundException unused) {
            }
        }
        return z9;
    }

    public WindowInsetsCompat l(View view, WindowInsetsCompat windowInsetsCompat) {
        n3.e eVar = (n3.e) this.f16763a;
        n3.d dVar = eVar.f20818m;
        if (dVar != null) {
            eVar.f20812f.f13836W.remove(dVar);
        }
        if (windowInsetsCompat != null) {
            n3.d dVar2 = new n3.d(eVar.f20815i, windowInsetsCompat);
            eVar.f20818m = dVar2;
            dVar2.e(eVar.getWindow());
            BottomSheetBehavior bottomSheetBehavior = eVar.f20812f;
            n3.d dVar3 = eVar.f20818m;
            ArrayList arrayList = bottomSheetBehavior.f13836W;
            if (!arrayList.contains(dVar3)) {
                arrayList.add(dVar3);
            }
        }
        return windowInsetsCompat;
    }

    /* JADX WARNING: type inference failed for: r0v18, types: [com.scottyab.rootbeer.RootBeerNative, java.lang.Object] */
    /* JADX WARNING: Removed duplicated region for block: B:15:0x0074  */
    /* JADX WARNING: Removed duplicated region for block: B:16:0x0076  */
    /* JADX WARNING: Removed duplicated region for block: B:28:0x00ca A[SYNTHETIC, Splitter:B:28:0x00ca] */
    /* JADX WARNING: Removed duplicated region for block: B:36:0x00f7  */
    /* JADX WARNING: Removed duplicated region for block: B:37:0x00fa  */
    /* JADX WARNING: Removed duplicated region for block: B:69:0x019b  */
    /* JADX WARNING: Removed duplicated region for block: B:88:0x01db  */
    /* JADX WARNING: Removed duplicated region for block: B:91:0x01e1  */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public boolean m() {
        /*
            r17 = this;
            r1 = r17
            java.lang.String r2 = "\n"
            java.lang.String r3 = "\\A"
            java.util.ArrayList r0 = new java.util.ArrayList
            java.lang.String[] r4 = s5.C1720a.f23215a
            java.util.List r4 = java.util.Arrays.asList(r4)
            r0.<init>(r4)
            boolean r0 = r1.k(r0)
            r4 = 1
            if (r0 != 0) goto L_0x0229
            java.util.ArrayList r0 = new java.util.ArrayList
            r0.<init>()
            java.lang.String[] r5 = s5.C1720a.f23216b
            java.util.List r5 = java.util.Arrays.asList(r5)
            r0.addAll(r5)
            boolean r0 = r1.k(r0)
            if (r0 != 0) goto L_0x0229
            java.lang.String r5 = "su"
            boolean r0 = f(r5)
            if (r0 != 0) goto L_0x0229
            java.util.HashMap r6 = new java.util.HashMap
            r6.<init>()
            java.lang.String r0 = "ro.debuggable"
            java.lang.String r7 = "1"
            r6.put(r0, r7)
            java.lang.String r0 = "ro.secure"
            java.lang.String r7 = "0"
            r6.put(r0, r7)
            java.lang.Runtime r0 = java.lang.Runtime.getRuntime()     // Catch:{ IOException -> 0x006d, NoSuchElementException -> 0x006b }
            java.lang.String r8 = "getprop"
            java.lang.Process r0 = r0.exec(r8)     // Catch:{ IOException -> 0x006d, NoSuchElementException -> 0x006b }
            java.io.InputStream r0 = r0.getInputStream()     // Catch:{ IOException -> 0x006d, NoSuchElementException -> 0x006b }
            if (r0 != 0) goto L_0x0059
        L_0x0057:
            r0 = 0
            goto L_0x0072
        L_0x0059:
            java.util.Scanner r8 = new java.util.Scanner     // Catch:{ IOException -> 0x006d, NoSuchElementException -> 0x006b }
            r8.<init>(r0)     // Catch:{ IOException -> 0x006d, NoSuchElementException -> 0x006b }
            java.util.Scanner r0 = r8.useDelimiter(r3)     // Catch:{ IOException -> 0x006d, NoSuchElementException -> 0x006b }
            java.lang.String r0 = r0.next()     // Catch:{ IOException -> 0x006d, NoSuchElementException -> 0x006b }
            java.lang.String[] r0 = r0.split(r2)     // Catch:{ IOException -> 0x006d, NoSuchElementException -> 0x006b }
            goto L_0x0072
        L_0x006b:
            r0 = move-exception
            goto L_0x006e
        L_0x006d:
            r0 = move-exception
        L_0x006e:
            r0.printStackTrace()
            goto L_0x0057
        L_0x0072:
            if (r0 != 0) goto L_0x0076
            r11 = 0
            goto L_0x00c8
        L_0x0076:
            int r9 = r0.length
            r10 = 0
            r11 = 0
        L_0x0079:
            if (r10 >= r9) goto L_0x00c8
            r12 = r0[r10]
            java.util.Set r13 = r6.keySet()
            java.util.Iterator r13 = r13.iterator()
        L_0x0085:
            boolean r14 = r13.hasNext()
            if (r14 == 0) goto L_0x00c5
            java.lang.Object r14 = r13.next()
            java.lang.String r14 = (java.lang.String) r14
            boolean r15 = r12.contains(r14)
            if (r15 == 0) goto L_0x0085
            java.lang.Object r15 = r6.get(r14)
            java.lang.String r15 = (java.lang.String) r15
            java.lang.String r7 = "["
            java.lang.String r8 = "]"
            java.lang.String r7 = A1.c.k(r7, r15, r8)
            boolean r8 = r12.contains(r7)
            if (r8 == 0) goto L_0x0085
            java.lang.StringBuilder r8 = new java.lang.StringBuilder
            r8.<init>()
            r8.append(r14)
            java.lang.String r11 = " = "
            r8.append(r11)
            r8.append(r7)
            java.lang.String r7 = " detected!"
            r8.append(r7)
            w.C1807a.o()
            r11 = 1
            goto L_0x0085
        L_0x00c5:
            int r10 = r10 + 1
            goto L_0x0079
        L_0x00c8:
            if (r11 != 0) goto L_0x0229
            java.lang.Runtime r0 = java.lang.Runtime.getRuntime()     // Catch:{ IOException -> 0x00f0, NoSuchElementException -> 0x00ee }
            java.lang.String r6 = "mount"
            java.lang.Process r0 = r0.exec(r6)     // Catch:{ IOException -> 0x00f0, NoSuchElementException -> 0x00ee }
            java.io.InputStream r0 = r0.getInputStream()     // Catch:{ IOException -> 0x00f0, NoSuchElementException -> 0x00ee }
            if (r0 != 0) goto L_0x00dc
        L_0x00da:
            r0 = 0
            goto L_0x00f5
        L_0x00dc:
            java.util.Scanner r6 = new java.util.Scanner     // Catch:{ IOException -> 0x00f0, NoSuchElementException -> 0x00ee }
            r6.<init>(r0)     // Catch:{ IOException -> 0x00f0, NoSuchElementException -> 0x00ee }
            java.util.Scanner r0 = r6.useDelimiter(r3)     // Catch:{ IOException -> 0x00f0, NoSuchElementException -> 0x00ee }
            java.lang.String r0 = r0.next()     // Catch:{ IOException -> 0x00f0, NoSuchElementException -> 0x00ee }
            java.lang.String[] r0 = r0.split(r2)     // Catch:{ IOException -> 0x00f0, NoSuchElementException -> 0x00ee }
            goto L_0x00f5
        L_0x00ee:
            r0 = move-exception
            goto L_0x00f1
        L_0x00f0:
            r0 = move-exception
        L_0x00f1:
            r0.printStackTrace()
            goto L_0x00da
        L_0x00f5:
            if (r0 != 0) goto L_0x00fa
            r7 = 0
            goto L_0x0199
        L_0x00fa:
            int r2 = android.os.Build.VERSION.SDK_INT
            int r3 = r0.length
            r6 = 0
            r7 = 0
        L_0x00ff:
            if (r6 >= r3) goto L_0x0199
            r8 = r0[r6]
            java.lang.String r9 = " "
            java.lang.String[] r9 = r8.split(r9)
            r10 = 23
            if (r2 > r10) goto L_0x0111
            int r11 = r9.length
            r12 = 4
            if (r11 < r12) goto L_0x0117
        L_0x0111:
            if (r2 <= r10) goto L_0x0124
            int r11 = r9.length
            r12 = 6
            if (r11 >= r12) goto L_0x0124
        L_0x0117:
            java.lang.String r9 = "Error formatting mount line: "
            java.lang.String r8 = r9.concat(r8)
            w.C1807a.k(r8)
        L_0x0120:
            r16 = r0
            goto L_0x0190
        L_0x0124:
            if (r2 <= r10) goto L_0x012d
            r11 = 2
            r11 = r9[r11]
            r12 = 5
            r9 = r9[r12]
            goto L_0x0132
        L_0x012d:
            r11 = r9[r4]
            r12 = 3
            r9 = r9[r12]
        L_0x0132:
            java.lang.String[] r12 = s5.C1720a.f23218d
            r13 = 0
        L_0x0135:
            r14 = 7
            if (r13 >= r14) goto L_0x0120
            r14 = r12[r13]
            boolean r15 = r11.equalsIgnoreCase(r14)
            if (r15 == 0) goto L_0x0184
            int r15 = android.os.Build.VERSION.SDK_INT
            if (r15 <= r10) goto L_0x0152
            java.lang.String r15 = "("
            java.lang.String r10 = ""
            java.lang.String r9 = r9.replace(r15, r10)
            java.lang.String r15 = ")"
            java.lang.String r9 = r9.replace(r15, r10)
        L_0x0152:
            java.lang.String r10 = ","
            java.lang.String[] r10 = r9.split(r10)
            int r15 = r10.length
            r4 = 0
        L_0x015a:
            if (r4 >= r15) goto L_0x0184
            r16 = r0
            r0 = r10[r4]
            java.lang.String r1 = "rw"
            boolean r0 = r0.equalsIgnoreCase(r1)
            if (r0 == 0) goto L_0x017d
            java.lang.StringBuilder r0 = new java.lang.StringBuilder
            r0.<init>()
            r0.append(r14)
            java.lang.String r1 = " path is mounted with rw permissions! "
            r0.append(r1)
            r0.append(r8)
            w.C1807a.o()
            r7 = 1
            goto L_0x0186
        L_0x017d:
            int r4 = r4 + 1
            r1 = r17
            r0 = r16
            goto L_0x015a
        L_0x0184:
            r16 = r0
        L_0x0186:
            int r13 = r13 + 1
            r1 = r17
            r0 = r16
            r4 = 1
            r10 = 23
            goto L_0x0135
        L_0x0190:
            int r6 = r6 + 1
            r1 = r17
            r0 = r16
            r4 = 1
            goto L_0x00ff
        L_0x0199:
            if (r7 != 0) goto L_0x0229
            java.lang.String r0 = android.os.Build.TAGS
            if (r0 == 0) goto L_0x01a9
            java.lang.String r1 = "test-keys"
            boolean r0 = r0.contains(r1)
            if (r0 == 0) goto L_0x01a9
            r0 = 1
            goto L_0x01aa
        L_0x01a9:
            r0 = 0
        L_0x01aa:
            if (r0 != 0) goto L_0x0229
            java.lang.Runtime r0 = java.lang.Runtime.getRuntime()     // Catch:{ all -> 0x01d7 }
            java.lang.String r1 = "which"
            java.lang.String[] r1 = new java.lang.String[]{r1, r5}     // Catch:{ all -> 0x01d7 }
            java.lang.Process r7 = r0.exec(r1)     // Catch:{ all -> 0x01d7 }
            java.io.BufferedReader r0 = new java.io.BufferedReader     // Catch:{ all -> 0x01d5 }
            java.io.InputStreamReader r1 = new java.io.InputStreamReader     // Catch:{ all -> 0x01d5 }
            java.io.InputStream r2 = r7.getInputStream()     // Catch:{ all -> 0x01d5 }
            r1.<init>(r2)     // Catch:{ all -> 0x01d5 }
            r0.<init>(r1)     // Catch:{ all -> 0x01d5 }
            java.lang.String r0 = r0.readLine()     // Catch:{ all -> 0x01d5 }
            if (r0 == 0) goto L_0x01d0
            r0 = 1
            goto L_0x01d1
        L_0x01d0:
            r0 = 0
        L_0x01d1:
            r7.destroy()
            goto L_0x01df
        L_0x01d5:
            goto L_0x01d9
        L_0x01d7:
            r7 = 0
        L_0x01d9:
            if (r7 == 0) goto L_0x01de
            r7.destroy()
        L_0x01de:
            r0 = 0
        L_0x01df:
            if (r0 != 0) goto L_0x0229
            com.scottyab.rootbeer.RootBeerNative r0 = new com.scottyab.rootbeer.RootBeerNative
            boolean r0 = com.scottyab.rootbeer.RootBeerNative.f15459a
            if (r0 != 0) goto L_0x01ef
            java.lang.String r0 = "We could not load the native library to test for root"
            w.C1807a.k(r0)
            r0 = 0
            r1 = 1
            goto L_0x021c
        L_0x01ef:
            java.lang.String[] r0 = s5.C1720a.a()
            int r1 = r0.length
            java.lang.String[] r2 = new java.lang.String[r1]
            r3 = 0
        L_0x01f7:
            if (r3 >= r1) goto L_0x0209
            java.lang.StringBuilder r4 = new java.lang.StringBuilder
            r4.<init>()
            r6 = r0[r3]
            java.lang.String r4 = A1.c.n(r4, r6, r5)
            r2[r3] = r4
            int r3 = r3 + 1
            goto L_0x01f7
        L_0x0209:
            com.scottyab.rootbeer.RootBeerNative r0 = new com.scottyab.rootbeer.RootBeerNative
            r0.<init>()
            r1 = 1
            r0.setLogDebugMessages(r1)     // Catch:{ UnsatisfiedLinkError -> 0x021a }
            int r0 = r0.checkForRoot(r2)     // Catch:{ UnsatisfiedLinkError -> 0x021a }
            if (r0 <= 0) goto L_0x021b
            r0 = 1
            goto L_0x021c
        L_0x021a:
        L_0x021b:
            r0 = 0
        L_0x021c:
            if (r0 != 0) goto L_0x022a
            java.lang.String r0 = "magisk"
            boolean r0 = f(r0)
            if (r0 == 0) goto L_0x0227
            goto L_0x022a
        L_0x0227:
            r4 = 0
            goto L_0x022b
        L_0x0229:
            r1 = 1
        L_0x022a:
            r4 = 1
        L_0x022b:
            return r4
        */
        throw new UnsupportedOperationException("Method not decompiled: g6.C1006w.m():boolean");
    }

    public void n(n nVar, ILogger iLogger, Object obj) {
        c cVar = (c) nVar.f5930b;
        if (obj == null) {
            cVar.n();
        } else if (obj instanceof Character) {
            nVar.H(Character.toString(((Character) obj).charValue()));
        } else if (obj instanceof String) {
            nVar.H((String) obj);
        } else if (obj instanceof Boolean) {
            nVar.I(((Boolean) obj).booleanValue());
        } else if (obj instanceof Number) {
            nVar.G((Number) obj);
        } else if (obj instanceof Date) {
            try {
                nVar.H(u0.l((Date) obj));
            } catch (Exception e9) {
                iLogger.q(S1.ERROR, "Error when serializing Date", e9);
                cVar.n();
            }
        } else if (obj instanceof TimeZone) {
            try {
                nVar.H(((TimeZone) obj).getID());
            } catch (Exception e10) {
                iLogger.q(S1.ERROR, "Error when serializing TimeZone", e10);
                cVar.n();
            }
        } else if (obj instanceof C1269y0) {
            ((C1269y0) obj).serialize(nVar, iLogger);
        } else if (obj instanceof Collection) {
            o(nVar, iLogger, (Collection) obj);
        } else if (obj.getClass().isArray()) {
            o(nVar, iLogger, Arrays.asList((Object[]) obj));
        } else if (obj instanceof Map) {
            p(nVar, iLogger, (Map) obj);
        } else if (obj instanceof Locale) {
            nVar.H(obj.toString());
        } else if (obj instanceof AtomicIntegerArray) {
            AtomicIntegerArray atomicIntegerArray = (AtomicIntegerArray) obj;
            Charset charset = io.sentry.util.b.f19459a;
            int length = atomicIntegerArray.length();
            ArrayList arrayList = new ArrayList(length);
            for (int i6 = 0; i6 < length; i6++) {
                arrayList.add(Integer.valueOf(atomicIntegerArray.get(i6)));
            }
            o(nVar, iLogger, arrayList);
        } else if (obj instanceof AtomicBoolean) {
            nVar.I(((AtomicBoolean) obj).get());
        } else if (obj instanceof URI) {
            nVar.H(obj.toString());
        } else if (obj instanceof InetAddress) {
            nVar.H(obj.toString());
        } else if (obj instanceof UUID) {
            nVar.H(obj.toString());
        } else if (obj instanceof Currency) {
            nVar.H(obj.toString());
        } else if (obj instanceof Calendar) {
            p(nVar, iLogger, io.sentry.util.b.a((Calendar) obj));
        } else if (obj.getClass().isEnum()) {
            nVar.H(obj.toString());
        } else {
            try {
                n(nVar, iLogger, ((B1.j) this.f16763a).g(iLogger, obj));
            } catch (Exception e11) {
                iLogger.q(S1.ERROR, "Failed serializing unknown object.", e11);
                nVar.H("[OBJECT]");
            }
        }
    }

    public void o(n nVar, ILogger iLogger, Collection collection) {
        c cVar = (c) nVar.f5930b;
        cVar.t();
        cVar.b();
        int i6 = cVar.f19511c;
        int[] iArr = cVar.f19510b;
        if (i6 == iArr.length) {
            cVar.f19510b = Arrays.copyOf(iArr, i6 * 2);
        }
        int[] iArr2 = cVar.f19510b;
        int i9 = cVar.f19511c;
        cVar.f19511c = i9 + 1;
        iArr2[i9] = 1;
        cVar.f19509a.write(91);
        for (Object n5 : collection) {
            n(nVar, iLogger, n5);
        }
        cVar.c(1, 2, ']');
    }

    public void p(n nVar, ILogger iLogger, Map map) {
        nVar.a();
        for (Object next : map.keySet()) {
            if (next instanceof String) {
                nVar.p((String) next);
                n(nVar, iLogger, map.get(next));
            }
        }
        nVar.f();
    }

    public C1006w(LinearLayoutCompat linearLayoutCompat, AppCompatButton appCompatButton) {
        this.f16763a = appCompatButton;
    }

    /* JADX WARNING: type inference failed for: r0v0, types: [B1.j, java.lang.Object] */
    public C1006w(int i6) {
        ? obj = new Object();
        obj.f360b = new HashSet();
        obj.f359a = i6;
        this.f16763a = obj;
    }

    public C1006w(WorkDatabase workDatabase) {
        kotlin.jvm.internal.k.f(workDatabase, "workDatabase");
        this.f16763a = workDatabase;
    }

    public C1006w(int i6, boolean z9) {
        switch (i6) {
            case 11:
                this.f16763a = new HashSet();
                return;
            default:
                this.f16763a = new io.sentry.transport.p();
                return;
        }
    }
}
