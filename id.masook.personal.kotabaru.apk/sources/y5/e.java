package Y5;

import J5.b;
import L7.d;
import N7.j;
import Q5.h;
import W6.f;
import androidx.lifecycle.C;
import androidx.lifecycle.F;
import f8.C0966w;
import id.masook.masookpersonal.data.remote.api.APIServices;
import java.util.HashMap;
import java.util.List;
import k8.o;
import kotlin.jvm.internal.k;

public final class e {

    /* renamed from: a  reason: collision with root package name */
    public final APIServices f6543a;

    /* renamed from: b  reason: collision with root package name */
    public final b f6544b;

    /* renamed from: c  reason: collision with root package name */
    public final f f6545c;

    /* renamed from: d  reason: collision with root package name */
    public final h f6546d;

    /* renamed from: e  reason: collision with root package name */
    public final F f6547e = new C();

    /* renamed from: f  reason: collision with root package name */
    public final F f6548f = new C();

    /* JADX WARNING: type inference failed for: r2v1, types: [androidx.lifecycle.F, androidx.lifecycle.C] */
    /* JADX WARNING: type inference failed for: r2v2, types: [androidx.lifecycle.F, androidx.lifecycle.C] */
    public e(APIServices aPIServices, b bVar, f fVar, h hVar) {
        k.f(aPIServices, "apiServices");
        k.f(bVar, "localdb");
        k.f(fVar, "multipartRequestUtils");
        k.f(hVar, "aktivitasRepository");
        this.f6543a = aPIServices;
        this.f6544b = bVar;
        this.f6545c = fVar;
        this.f6546d = hVar;
    }

    /* JADX WARNING: Removed duplicated region for block: B:14:0x0031  */
    /* JADX WARNING: Removed duplicated region for block: B:8:0x0021  */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final java.lang.Object a(N7.c r5) {
        /*
            r4 = this;
            boolean r0 = r5 instanceof Y5.a
            if (r0 == 0) goto L_0x0013
            r0 = r5
            Y5.a r0 = (Y5.a) r0
            int r1 = r0.f6518f
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L_0x0013
            int r1 = r1 - r2
            r0.f6518f = r1
            goto L_0x0018
        L_0x0013:
            Y5.a r0 = new Y5.a
            r0.<init>(r4, r5)
        L_0x0018:
            java.lang.Object r5 = r0.f6516d
            M7.a r1 = M7.a.f4149a
            int r2 = r0.f6518f
            r3 = 1
            if (r2 == 0) goto L_0x0031
            if (r2 != r3) goto L_0x0029
            com.bumptech.glide.c.p(r5)     // Catch:{ Exception -> 0x0027 }
            goto L_0x0043
        L_0x0027:
            r5 = move-exception
            goto L_0x0046
        L_0x0029:
            java.lang.IllegalStateException r5 = new java.lang.IllegalStateException
            java.lang.String r0 = "call to 'resume' before 'invoke' with coroutine"
            r5.<init>(r0)
            throw r5
        L_0x0031:
            com.bumptech.glide.c.p(r5)
            J5.b r5 = r4.f6544b     // Catch:{ Exception -> 0x0027 }
            r0.f6518f = r3     // Catch:{ Exception -> 0x0027 }
            K5.r r5 = r5.f3169f     // Catch:{ Exception -> 0x0027 }
            K5.h r5 = (K5.h) r5     // Catch:{ Exception -> 0x0027 }
            java.lang.Object r5 = r5.getAllAbsensiManualsus(r0)     // Catch:{ Exception -> 0x0027 }
            if (r5 != r1) goto L_0x0043
            return r1
        L_0x0043:
            java.util.List r5 = (java.util.List) r5     // Catch:{ Exception -> 0x0027 }
            goto L_0x004a
        L_0x0046:
            r5.printStackTrace()
            r5 = 0
        L_0x004a:
            return r5
        */
        throw new UnsupportedOperationException("Method not decompiled: Y5.e.a(N7.c):java.lang.Object");
    }

    /* JADX WARNING: type inference failed for: r6v3, types: [androidx.lifecycle.F, androidx.lifecycle.C] */
    /* JADX WARNING: Removed duplicated region for block: B:15:0x0035  */
    /* JADX WARNING: Removed duplicated region for block: B:8:0x0021  */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final java.lang.Object b(L5.i r5, N7.c r6) {
        /*
            r4 = this;
            boolean r0 = r6 instanceof Y5.b
            if (r0 == 0) goto L_0x0013
            r0 = r6
            Y5.b r0 = (Y5.b) r0
            int r1 = r0.f6523h
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L_0x0013
            int r1 = r1 - r2
            r0.f6523h = r1
            goto L_0x0018
        L_0x0013:
            Y5.b r0 = new Y5.b
            r0.<init>(r4, r6)
        L_0x0018:
            java.lang.Object r6 = r0.f6521f
            M7.a r1 = M7.a.f4149a
            int r2 = r0.f6523h
            r3 = 1
            if (r2 == 0) goto L_0x0035
            if (r2 != r3) goto L_0x002d
            androidx.lifecycle.F r5 = r0.f6520e
            androidx.lifecycle.F r0 = r0.f6519d
            com.bumptech.glide.c.p(r6)     // Catch:{ Exception -> 0x002b }
            goto L_0x0053
        L_0x002b:
            r5 = move-exception
            goto L_0x005b
        L_0x002d:
            java.lang.IllegalStateException r5 = new java.lang.IllegalStateException
            java.lang.String r6 = "call to 'resume' before 'invoke' with coroutine"
            r5.<init>(r6)
            throw r5
        L_0x0035:
            com.bumptech.glide.c.p(r6)
            androidx.lifecycle.F r6 = new androidx.lifecycle.F
            r6.<init>()
            J5.b r2 = r4.f6544b     // Catch:{ Exception -> 0x0059 }
            r0.f6519d = r6     // Catch:{ Exception -> 0x0059 }
            r0.f6520e = r6     // Catch:{ Exception -> 0x0059 }
            r0.f6523h = r3     // Catch:{ Exception -> 0x0059 }
            K5.r r2 = r2.f3169f     // Catch:{ Exception -> 0x0059 }
            K5.h r2 = (K5.h) r2     // Catch:{ Exception -> 0x0059 }
            java.lang.Object r5 = r2.insert((L5.i) r5, (L7.d) r0)     // Catch:{ Exception -> 0x0059 }
            if (r5 != r1) goto L_0x0050
            return r1
        L_0x0050:
            r0 = r6
            r6 = r5
            r5 = r0
        L_0x0053:
            r5.h(r6)     // Catch:{ Exception -> 0x002b }
            goto L_0x005e
        L_0x0057:
            r0 = r6
            goto L_0x005b
        L_0x0059:
            r5 = move-exception
            goto L_0x0057
        L_0x005b:
            r5.printStackTrace()
        L_0x005e:
            Y5.g r5 = new Y5.g
            r5.<init>(r0)
            return r5
        */
        throw new UnsupportedOperationException("Method not decompiled: Y5.e.b(L5.i, N7.c):java.lang.Object");
    }

    /* JADX WARNING: type inference failed for: r13v0, types: [androidx.lifecycle.F, androidx.lifecycle.C] */
    /* JADX WARNING: type inference failed for: r11v0, types: [androidx.lifecycle.F, androidx.lifecycle.C] */
    /* JADX WARNING: type inference failed for: r10v0, types: [androidx.lifecycle.F, androidx.lifecycle.C] */
    /* JADX WARNING: type inference failed for: r15v0, types: [androidx.lifecycle.F, androidx.lifecycle.C] */
    /* JADX WARNING: type inference failed for: r12v0, types: [kotlin.jvm.internal.r, java.lang.Object] */
    /* JADX WARNING: type inference failed for: r14v0, types: [kotlin.jvm.internal.r, java.lang.Object] */
    /* JADX WARNING: Removed duplicated region for block: B:14:0x003f  */
    /* JADX WARNING: Removed duplicated region for block: B:20:0x0099 A[RETURN] */
    /* JADX WARNING: Removed duplicated region for block: B:8:0x0026  */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final java.lang.Object c(int r18, int r19, N7.c r20) {
        /*
            r17 = this;
            r0 = r17
            r1 = r20
            boolean r2 = r1 instanceof Y5.c
            if (r2 == 0) goto L_0x0017
            r2 = r1
            Y5.c r2 = (Y5.c) r2
            int r3 = r2.f6528h
            r4 = -2147483648(0xffffffff80000000, float:-0.0)
            r5 = r3 & r4
            if (r5 == 0) goto L_0x0017
            int r3 = r3 - r4
            r2.f6528h = r3
            goto L_0x001c
        L_0x0017:
            Y5.c r2 = new Y5.c
            r2.<init>(r0, r1)
        L_0x001c:
            java.lang.Object r1 = r2.f6526f
            M7.a r3 = M7.a.f4149a
            int r4 = r2.f6528h
            r5 = 2
            r6 = 1
            if (r4 == 0) goto L_0x003f
            if (r4 == r6) goto L_0x0036
            if (r4 != r5) goto L_0x002e
            com.bumptech.glide.c.p(r1)
            goto L_0x009a
        L_0x002e:
            java.lang.IllegalStateException r1 = new java.lang.IllegalStateException
            java.lang.String r2 = "call to 'resume' before 'invoke' with coroutine"
            r1.<init>(r2)
            throw r1
        L_0x0036:
            int r4 = r2.f6525e
            Y5.e r6 = r2.f6524d
            com.bumptech.glide.c.p(r1)
            r8 = r4
            goto L_0x005c
        L_0x003f:
            com.bumptech.glide.c.p(r1)
            r2.f6524d = r0
            r1 = r19
            r2.f6525e = r1
            r2.f6528h = r6
            J5.b r4 = r0.f6544b
            K5.a r4 = r4.f3164a
            io.sentry.internal.debugmeta.c r4 = (io.sentry.internal.debugmeta.c) r4
            r6 = r18
            java.lang.Object r4 = r4.getAllAktivitasOfPresensi(r6, r2)
            if (r4 != r3) goto L_0x0059
            return r3
        L_0x0059:
            r6 = r0
            r8 = r1
            r1 = r4
        L_0x005c:
            r7 = r1
            java.util.List r7 = (java.util.List) r7
            Q5.h r9 = r6.f6546d
            r1 = 0
            r2.f6524d = r1
            r2.f6528h = r5
            r9.getClass()
            androidx.lifecycle.F r13 = new androidx.lifecycle.F
            r13.<init>()
            androidx.lifecycle.F r11 = new androidx.lifecycle.F
            r11.<init>()
            androidx.lifecycle.F r10 = new androidx.lifecycle.F
            r10.<init>()
            androidx.lifecycle.F r15 = new androidx.lifecycle.F
            r15.<init>()
            kotlin.jvm.internal.r r12 = new kotlin.jvm.internal.r
            r12.<init>()
            kotlin.jvm.internal.r r14 = new kotlin.jvm.internal.r
            r14.<init>()
            m8.e r1 = f8.F.f16199a
            g8.d r1 = k8.o.f20302a
            Q5.g r4 = new Q5.g
            r16 = 0
            r6 = r4
            r6.<init>(r7, r8, r9, r10, r11, r12, r13, r14, r15, r16)
            java.lang.Object r1 = f8.C0966w.z(r1, r4, r2)
            if (r1 != r3) goto L_0x009a
            return r3
        L_0x009a:
            H7.r r1 = H7.r.f2055a
            return r1
        */
        throw new UnsupportedOperationException("Method not decompiled: Y5.e.c(int, int, N7.c):java.lang.Object");
    }

    /* JADX WARNING: type inference failed for: r8v0, types: [androidx.lifecycle.F, androidx.lifecycle.C] */
    /* JADX WARNING: type inference failed for: r6v0, types: [androidx.lifecycle.F, androidx.lifecycle.C] */
    /* JADX WARNING: type inference failed for: r5v0, types: [androidx.lifecycle.F, androidx.lifecycle.C] */
    /* JADX WARNING: type inference failed for: r10v0, types: [androidx.lifecycle.F, androidx.lifecycle.C] */
    /* JADX WARNING: type inference failed for: r7v0, types: [kotlin.jvm.internal.r, java.lang.Object] */
    /* JADX WARNING: type inference failed for: r9v0, types: [kotlin.jvm.internal.r, java.lang.Object] */
    public final Object d(String str, List list, j jVar) {
        HashMap hashMap = new HashMap();
        ? c9 = new C();
        ? c10 = new C();
        ? c11 = new C();
        ? c12 = new C();
        ? obj = new Object();
        ? obj2 = new Object();
        m8.e eVar = f8.F.f16199a;
        return C0966w.z(o.f20302a, new d(list, this, hashMap, str, c11, c10, obj, c9, obj2, c12, (d) null), jVar);
    }
}
