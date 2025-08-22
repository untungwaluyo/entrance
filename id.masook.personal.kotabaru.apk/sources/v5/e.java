package V5;

import H7.r;
import L7.d;
import N7.j;
import R8.P;
import V7.p;
import androidx.lifecycle.F;
import f8.C0964u;

public final class e extends j implements p {

    /* renamed from: e  reason: collision with root package name */
    public P f6116e;

    /* renamed from: f  reason: collision with root package name */
    public int f6117f;

    /* renamed from: g  reason: collision with root package name */
    public final /* synthetic */ h f6118g;

    /* renamed from: h  reason: collision with root package name */
    public final /* synthetic */ int f6119h;

    /* renamed from: i  reason: collision with root package name */
    public final /* synthetic */ F f6120i;

    /* JADX INFO: super call moved to the top of the method (can break code semantics) */
    public e(h hVar, int i6, F f9, d dVar) {
        super(2, dVar);
        this.f6118g = hVar;
        this.f6119h = i6;
        this.f6120i = f9;
    }

    public final d d(d dVar, Object obj) {
        return new e(this.f6118g, this.f6119h, this.f6120i, dVar);
    }

    /* JADX WARNING: Removed duplicated region for block: B:34:0x0071 A[Catch:{ Exception -> 0x0018 }] */
    /* JADX WARNING: Removed duplicated region for block: B:35:0x0076 A[Catch:{ Exception -> 0x0018 }] */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final java.lang.Object g(java.lang.Object r8) {
        /*
            r7 = this;
            java.lang.String r0 = "message"
            M7.a r1 = M7.a.f4149a
            int r2 = r7.f6117f
            androidx.lifecycle.F r3 = r7.f6120i
            r4 = 2
            r5 = 1
            V5.h r6 = r7.f6118g
            if (r2 == 0) goto L_0x0027
            if (r2 == r5) goto L_0x0023
            if (r2 != r4) goto L_0x001b
            R8.P r0 = r7.f6116e
            com.bumptech.glide.c.p(r8)     // Catch:{ Exception -> 0x0018 }
            goto L_0x0064
        L_0x0018:
            r8 = move-exception
            goto L_0x00aa
        L_0x001b:
            java.lang.IllegalStateException r8 = new java.lang.IllegalStateException
            java.lang.String r0 = "call to 'resume' before 'invoke' with coroutine"
            r8.<init>(r0)
            throw r8
        L_0x0023:
            com.bumptech.glide.c.p(r8)     // Catch:{ Exception -> 0x0018 }
            goto L_0x003e
        L_0x0027:
            com.bumptech.glide.c.p(r8)
            androidx.lifecycle.F r8 = r6.f6132d     // Catch:{ Exception -> 0x0018 }
            java.lang.Boolean r2 = java.lang.Boolean.TRUE     // Catch:{ Exception -> 0x0018 }
            r8.h(r2)     // Catch:{ Exception -> 0x0018 }
            id.masook.masookpersonal.data.remote.api.APIServices r8 = r6.f6130b     // Catch:{ Exception -> 0x0018 }
            int r2 = r7.f6119h     // Catch:{ Exception -> 0x0018 }
            r7.f6117f = r5     // Catch:{ Exception -> 0x0018 }
            java.lang.Object r8 = r8.n(r2, r7)     // Catch:{ Exception -> 0x0018 }
            if (r8 != r1) goto L_0x003e
            return r1
        L_0x003e:
            R8.P r8 = (R8.P) r8     // Catch:{ Exception -> 0x0018 }
            q8.L r2 = r8.f5164a     // Catch:{ Exception -> 0x0018 }
            boolean r2 = r2.f22492p     // Catch:{ Exception -> 0x0018 }
            if (r2 == 0) goto L_0x0082
            java.lang.Object r0 = r8.f5165b     // Catch:{ Exception -> 0x0018 }
            id.masook.masookpersonal.data.remote.responses.RiwayatPresensiResponse r0 = (id.masook.masookpersonal.data.remote.responses.RiwayatPresensiResponse) r0     // Catch:{ Exception -> 0x0018 }
            if (r0 == 0) goto L_0x0065
            id.masook.masookpersonal.data.remote.responses.DataPage r0 = r0.getData()     // Catch:{ Exception -> 0x0018 }
            if (r0 == 0) goto L_0x0065
            java.util.ArrayList r0 = r0.getHistoryPresensis()     // Catch:{ Exception -> 0x0018 }
            if (r0 == 0) goto L_0x0065
            r7.f6116e = r8     // Catch:{ Exception -> 0x0018 }
            r7.f6117f = r4     // Catch:{ Exception -> 0x0018 }
            java.lang.Object r0 = V5.h.a(r6, r0, r7)     // Catch:{ Exception -> 0x0018 }
            if (r0 != r1) goto L_0x0063
            return r1
        L_0x0063:
            r0 = r8
        L_0x0064:
            r8 = r0
        L_0x0065:
            java.lang.Object r8 = r8.f5165b     // Catch:{ Exception -> 0x0018 }
            id.masook.masookpersonal.data.remote.responses.RiwayatPresensiResponse r8 = (id.masook.masookpersonal.data.remote.responses.RiwayatPresensiResponse) r8     // Catch:{ Exception -> 0x0018 }
            if (r8 == 0) goto L_0x0076
            id.masook.masookpersonal.data.remote.responses.DataPage r8 = r8.getData()     // Catch:{ Exception -> 0x0018 }
            if (r8 == 0) goto L_0x0076
            java.util.ArrayList r8 = r8.getHistoryPresensis()     // Catch:{ Exception -> 0x0018 }
            goto L_0x0077
        L_0x0076:
            r8 = 0
        L_0x0077:
            r3.h(r8)     // Catch:{ Exception -> 0x0018 }
            androidx.lifecycle.F r8 = r6.f6132d     // Catch:{ Exception -> 0x0018 }
            java.lang.Boolean r0 = java.lang.Boolean.FALSE     // Catch:{ Exception -> 0x0018 }
            r8.h(r0)     // Catch:{ Exception -> 0x0018 }
            goto L_0x00bb
        L_0x0082:
            androidx.lifecycle.F r1 = r6.f6132d     // Catch:{ Exception -> 0x0018 }
            java.lang.Boolean r2 = java.lang.Boolean.FALSE     // Catch:{ Exception -> 0x0018 }
            r1.h(r2)     // Catch:{ Exception -> 0x0018 }
            org.json.JSONObject r1 = new org.json.JSONObject     // Catch:{ Exception -> 0x0018 }
            q8.P r8 = r8.f5166c     // Catch:{ Exception -> 0x0018 }
            kotlin.jvm.internal.k.c(r8)     // Catch:{ Exception -> 0x0018 }
            java.lang.String r8 = r8.string()     // Catch:{ Exception -> 0x0018 }
            r1.<init>(r8)     // Catch:{ Exception -> 0x0018 }
            boolean r8 = r1.has(r0)     // Catch:{ Exception -> 0x0018 }
            if (r8 == 0) goto L_0x00a2
            java.lang.String r8 = r1.getString(r0)     // Catch:{ Exception -> 0x0018 }
            goto L_0x00a4
        L_0x00a2:
            java.lang.String r8 = "Terjadi kesalahan pada sistem, harap coba beberapa saat lagi"
        L_0x00a4:
            androidx.lifecycle.F r0 = r6.f6133e     // Catch:{ Exception -> 0x0018 }
            r0.h(r8)     // Catch:{ Exception -> 0x0018 }
            goto L_0x00bb
        L_0x00aa:
            androidx.lifecycle.F r0 = r6.f6132d
            java.lang.Boolean r1 = java.lang.Boolean.FALSE
            r0.h(r1)
            androidx.lifecycle.F r0 = r6.f6133e
            java.lang.String r1 = "Jaringan internet Anda terputus, sehingga gagal menghubungi server"
            r0.h(r1)
            r8.printStackTrace()
        L_0x00bb:
            V5.j r8 = new V5.j
            androidx.lifecycle.F r0 = r6.f6133e
            androidx.lifecycle.F r1 = r6.f6132d
            r8.<init>(r3, r0, r1)
            return r8
        */
        throw new UnsupportedOperationException("Method not decompiled: V5.e.g(java.lang.Object):java.lang.Object");
    }

    public final Object invoke(Object obj, Object obj2) {
        return ((e) d((d) obj2, (C0964u) obj)).g(r.f2055a);
    }
}
