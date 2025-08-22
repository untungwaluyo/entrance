package Q4;

import L7.i;
import M4.C0120b;
import O4.a;
import e8.C0879a;
import e8.C0881c;
import java.util.regex.Pattern;
import kotlin.jvm.internal.k;
import n8.C1472d;
import n8.C1473e;

public final class e implements o {

    /* renamed from: a  reason: collision with root package name */
    public final C4.e f4779a;

    /* renamed from: b  reason: collision with root package name */
    public final C0120b f4780b;

    /* renamed from: c  reason: collision with root package name */
    public final g f4781c;

    /* renamed from: d  reason: collision with root package name */
    public final a f4782d;

    /* renamed from: e  reason: collision with root package name */
    public final C1472d f4783e = C1473e.a();

    public e(i iVar, C4.e eVar, C0120b bVar, g gVar, a aVar) {
        k.f(iVar, "backgroundDispatcher");
        k.f(eVar, "firebaseInstallationsApi");
        k.f(bVar, "appInfo");
        k.f(gVar, "configsFetcher");
        k.f(aVar, "lazySettingsCache");
        this.f4779a = eVar;
        this.f4780b = bVar;
        this.f4781c = gVar;
        this.f4782d = aVar;
    }

    public static String f(String str) {
        Pattern compile = Pattern.compile("/");
        k.e(compile, "compile(...)");
        String replaceAll = compile.matcher(str).replaceAll("");
        k.e(replaceAll, "replaceAll(...)");
        return replaceAll;
    }

    public final Boolean a() {
        h hVar = e().f4818b;
        if (hVar != null) {
            return hVar.f4791a;
        }
        k.m("sessionConfigs");
        throw null;
    }

    public final Double b() {
        h hVar = e().f4818b;
        if (hVar != null) {
            return hVar.f4792b;
        }
        k.m("sessionConfigs");
        throw null;
    }

    public final C0879a c() {
        h hVar = e().f4818b;
        if (hVar != null) {
            Integer num = hVar.f4793c;
            if (num == null) {
                return null;
            }
            int i6 = C0879a.f15903d;
            return new C0879a(O2.a.m(num.intValue(), C0881c.SECONDS));
        }
        k.m("sessionConfigs");
        throw null;
    }

    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r5v2, resolved type: N7.j} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r21v0, resolved type: Q4.d} */
    /* JADX WARNING: Multi-variable type inference failed */
    /* JADX WARNING: Removed duplicated region for block: B:25:0x0061  */
    /* JADX WARNING: Removed duplicated region for block: B:37:0x0090  */
    /* JADX WARNING: Removed duplicated region for block: B:39:0x0094 A[SYNTHETIC, Splitter:B:39:0x0094] */
    /* JADX WARNING: Removed duplicated region for block: B:45:0x00b1  */
    /* JADX WARNING: Removed duplicated region for block: B:47:0x00b5  */
    /* JADX WARNING: Removed duplicated region for block: B:8:0x002e  */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final java.lang.Object d(L7.d r24) {
        /*
            r23 = this;
            r1 = r23
            r0 = r24
            r2 = 5
            r3 = 0
            r4 = 3
            r5 = 2
            r6 = 1
            boolean r7 = r0 instanceof Q4.b
            if (r7 == 0) goto L_0x001c
            r7 = r0
            Q4.b r7 = (Q4.b) r7
            int r8 = r7.f4772h
            r9 = -2147483648(0xffffffff80000000, float:-0.0)
            r10 = r8 & r9
            if (r10 == 0) goto L_0x001c
            int r8 = r8 - r9
            r7.f4772h = r8
            goto L_0x0023
        L_0x001c:
            Q4.b r7 = new Q4.b
            N7.c r0 = (N7.c) r0
            r7.<init>(r1, r0)
        L_0x0023:
            java.lang.Object r0 = r7.f4770f
            M7.a r8 = M7.a.f4149a
            int r9 = r7.f4772h
            H7.r r10 = H7.r.f2055a
            r11 = 0
            if (r9 == 0) goto L_0x0061
            if (r9 == r6) goto L_0x0057
            if (r9 == r5) goto L_0x004a
            if (r9 != r4) goto L_0x0042
            java.lang.Object r2 = r7.f4768d
            n8.a r2 = (n8.C1469a) r2
            com.bumptech.glide.c.p(r0)     // Catch:{ all -> 0x003e }
            r3 = r11
            goto L_0x0163
        L_0x003e:
            r0 = move-exception
        L_0x003f:
            r3 = r11
            goto L_0x016c
        L_0x0042:
            java.lang.IllegalStateException r0 = new java.lang.IllegalStateException
            java.lang.String r2 = "call to 'resume' before 'invoke' with coroutine"
            r0.<init>(r2)
            throw r0
        L_0x004a:
            n8.a r9 = r7.f4769e
            java.lang.Object r12 = r7.f4768d
            Q4.e r12 = (Q4.e) r12
            com.bumptech.glide.c.p(r0)     // Catch:{ all -> 0x0054 }
            goto L_0x00a5
        L_0x0054:
            r0 = move-exception
            r2 = r9
            goto L_0x003f
        L_0x0057:
            n8.a r9 = r7.f4769e
            java.lang.Object r12 = r7.f4768d
            Q4.e r12 = (Q4.e) r12
            com.bumptech.glide.c.p(r0)
            goto L_0x0086
        L_0x0061:
            com.bumptech.glide.c.p(r0)
            n8.d r0 = r1.f4783e
            boolean r9 = r0.e()
            if (r9 != 0) goto L_0x0077
            Q4.n r9 = r23.e()
            boolean r9 = r9.b()
            if (r9 != 0) goto L_0x0077
            return r10
        L_0x0077:
            r7.f4768d = r1
            r7.f4769e = r0
            r7.f4772h = r6
            java.lang.Object r9 = r0.b(r7)
            if (r9 != r8) goto L_0x0084
            return r8
        L_0x0084:
            r9 = r0
            r12 = r1
        L_0x0086:
            Q4.n r0 = r12.e()     // Catch:{ all -> 0x016a }
            boolean r0 = r0.b()     // Catch:{ all -> 0x016a }
            if (r0 != 0) goto L_0x0094
            r9.a(r11)
            return r10
        L_0x0094:
            M4.A r0 = M4.B.f3930c     // Catch:{ all -> 0x016a }
            C4.e r13 = r12.f4779a     // Catch:{ all -> 0x016a }
            r7.f4768d = r12     // Catch:{ all -> 0x016a }
            r7.f4769e = r9     // Catch:{ all -> 0x016a }
            r7.f4772h = r5     // Catch:{ all -> 0x016a }
            java.lang.Object r0 = r0.a(r13, r7)     // Catch:{ all -> 0x016a }
            if (r0 != r8) goto L_0x00a5
            return r8
        L_0x00a5:
            M4.B r0 = (M4.B) r0     // Catch:{ all -> 0x016a }
            java.lang.String r0 = r0.f3931a     // Catch:{ all -> 0x016a }
            java.lang.String r13 = ""
            boolean r13 = r0.equals(r13)     // Catch:{ all -> 0x016a }
            if (r13 == 0) goto L_0x00b5
            r9.a(r11)
            return r10
        L_0x00b5:
            java.lang.String r13 = "X-Crashlytics-Installation-ID"
            H7.g r14 = new H7.g     // Catch:{ all -> 0x016a }
            r14.<init>(r13, r0)     // Catch:{ all -> 0x016a }
            java.lang.String r0 = "X-Crashlytics-Device-Model"
            java.lang.String r13 = "%s/%s"
            java.lang.Object[] r15 = new java.lang.Object[r5]     // Catch:{ all -> 0x016a }
            java.lang.String r16 = android.os.Build.MANUFACTURER     // Catch:{ all -> 0x016a }
            r15[r3] = r16     // Catch:{ all -> 0x016a }
            java.lang.String r16 = android.os.Build.MODEL     // Catch:{ all -> 0x016a }
            r15[r6] = r16     // Catch:{ all -> 0x016a }
            java.lang.Object[] r15 = java.util.Arrays.copyOf(r15, r5)     // Catch:{ all -> 0x016a }
            java.lang.String r13 = java.lang.String.format(r13, r15)     // Catch:{ all -> 0x016a }
            r12.getClass()     // Catch:{ all -> 0x016a }
            java.lang.String r13 = f(r13)     // Catch:{ all -> 0x016a }
            H7.g r15 = new H7.g     // Catch:{ all -> 0x016a }
            r15.<init>(r0, r13)     // Catch:{ all -> 0x016a }
            java.lang.String r0 = "X-Crashlytics-OS-Build-Version"
            java.lang.String r13 = android.os.Build.VERSION.INCREMENTAL     // Catch:{ all -> 0x016a }
            java.lang.String r11 = "INCREMENTAL"
            kotlin.jvm.internal.k.e(r13, r11)     // Catch:{ all -> 0x016a }
            java.lang.String r11 = f(r13)     // Catch:{ all -> 0x016a }
            H7.g r13 = new H7.g     // Catch:{ all -> 0x016a }
            r13.<init>(r0, r11)     // Catch:{ all -> 0x016a }
            java.lang.String r0 = "X-Crashlytics-OS-Display-Version"
            java.lang.String r11 = android.os.Build.VERSION.RELEASE     // Catch:{ all -> 0x016a }
            java.lang.String r4 = "RELEASE"
            kotlin.jvm.internal.k.e(r11, r4)     // Catch:{ all -> 0x016a }
            java.lang.String r4 = f(r11)     // Catch:{ all -> 0x016a }
            H7.g r11 = new H7.g     // Catch:{ all -> 0x016a }
            r11.<init>(r0, r4)     // Catch:{ all -> 0x016a }
            java.lang.String r0 = "X-Crashlytics-API-Client-Version"
            M4.b r4 = r12.f4780b     // Catch:{ all -> 0x016a }
            r4.getClass()     // Catch:{ all -> 0x016a }
            java.lang.String r4 = "2.1.2"
            H7.g r5 = new H7.g     // Catch:{ all -> 0x016a }
            r5.<init>(r0, r4)     // Catch:{ all -> 0x016a }
            H7.g[] r0 = new H7.g[r2]     // Catch:{ all -> 0x016a }
            r0[r3] = r14     // Catch:{ all -> 0x016a }
            r0[r6] = r15     // Catch:{ all -> 0x016a }
            r3 = 2
            r0[r3] = r13     // Catch:{ all -> 0x016a }
            r3 = 3
            r0[r3] = r11     // Catch:{ all -> 0x016a }
            r3 = 4
            r0[r3] = r5     // Catch:{ all -> 0x016a }
            java.util.LinkedHashMap r3 = new java.util.LinkedHashMap     // Catch:{ all -> 0x016a }
            int r2 = I7.w.H(r2)     // Catch:{ all -> 0x016a }
            r3.<init>(r2)     // Catch:{ all -> 0x016a }
            I7.w.K(r3, r0)     // Catch:{ all -> 0x016a }
            Q4.g r0 = r12.f4781c     // Catch:{ all -> 0x016a }
            Q4.c r2 = new Q4.c     // Catch:{ all -> 0x016a }
            r4 = 0
            r2.<init>(r12, r4)     // Catch:{ all -> 0x016a }
            Q4.d r5 = new Q4.d     // Catch:{ all -> 0x016a }
            r6 = 2
            r5.<init>(r6, r4)     // Catch:{ all -> 0x016a }
            r7.f4768d = r9     // Catch:{ all -> 0x016a }
            r7.f4769e = r4     // Catch:{ all -> 0x016a }
            r4 = 3
            r7.f4772h = r4     // Catch:{ all -> 0x016a }
            r0.getClass()     // Catch:{ all -> 0x016a }
            Q4.f r4 = new Q4.f     // Catch:{ all -> 0x016a }
            r22 = 0
            r17 = r4
            r18 = r0
            r19 = r3
            r20 = r2
            r21 = r5
            r17.<init>(r18, r19, r20, r21, r22)     // Catch:{ all -> 0x016a }
            L7.i r0 = r0.f4790b     // Catch:{ all -> 0x016a }
            java.lang.Object r0 = f8.C0966w.z(r0, r4, r7)     // Catch:{ all -> 0x016a }
            if (r0 != r8) goto L_0x015d
            goto L_0x015e
        L_0x015d:
            r0 = r10
        L_0x015e:
            if (r0 != r8) goto L_0x0161
            return r8
        L_0x0161:
            r2 = r9
            r3 = 0
        L_0x0163:
            r2.a(r3)
            return r10
        L_0x0167:
            r2 = r9
            r3 = 0
            goto L_0x016c
        L_0x016a:
            r0 = move-exception
            goto L_0x0167
        L_0x016c:
            r2.a(r3)
            throw r0
        */
        throw new UnsupportedOperationException("Method not decompiled: Q4.e.d(L7.d):java.lang.Object");
    }

    public final n e() {
        Object obj = this.f4782d.get();
        k.e(obj, "lazySettingsCache.get()");
        return (n) obj;
    }
}
