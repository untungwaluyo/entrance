package C4;

import B4.b;
import D4.a;
import E4.e;
import I2.D;
import V3.g;
import a.C0252a;
import android.net.TrafficStats;
import android.text.TextUtils;
import b4.l;
import c4.C0457j;
import d4.C0846b;
import f3.C0933j;
import f3.C0939p;
import io.sentry.internal.debugmeta.c;
import java.io.IOException;
import java.net.HttpURLConnection;
import java.net.URL;
import java.util.ArrayList;
import java.util.HashSet;
import java.util.Iterator;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.atomic.AtomicInteger;
import java.util.regex.Pattern;

public final class d implements e {

    /* renamed from: m  reason: collision with root package name */
    public static final Object f567m = new Object();

    /* renamed from: a  reason: collision with root package name */
    public final g f568a;

    /* renamed from: b  reason: collision with root package name */
    public final E4.d f569b;

    /* renamed from: c  reason: collision with root package name */
    public final c f570c;

    /* renamed from: d  reason: collision with root package name */
    public final l f571d;

    /* renamed from: e  reason: collision with root package name */
    public final l f572e;

    /* renamed from: f  reason: collision with root package name */
    public final j f573f;

    /* renamed from: g  reason: collision with root package name */
    public final Object f574g;

    /* renamed from: h  reason: collision with root package name */
    public final ExecutorService f575h;

    /* renamed from: i  reason: collision with root package name */
    public final C0457j f576i;
    public String j;

    /* renamed from: k  reason: collision with root package name */
    public final HashSet f577k;

    /* renamed from: l  reason: collision with root package name */
    public final ArrayList f578l;

    static {
        new AtomicInteger(1);
    }

    /* JADX WARNING: type inference failed for: r3v1, types: [C4.j, java.lang.Object] */
    public d(g gVar, b bVar, ExecutorService executorService, C0457j jVar) {
        gVar.a();
        E4.d dVar = new E4.d(gVar.f5977a, bVar);
        c cVar = new c(gVar);
        if (C0846b.f15688b == null) {
            C0846b.f15688b = new C0846b(3);
        }
        C0846b bVar2 = C0846b.f15688b;
        if (l.f587d == null) {
            l.f587d = new l(bVar2);
        }
        l lVar = l.f587d;
        l lVar2 = new l(new b(gVar, 0));
        ? obj = new Object();
        this.f574g = new Object();
        this.f577k = new HashSet();
        this.f578l = new ArrayList();
        this.f568a = gVar;
        this.f569b = dVar;
        this.f570c = cVar;
        this.f571d = lVar;
        this.f572e = lVar2;
        this.f573f = obj;
        this.f575h = executorService;
        this.f576i = jVar;
    }

    public final void a(k kVar) {
        synchronized (this.f574g) {
            this.f578l.add(kVar);
        }
    }

    public final void b() {
        c e9;
        D4.b G9;
        synchronized (f567m) {
            try {
                g gVar = this.f568a;
                gVar.a();
                e9 = c.e(gVar.f5977a);
                G9 = this.f570c.G();
                int i6 = G9.f632b;
                boolean z9 = true;
                if (i6 != 2) {
                    if (i6 != 1) {
                        z9 = false;
                    }
                }
                if (z9) {
                    String h5 = h(G9);
                    c cVar = this.f570c;
                    a a3 = G9.a();
                    a3.f624a = h5;
                    a3.f625b = 3;
                    G9 = a3.a();
                    cVar.v(G9);
                }
                if (e9 != null) {
                    e9.H();
                }
            } catch (Throwable th) {
                throw th;
            }
        }
        k(G9);
        this.f576i.execute(new c(this, 2));
    }

    public final D4.b c(D4.b bVar) {
        boolean z9;
        E4.c f9;
        D4.b bVar2 = bVar;
        g gVar = this.f568a;
        gVar.a();
        String str = gVar.f5979c.f5991a;
        gVar.a();
        String str2 = gVar.f5979c.f5997g;
        String str3 = bVar2.f634d;
        E4.d dVar = this.f569b;
        e eVar = dVar.f1019c;
        if (eVar.b()) {
            URL a3 = E4.d.a("projects/" + str2 + "/installations/" + bVar2.f631a + "/authTokens:generate");
            int i6 = 0;
            while (i6 <= 1) {
                TrafficStats.setThreadStatsTag(32771);
                HttpURLConnection c9 = dVar.c(a3, str);
                try {
                    c9.setRequestMethod("POST");
                    c9.addRequestProperty("Authorization", "FIS_v2 " + str3);
                    c9.setDoOutput(true);
                    E4.d.h(c9);
                    int responseCode = c9.getResponseCode();
                    eVar.d(responseCode);
                    if (responseCode < 200 || responseCode >= 300) {
                        z9 = false;
                    } else {
                        z9 = true;
                    }
                    if (z9) {
                        f9 = E4.d.f(c9);
                    } else {
                        E4.d.b(c9, (String) null, str, str2);
                        if (responseCode == 401 || responseCode == 404) {
                            E4.b a7 = E4.c.a();
                            a7.f1009b = 3;
                            f9 = a7.a();
                        } else if (responseCode != 429) {
                            if (responseCode < 500 || responseCode >= 600) {
                                E4.b a9 = E4.c.a();
                                a9.f1009b = 2;
                                f9 = a9.a();
                            }
                            c9.disconnect();
                            TrafficStats.clearThreadStatsTag();
                            i6++;
                        } else {
                            throw new f("Firebase servers have received too many requests from this client in a short period of time. Please try again later.");
                        }
                    }
                    c9.disconnect();
                    TrafficStats.clearThreadStatsTag();
                    int d9 = z.e.d(f9.f1014c);
                    if (d9 == 0) {
                        l lVar = this.f571d;
                        lVar.getClass();
                        TimeUnit timeUnit = TimeUnit.MILLISECONDS;
                        lVar.f588a.getClass();
                        long seconds = timeUnit.toSeconds(System.currentTimeMillis());
                        a a10 = bVar.a();
                        a10.f626c = f9.f1012a;
                        a10.f628e = Long.valueOf(f9.f1013b);
                        a10.f629f = Long.valueOf(seconds);
                        return a10.a();
                    } else if (d9 == 1) {
                        a a11 = bVar.a();
                        a11.f630g = "BAD CONFIG";
                        a11.f625b = 5;
                        return a11.a();
                    } else if (d9 == 2) {
                        l((String) null);
                        a a12 = bVar.a();
                        a12.f625b = 2;
                        return a12.a();
                    } else {
                        throw new f("Firebase Installations Service is unavailable. Please try again later.");
                    }
                } catch (IOException | AssertionError unused) {
                } catch (Throwable th) {
                    c9.disconnect();
                    TrafficStats.clearThreadStatsTag();
                    throw th;
                }
            }
            throw new f("Firebase Installations Service is unavailable. Please try again later.");
        }
        throw new f("Firebase Installations Service is unavailable. Please try again later.");
    }

    public final C0939p d() {
        String str;
        g();
        synchronized (this) {
            str = this.j;
        }
        if (str != null) {
            return C0252a.q(str);
        }
        C0933j jVar = new C0933j();
        a(new i(jVar));
        C0939p pVar = jVar.f16151a;
        this.f575h.execute(new c(this, 0));
        return pVar;
    }

    public final C0939p e() {
        g();
        C0933j jVar = new C0933j();
        a(new h(this.f571d, jVar));
        this.f575h.execute(new c(this, 1));
        return jVar.f16151a;
    }

    public final void f(D4.b bVar) {
        c e9;
        synchronized (f567m) {
            try {
                g gVar = this.f568a;
                gVar.a();
                e9 = c.e(gVar.f5977a);
                this.f570c.v(bVar);
                if (e9 != null) {
                    e9.H();
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public final void g() {
        g gVar = this.f568a;
        gVar.a();
        D.e(gVar.f5979c.f5992b, "Please set your Application ID. A valid Firebase App ID is required to communicate with Firebase server APIs: It identifies your application with Firebase.Please refer to https://firebase.google.com/support/privacy/init-options.");
        gVar.a();
        D.e(gVar.f5979c.f5997g, "Please set your Project ID. A valid Firebase Project ID is required to communicate with Firebase server APIs: It identifies your application with Firebase.Please refer to https://firebase.google.com/support/privacy/init-options.");
        gVar.a();
        D.e(gVar.f5979c.f5991a, "Please set a valid API key. A Firebase API key is required to communicate with Firebase server APIs: It authenticates your project with Google.Please refer to https://firebase.google.com/support/privacy/init-options.");
        gVar.a();
        String str = gVar.f5979c.f5992b;
        Pattern pattern = l.f586c;
        D.a("Please set your Application ID. A valid Firebase App ID is required to communicate with Firebase server APIs: It identifies your application with Firebase.Please refer to https://firebase.google.com/support/privacy/init-options.", str.contains(":"));
        gVar.a();
        D.a("Please set a valid API key. A Firebase API key is required to communicate with Firebase server APIs: It authenticates your project with Google.Please refer to https://firebase.google.com/support/privacy/init-options.", l.f586c.matcher(gVar.f5979c.f5991a).matches());
    }

    /* JADX WARNING: Code restructure failed: missing block: B:3:0x001c, code lost:
        if ("[DEFAULT]".equals(r0.f5978b) != false) goto L_0x001e;
     */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final java.lang.String h(D4.b r3) {
        /*
            r2 = this;
            V3.g r0 = r2.f568a
            r0.a()
            java.lang.String r0 = r0.f5978b
            java.lang.String r1 = "CHIME_ANDROID_SDK"
            boolean r0 = r0.equals(r1)
            if (r0 != 0) goto L_0x001e
            V3.g r0 = r2.f568a
            r0.a()
            java.lang.String r1 = "[DEFAULT]"
            java.lang.String r0 = r0.f5978b
            boolean r0 = r1.equals(r0)
            if (r0 == 0) goto L_0x004f
        L_0x001e:
            r0 = 1
            int r3 = r3.f632b
            if (r3 != r0) goto L_0x004f
            b4.l r3 = r2.f572e
            java.lang.Object r3 = r3.get()
            D4.c r3 = (D4.c) r3
            android.content.SharedPreferences r0 = r3.f639a
            monitor-enter(r0)
            java.lang.String r1 = r3.a()     // Catch:{ all -> 0x0036 }
            if (r1 == 0) goto L_0x0038
            monitor-exit(r0)     // Catch:{ all -> 0x0036 }
            goto L_0x003d
        L_0x0036:
            r3 = move-exception
            goto L_0x004d
        L_0x0038:
            java.lang.String r1 = r3.b()     // Catch:{ all -> 0x0036 }
            monitor-exit(r0)     // Catch:{ all -> 0x0036 }
        L_0x003d:
            boolean r3 = android.text.TextUtils.isEmpty(r1)
            if (r3 == 0) goto L_0x004c
            C4.j r3 = r2.f573f
            r3.getClass()
            java.lang.String r1 = C4.j.a()
        L_0x004c:
            return r1
        L_0x004d:
            monitor-exit(r0)     // Catch:{ all -> 0x0036 }
            throw r3
        L_0x004f:
            C4.j r3 = r2.f573f
            r3.getClass()
            java.lang.String r3 = C4.j.a()
            return r3
        */
        throw new UnsupportedOperationException("Method not decompiled: C4.d.h(D4.b):java.lang.String");
    }

    /* JADX WARNING: Can't wrap try/catch for region: R(3:18|19|20) */
    /* JADX WARNING: Code restructure failed: missing block: B:14:0x0050, code lost:
        if (r9.startsWith("{") == false) goto L_0x005e;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:16:?, code lost:
        r5 = new org.json.JSONObject(r9).getString("token");
     */
    /* JADX WARNING: Code restructure failed: missing block: B:17:0x005e, code lost:
        r5 = r9;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:38:0x00c8, code lost:
        r0 = move-exception;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:78:0x0187, code lost:
        r15.disconnect();
        android.net.TrafficStats.clearThreadStatsTag();
     */
    /* JADX WARNING: Code restructure failed: missing block: B:79:0x018d, code lost:
        throw r0;
     */
    /* JADX WARNING: Failed to process nested try/catch */
    /* JADX WARNING: Missing exception handler attribute for start block: B:18:0x005f */
    /* JADX WARNING: Removed duplicated region for block: B:38:0x00c8 A[Catch:{ IOException | AssertionError -> 0x018e, all -> 0x00c8 }, ExcHandler: all (r0v3 'th' java.lang.Throwable A[CUSTOM_DECLARE, Catch:{ IOException | AssertionError -> 0x018e, all -> 0x00c8 }]), Splitter:B:34:0x00ba] */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final D4.b i(D4.b r23) {
        /*
            r22 = this;
            r1 = r22
            r0 = r23
            java.lang.String r2 = r0.f631a
            r3 = 4
            r5 = 0
            if (r2 == 0) goto L_0x006a
            int r2 = r2.length()
            r6 = 11
            if (r2 != r6) goto L_0x006a
            b4.l r2 = r1.f572e
            java.lang.Object r2 = r2.get()
            D4.c r2 = (D4.c) r2
            android.content.SharedPreferences r6 = r2.f639a
            monitor-enter(r6)
            java.lang.String[] r7 = D4.c.f638c     // Catch:{ all -> 0x0061 }
            r8 = 0
        L_0x0020:
            if (r8 >= r3) goto L_0x0066
            r9 = r7[r8]     // Catch:{ all -> 0x0061 }
            java.lang.String r10 = r2.f640b     // Catch:{ all -> 0x0061 }
            java.lang.StringBuilder r11 = new java.lang.StringBuilder     // Catch:{ all -> 0x0061 }
            java.lang.String r12 = "|T|"
            r11.<init>(r12)     // Catch:{ all -> 0x0061 }
            r11.append(r10)     // Catch:{ all -> 0x0061 }
            java.lang.String r10 = "|"
            r11.append(r10)     // Catch:{ all -> 0x0061 }
            r11.append(r9)     // Catch:{ all -> 0x0061 }
            java.lang.String r9 = r11.toString()     // Catch:{ all -> 0x0061 }
            android.content.SharedPreferences r10 = r2.f639a     // Catch:{ all -> 0x0061 }
            java.lang.String r9 = r10.getString(r9, r5)     // Catch:{ all -> 0x0061 }
            if (r9 == 0) goto L_0x0063
            boolean r10 = r9.isEmpty()     // Catch:{ all -> 0x0061 }
            if (r10 != 0) goto L_0x0063
            java.lang.String r2 = "{"
            boolean r2 = r9.startsWith(r2)     // Catch:{ all -> 0x0061 }
            if (r2 == 0) goto L_0x005e
            org.json.JSONObject r2 = new org.json.JSONObject     // Catch:{ JSONException -> 0x005f }
            r2.<init>(r9)     // Catch:{ JSONException -> 0x005f }
            java.lang.String r7 = "token"
            java.lang.String r5 = r2.getString(r7)     // Catch:{ JSONException -> 0x005f }
            goto L_0x005f
        L_0x005e:
            r5 = r9
        L_0x005f:
            monitor-exit(r6)     // Catch:{ all -> 0x0061 }
            goto L_0x006a
        L_0x0061:
            r0 = move-exception
            goto L_0x0068
        L_0x0063:
            int r8 = r8 + 1
            goto L_0x0020
        L_0x0066:
            monitor-exit(r6)     // Catch:{ all -> 0x0061 }
            goto L_0x006a
        L_0x0068:
            monitor-exit(r6)     // Catch:{ all -> 0x0061 }
            throw r0
        L_0x006a:
            E4.d r2 = r1.f569b
            V3.g r6 = r1.f568a
            r6.a()
            V3.i r6 = r6.f5979c
            java.lang.String r6 = r6.f5991a
            java.lang.String r7 = r0.f631a
            V3.g r8 = r1.f568a
            r8.a()
            V3.i r8 = r8.f5979c
            java.lang.String r8 = r8.f5997g
            V3.g r9 = r1.f568a
            r9.a()
            V3.i r9 = r9.f5979c
            java.lang.String r9 = r9.f5992b
            E4.e r10 = r2.f1019c
            boolean r11 = r10.b()
            java.lang.String r12 = "Firebase Installations Service is unavailable. Please try again later."
            if (r11 == 0) goto L_0x019e
            java.lang.StringBuilder r11 = new java.lang.StringBuilder
            java.lang.String r13 = "projects/"
            r11.<init>(r13)
            r11.append(r8)
            java.lang.String r13 = "/installations"
            r11.append(r13)
            java.lang.String r11 = r11.toString()
            java.net.URL r11 = E4.d.a(r11)
            r13 = 0
        L_0x00ab:
            r14 = 1
            if (r13 > r14) goto L_0x0198
            r15 = 32769(0x8001, float:4.5919E-41)
            android.net.TrafficStats.setThreadStatsTag(r15)
            java.net.HttpURLConnection r15 = r2.c(r11, r6)
            java.lang.String r4 = "POST"
            r15.setRequestMethod(r4)     // Catch:{ IOException | AssertionError -> 0x018e, all -> 0x00c8 }
            r15.setDoOutput(r14)     // Catch:{ IOException | AssertionError -> 0x018e, all -> 0x00c8 }
            if (r5 == 0) goto L_0x00cb
            java.lang.String r4 = "x-goog-fis-android-iid-migration-auth"
            r15.addRequestProperty(r4, r5)     // Catch:{ IOException | AssertionError -> 0x018e, all -> 0x00c8 }
            goto L_0x00cb
        L_0x00c8:
            r0 = move-exception
            goto L_0x0187
        L_0x00cb:
            E4.d.g(r15, r7, r9)     // Catch:{ IOException | AssertionError -> 0x018e, all -> 0x00c8 }
            int r4 = r15.getResponseCode()     // Catch:{ IOException | AssertionError -> 0x018e, all -> 0x00c8 }
            r10.d(r4)     // Catch:{ IOException | AssertionError -> 0x018e, all -> 0x00c8 }
            r3 = 200(0xc8, float:2.8E-43)
            if (r4 < r3) goto L_0x00df
            r3 = 300(0x12c, float:4.2E-43)
            if (r4 >= r3) goto L_0x00df
            r3 = 1
            goto L_0x00e0
        L_0x00df:
            r3 = 0
        L_0x00e0:
            if (r3 == 0) goto L_0x00f0
            E4.a r2 = E4.d.e(r15)     // Catch:{ IOException | AssertionError -> 0x00ed, all -> 0x00c8 }
            r15.disconnect()
            android.net.TrafficStats.clearThreadStatsTag()
            goto L_0x0120
        L_0x00ed:
            r3 = 4
            goto L_0x018e
        L_0x00f0:
            E4.d.b(r15, r9, r6, r8)     // Catch:{ IOException | AssertionError -> 0x00ed, all -> 0x00c8 }
            r3 = 429(0x1ad, float:6.01E-43)
            if (r4 == r3) goto L_0x017e
            r3 = 500(0x1f4, float:7.0E-43)
            if (r4 < r3) goto L_0x0108
            r3 = 600(0x258, float:8.41E-43)
            if (r4 >= r3) goto L_0x0108
            r15.disconnect()
            android.net.TrafficStats.clearThreadStatsTag()
            r3 = 4
            goto L_0x0194
        L_0x0108:
            E4.a r3 = new E4.a     // Catch:{ IOException | AssertionError -> 0x00ed, all -> 0x00c8 }
            r20 = 0
            r19 = 0
            r21 = 2
            r18 = 0
            r17 = 0
            r16 = r3
            r16.<init>(r17, r18, r19, r20, r21)     // Catch:{ IOException | AssertionError -> 0x00ed, all -> 0x00c8 }
            r15.disconnect()
            android.net.TrafficStats.clearThreadStatsTag()
            r2 = r3
        L_0x0120:
            int r3 = r2.f1007e
            int r3 = z.e.d(r3)
            if (r3 == 0) goto L_0x0142
            if (r3 != r14) goto L_0x013a
            D4.a r0 = r23.a()
            java.lang.String r2 = "BAD CONFIG"
            r0.f630g = r2
            r2 = 5
            r0.f625b = r2
            D4.b r0 = r0.a()
            return r0
        L_0x013a:
            C4.f r0 = new C4.f
            java.lang.String r2 = "Firebase Installations Service is unavailable. Please try again later."
            r0.<init>(r2)
            throw r0
        L_0x0142:
            java.lang.String r3 = r2.f1004b
            java.lang.String r4 = r2.f1005c
            C4.l r5 = r1.f571d
            r5.getClass()
            java.util.concurrent.TimeUnit r6 = java.util.concurrent.TimeUnit.MILLISECONDS
            d4.b r5 = r5.f588a
            r5.getClass()
            long r7 = java.lang.System.currentTimeMillis()
            long r5 = r6.toSeconds(r7)
            E4.c r2 = r2.f1006d
            java.lang.String r7 = r2.f1012a
            long r8 = r2.f1013b
            D4.a r0 = r23.a()
            r0.f624a = r3
            r3 = 4
            r0.f625b = r3
            r0.f626c = r7
            r0.f627d = r4
            java.lang.Long r2 = java.lang.Long.valueOf(r8)
            r0.f628e = r2
            java.lang.Long r2 = java.lang.Long.valueOf(r5)
            r0.f629f = r2
            D4.b r0 = r0.a()
            return r0
        L_0x017e:
            r3 = 4
            C4.f r4 = new C4.f     // Catch:{ IOException | AssertionError -> 0x018e, all -> 0x00c8 }
            java.lang.String r14 = "Firebase servers have received too many requests from this client in a short period of time. Please try again later."
            r4.<init>(r14)     // Catch:{ IOException | AssertionError -> 0x018e, all -> 0x00c8 }
            throw r4     // Catch:{ IOException | AssertionError -> 0x018e, all -> 0x00c8 }
        L_0x0187:
            r15.disconnect()
            android.net.TrafficStats.clearThreadStatsTag()
            throw r0
        L_0x018e:
            r15.disconnect()
            android.net.TrafficStats.clearThreadStatsTag()
        L_0x0194:
            int r13 = r13 + 1
            goto L_0x00ab
        L_0x0198:
            C4.f r0 = new C4.f
            r0.<init>(r12)
            throw r0
        L_0x019e:
            C4.f r0 = new C4.f
            r0.<init>(r12)
            throw r0
        */
        throw new UnsupportedOperationException("Method not decompiled: C4.d.i(D4.b):D4.b");
    }

    public final void j(Exception exc) {
        synchronized (this.f574g) {
            try {
                Iterator it = this.f578l.iterator();
                while (it.hasNext()) {
                    if (((k) it.next()).b(exc)) {
                        it.remove();
                    }
                }
            } finally {
            }
        }
    }

    public final void k(D4.b bVar) {
        synchronized (this.f574g) {
            try {
                Iterator it = this.f578l.iterator();
                while (it.hasNext()) {
                    if (((k) it.next()).a(bVar)) {
                        it.remove();
                    }
                }
            } finally {
            }
        }
    }

    public final synchronized void l(String str) {
        this.j = str;
    }

    public final synchronized void m(D4.b bVar, D4.b bVar2) {
        try {
            if (this.f577k.size() != 0 && !TextUtils.equals(bVar.f631a, bVar2.f631a)) {
                Iterator it = this.f577k.iterator();
                if (it.hasNext()) {
                    if (it.next() == null) {
                        throw null;
                    }
                    throw new ClassCastException();
                }
            }
        } catch (Throwable th) {
            while (true) {
                throw th;
            }
        }
    }
}
