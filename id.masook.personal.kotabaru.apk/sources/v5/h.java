package V5;

import M5.b;
import androidx.lifecycle.C;
import androidx.lifecycle.F;
import id.masook.masookpersonal.data.remote.api.APIServices;
import kotlin.jvm.internal.k;

public final class h {

    /* renamed from: a  reason: collision with root package name */
    public final b f6129a;

    /* renamed from: b  reason: collision with root package name */
    public final APIServices f6130b;

    /* renamed from: c  reason: collision with root package name */
    public final J5.b f6131c;

    /* renamed from: d  reason: collision with root package name */
    public final F f6132d = new C();

    /* renamed from: e  reason: collision with root package name */
    public final F f6133e = new C();

    /* renamed from: f  reason: collision with root package name */
    public final F f6134f = new C();

    /* JADX WARNING: type inference failed for: r2v1, types: [androidx.lifecycle.F, androidx.lifecycle.C] */
    /* JADX WARNING: type inference failed for: r2v2, types: [androidx.lifecycle.F, androidx.lifecycle.C] */
    /* JADX WARNING: type inference failed for: r2v3, types: [androidx.lifecycle.F, androidx.lifecycle.C] */
    public h(J5.b bVar, b bVar2, APIServices aPIServices) {
        k.f(bVar2, "sessionManager");
        k.f(aPIServices, "apiServices");
        k.f(bVar, "localdb");
        this.f6129a = bVar2;
        this.f6130b = aPIServices;
        this.f6131c = bVar;
    }

    /* JADX WARNING: Removed duplicated region for block: B:16:0x0054  */
    /* JADX WARNING: Removed duplicated region for block: B:34:0x00f8  */
    /* JADX WARNING: Removed duplicated region for block: B:37:0x010e  */
    /* JADX WARNING: Removed duplicated region for block: B:45:? A[RETURN, SYNTHETIC] */
    /* JADX WARNING: Removed duplicated region for block: B:46:? A[RETURN, SYNTHETIC] */
    /* JADX WARNING: Removed duplicated region for block: B:8:0x002d  */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public static final java.lang.Object a(V5.h r23, java.util.ArrayList r24, N7.c r25) {
        /*
            r0 = r23
            r1 = r25
            r23.getClass()
            boolean r2 = r1 instanceof V5.g
            if (r2 == 0) goto L_0x001a
            r2 = r1
            V5.g r2 = (V5.g) r2
            int r3 = r2.f6128h
            r4 = -2147483648(0xffffffff80000000, float:-0.0)
            r5 = r3 & r4
            if (r5 == 0) goto L_0x001a
            int r3 = r3 - r4
            r2.f6128h = r3
            goto L_0x001f
        L_0x001a:
            V5.g r2 = new V5.g
            r2.<init>(r0, r1)
        L_0x001f:
            java.lang.Object r1 = r2.f6126f
            M7.a r3 = M7.a.f4149a
            int r4 = r2.f6128h
            H7.r r5 = H7.r.f2055a
            r6 = 3
            r7 = 2
            r8 = 1
            r9 = 0
            if (r4 == 0) goto L_0x0054
            if (r4 == r8) goto L_0x0049
            if (r4 == r7) goto L_0x0040
            if (r4 != r6) goto L_0x0038
            com.bumptech.glide.c.p(r1)
            goto L_0x0112
        L_0x0038:
            java.lang.IllegalStateException r0 = new java.lang.IllegalStateException
            java.lang.String r1 = "call to 'resume' before 'invoke' with coroutine"
            r0.<init>(r1)
            throw r0
        L_0x0040:
            java.util.ArrayList r0 = r2.f6125e
            V5.h r4 = r2.f6124d
            com.bumptech.glide.c.p(r1)
            goto L_0x00fa
        L_0x0049:
            java.util.ArrayList r0 = r2.f6125e
            V5.h r4 = r2.f6124d
            com.bumptech.glide.c.p(r1)
            r1 = r0
            r0 = r4
            goto L_0x00e9
        L_0x0054:
            com.bumptech.glide.c.p(r1)
            java.util.ArrayList r1 = new java.util.ArrayList
            r1.<init>()
            java.util.Iterator r4 = r24.iterator()
        L_0x0060:
            boolean r10 = r4.hasNext()
            if (r10 == 0) goto L_0x00d2
            java.lang.Object r10 = r4.next()
            id.masook.masookpersonal.data.remote.models.HistoryPresensi r10 = (id.masook.masookpersonal.data.remote.models.HistoryPresensi) r10
            L5.d r15 = new L5.d
            java.lang.Integer r11 = r10.getPresensiId()
            if (r11 == 0) goto L_0x0080
            int r11 = r11.intValue()
            long r11 = (long) r11
            java.lang.Long r13 = new java.lang.Long
            r13.<init>(r11)
            r12 = r13
            goto L_0x0081
        L_0x0080:
            r12 = r9
        L_0x0081:
            java.lang.Integer r11 = r10.getPresensiId()
            if (r11 == 0) goto L_0x0093
            int r11 = r11.intValue()
            long r13 = (long) r11
            java.lang.Long r11 = new java.lang.Long
            r11.<init>(r13)
            r13 = r11
            goto L_0x0094
        L_0x0093:
            r13 = r9
        L_0x0094:
            java.lang.String r14 = r10.getWaktuScan()
            java.lang.String r16 = r10.getKode()
            java.lang.String r17 = r10.getLabel()
            java.lang.String r18 = r10.getLatitude()
            java.lang.String r19 = r10.getLongitude()
            java.lang.String r20 = r10.getNamaPerangkat()
            java.lang.String r21 = r10.getNamaLokasi()
            java.lang.String r22 = r10.getAlamat()
            java.lang.Integer r10 = r10.isManual()
            r11 = r15
            r6 = r15
            r15 = r16
            r16 = r17
            r17 = r18
            r18 = r19
            r19 = r20
            r20 = r21
            r21 = r22
            r22 = r10
            r11.<init>(r12, r13, r14, r15, r16, r17, r18, r19, r20, r21, r22)
            r1.add(r6)
            r6 = 3
            goto L_0x0060
        L_0x00d2:
            r2.f6124d = r0
            r2.f6125e = r1
            r2.f6128h = r8
            J5.b r4 = r0.f6131c
            K5.g r4 = r4.f3165b
            K5.h r4 = (K5.h) r4
            java.lang.Object r4 = r4.deleteAllPresensi(r2)
            if (r4 != r3) goto L_0x00e5
            goto L_0x00e6
        L_0x00e5:
            r4 = r5
        L_0x00e6:
            if (r4 != r3) goto L_0x00e9
            goto L_0x0113
        L_0x00e9:
            r2.f6124d = r0
            r2.f6125e = r1
            r2.f6128h = r7
            r6 = 1000(0x3e8, double:4.94E-321)
            java.lang.Object r4 = f8.C0966w.g(r6, r2)
            if (r4 != r3) goto L_0x00f8
            goto L_0x0113
        L_0x00f8:
            r4 = r0
            r0 = r1
        L_0x00fa:
            J5.b r1 = r4.f6131c
            r2.f6124d = r9
            r2.f6125e = r9
            r4 = 3
            r2.f6128h = r4
            K5.g r1 = r1.f3165b
            K5.h r1 = (K5.h) r1
            java.lang.Object r0 = r1.insert((java.util.ArrayList) r0, (L7.d) r2)
            if (r0 != r3) goto L_0x010e
            goto L_0x010f
        L_0x010e:
            r0 = r5
        L_0x010f:
            if (r0 != r3) goto L_0x0112
            goto L_0x0113
        L_0x0112:
            r3 = r5
        L_0x0113:
            return r3
        */
        throw new UnsupportedOperationException("Method not decompiled: V5.h.a(V5.h, java.util.ArrayList, N7.c):java.lang.Object");
    }

    /* JADX WARNING: Removed duplicated region for block: B:12:0x002f  */
    /* JADX WARNING: Removed duplicated region for block: B:8:0x0021  */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final java.lang.Object b(java.lang.String r5, java.lang.String r6, java.lang.String r7, N7.c r8) {
        /*
            r4 = this;
            boolean r0 = r8 instanceof V5.f
            if (r0 == 0) goto L_0x0013
            r0 = r8
            V5.f r0 = (V5.f) r0
            int r1 = r0.f6123f
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L_0x0013
            int r1 = r1 - r2
            r0.f6123f = r1
            goto L_0x0018
        L_0x0013:
            V5.f r0 = new V5.f
            r0.<init>(r4, r8)
        L_0x0018:
            java.lang.Object r8 = r0.f6121d
            M7.a r1 = M7.a.f4149a
            int r2 = r0.f6123f
            r3 = 1
            if (r2 == 0) goto L_0x002f
            if (r2 != r3) goto L_0x0027
            com.bumptech.glide.c.p(r8)
            goto L_0x0041
        L_0x0027:
            java.lang.IllegalStateException r5 = new java.lang.IllegalStateException
            java.lang.String r6 = "call to 'resume' before 'invoke' with coroutine"
            r5.<init>(r6)
            throw r5
        L_0x002f:
            com.bumptech.glide.c.p(r8)
            r0.f6123f = r3
            J5.b r8 = r4.f6131c
            K5.x r8 = r8.f3172i
            K5.h r8 = (K5.h) r8
            java.lang.Object r8 = r8.getStatPresensi(r5, r6, r7, r0)
            if (r8 != r1) goto L_0x0041
            return r1
        L_0x0041:
            java.util.List r8 = (java.util.List) r8
            boolean r5 = r8.isEmpty()
            r5 = r5 ^ r3
            java.lang.Boolean r5 = java.lang.Boolean.valueOf(r5)
            return r5
        */
        throw new UnsupportedOperationException("Method not decompiled: V5.h.b(java.lang.String, java.lang.String, java.lang.String, N7.c):java.lang.Object");
    }
}
