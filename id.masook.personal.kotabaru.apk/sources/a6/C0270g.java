package a6;

import M5.b;
import androidx.lifecycle.C;
import androidx.lifecycle.F;
import id.masook.masookpersonal.data.remote.api.APIServices;
import kotlin.jvm.internal.k;

/* renamed from: a6.g  reason: case insensitive filesystem */
public final class C0270g {

    /* renamed from: a  reason: collision with root package name */
    public final b f6741a;

    /* renamed from: b  reason: collision with root package name */
    public final APIServices f6742b;

    /* renamed from: c  reason: collision with root package name */
    public final J5.b f6743c;

    /* renamed from: d  reason: collision with root package name */
    public final F f6744d = new C();

    /* renamed from: e  reason: collision with root package name */
    public final F f6745e = new C();

    /* renamed from: f  reason: collision with root package name */
    public final F f6746f = new C();

    /* renamed from: g  reason: collision with root package name */
    public final F f6747g = new C();

    /* JADX WARNING: type inference failed for: r2v1, types: [androidx.lifecycle.F, androidx.lifecycle.C] */
    /* JADX WARNING: type inference failed for: r2v2, types: [androidx.lifecycle.F, androidx.lifecycle.C] */
    /* JADX WARNING: type inference failed for: r2v3, types: [androidx.lifecycle.F, androidx.lifecycle.C] */
    /* JADX WARNING: type inference failed for: r2v4, types: [androidx.lifecycle.F, androidx.lifecycle.C] */
    public C0270g(J5.b bVar, b bVar2, APIServices aPIServices) {
        k.f(bVar2, "sessionManager");
        k.f(aPIServices, "apiServices");
        k.f(bVar, "db");
        this.f6741a = bVar2;
        this.f6742b = aPIServices;
        this.f6743c = bVar;
    }

    /* JADX WARNING: Removed duplicated region for block: B:14:0x0031  */
    /* JADX WARNING: Removed duplicated region for block: B:8:0x0021  */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final java.lang.Object a(int r5, N7.c r6) {
        /*
            r4 = this;
            boolean r0 = r6 instanceof a6.C0266c
            if (r0 == 0) goto L_0x0013
            r0 = r6
            a6.c r0 = (a6.C0266c) r0
            int r1 = r0.f6730f
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L_0x0013
            int r1 = r1 - r2
            r0.f6730f = r1
            goto L_0x0018
        L_0x0013:
            a6.c r0 = new a6.c
            r0.<init>(r4, r6)
        L_0x0018:
            java.lang.Object r6 = r0.f6728d
            M7.a r1 = M7.a.f4149a
            int r2 = r0.f6730f
            r3 = 1
            if (r2 == 0) goto L_0x0031
            if (r2 != r3) goto L_0x0029
            com.bumptech.glide.c.p(r6)     // Catch:{ Exception -> 0x0027 }
            goto L_0x003f
        L_0x0027:
            r5 = move-exception
            goto L_0x0042
        L_0x0029:
            java.lang.IllegalStateException r5 = new java.lang.IllegalStateException
            java.lang.String r6 = "call to 'resume' before 'invoke' with coroutine"
            r5.<init>(r6)
            throw r5
        L_0x0031:
            com.bumptech.glide.c.p(r6)
            J5.b r6 = r4.f6743c     // Catch:{ Exception -> 0x0027 }
            r0.f6730f = r3     // Catch:{ Exception -> 0x0027 }
            java.lang.Object r6 = r6.a(r5, r0)     // Catch:{ Exception -> 0x0027 }
            if (r6 != r1) goto L_0x003f
            return r1
        L_0x003f:
            L5.f r6 = (L5.f) r6     // Catch:{ Exception -> 0x0027 }
            goto L_0x0046
        L_0x0042:
            r5.printStackTrace()
            r6 = 0
        L_0x0046:
            return r6
        */
        throw new UnsupportedOperationException("Method not decompiled: a6.C0270g.a(int, N7.c):java.lang.Object");
    }

    /* JADX WARNING: Removed duplicated region for block: B:14:0x0031  */
    /* JADX WARNING: Removed duplicated region for block: B:8:0x0021  */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final java.lang.Object b(N7.c r5) {
        /*
            r4 = this;
            boolean r0 = r5 instanceof a6.C0267d
            if (r0 == 0) goto L_0x0013
            r0 = r5
            a6.d r0 = (a6.C0267d) r0
            int r1 = r0.f6733f
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L_0x0013
            int r1 = r1 - r2
            r0.f6733f = r1
            goto L_0x0018
        L_0x0013:
            a6.d r0 = new a6.d
            r0.<init>(r4, r5)
        L_0x0018:
            java.lang.Object r5 = r0.f6731d
            M7.a r1 = M7.a.f4149a
            int r2 = r0.f6733f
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
            J5.b r5 = r4.f6743c     // Catch:{ Exception -> 0x0027 }
            r0.f6733f = r3     // Catch:{ Exception -> 0x0027 }
            K5.i r5 = r5.f3166c     // Catch:{ Exception -> 0x0027 }
            I4.w r5 = (I4.w) r5     // Catch:{ Exception -> 0x0027 }
            java.lang.Object r5 = r5.getJadwalReguler(r0)     // Catch:{ Exception -> 0x0027 }
            if (r5 != r1) goto L_0x0043
            return r1
        L_0x0043:
            L5.f r5 = (L5.f) r5     // Catch:{ Exception -> 0x0027 }
            goto L_0x004a
        L_0x0046:
            r5.printStackTrace()
            r5 = 0
        L_0x004a:
            return r5
        */
        throw new UnsupportedOperationException("Method not decompiled: a6.C0270g.b(N7.c):java.lang.Object");
    }
}
