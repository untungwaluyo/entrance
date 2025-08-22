package f6;

import androidx.lifecycle.C;
import androidx.lifecycle.F;
import id.masook.masookpersonal.data.remote.api.APIServices;
import kotlin.jvm.internal.k;

/* renamed from: f6.b  reason: case insensitive filesystem */
public final class C0942b {

    /* renamed from: a  reason: collision with root package name */
    public final APIServices f16181a;

    /* renamed from: b  reason: collision with root package name */
    public final F f16182b = new C();

    /* JADX WARNING: type inference failed for: r2v2, types: [androidx.lifecycle.F, androidx.lifecycle.C] */
    public C0942b(APIServices aPIServices) {
        k.f(aPIServices, "apiServices");
        this.f16181a = aPIServices;
        new C();
    }

    /* JADX WARNING: type inference failed for: r10v11, types: [androidx.lifecycle.F, androidx.lifecycle.C] */
    /* JADX WARNING: Removed duplicated region for block: B:15:0x0038  */
    /* JADX WARNING: Removed duplicated region for block: B:25:0x005d A[SYNTHETIC, Splitter:B:25:0x005d] */
    /* JADX WARNING: Removed duplicated region for block: B:29:0x007d A[Catch:{ Exception -> 0x002d }] */
    /* JADX WARNING: Removed duplicated region for block: B:8:0x0023  */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final java.lang.Object a(int r8, q8.C1660z r9, N7.c r10) {
        /*
            r7 = this;
            r0 = 1
            java.lang.String r1 = "message"
            boolean r2 = r10 instanceof f6.C0941a
            if (r2 == 0) goto L_0x0016
            r2 = r10
            f6.a r2 = (f6.C0941a) r2
            int r3 = r2.f16180h
            r4 = -2147483648(0xffffffff80000000, float:-0.0)
            r5 = r3 & r4
            if (r5 == 0) goto L_0x0016
            int r3 = r3 - r4
            r2.f16180h = r3
            goto L_0x001b
        L_0x0016:
            f6.a r2 = new f6.a
            r2.<init>(r7, r10)
        L_0x001b:
            java.lang.Object r10 = r2.f16178f
            M7.a r3 = M7.a.f4149a
            int r4 = r2.f16180h
            if (r4 == 0) goto L_0x0038
            if (r4 != r0) goto L_0x0030
            androidx.lifecycle.F r8 = r2.f16177e
            f6.b r9 = r2.f16176d
            com.bumptech.glide.c.p(r10)     // Catch:{ Exception -> 0x002d }
            goto L_0x0053
        L_0x002d:
            r9 = move-exception
            goto L_0x00bc
        L_0x0030:
            java.lang.IllegalStateException r8 = new java.lang.IllegalStateException
            java.lang.String r9 = "call to 'resume' before 'invoke' with coroutine"
            r8.<init>(r9)
            throw r8
        L_0x0038:
            com.bumptech.glide.c.p(r10)
            androidx.lifecycle.F r10 = new androidx.lifecycle.F
            r10.<init>()
            id.masook.masookpersonal.data.remote.api.APIServices r4 = r7.f16181a     // Catch:{ Exception -> 0x00ba }
            r2.f16176d = r7     // Catch:{ Exception -> 0x00ba }
            r2.f16177e = r10     // Catch:{ Exception -> 0x00ba }
            r2.f16180h = r0     // Catch:{ Exception -> 0x00ba }
            java.lang.Object r8 = r4.f(r8, r9, r2)     // Catch:{ Exception -> 0x00ba }
            if (r8 != r3) goto L_0x004f
            return r3
        L_0x004f:
            r9 = r7
            r6 = r10
            r10 = r8
            r8 = r6
        L_0x0053:
            R8.P r10 = (R8.P) r10     // Catch:{ Exception -> 0x002d }
            q8.L r2 = r10.f5164a     // Catch:{ Exception -> 0x002d }
            boolean r2 = r2.f22492p     // Catch:{ Exception -> 0x002d }
            java.lang.Object r3 = r10.f5165b
            if (r2 == 0) goto L_0x007d
            kotlin.jvm.internal.k.c(r3)     // Catch:{ Exception -> 0x002d }
            r9 = r3
            id.masook.masookpersonal.data.remote.responses.DefaultAPIResponse r9 = (id.masook.masookpersonal.data.remote.responses.DefaultAPIResponse) r9     // Catch:{ Exception -> 0x002d }
            java.lang.Boolean r9 = r9.getStatus()     // Catch:{ Exception -> 0x002d }
            kotlin.jvm.internal.k.c(r9)     // Catch:{ Exception -> 0x002d }
            boolean r9 = r9.booleanValue()     // Catch:{ Exception -> 0x002d }
            if (r9 == 0) goto L_0x00ac
            id.masook.masookpersonal.data.remote.responses.DefaultAPIResponse r3 = (id.masook.masookpersonal.data.remote.responses.DefaultAPIResponse) r3     // Catch:{ Exception -> 0x002d }
            java.lang.Boolean r9 = r3.getStatus()     // Catch:{ Exception -> 0x002d }
            kotlin.jvm.internal.k.c(r9)     // Catch:{ Exception -> 0x002d }
            r8.h(r9)     // Catch:{ Exception -> 0x002d }
            goto L_0x00ac
        L_0x007d:
            org.json.JSONObject r2 = new org.json.JSONObject     // Catch:{ Exception -> 0x002d }
            q8.P r10 = r10.f5166c     // Catch:{ Exception -> 0x002d }
            kotlin.jvm.internal.k.c(r10)     // Catch:{ Exception -> 0x002d }
            java.lang.String r10 = r10.toString()     // Catch:{ Exception -> 0x002d }
            r2.<init>(r10)     // Catch:{ Exception -> 0x002d }
            boolean r10 = r2.has(r1)     // Catch:{ Exception -> 0x002d }
            if (r10 == 0) goto L_0x0096
            java.lang.String r10 = r2.getString(r1)     // Catch:{ Exception -> 0x002d }
            goto L_0x0098
        L_0x0096:
            java.lang.String r10 = "Terjadi kesalahan pada sistem, harap coba beberapa saat lagi"
        L_0x0098:
            androidx.lifecycle.F r9 = r9.f16182b     // Catch:{ Exception -> 0x002d }
            r9.h(r10)     // Catch:{ Exception -> 0x002d }
            kotlin.jvm.internal.k.c(r3)     // Catch:{ Exception -> 0x002d }
            id.masook.masookpersonal.data.remote.responses.DefaultAPIResponse r3 = (id.masook.masookpersonal.data.remote.responses.DefaultAPIResponse) r3     // Catch:{ Exception -> 0x002d }
            java.lang.Boolean r9 = r3.getStatus()     // Catch:{ Exception -> 0x002d }
            kotlin.jvm.internal.k.c(r9)     // Catch:{ Exception -> 0x002d }
            r8.h(r9)     // Catch:{ Exception -> 0x002d }
        L_0x00ac:
            y1.e r9 = U8.a.f5785a     // Catch:{ Exception -> 0x002d }
            java.lang.Object[] r10 = new java.lang.Object[r0]     // Catch:{ Exception -> 0x002d }
            r0 = 0
            r10[r0] = r8     // Catch:{ Exception -> 0x002d }
            r9.getClass()     // Catch:{ Exception -> 0x002d }
            y1.C1868e.g(r10)     // Catch:{ Exception -> 0x002d }
            goto L_0x00c4
        L_0x00ba:
            r9 = move-exception
            r8 = r10
        L_0x00bc:
            r9.printStackTrace()
            java.lang.Boolean r9 = java.lang.Boolean.FALSE
            r8.h(r9)
        L_0x00c4:
            return r8
        */
        throw new UnsupportedOperationException("Method not decompiled: f6.C0942b.a(int, q8.z, N7.c):java.lang.Object");
    }
}
