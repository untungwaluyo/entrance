package W5;

import J5.b;
import androidx.lifecycle.C;
import androidx.lifecycle.F;
import id.masook.masookpersonal.data.remote.api.APIServices;
import kotlin.jvm.internal.k;

public final class l {

    /* renamed from: a  reason: collision with root package name */
    public final APIServices f6232a;

    /* renamed from: b  reason: collision with root package name */
    public final b f6233b;

    /* renamed from: c  reason: collision with root package name */
    public final M5.b f6234c;

    /* renamed from: d  reason: collision with root package name */
    public final F f6235d = new C();

    /* renamed from: e  reason: collision with root package name */
    public final F f6236e = new C();

    /* renamed from: f  reason: collision with root package name */
    public final F f6237f = new C();

    /* renamed from: g  reason: collision with root package name */
    public final F f6238g = new C();

    /* renamed from: h  reason: collision with root package name */
    public final F f6239h = new C();

    /* renamed from: i  reason: collision with root package name */
    public final F f6240i = new C();
    public final F j = new C();

    /* renamed from: k  reason: collision with root package name */
    public final F f6241k = new C();

    /* JADX WARNING: type inference failed for: r2v1, types: [androidx.lifecycle.F, androidx.lifecycle.C] */
    /* JADX WARNING: type inference failed for: r2v2, types: [androidx.lifecycle.F, androidx.lifecycle.C] */
    /* JADX WARNING: type inference failed for: r2v3, types: [androidx.lifecycle.F, androidx.lifecycle.C] */
    /* JADX WARNING: type inference failed for: r2v4, types: [androidx.lifecycle.F, androidx.lifecycle.C] */
    /* JADX WARNING: type inference failed for: r2v5, types: [androidx.lifecycle.F, androidx.lifecycle.C] */
    /* JADX WARNING: type inference failed for: r2v6, types: [androidx.lifecycle.F, androidx.lifecycle.C] */
    /* JADX WARNING: type inference failed for: r2v7, types: [androidx.lifecycle.F, androidx.lifecycle.C] */
    /* JADX WARNING: type inference failed for: r2v8, types: [androidx.lifecycle.F, androidx.lifecycle.C] */
    public l(b bVar, M5.b bVar2, APIServices aPIServices) {
        k.f(aPIServices, "apiServices");
        k.f(bVar, "db");
        k.f(bVar2, "sessionManager");
        this.f6232a = aPIServices;
        this.f6233b = bVar;
        this.f6234c = bVar2;
    }

    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r0v15, resolved type: java.lang.Object} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r2v9, resolved type: androidx.lifecycle.F} */
    /* JADX WARNING: type inference failed for: r1v2, types: [java.lang.Object] */
    /* JADX WARNING: type inference failed for: r1v3, types: [androidx.lifecycle.F, androidx.lifecycle.C] */
    /* JADX WARNING: type inference failed for: r1v4 */
    /* JADX WARNING: Failed to insert additional move for type inference */
    /* JADX WARNING: Multi-variable type inference failed */
    /* JADX WARNING: Removed duplicated region for block: B:22:0x0057  */
    /* JADX WARNING: Removed duplicated region for block: B:33:0x0088 A[Catch:{ Exception -> 0x00ab }] */
    /* JADX WARNING: Removed duplicated region for block: B:42:0x0121  */
    /* JADX WARNING: Removed duplicated region for block: B:44:0x0125  */
    /* JADX WARNING: Removed duplicated region for block: B:49:0x010d A[EDGE_INSN: B:49:0x010d->B:40:0x010d ?: BREAK  , SYNTHETIC] */
    /* JADX WARNING: Removed duplicated region for block: B:54:? A[RETURN, SYNTHETIC] */
    /* JADX WARNING: Removed duplicated region for block: B:8:0x002b  */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public static final java.lang.Object a(W5.l r22, java.util.ArrayList r23, N7.c r24) {
        /*
            r0 = r22
            r1 = r24
            r22.getClass()
            boolean r2 = r1 instanceof W5.k
            if (r2 == 0) goto L_0x001a
            r2 = r1
            W5.k r2 = (W5.k) r2
            int r3 = r2.f6231i
            r4 = -2147483648(0xffffffff80000000, float:-0.0)
            r5 = r3 & r4
            if (r5 == 0) goto L_0x001a
            int r3 = r3 - r4
            r2.f6231i = r3
            goto L_0x001f
        L_0x001a:
            W5.k r2 = new W5.k
            r2.<init>(r0, r1)
        L_0x001f:
            java.lang.Object r1 = r2.f6229g
            M7.a r3 = M7.a.f4149a
            int r4 = r2.f6231i
            H7.r r5 = H7.r.f2055a
            r6 = 1
            r7 = 2
            if (r4 == 0) goto L_0x0057
            if (r4 == r6) goto L_0x0044
            if (r4 != r7) goto L_0x003c
            java.lang.Object r0 = r2.f6226d
            r2 = r0
            androidx.lifecycle.F r2 = (androidx.lifecycle.F) r2
            com.bumptech.glide.c.p(r1)     // Catch:{ Exception -> 0x0039 }
            goto L_0x0126
        L_0x0039:
            r0 = move-exception
            goto L_0x012d
        L_0x003c:
            java.lang.IllegalStateException r0 = new java.lang.IllegalStateException
            java.lang.String r1 = "call to 'resume' before 'invoke' with coroutine"
            r0.<init>(r1)
            throw r0
        L_0x0044:
            androidx.lifecycle.F r4 = r2.f6228f
            java.util.ArrayList r0 = r2.f6227e
            java.lang.Object r6 = r2.f6226d
            W5.l r6 = (W5.l) r6
            com.bumptech.glide.c.p(r1)     // Catch:{ Exception -> 0x0053 }
            r8 = r0
            r1 = r4
            r0 = r6
            goto L_0x007b
        L_0x0053:
            r0 = move-exception
            r2 = r4
            goto L_0x012d
        L_0x0057:
            com.bumptech.glide.c.p(r1)
            androidx.lifecycle.F r1 = new androidx.lifecycle.F
            r1.<init>()
            J5.b r4 = r0.f6233b     // Catch:{ Exception -> 0x00ab }
            r2.f6226d = r0     // Catch:{ Exception -> 0x00ab }
            r8 = r23
            r2.f6227e = r8     // Catch:{ Exception -> 0x00ab }
            r2.f6228f = r1     // Catch:{ Exception -> 0x00ab }
            r2.f6231i = r6     // Catch:{ Exception -> 0x00ab }
            K5.p r4 = r4.f3168e     // Catch:{ Exception -> 0x00ab }
            I4.w r4 = (I4.w) r4     // Catch:{ Exception -> 0x00ab }
            java.lang.Object r4 = r4.deleteAllLokasi(r2)     // Catch:{ Exception -> 0x00ab }
            if (r4 != r3) goto L_0x0076
            goto L_0x0077
        L_0x0076:
            r4 = r5
        L_0x0077:
            if (r4 != r3) goto L_0x007b
            goto L_0x0136
        L_0x007b:
            java.util.ArrayList r4 = new java.util.ArrayList     // Catch:{ Exception -> 0x00ab }
            r4.<init>()     // Catch:{ Exception -> 0x00ab }
            int r6 = r8.size()     // Catch:{ Exception -> 0x00ab }
            r9 = 0
        L_0x0085:
            r10 = 0
            if (r9 >= r6) goto L_0x010d
            L5.h r15 = new L5.h     // Catch:{ Exception -> 0x00ab }
            long r11 = (long) r9     // Catch:{ Exception -> 0x00ab }
            java.lang.Long r13 = new java.lang.Long     // Catch:{ Exception -> 0x00ab }
            r13.<init>(r11)     // Catch:{ Exception -> 0x00ab }
            java.lang.Object r11 = r8.get(r9)     // Catch:{ Exception -> 0x00ab }
            id.masook.masookpersonal.data.remote.models.Lokasi r11 = (id.masook.masookpersonal.data.remote.models.Lokasi) r11     // Catch:{ Exception -> 0x00ab }
            java.lang.Integer r11 = r11.getLokasiPresensiId()     // Catch:{ Exception -> 0x00ab }
            if (r11 == 0) goto L_0x00ad
            int r10 = r11.intValue()     // Catch:{ Exception -> 0x00ab }
            long r10 = (long) r10     // Catch:{ Exception -> 0x00ab }
            java.lang.Long r12 = new java.lang.Long     // Catch:{ Exception -> 0x00ab }
            r12.<init>(r10)     // Catch:{ Exception -> 0x00ab }
            r10 = r12
            goto L_0x00ad
        L_0x00a8:
            r2 = r1
            goto L_0x012d
        L_0x00ab:
            r0 = move-exception
            goto L_0x00a8
        L_0x00ad:
            java.lang.Object r11 = r8.get(r9)     // Catch:{ Exception -> 0x00ab }
            id.masook.masookpersonal.data.remote.models.Lokasi r11 = (id.masook.masookpersonal.data.remote.models.Lokasi) r11     // Catch:{ Exception -> 0x00ab }
            java.lang.String r14 = r11.getNama()     // Catch:{ Exception -> 0x00ab }
            java.lang.Object r11 = r8.get(r9)     // Catch:{ Exception -> 0x00ab }
            id.masook.masookpersonal.data.remote.models.Lokasi r11 = (id.masook.masookpersonal.data.remote.models.Lokasi) r11     // Catch:{ Exception -> 0x00ab }
            java.lang.String r16 = r11.getAlamat()     // Catch:{ Exception -> 0x00ab }
            java.lang.Object r11 = r8.get(r9)     // Catch:{ Exception -> 0x00ab }
            id.masook.masookpersonal.data.remote.models.Lokasi r11 = (id.masook.masookpersonal.data.remote.models.Lokasi) r11     // Catch:{ Exception -> 0x00ab }
            java.lang.String r17 = r11.getOrganisasiId()     // Catch:{ Exception -> 0x00ab }
            java.lang.Object r11 = r8.get(r9)     // Catch:{ Exception -> 0x00ab }
            id.masook.masookpersonal.data.remote.models.Lokasi r11 = (id.masook.masookpersonal.data.remote.models.Lokasi) r11     // Catch:{ Exception -> 0x00ab }
            java.lang.String r18 = r11.getRadius()     // Catch:{ Exception -> 0x00ab }
            java.lang.Object r11 = r8.get(r9)     // Catch:{ Exception -> 0x00ab }
            id.masook.masookpersonal.data.remote.models.Lokasi r11 = (id.masook.masookpersonal.data.remote.models.Lokasi) r11     // Catch:{ Exception -> 0x00ab }
            java.lang.String r19 = r11.getLatitude()     // Catch:{ Exception -> 0x00ab }
            java.lang.Object r11 = r8.get(r9)     // Catch:{ Exception -> 0x00ab }
            id.masook.masookpersonal.data.remote.models.Lokasi r11 = (id.masook.masookpersonal.data.remote.models.Lokasi) r11     // Catch:{ Exception -> 0x00ab }
            java.lang.String r20 = r11.getLongitude()     // Catch:{ Exception -> 0x00ab }
            java.lang.Object r11 = r8.get(r9)     // Catch:{ Exception -> 0x00ab }
            id.masook.masookpersonal.data.remote.models.Lokasi r11 = (id.masook.masookpersonal.data.remote.models.Lokasi) r11     // Catch:{ Exception -> 0x00ab }
            java.lang.String r21 = r11.getArea()     // Catch:{ Exception -> 0x00ab }
            r11 = r15
            r12 = r13
            r13 = r10
            r10 = r15
            r15 = r16
            r16 = r17
            r17 = r18
            r18 = r19
            r19 = r20
            r20 = r21
            r11.<init>(r12, r13, r14, r15, r16, r17, r18, r19, r20)     // Catch:{ Exception -> 0x00ab }
            r4.add(r10)     // Catch:{ Exception -> 0x00ab }
            int r9 = r9 + 1
            goto L_0x0085
        L_0x010d:
            J5.b r0 = r0.f6233b     // Catch:{ Exception -> 0x00ab }
            r2.f6226d = r1     // Catch:{ Exception -> 0x00ab }
            r2.f6227e = r10     // Catch:{ Exception -> 0x00ab }
            r2.f6228f = r10     // Catch:{ Exception -> 0x00ab }
            r2.f6231i = r7     // Catch:{ Exception -> 0x00ab }
            K5.p r0 = r0.f3168e     // Catch:{ Exception -> 0x00ab }
            I4.w r0 = (I4.w) r0     // Catch:{ Exception -> 0x00ab }
            java.lang.Object r0 = r0.insert(r4, r2)     // Catch:{ Exception -> 0x00ab }
            if (r0 != r3) goto L_0x0122
            r5 = r0
        L_0x0122:
            if (r5 != r3) goto L_0x0125
            goto L_0x0136
        L_0x0125:
            r2 = r1
        L_0x0126:
            java.lang.Boolean r0 = java.lang.Boolean.TRUE     // Catch:{ Exception -> 0x0039 }
            r2.h(r0)     // Catch:{ Exception -> 0x0039 }
        L_0x012b:
            r3 = r2
            goto L_0x0136
        L_0x012d:
            r0.printStackTrace()
            java.lang.Boolean r0 = java.lang.Boolean.FALSE
            r2.h(r0)
            goto L_0x012b
        L_0x0136:
            return r3
        */
        throw new UnsupportedOperationException("Method not decompiled: W5.l.a(W5.l, java.util.ArrayList, N7.c):java.lang.Object");
    }

    /* JADX WARNING: Removed duplicated region for block: B:14:0x0031  */
    /* JADX WARNING: Removed duplicated region for block: B:8:0x0021  */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final java.lang.Object b(java.lang.String r5, N7.c r6) {
        /*
            r4 = this;
            boolean r0 = r6 instanceof W5.c
            if (r0 == 0) goto L_0x0013
            r0 = r6
            W5.c r0 = (W5.c) r0
            int r1 = r0.f6202f
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L_0x0013
            int r1 = r1 - r2
            r0.f6202f = r1
            goto L_0x0018
        L_0x0013:
            W5.c r0 = new W5.c
            r0.<init>(r4, r6)
        L_0x0018:
            java.lang.Object r6 = r0.f6200d
            M7.a r1 = M7.a.f4149a
            int r2 = r0.f6202f
            r3 = 1
            if (r2 == 0) goto L_0x0031
            if (r2 != r3) goto L_0x0029
            com.bumptech.glide.c.p(r6)     // Catch:{ Exception -> 0x0027 }
            goto L_0x0043
        L_0x0027:
            r5 = move-exception
            goto L_0x0046
        L_0x0029:
            java.lang.IllegalStateException r5 = new java.lang.IllegalStateException
            java.lang.String r6 = "call to 'resume' before 'invoke' with coroutine"
            r5.<init>(r6)
            throw r5
        L_0x0031:
            com.bumptech.glide.c.p(r6)
            J5.b r6 = r4.f6233b     // Catch:{ Exception -> 0x0027 }
            r0.f6202f = r3     // Catch:{ Exception -> 0x0027 }
            K5.i r6 = r6.f3166c     // Catch:{ Exception -> 0x0027 }
            I4.w r6 = (I4.w) r6     // Catch:{ Exception -> 0x0027 }
            java.lang.Object r6 = r6.checkVersion(r5, r0)     // Catch:{ Exception -> 0x0027 }
            if (r6 != r1) goto L_0x0043
            return r1
        L_0x0043:
            L5.f r6 = (L5.f) r6     // Catch:{ Exception -> 0x0027 }
            goto L_0x004a
        L_0x0046:
            r5.printStackTrace()
            r6 = 0
        L_0x004a:
            return r6
        */
        throw new UnsupportedOperationException("Method not decompiled: W5.l.b(java.lang.String, N7.c):java.lang.Object");
    }

    /* JADX WARNING: type inference failed for: r6v5, types: [androidx.lifecycle.F, androidx.lifecycle.C] */
    /* JADX WARNING: Removed duplicated region for block: B:15:0x0033  */
    /* JADX WARNING: Removed duplicated region for block: B:8:0x0021  */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final java.lang.Object c(N7.c r6) {
        /*
            r5 = this;
            boolean r0 = r6 instanceof W5.d
            if (r0 == 0) goto L_0x0013
            r0 = r6
            W5.d r0 = (W5.d) r0
            int r1 = r0.f6206g
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L_0x0013
            int r1 = r1 - r2
            r0.f6206g = r1
            goto L_0x0018
        L_0x0013:
            W5.d r0 = new W5.d
            r0.<init>(r5, r6)
        L_0x0018:
            java.lang.Object r6 = r0.f6204e
            M7.a r1 = M7.a.f4149a
            int r2 = r0.f6206g
            r3 = 1
            if (r2 == 0) goto L_0x0033
            if (r2 != r3) goto L_0x002b
            androidx.lifecycle.F r0 = r0.f6203d
            com.bumptech.glide.c.p(r6)     // Catch:{ Exception -> 0x0029 }
            goto L_0x0052
        L_0x0029:
            r6 = move-exception
            goto L_0x005e
        L_0x002b:
            java.lang.IllegalStateException r6 = new java.lang.IllegalStateException
            java.lang.String r0 = "call to 'resume' before 'invoke' with coroutine"
            r6.<init>(r0)
            throw r6
        L_0x0033:
            com.bumptech.glide.c.p(r6)
            androidx.lifecycle.F r6 = new androidx.lifecycle.F
            r6.<init>()
            J5.b r2 = r5.f6233b     // Catch:{ Exception -> 0x005c }
            r0.f6203d = r6     // Catch:{ Exception -> 0x005c }
            r0.f6206g = r3     // Catch:{ Exception -> 0x005c }
            K5.i r2 = r2.f3166c     // Catch:{ Exception -> 0x005c }
            I4.w r2 = (I4.w) r2     // Catch:{ Exception -> 0x005c }
            java.lang.Object r0 = r2.deleteAllJadwal(r0)     // Catch:{ Exception -> 0x005c }
            if (r0 != r1) goto L_0x004c
            goto L_0x004e
        L_0x004c:
            H7.r r0 = H7.r.f2055a     // Catch:{ Exception -> 0x005c }
        L_0x004e:
            if (r0 != r1) goto L_0x0051
            return r1
        L_0x0051:
            r0 = r6
        L_0x0052:
            java.lang.Boolean r6 = java.lang.Boolean.TRUE     // Catch:{ Exception -> 0x0029 }
            r0.h(r6)     // Catch:{ Exception -> 0x0029 }
            goto L_0x0066
        L_0x0058:
            r4 = r0
            r0 = r6
            r6 = r4
            goto L_0x005e
        L_0x005c:
            r0 = move-exception
            goto L_0x0058
        L_0x005e:
            r6.printStackTrace()
            java.lang.Boolean r6 = java.lang.Boolean.FALSE
            r0.h(r6)
        L_0x0066:
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: W5.l.c(N7.c):java.lang.Object");
    }

    /* JADX WARNING: Removed duplicated region for block: B:14:0x0031  */
    /* JADX WARNING: Removed duplicated region for block: B:8:0x0021  */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final java.lang.Object d(int r5, N7.c r6) {
        /*
            r4 = this;
            boolean r0 = r6 instanceof W5.f
            if (r0 == 0) goto L_0x0013
            r0 = r6
            W5.f r0 = (W5.f) r0
            int r1 = r0.f6214f
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L_0x0013
            int r1 = r1 - r2
            r0.f6214f = r1
            goto L_0x0018
        L_0x0013:
            W5.f r0 = new W5.f
            r0.<init>(r4, r6)
        L_0x0018:
            java.lang.Object r6 = r0.f6212d
            M7.a r1 = M7.a.f4149a
            int r2 = r0.f6214f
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
            J5.b r6 = r4.f6233b     // Catch:{ Exception -> 0x0027 }
            r0.f6214f = r3     // Catch:{ Exception -> 0x0027 }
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
        throw new UnsupportedOperationException("Method not decompiled: W5.l.d(int, N7.c):java.lang.Object");
    }

    /* JADX WARNING: type inference failed for: r2v2, types: [androidx.lifecycle.F, androidx.lifecycle.C] */
    /* JADX WARNING: Removed duplicated region for block: B:103:0x02a1 A[Catch:{ Exception -> 0x0057 }] */
    /* JADX WARNING: Removed duplicated region for block: B:111:0x02de A[Catch:{ Exception -> 0x0057 }] */
    /* JADX WARNING: Removed duplicated region for block: B:119:0x031b A[Catch:{ Exception -> 0x0057 }] */
    /* JADX WARNING: Removed duplicated region for block: B:127:0x0358 A[Catch:{ Exception -> 0x0057 }] */
    /* JADX WARNING: Removed duplicated region for block: B:135:0x0395 A[Catch:{ Exception -> 0x0057 }] */
    /* JADX WARNING: Removed duplicated region for block: B:143:0x03d2 A[Catch:{ Exception -> 0x0057 }] */
    /* JADX WARNING: Removed duplicated region for block: B:151:0x040f A[Catch:{ Exception -> 0x0057 }] */
    /* JADX WARNING: Removed duplicated region for block: B:159:0x04d6 A[Catch:{ Exception -> 0x0057 }] */
    /* JADX WARNING: Removed duplicated region for block: B:15:0x003b  */
    /* JADX WARNING: Removed duplicated region for block: B:160:0x04dd A[Catch:{ Exception -> 0x0057 }] */
    /* JADX WARNING: Removed duplicated region for block: B:39:0x00b9 A[Catch:{ Exception -> 0x0057 }] */
    /* JADX WARNING: Removed duplicated region for block: B:47:0x00f6 A[Catch:{ Exception -> 0x0057 }] */
    /* JADX WARNING: Removed duplicated region for block: B:55:0x0133 A[Catch:{ Exception -> 0x0057 }] */
    /* JADX WARNING: Removed duplicated region for block: B:63:0x0170 A[Catch:{ Exception -> 0x0057 }] */
    /* JADX WARNING: Removed duplicated region for block: B:71:0x01ad A[Catch:{ Exception -> 0x0057 }] */
    /* JADX WARNING: Removed duplicated region for block: B:79:0x01ea A[Catch:{ Exception -> 0x0057 }] */
    /* JADX WARNING: Removed duplicated region for block: B:87:0x0227 A[Catch:{ Exception -> 0x0057 }] */
    /* JADX WARNING: Removed duplicated region for block: B:8:0x0027  */
    /* JADX WARNING: Removed duplicated region for block: B:95:0x0264 A[Catch:{ Exception -> 0x0057 }] */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final java.lang.Object e(java.lang.String r51, int r52, java.util.ArrayList r53, N7.c r54) {
        /*
            r50 = this;
            r1 = r50
            r0 = r53
            r2 = r54
            boolean r3 = r2 instanceof W5.j
            if (r3 == 0) goto L_0x0019
            r3 = r2
            W5.j r3 = (W5.j) r3
            int r4 = r3.f6225g
            r5 = -2147483648(0xffffffff80000000, float:-0.0)
            r6 = r4 & r5
            if (r6 == 0) goto L_0x0019
            int r4 = r4 - r5
            r3.f6225g = r4
            goto L_0x001e
        L_0x0019:
            W5.j r3 = new W5.j
            r3.<init>(r1, r2)
        L_0x001e:
            java.lang.Object r2 = r3.f6223e
            M7.a r4 = M7.a.f4149a
            int r5 = r3.f6225g
            r6 = 1
            if (r5 == 0) goto L_0x003b
            if (r5 != r6) goto L_0x0033
            androidx.lifecycle.F r3 = r3.f6222d
            com.bumptech.glide.c.p(r2)     // Catch:{ Exception -> 0x0030 }
            goto L_0x050f
        L_0x0030:
            r0 = move-exception
            goto L_0x0515
        L_0x0033:
            java.lang.IllegalStateException r0 = new java.lang.IllegalStateException
            java.lang.String r2 = "call to 'resume' before 'invoke' with coroutine"
            r0.<init>(r2)
            throw r0
        L_0x003b:
            com.bumptech.glide.c.p(r2)
            androidx.lifecycle.F r2 = new androidx.lifecycle.F
            r2.<init>()
            M5.b r5 = r1.f6234c     // Catch:{ Exception -> 0x0057 }
            id.masook.masookpersonal.data.remote.models.User r5 = r5.i()     // Catch:{ Exception -> 0x0057 }
            r7 = 0
            if (r5 == 0) goto L_0x005b
            id.masook.masookpersonal.data.remote.models.Konfigurasi r5 = r5.getKonfigurasi()     // Catch:{ Exception -> 0x0057 }
            if (r5 == 0) goto L_0x005b
            java.lang.String r5 = r5.getTimezone()     // Catch:{ Exception -> 0x0057 }
            goto L_0x005c
        L_0x0057:
            r0 = move-exception
            r3 = r2
            goto L_0x0515
        L_0x005b:
            r5 = r7
        L_0x005c:
            java.util.ArrayList r8 = new java.util.ArrayList     // Catch:{ Exception -> 0x0057 }
            r8.<init>()     // Catch:{ Exception -> 0x0057 }
            int r9 = r53.size()     // Catch:{ Exception -> 0x0057 }
            r10 = 0
        L_0x0066:
            if (r10 >= r9) goto L_0x04f8
            java.lang.Object r11 = r0.get(r10)     // Catch:{ Exception -> 0x0057 }
            id.masook.masookpersonal.data.remote.responses.DataResponse$Jadwal r11 = (id.masook.masookpersonal.data.remote.responses.DataResponse.Jadwal) r11     // Catch:{ Exception -> 0x0057 }
            java.lang.String r11 = r11.getJamDatang()     // Catch:{ Exception -> 0x0057 }
            java.lang.String r12 = "substring(...)"
            r13 = 19
            r14 = 11
            java.lang.String r15 = "toString(...)"
            if (r11 == 0) goto L_0x00a2
            boolean r11 = d8.l.N(r11)     // Catch:{ Exception -> 0x0057 }
            if (r11 == 0) goto L_0x0083
            goto L_0x00a2
        L_0x0083:
            java.lang.Object r11 = r0.get(r10)     // Catch:{ Exception -> 0x0057 }
            id.masook.masookpersonal.data.remote.responses.DataResponse$Jadwal r11 = (id.masook.masookpersonal.data.remote.responses.DataResponse.Jadwal) r11     // Catch:{ Exception -> 0x0057 }
            java.lang.String r11 = r11.getJamDatang()     // Catch:{ Exception -> 0x0057 }
            java.util.Date r11 = W6.e.d(r11, r5)     // Catch:{ Exception -> 0x0057 }
            java.lang.String r11 = r11.toString()     // Catch:{ Exception -> 0x0057 }
            kotlin.jvm.internal.k.e(r11, r15)     // Catch:{ Exception -> 0x0057 }
            java.lang.String r11 = r11.substring(r14, r13)     // Catch:{ Exception -> 0x0057 }
            kotlin.jvm.internal.k.e(r11, r12)     // Catch:{ Exception -> 0x0057 }
        L_0x009f:
            r21 = r11
            goto L_0x00ad
        L_0x00a2:
            java.lang.Object r11 = r0.get(r10)     // Catch:{ Exception -> 0x0057 }
            id.masook.masookpersonal.data.remote.responses.DataResponse$Jadwal r11 = (id.masook.masookpersonal.data.remote.responses.DataResponse.Jadwal) r11     // Catch:{ Exception -> 0x0057 }
            java.lang.String r11 = r11.getJamDatang()     // Catch:{ Exception -> 0x0057 }
            goto L_0x009f
        L_0x00ad:
            java.lang.Object r11 = r0.get(r10)     // Catch:{ Exception -> 0x0057 }
            id.masook.masookpersonal.data.remote.responses.DataResponse$Jadwal r11 = (id.masook.masookpersonal.data.remote.responses.DataResponse.Jadwal) r11     // Catch:{ Exception -> 0x0057 }
            java.lang.String r11 = r11.getJamPulang()     // Catch:{ Exception -> 0x0057 }
            if (r11 == 0) goto L_0x00df
            boolean r11 = d8.l.N(r11)     // Catch:{ Exception -> 0x0057 }
            if (r11 == 0) goto L_0x00c0
            goto L_0x00df
        L_0x00c0:
            java.lang.Object r11 = r0.get(r10)     // Catch:{ Exception -> 0x0057 }
            id.masook.masookpersonal.data.remote.responses.DataResponse$Jadwal r11 = (id.masook.masookpersonal.data.remote.responses.DataResponse.Jadwal) r11     // Catch:{ Exception -> 0x0057 }
            java.lang.String r11 = r11.getJamPulang()     // Catch:{ Exception -> 0x0057 }
            java.util.Date r11 = W6.e.d(r11, r5)     // Catch:{ Exception -> 0x0057 }
            java.lang.String r11 = r11.toString()     // Catch:{ Exception -> 0x0057 }
            kotlin.jvm.internal.k.e(r11, r15)     // Catch:{ Exception -> 0x0057 }
            java.lang.String r11 = r11.substring(r14, r13)     // Catch:{ Exception -> 0x0057 }
            kotlin.jvm.internal.k.e(r11, r12)     // Catch:{ Exception -> 0x0057 }
        L_0x00dc:
            r22 = r11
            goto L_0x00ea
        L_0x00df:
            java.lang.Object r11 = r0.get(r10)     // Catch:{ Exception -> 0x0057 }
            id.masook.masookpersonal.data.remote.responses.DataResponse$Jadwal r11 = (id.masook.masookpersonal.data.remote.responses.DataResponse.Jadwal) r11     // Catch:{ Exception -> 0x0057 }
            java.lang.String r11 = r11.getJamPulang()     // Catch:{ Exception -> 0x0057 }
            goto L_0x00dc
        L_0x00ea:
            java.lang.Object r11 = r0.get(r10)     // Catch:{ Exception -> 0x0057 }
            id.masook.masookpersonal.data.remote.responses.DataResponse$Jadwal r11 = (id.masook.masookpersonal.data.remote.responses.DataResponse.Jadwal) r11     // Catch:{ Exception -> 0x0057 }
            java.lang.String r11 = r11.getJamIstirahatMulai()     // Catch:{ Exception -> 0x0057 }
            if (r11 == 0) goto L_0x011c
            boolean r11 = d8.l.N(r11)     // Catch:{ Exception -> 0x0057 }
            if (r11 == 0) goto L_0x00fd
            goto L_0x011c
        L_0x00fd:
            java.lang.Object r11 = r0.get(r10)     // Catch:{ Exception -> 0x0057 }
            id.masook.masookpersonal.data.remote.responses.DataResponse$Jadwal r11 = (id.masook.masookpersonal.data.remote.responses.DataResponse.Jadwal) r11     // Catch:{ Exception -> 0x0057 }
            java.lang.String r11 = r11.getJamIstirahatMulai()     // Catch:{ Exception -> 0x0057 }
            java.util.Date r11 = W6.e.d(r11, r5)     // Catch:{ Exception -> 0x0057 }
            java.lang.String r11 = r11.toString()     // Catch:{ Exception -> 0x0057 }
            kotlin.jvm.internal.k.e(r11, r15)     // Catch:{ Exception -> 0x0057 }
            java.lang.String r11 = r11.substring(r14, r13)     // Catch:{ Exception -> 0x0057 }
            kotlin.jvm.internal.k.e(r11, r12)     // Catch:{ Exception -> 0x0057 }
        L_0x0119:
            r23 = r11
            goto L_0x0127
        L_0x011c:
            java.lang.Object r11 = r0.get(r10)     // Catch:{ Exception -> 0x0057 }
            id.masook.masookpersonal.data.remote.responses.DataResponse$Jadwal r11 = (id.masook.masookpersonal.data.remote.responses.DataResponse.Jadwal) r11     // Catch:{ Exception -> 0x0057 }
            java.lang.String r11 = r11.getJamIstirahatMulai()     // Catch:{ Exception -> 0x0057 }
            goto L_0x0119
        L_0x0127:
            java.lang.Object r11 = r0.get(r10)     // Catch:{ Exception -> 0x0057 }
            id.masook.masookpersonal.data.remote.responses.DataResponse$Jadwal r11 = (id.masook.masookpersonal.data.remote.responses.DataResponse.Jadwal) r11     // Catch:{ Exception -> 0x0057 }
            java.lang.String r11 = r11.getJamIstirahatSelesai()     // Catch:{ Exception -> 0x0057 }
            if (r11 == 0) goto L_0x0159
            boolean r11 = d8.l.N(r11)     // Catch:{ Exception -> 0x0057 }
            if (r11 == 0) goto L_0x013a
            goto L_0x0159
        L_0x013a:
            java.lang.Object r11 = r0.get(r10)     // Catch:{ Exception -> 0x0057 }
            id.masook.masookpersonal.data.remote.responses.DataResponse$Jadwal r11 = (id.masook.masookpersonal.data.remote.responses.DataResponse.Jadwal) r11     // Catch:{ Exception -> 0x0057 }
            java.lang.String r11 = r11.getJamIstirahatSelesai()     // Catch:{ Exception -> 0x0057 }
            java.util.Date r11 = W6.e.d(r11, r5)     // Catch:{ Exception -> 0x0057 }
            java.lang.String r11 = r11.toString()     // Catch:{ Exception -> 0x0057 }
            kotlin.jvm.internal.k.e(r11, r15)     // Catch:{ Exception -> 0x0057 }
            java.lang.String r11 = r11.substring(r14, r13)     // Catch:{ Exception -> 0x0057 }
            kotlin.jvm.internal.k.e(r11, r12)     // Catch:{ Exception -> 0x0057 }
        L_0x0156:
            r24 = r11
            goto L_0x0164
        L_0x0159:
            java.lang.Object r11 = r0.get(r10)     // Catch:{ Exception -> 0x0057 }
            id.masook.masookpersonal.data.remote.responses.DataResponse$Jadwal r11 = (id.masook.masookpersonal.data.remote.responses.DataResponse.Jadwal) r11     // Catch:{ Exception -> 0x0057 }
            java.lang.String r11 = r11.getJamIstirahatSelesai()     // Catch:{ Exception -> 0x0057 }
            goto L_0x0156
        L_0x0164:
            java.lang.Object r11 = r0.get(r10)     // Catch:{ Exception -> 0x0057 }
            id.masook.masookpersonal.data.remote.responses.DataResponse$Jadwal r11 = (id.masook.masookpersonal.data.remote.responses.DataResponse.Jadwal) r11     // Catch:{ Exception -> 0x0057 }
            java.lang.String r11 = r11.getJamToleransiDatang()     // Catch:{ Exception -> 0x0057 }
            if (r11 == 0) goto L_0x0196
            boolean r11 = d8.l.N(r11)     // Catch:{ Exception -> 0x0057 }
            if (r11 == 0) goto L_0x0177
            goto L_0x0196
        L_0x0177:
            java.lang.Object r11 = r0.get(r10)     // Catch:{ Exception -> 0x0057 }
            id.masook.masookpersonal.data.remote.responses.DataResponse$Jadwal r11 = (id.masook.masookpersonal.data.remote.responses.DataResponse.Jadwal) r11     // Catch:{ Exception -> 0x0057 }
            java.lang.String r11 = r11.getJamToleransiDatang()     // Catch:{ Exception -> 0x0057 }
            java.util.Date r11 = W6.e.d(r11, r5)     // Catch:{ Exception -> 0x0057 }
            java.lang.String r11 = r11.toString()     // Catch:{ Exception -> 0x0057 }
            kotlin.jvm.internal.k.e(r11, r15)     // Catch:{ Exception -> 0x0057 }
            java.lang.String r11 = r11.substring(r14, r13)     // Catch:{ Exception -> 0x0057 }
            kotlin.jvm.internal.k.e(r11, r12)     // Catch:{ Exception -> 0x0057 }
        L_0x0193:
            r25 = r11
            goto L_0x01a1
        L_0x0196:
            java.lang.Object r11 = r0.get(r10)     // Catch:{ Exception -> 0x0057 }
            id.masook.masookpersonal.data.remote.responses.DataResponse$Jadwal r11 = (id.masook.masookpersonal.data.remote.responses.DataResponse.Jadwal) r11     // Catch:{ Exception -> 0x0057 }
            java.lang.String r11 = r11.getJamToleransiDatang()     // Catch:{ Exception -> 0x0057 }
            goto L_0x0193
        L_0x01a1:
            java.lang.Object r11 = r0.get(r10)     // Catch:{ Exception -> 0x0057 }
            id.masook.masookpersonal.data.remote.responses.DataResponse$Jadwal r11 = (id.masook.masookpersonal.data.remote.responses.DataResponse.Jadwal) r11     // Catch:{ Exception -> 0x0057 }
            java.lang.String r11 = r11.getJamToleransiPulang()     // Catch:{ Exception -> 0x0057 }
            if (r11 == 0) goto L_0x01d3
            boolean r11 = d8.l.N(r11)     // Catch:{ Exception -> 0x0057 }
            if (r11 == 0) goto L_0x01b4
            goto L_0x01d3
        L_0x01b4:
            java.lang.Object r11 = r0.get(r10)     // Catch:{ Exception -> 0x0057 }
            id.masook.masookpersonal.data.remote.responses.DataResponse$Jadwal r11 = (id.masook.masookpersonal.data.remote.responses.DataResponse.Jadwal) r11     // Catch:{ Exception -> 0x0057 }
            java.lang.String r11 = r11.getJamToleransiPulang()     // Catch:{ Exception -> 0x0057 }
            java.util.Date r11 = W6.e.d(r11, r5)     // Catch:{ Exception -> 0x0057 }
            java.lang.String r11 = r11.toString()     // Catch:{ Exception -> 0x0057 }
            kotlin.jvm.internal.k.e(r11, r15)     // Catch:{ Exception -> 0x0057 }
            java.lang.String r11 = r11.substring(r14, r13)     // Catch:{ Exception -> 0x0057 }
            kotlin.jvm.internal.k.e(r11, r12)     // Catch:{ Exception -> 0x0057 }
        L_0x01d0:
            r26 = r11
            goto L_0x01de
        L_0x01d3:
            java.lang.Object r11 = r0.get(r10)     // Catch:{ Exception -> 0x0057 }
            id.masook.masookpersonal.data.remote.responses.DataResponse$Jadwal r11 = (id.masook.masookpersonal.data.remote.responses.DataResponse.Jadwal) r11     // Catch:{ Exception -> 0x0057 }
            java.lang.String r11 = r11.getJamToleransiPulang()     // Catch:{ Exception -> 0x0057 }
            goto L_0x01d0
        L_0x01de:
            java.lang.Object r11 = r0.get(r10)     // Catch:{ Exception -> 0x0057 }
            id.masook.masookpersonal.data.remote.responses.DataResponse$Jadwal r11 = (id.masook.masookpersonal.data.remote.responses.DataResponse.Jadwal) r11     // Catch:{ Exception -> 0x0057 }
            java.lang.String r11 = r11.getBatasJamDatangMulai()     // Catch:{ Exception -> 0x0057 }
            if (r11 == 0) goto L_0x0210
            boolean r11 = d8.l.N(r11)     // Catch:{ Exception -> 0x0057 }
            if (r11 == 0) goto L_0x01f1
            goto L_0x0210
        L_0x01f1:
            java.lang.Object r11 = r0.get(r10)     // Catch:{ Exception -> 0x0057 }
            id.masook.masookpersonal.data.remote.responses.DataResponse$Jadwal r11 = (id.masook.masookpersonal.data.remote.responses.DataResponse.Jadwal) r11     // Catch:{ Exception -> 0x0057 }
            java.lang.String r11 = r11.getBatasJamDatangMulai()     // Catch:{ Exception -> 0x0057 }
            java.util.Date r11 = W6.e.d(r11, r5)     // Catch:{ Exception -> 0x0057 }
            java.lang.String r11 = r11.toString()     // Catch:{ Exception -> 0x0057 }
            kotlin.jvm.internal.k.e(r11, r15)     // Catch:{ Exception -> 0x0057 }
            java.lang.String r11 = r11.substring(r14, r13)     // Catch:{ Exception -> 0x0057 }
            kotlin.jvm.internal.k.e(r11, r12)     // Catch:{ Exception -> 0x0057 }
        L_0x020d:
            r31 = r11
            goto L_0x021b
        L_0x0210:
            java.lang.Object r11 = r0.get(r10)     // Catch:{ Exception -> 0x0057 }
            id.masook.masookpersonal.data.remote.responses.DataResponse$Jadwal r11 = (id.masook.masookpersonal.data.remote.responses.DataResponse.Jadwal) r11     // Catch:{ Exception -> 0x0057 }
            java.lang.String r11 = r11.getBatasJamDatangMulai()     // Catch:{ Exception -> 0x0057 }
            goto L_0x020d
        L_0x021b:
            java.lang.Object r11 = r0.get(r10)     // Catch:{ Exception -> 0x0057 }
            id.masook.masookpersonal.data.remote.responses.DataResponse$Jadwal r11 = (id.masook.masookpersonal.data.remote.responses.DataResponse.Jadwal) r11     // Catch:{ Exception -> 0x0057 }
            java.lang.String r11 = r11.getBatasJamDatangAkhir()     // Catch:{ Exception -> 0x0057 }
            if (r11 == 0) goto L_0x024d
            boolean r11 = d8.l.N(r11)     // Catch:{ Exception -> 0x0057 }
            if (r11 == 0) goto L_0x022e
            goto L_0x024d
        L_0x022e:
            java.lang.Object r11 = r0.get(r10)     // Catch:{ Exception -> 0x0057 }
            id.masook.masookpersonal.data.remote.responses.DataResponse$Jadwal r11 = (id.masook.masookpersonal.data.remote.responses.DataResponse.Jadwal) r11     // Catch:{ Exception -> 0x0057 }
            java.lang.String r11 = r11.getBatasJamDatangAkhir()     // Catch:{ Exception -> 0x0057 }
            java.util.Date r11 = W6.e.d(r11, r5)     // Catch:{ Exception -> 0x0057 }
            java.lang.String r11 = r11.toString()     // Catch:{ Exception -> 0x0057 }
            kotlin.jvm.internal.k.e(r11, r15)     // Catch:{ Exception -> 0x0057 }
            java.lang.String r11 = r11.substring(r14, r13)     // Catch:{ Exception -> 0x0057 }
            kotlin.jvm.internal.k.e(r11, r12)     // Catch:{ Exception -> 0x0057 }
        L_0x024a:
            r32 = r11
            goto L_0x0258
        L_0x024d:
            java.lang.Object r11 = r0.get(r10)     // Catch:{ Exception -> 0x0057 }
            id.masook.masookpersonal.data.remote.responses.DataResponse$Jadwal r11 = (id.masook.masookpersonal.data.remote.responses.DataResponse.Jadwal) r11     // Catch:{ Exception -> 0x0057 }
            java.lang.String r11 = r11.getBatasJamDatangAkhir()     // Catch:{ Exception -> 0x0057 }
            goto L_0x024a
        L_0x0258:
            java.lang.Object r11 = r0.get(r10)     // Catch:{ Exception -> 0x0057 }
            id.masook.masookpersonal.data.remote.responses.DataResponse$Jadwal r11 = (id.masook.masookpersonal.data.remote.responses.DataResponse.Jadwal) r11     // Catch:{ Exception -> 0x0057 }
            java.lang.String r11 = r11.getBatasJamPulangMulai()     // Catch:{ Exception -> 0x0057 }
            if (r11 == 0) goto L_0x028a
            boolean r11 = d8.l.N(r11)     // Catch:{ Exception -> 0x0057 }
            if (r11 == 0) goto L_0x026b
            goto L_0x028a
        L_0x026b:
            java.lang.Object r11 = r0.get(r10)     // Catch:{ Exception -> 0x0057 }
            id.masook.masookpersonal.data.remote.responses.DataResponse$Jadwal r11 = (id.masook.masookpersonal.data.remote.responses.DataResponse.Jadwal) r11     // Catch:{ Exception -> 0x0057 }
            java.lang.String r11 = r11.getBatasJamPulangMulai()     // Catch:{ Exception -> 0x0057 }
            java.util.Date r11 = W6.e.d(r11, r5)     // Catch:{ Exception -> 0x0057 }
            java.lang.String r11 = r11.toString()     // Catch:{ Exception -> 0x0057 }
            kotlin.jvm.internal.k.e(r11, r15)     // Catch:{ Exception -> 0x0057 }
            java.lang.String r11 = r11.substring(r14, r13)     // Catch:{ Exception -> 0x0057 }
            kotlin.jvm.internal.k.e(r11, r12)     // Catch:{ Exception -> 0x0057 }
        L_0x0287:
            r33 = r11
            goto L_0x0295
        L_0x028a:
            java.lang.Object r11 = r0.get(r10)     // Catch:{ Exception -> 0x0057 }
            id.masook.masookpersonal.data.remote.responses.DataResponse$Jadwal r11 = (id.masook.masookpersonal.data.remote.responses.DataResponse.Jadwal) r11     // Catch:{ Exception -> 0x0057 }
            java.lang.String r11 = r11.getBatasJamPulangMulai()     // Catch:{ Exception -> 0x0057 }
            goto L_0x0287
        L_0x0295:
            java.lang.Object r11 = r0.get(r10)     // Catch:{ Exception -> 0x0057 }
            id.masook.masookpersonal.data.remote.responses.DataResponse$Jadwal r11 = (id.masook.masookpersonal.data.remote.responses.DataResponse.Jadwal) r11     // Catch:{ Exception -> 0x0057 }
            java.lang.String r11 = r11.getBatasJamPulangAkhir()     // Catch:{ Exception -> 0x0057 }
            if (r11 == 0) goto L_0x02c7
            boolean r11 = d8.l.N(r11)     // Catch:{ Exception -> 0x0057 }
            if (r11 == 0) goto L_0x02a8
            goto L_0x02c7
        L_0x02a8:
            java.lang.Object r11 = r0.get(r10)     // Catch:{ Exception -> 0x0057 }
            id.masook.masookpersonal.data.remote.responses.DataResponse$Jadwal r11 = (id.masook.masookpersonal.data.remote.responses.DataResponse.Jadwal) r11     // Catch:{ Exception -> 0x0057 }
            java.lang.String r11 = r11.getBatasJamPulangAkhir()     // Catch:{ Exception -> 0x0057 }
            java.util.Date r11 = W6.e.d(r11, r5)     // Catch:{ Exception -> 0x0057 }
            java.lang.String r11 = r11.toString()     // Catch:{ Exception -> 0x0057 }
            kotlin.jvm.internal.k.e(r11, r15)     // Catch:{ Exception -> 0x0057 }
            java.lang.String r11 = r11.substring(r14, r13)     // Catch:{ Exception -> 0x0057 }
            kotlin.jvm.internal.k.e(r11, r12)     // Catch:{ Exception -> 0x0057 }
        L_0x02c4:
            r34 = r11
            goto L_0x02d2
        L_0x02c7:
            java.lang.Object r11 = r0.get(r10)     // Catch:{ Exception -> 0x0057 }
            id.masook.masookpersonal.data.remote.responses.DataResponse$Jadwal r11 = (id.masook.masookpersonal.data.remote.responses.DataResponse.Jadwal) r11     // Catch:{ Exception -> 0x0057 }
            java.lang.String r11 = r11.getBatasJamPulangAkhir()     // Catch:{ Exception -> 0x0057 }
            goto L_0x02c4
        L_0x02d2:
            java.lang.Object r11 = r0.get(r10)     // Catch:{ Exception -> 0x0057 }
            id.masook.masookpersonal.data.remote.responses.DataResponse$Jadwal r11 = (id.masook.masookpersonal.data.remote.responses.DataResponse.Jadwal) r11     // Catch:{ Exception -> 0x0057 }
            java.lang.String r11 = r11.getBatasAwalJamIstirahatMulai()     // Catch:{ Exception -> 0x0057 }
            if (r11 == 0) goto L_0x0304
            boolean r11 = d8.l.N(r11)     // Catch:{ Exception -> 0x0057 }
            if (r11 == 0) goto L_0x02e5
            goto L_0x0304
        L_0x02e5:
            java.lang.Object r11 = r0.get(r10)     // Catch:{ Exception -> 0x0057 }
            id.masook.masookpersonal.data.remote.responses.DataResponse$Jadwal r11 = (id.masook.masookpersonal.data.remote.responses.DataResponse.Jadwal) r11     // Catch:{ Exception -> 0x0057 }
            java.lang.String r11 = r11.getBatasAwalJamIstirahatMulai()     // Catch:{ Exception -> 0x0057 }
            java.util.Date r11 = W6.e.d(r11, r5)     // Catch:{ Exception -> 0x0057 }
            java.lang.String r11 = r11.toString()     // Catch:{ Exception -> 0x0057 }
            kotlin.jvm.internal.k.e(r11, r15)     // Catch:{ Exception -> 0x0057 }
            java.lang.String r11 = r11.substring(r14, r13)     // Catch:{ Exception -> 0x0057 }
            kotlin.jvm.internal.k.e(r11, r12)     // Catch:{ Exception -> 0x0057 }
        L_0x0301:
            r35 = r11
            goto L_0x030f
        L_0x0304:
            java.lang.Object r11 = r0.get(r10)     // Catch:{ Exception -> 0x0057 }
            id.masook.masookpersonal.data.remote.responses.DataResponse$Jadwal r11 = (id.masook.masookpersonal.data.remote.responses.DataResponse.Jadwal) r11     // Catch:{ Exception -> 0x0057 }
            java.lang.String r11 = r11.getBatasAwalJamIstirahatMulai()     // Catch:{ Exception -> 0x0057 }
            goto L_0x0301
        L_0x030f:
            java.lang.Object r11 = r0.get(r10)     // Catch:{ Exception -> 0x0057 }
            id.masook.masookpersonal.data.remote.responses.DataResponse$Jadwal r11 = (id.masook.masookpersonal.data.remote.responses.DataResponse.Jadwal) r11     // Catch:{ Exception -> 0x0057 }
            java.lang.String r11 = r11.getBatasAwalJamIstirahatSelesai()     // Catch:{ Exception -> 0x0057 }
            if (r11 == 0) goto L_0x0341
            boolean r11 = d8.l.N(r11)     // Catch:{ Exception -> 0x0057 }
            if (r11 == 0) goto L_0x0322
            goto L_0x0341
        L_0x0322:
            java.lang.Object r11 = r0.get(r10)     // Catch:{ Exception -> 0x0057 }
            id.masook.masookpersonal.data.remote.responses.DataResponse$Jadwal r11 = (id.masook.masookpersonal.data.remote.responses.DataResponse.Jadwal) r11     // Catch:{ Exception -> 0x0057 }
            java.lang.String r11 = r11.getBatasAwalJamIstirahatSelesai()     // Catch:{ Exception -> 0x0057 }
            java.util.Date r11 = W6.e.d(r11, r5)     // Catch:{ Exception -> 0x0057 }
            java.lang.String r11 = r11.toString()     // Catch:{ Exception -> 0x0057 }
            kotlin.jvm.internal.k.e(r11, r15)     // Catch:{ Exception -> 0x0057 }
            java.lang.String r11 = r11.substring(r14, r13)     // Catch:{ Exception -> 0x0057 }
            kotlin.jvm.internal.k.e(r11, r12)     // Catch:{ Exception -> 0x0057 }
        L_0x033e:
            r36 = r11
            goto L_0x034c
        L_0x0341:
            java.lang.Object r11 = r0.get(r10)     // Catch:{ Exception -> 0x0057 }
            id.masook.masookpersonal.data.remote.responses.DataResponse$Jadwal r11 = (id.masook.masookpersonal.data.remote.responses.DataResponse.Jadwal) r11     // Catch:{ Exception -> 0x0057 }
            java.lang.String r11 = r11.getBatasAwalJamIstirahatSelesai()     // Catch:{ Exception -> 0x0057 }
            goto L_0x033e
        L_0x034c:
            java.lang.Object r11 = r0.get(r10)     // Catch:{ Exception -> 0x0057 }
            id.masook.masookpersonal.data.remote.responses.DataResponse$Jadwal r11 = (id.masook.masookpersonal.data.remote.responses.DataResponse.Jadwal) r11     // Catch:{ Exception -> 0x0057 }
            java.lang.String r11 = r11.getBatasAkhirJamIstirahatMulai()     // Catch:{ Exception -> 0x0057 }
            if (r11 == 0) goto L_0x037e
            boolean r11 = d8.l.N(r11)     // Catch:{ Exception -> 0x0057 }
            if (r11 == 0) goto L_0x035f
            goto L_0x037e
        L_0x035f:
            java.lang.Object r11 = r0.get(r10)     // Catch:{ Exception -> 0x0057 }
            id.masook.masookpersonal.data.remote.responses.DataResponse$Jadwal r11 = (id.masook.masookpersonal.data.remote.responses.DataResponse.Jadwal) r11     // Catch:{ Exception -> 0x0057 }
            java.lang.String r11 = r11.getBatasAkhirJamIstirahatMulai()     // Catch:{ Exception -> 0x0057 }
            java.util.Date r11 = W6.e.d(r11, r5)     // Catch:{ Exception -> 0x0057 }
            java.lang.String r11 = r11.toString()     // Catch:{ Exception -> 0x0057 }
            kotlin.jvm.internal.k.e(r11, r15)     // Catch:{ Exception -> 0x0057 }
            java.lang.String r11 = r11.substring(r14, r13)     // Catch:{ Exception -> 0x0057 }
            kotlin.jvm.internal.k.e(r11, r12)     // Catch:{ Exception -> 0x0057 }
        L_0x037b:
            r37 = r11
            goto L_0x0389
        L_0x037e:
            java.lang.Object r11 = r0.get(r10)     // Catch:{ Exception -> 0x0057 }
            id.masook.masookpersonal.data.remote.responses.DataResponse$Jadwal r11 = (id.masook.masookpersonal.data.remote.responses.DataResponse.Jadwal) r11     // Catch:{ Exception -> 0x0057 }
            java.lang.String r11 = r11.getBatasAkhirJamIstirahatMulai()     // Catch:{ Exception -> 0x0057 }
            goto L_0x037b
        L_0x0389:
            java.lang.Object r11 = r0.get(r10)     // Catch:{ Exception -> 0x0057 }
            id.masook.masookpersonal.data.remote.responses.DataResponse$Jadwal r11 = (id.masook.masookpersonal.data.remote.responses.DataResponse.Jadwal) r11     // Catch:{ Exception -> 0x0057 }
            java.lang.String r11 = r11.getBatasAkhirJamIstirahatSelesai()     // Catch:{ Exception -> 0x0057 }
            if (r11 == 0) goto L_0x03bb
            boolean r11 = d8.l.N(r11)     // Catch:{ Exception -> 0x0057 }
            if (r11 == 0) goto L_0x039c
            goto L_0x03bb
        L_0x039c:
            java.lang.Object r11 = r0.get(r10)     // Catch:{ Exception -> 0x0057 }
            id.masook.masookpersonal.data.remote.responses.DataResponse$Jadwal r11 = (id.masook.masookpersonal.data.remote.responses.DataResponse.Jadwal) r11     // Catch:{ Exception -> 0x0057 }
            java.lang.String r11 = r11.getBatasAkhirJamIstirahatSelesai()     // Catch:{ Exception -> 0x0057 }
            java.util.Date r11 = W6.e.d(r11, r5)     // Catch:{ Exception -> 0x0057 }
            java.lang.String r11 = r11.toString()     // Catch:{ Exception -> 0x0057 }
            kotlin.jvm.internal.k.e(r11, r15)     // Catch:{ Exception -> 0x0057 }
            java.lang.String r11 = r11.substring(r14, r13)     // Catch:{ Exception -> 0x0057 }
            kotlin.jvm.internal.k.e(r11, r12)     // Catch:{ Exception -> 0x0057 }
        L_0x03b8:
            r38 = r11
            goto L_0x03c6
        L_0x03bb:
            java.lang.Object r11 = r0.get(r10)     // Catch:{ Exception -> 0x0057 }
            id.masook.masookpersonal.data.remote.responses.DataResponse$Jadwal r11 = (id.masook.masookpersonal.data.remote.responses.DataResponse.Jadwal) r11     // Catch:{ Exception -> 0x0057 }
            java.lang.String r11 = r11.getBatasAkhirJamIstirahatSelesai()     // Catch:{ Exception -> 0x0057 }
            goto L_0x03b8
        L_0x03c6:
            java.lang.Object r11 = r0.get(r10)     // Catch:{ Exception -> 0x0057 }
            id.masook.masookpersonal.data.remote.responses.DataResponse$Jadwal r11 = (id.masook.masookpersonal.data.remote.responses.DataResponse.Jadwal) r11     // Catch:{ Exception -> 0x0057 }
            java.lang.String r11 = r11.getJamToleransiIstirahatMulai()     // Catch:{ Exception -> 0x0057 }
            if (r11 == 0) goto L_0x03f8
            boolean r11 = d8.l.N(r11)     // Catch:{ Exception -> 0x0057 }
            if (r11 == 0) goto L_0x03d9
            goto L_0x03f8
        L_0x03d9:
            java.lang.Object r11 = r0.get(r10)     // Catch:{ Exception -> 0x0057 }
            id.masook.masookpersonal.data.remote.responses.DataResponse$Jadwal r11 = (id.masook.masookpersonal.data.remote.responses.DataResponse.Jadwal) r11     // Catch:{ Exception -> 0x0057 }
            java.lang.String r11 = r11.getJamToleransiIstirahatMulai()     // Catch:{ Exception -> 0x0057 }
            java.util.Date r11 = W6.e.d(r11, r5)     // Catch:{ Exception -> 0x0057 }
            java.lang.String r11 = r11.toString()     // Catch:{ Exception -> 0x0057 }
            kotlin.jvm.internal.k.e(r11, r15)     // Catch:{ Exception -> 0x0057 }
            java.lang.String r11 = r11.substring(r14, r13)     // Catch:{ Exception -> 0x0057 }
            kotlin.jvm.internal.k.e(r11, r12)     // Catch:{ Exception -> 0x0057 }
        L_0x03f5:
            r46 = r11
            goto L_0x0403
        L_0x03f8:
            java.lang.Object r11 = r0.get(r10)     // Catch:{ Exception -> 0x0057 }
            id.masook.masookpersonal.data.remote.responses.DataResponse$Jadwal r11 = (id.masook.masookpersonal.data.remote.responses.DataResponse.Jadwal) r11     // Catch:{ Exception -> 0x0057 }
            java.lang.String r11 = r11.getJamToleransiIstirahatMulai()     // Catch:{ Exception -> 0x0057 }
            goto L_0x03f5
        L_0x0403:
            java.lang.Object r11 = r0.get(r10)     // Catch:{ Exception -> 0x0057 }
            id.masook.masookpersonal.data.remote.responses.DataResponse$Jadwal r11 = (id.masook.masookpersonal.data.remote.responses.DataResponse.Jadwal) r11     // Catch:{ Exception -> 0x0057 }
            java.lang.String r11 = r11.getJamToleransiIstirahatSelesai()     // Catch:{ Exception -> 0x0057 }
            if (r11 == 0) goto L_0x0435
            boolean r11 = d8.l.N(r11)     // Catch:{ Exception -> 0x0057 }
            if (r11 == 0) goto L_0x0416
            goto L_0x0435
        L_0x0416:
            java.lang.Object r11 = r0.get(r10)     // Catch:{ Exception -> 0x0057 }
            id.masook.masookpersonal.data.remote.responses.DataResponse$Jadwal r11 = (id.masook.masookpersonal.data.remote.responses.DataResponse.Jadwal) r11     // Catch:{ Exception -> 0x0057 }
            java.lang.String r11 = r11.getJamToleransiIstirahatSelesai()     // Catch:{ Exception -> 0x0057 }
            java.util.Date r11 = W6.e.d(r11, r5)     // Catch:{ Exception -> 0x0057 }
            java.lang.String r11 = r11.toString()     // Catch:{ Exception -> 0x0057 }
            kotlin.jvm.internal.k.e(r11, r15)     // Catch:{ Exception -> 0x0057 }
            java.lang.String r11 = r11.substring(r14, r13)     // Catch:{ Exception -> 0x0057 }
            kotlin.jvm.internal.k.e(r11, r12)     // Catch:{ Exception -> 0x0057 }
        L_0x0432:
            r47 = r11
            goto L_0x0440
        L_0x0435:
            java.lang.Object r11 = r0.get(r10)     // Catch:{ Exception -> 0x0057 }
            id.masook.masookpersonal.data.remote.responses.DataResponse$Jadwal r11 = (id.masook.masookpersonal.data.remote.responses.DataResponse.Jadwal) r11     // Catch:{ Exception -> 0x0057 }
            java.lang.String r11 = r11.getJamToleransiIstirahatSelesai()     // Catch:{ Exception -> 0x0057 }
            goto L_0x0432
        L_0x0440:
            L5.f r11 = new L5.f     // Catch:{ Exception -> 0x0057 }
            long r12 = (long) r10     // Catch:{ Exception -> 0x0057 }
            java.lang.Long r14 = new java.lang.Long     // Catch:{ Exception -> 0x0057 }
            r14.<init>(r12)     // Catch:{ Exception -> 0x0057 }
            java.lang.Object r12 = r0.get(r10)     // Catch:{ Exception -> 0x0057 }
            id.masook.masookpersonal.data.remote.responses.DataResponse$Jadwal r12 = (id.masook.masookpersonal.data.remote.responses.DataResponse.Jadwal) r12     // Catch:{ Exception -> 0x0057 }
            java.lang.Long r18 = r12.getJadwalDetailId()     // Catch:{ Exception -> 0x0057 }
            java.lang.Object r12 = r0.get(r10)     // Catch:{ Exception -> 0x0057 }
            id.masook.masookpersonal.data.remote.responses.DataResponse$Jadwal r12 = (id.masook.masookpersonal.data.remote.responses.DataResponse.Jadwal) r12     // Catch:{ Exception -> 0x0057 }
            java.lang.String r20 = r12.getHari()     // Catch:{ Exception -> 0x0057 }
            java.lang.Object r12 = r0.get(r10)     // Catch:{ Exception -> 0x0057 }
            id.masook.masookpersonal.data.remote.responses.DataResponse$Jadwal r12 = (id.masook.masookpersonal.data.remote.responses.DataResponse.Jadwal) r12     // Catch:{ Exception -> 0x0057 }
            java.lang.Integer r27 = r12.getToleransiDatang()     // Catch:{ Exception -> 0x0057 }
            java.lang.Object r12 = r0.get(r10)     // Catch:{ Exception -> 0x0057 }
            id.masook.masookpersonal.data.remote.responses.DataResponse$Jadwal r12 = (id.masook.masookpersonal.data.remote.responses.DataResponse.Jadwal) r12     // Catch:{ Exception -> 0x0057 }
            java.lang.Integer r28 = r12.getToleransiPulang()     // Catch:{ Exception -> 0x0057 }
            java.lang.Object r12 = r0.get(r10)     // Catch:{ Exception -> 0x0057 }
            id.masook.masookpersonal.data.remote.responses.DataResponse$Jadwal r12 = (id.masook.masookpersonal.data.remote.responses.DataResponse.Jadwal) r12     // Catch:{ Exception -> 0x0057 }
            java.lang.Integer r29 = r12.getToleransiIstirahatMulai()     // Catch:{ Exception -> 0x0057 }
            java.lang.Object r12 = r0.get(r10)     // Catch:{ Exception -> 0x0057 }
            id.masook.masookpersonal.data.remote.responses.DataResponse$Jadwal r12 = (id.masook.masookpersonal.data.remote.responses.DataResponse.Jadwal) r12     // Catch:{ Exception -> 0x0057 }
            java.lang.Integer r30 = r12.getToleransiIstirahatSelesai()     // Catch:{ Exception -> 0x0057 }
            java.lang.Object r12 = r0.get(r10)     // Catch:{ Exception -> 0x0057 }
            id.masook.masookpersonal.data.remote.responses.DataResponse$Jadwal r12 = (id.masook.masookpersonal.data.remote.responses.DataResponse.Jadwal) r12     // Catch:{ Exception -> 0x0057 }
            java.lang.Long r39 = r12.getKonfigurasiJadwalId()     // Catch:{ Exception -> 0x0057 }
            java.lang.Object r12 = r0.get(r10)     // Catch:{ Exception -> 0x0057 }
            id.masook.masookpersonal.data.remote.responses.DataResponse$Jadwal r12 = (id.masook.masookpersonal.data.remote.responses.DataResponse.Jadwal) r12     // Catch:{ Exception -> 0x0057 }
            java.lang.Integer r40 = r12.getKTipeJadwal()     // Catch:{ Exception -> 0x0057 }
            java.lang.Object r12 = r0.get(r10)     // Catch:{ Exception -> 0x0057 }
            id.masook.masookpersonal.data.remote.responses.DataResponse$Jadwal r12 = (id.masook.masookpersonal.data.remote.responses.DataResponse.Jadwal) r12     // Catch:{ Exception -> 0x0057 }
            java.lang.Long r41 = r12.getUserId()     // Catch:{ Exception -> 0x0057 }
            java.lang.Object r12 = r0.get(r10)     // Catch:{ Exception -> 0x0057 }
            id.masook.masookpersonal.data.remote.responses.DataResponse$Jadwal r12 = (id.masook.masookpersonal.data.remote.responses.DataResponse.Jadwal) r12     // Catch:{ Exception -> 0x0057 }
            java.lang.Double r42 = r12.getLatitude()     // Catch:{ Exception -> 0x0057 }
            java.lang.Object r12 = r0.get(r10)     // Catch:{ Exception -> 0x0057 }
            id.masook.masookpersonal.data.remote.responses.DataResponse$Jadwal r12 = (id.masook.masookpersonal.data.remote.responses.DataResponse.Jadwal) r12     // Catch:{ Exception -> 0x0057 }
            java.lang.Double r43 = r12.getLongitude()     // Catch:{ Exception -> 0x0057 }
            java.lang.Object r12 = r0.get(r10)     // Catch:{ Exception -> 0x0057 }
            id.masook.masookpersonal.data.remote.responses.DataResponse$Jadwal r12 = (id.masook.masookpersonal.data.remote.responses.DataResponse.Jadwal) r12     // Catch:{ Exception -> 0x0057 }
            java.lang.Boolean r44 = r12.isRadius()     // Catch:{ Exception -> 0x0057 }
            java.lang.Object r12 = r0.get(r10)     // Catch:{ Exception -> 0x0057 }
            id.masook.masookpersonal.data.remote.responses.DataResponse$Jadwal r12 = (id.masook.masookpersonal.data.remote.responses.DataResponse.Jadwal) r12     // Catch:{ Exception -> 0x0057 }
            java.lang.Double r45 = r12.getRadius()     // Catch:{ Exception -> 0x0057 }
            java.lang.Object r12 = r0.get(r10)     // Catch:{ Exception -> 0x0057 }
            id.masook.masookpersonal.data.remote.responses.DataResponse$Jadwal r12 = (id.masook.masookpersonal.data.remote.responses.DataResponse.Jadwal) r12     // Catch:{ Exception -> 0x0057 }
            id.masook.masookpersonal.data.remote.responses.DataResponse$KonfigurasiJadwal r12 = r12.getKonfigurasiJadwal()     // Catch:{ Exception -> 0x0057 }
            if (r12 == 0) goto L_0x04dd
            java.lang.Integer r12 = r12.getKJenisPresensi()     // Catch:{ Exception -> 0x0057 }
            r48 = r12
            goto L_0x04df
        L_0x04dd:
            r48 = r7
        L_0x04df:
            java.lang.Integer r12 = new java.lang.Integer     // Catch:{ Exception -> 0x0057 }
            r13 = r52
            r12.<init>(r13)     // Catch:{ Exception -> 0x0057 }
            r16 = r11
            r17 = r14
            r19 = r51
            r49 = r12
            r16.<init>(r17, r18, r19, r20, r21, r22, r23, r24, r25, r26, r27, r28, r29, r30, r31, r32, r33, r34, r35, r36, r37, r38, r39, r40, r41, r42, r43, r44, r45, r46, r47, r48, r49)     // Catch:{ Exception -> 0x0057 }
            r8.add(r11)     // Catch:{ Exception -> 0x0057 }
            int r10 = r10 + 1
            goto L_0x0066
        L_0x04f8:
            J5.b r0 = r1.f6233b     // Catch:{ Exception -> 0x0057 }
            r3.f6222d = r2     // Catch:{ Exception -> 0x0057 }
            r3.f6225g = r6     // Catch:{ Exception -> 0x0057 }
            K5.i r0 = r0.f3166c     // Catch:{ Exception -> 0x0057 }
            I4.w r0 = (I4.w) r0     // Catch:{ Exception -> 0x0057 }
            java.lang.Object r0 = r0.insert(r8, r3)     // Catch:{ Exception -> 0x0057 }
            if (r0 != r4) goto L_0x0509
            goto L_0x050b
        L_0x0509:
            H7.r r0 = H7.r.f2055a     // Catch:{ Exception -> 0x0057 }
        L_0x050b:
            if (r0 != r4) goto L_0x050e
            return r4
        L_0x050e:
            r3 = r2
        L_0x050f:
            java.lang.Boolean r0 = java.lang.Boolean.TRUE     // Catch:{ Exception -> 0x0030 }
            r3.h(r0)     // Catch:{ Exception -> 0x0030 }
            goto L_0x051d
        L_0x0515:
            r0.printStackTrace()
            java.lang.Boolean r0 = java.lang.Boolean.FALSE
            r3.h(r0)
        L_0x051d:
            return r3
        */
        throw new UnsupportedOperationException("Method not decompiled: W5.l.e(java.lang.String, int, java.util.ArrayList, N7.c):java.lang.Object");
    }
}
