package Q5;

import J5.b;
import androidx.lifecycle.C;
import androidx.lifecycle.F;
import id.masook.masookpersonal.data.remote.api.APIServices;
import kotlin.jvm.internal.k;

public final class h {

    /* renamed from: a  reason: collision with root package name */
    public final APIServices f4854a;

    /* renamed from: b  reason: collision with root package name */
    public final b f4855b;

    /* renamed from: c  reason: collision with root package name */
    public final F f4856c = new C();

    /* renamed from: d  reason: collision with root package name */
    public final F f4857d = new C();

    /* renamed from: e  reason: collision with root package name */
    public final F f4858e = new C();

    /* renamed from: f  reason: collision with root package name */
    public final F f4859f = new C();

    /* JADX WARNING: type inference failed for: r2v1, types: [androidx.lifecycle.F, androidx.lifecycle.C] */
    /* JADX WARNING: type inference failed for: r2v2, types: [androidx.lifecycle.F, androidx.lifecycle.C] */
    /* JADX WARNING: type inference failed for: r2v3, types: [androidx.lifecycle.F, androidx.lifecycle.C] */
    /* JADX WARNING: type inference failed for: r2v4, types: [androidx.lifecycle.F, androidx.lifecycle.C] */
    public h(APIServices aPIServices, b bVar) {
        k.f(aPIServices, "apiServices");
        k.f(bVar, "dbManager");
        this.f4854a = aPIServices;
        this.f4855b = bVar;
        new C();
    }

    /* JADX WARNING: Removed duplicated region for block: B:14:0x0031  */
    /* JADX WARNING: Removed duplicated region for block: B:8:0x0021  */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final java.lang.Object a(N7.c r5) {
        /*
            r4 = this;
            boolean r0 = r5 instanceof Q5.b
            if (r0 == 0) goto L_0x0013
            r0 = r5
            Q5.b r0 = (Q5.b) r0
            int r1 = r0.f4822f
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L_0x0013
            int r1 = r1 - r2
            r0.f4822f = r1
            goto L_0x0018
        L_0x0013:
            Q5.b r0 = new Q5.b
            r0.<init>(r4, r5)
        L_0x0018:
            java.lang.Object r5 = r0.f4820d
            M7.a r1 = M7.a.f4149a
            int r2 = r0.f4822f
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
            J5.b r5 = r4.f4855b     // Catch:{ Exception -> 0x0027 }
            r0.f4822f = r3     // Catch:{ Exception -> 0x0027 }
            K5.a r5 = r5.f3164a     // Catch:{ Exception -> 0x0027 }
            io.sentry.internal.debugmeta.c r5 = (io.sentry.internal.debugmeta.c) r5     // Catch:{ Exception -> 0x0027 }
            java.lang.Object r5 = r5.getAllAktivitasManual(r0)     // Catch:{ Exception -> 0x0027 }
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
        throw new UnsupportedOperationException("Method not decompiled: Q5.h.a(N7.c):java.lang.Object");
    }

    /* JADX WARNING: Removed duplicated region for block: B:14:0x0031  */
    /* JADX WARNING: Removed duplicated region for block: B:8:0x0021  */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final java.lang.Object b(N7.c r5) {
        /*
            r4 = this;
            boolean r0 = r5 instanceof Q5.c
            if (r0 == 0) goto L_0x0013
            r0 = r5
            Q5.c r0 = (Q5.c) r0
            int r1 = r0.f4825f
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L_0x0013
            int r1 = r1 - r2
            r0.f4825f = r1
            goto L_0x0018
        L_0x0013:
            Q5.c r0 = new Q5.c
            r0.<init>(r4, r5)
        L_0x0018:
            java.lang.Object r5 = r0.f4823d
            M7.a r1 = M7.a.f4149a
            int r2 = r0.f4825f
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
            J5.b r5 = r4.f4855b     // Catch:{ Exception -> 0x0027 }
            r0.f4825f = r3     // Catch:{ Exception -> 0x0027 }
            K5.r r5 = r5.f3169f     // Catch:{ Exception -> 0x0027 }
            K5.h r5 = (K5.h) r5     // Catch:{ Exception -> 0x0027 }
            java.lang.Object r5 = r5.getPresensiWithAktivitas(r0)     // Catch:{ Exception -> 0x0027 }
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
        throw new UnsupportedOperationException("Method not decompiled: Q5.h.b(N7.c):java.lang.Object");
    }

    /* JADX WARNING: type inference failed for: r6v3, types: [androidx.lifecycle.F, androidx.lifecycle.C] */
    /* JADX WARNING: Removed duplicated region for block: B:15:0x0035  */
    /* JADX WARNING: Removed duplicated region for block: B:8:0x0021  */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final java.lang.Object c(L5.a r5, N7.c r6) {
        /*
            r4 = this;
            boolean r0 = r6 instanceof Q5.f
            if (r0 == 0) goto L_0x0013
            r0 = r6
            Q5.f r0 = (Q5.f) r0
            int r1 = r0.f4841h
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L_0x0013
            int r1 = r1 - r2
            r0.f4841h = r1
            goto L_0x0018
        L_0x0013:
            Q5.f r0 = new Q5.f
            r0.<init>(r4, r6)
        L_0x0018:
            java.lang.Object r6 = r0.f4839f
            M7.a r1 = M7.a.f4149a
            int r2 = r0.f4841h
            r3 = 1
            if (r2 == 0) goto L_0x0035
            if (r2 != r3) goto L_0x002d
            androidx.lifecycle.F r5 = r0.f4838e
            androidx.lifecycle.F r0 = r0.f4837d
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
            J5.b r2 = r4.f4855b     // Catch:{ Exception -> 0x0059 }
            r0.f4837d = r6     // Catch:{ Exception -> 0x0059 }
            r0.f4838e = r6     // Catch:{ Exception -> 0x0059 }
            r0.f4841h = r3     // Catch:{ Exception -> 0x0059 }
            K5.a r2 = r2.f3164a     // Catch:{ Exception -> 0x0059 }
            io.sentry.internal.debugmeta.c r2 = (io.sentry.internal.debugmeta.c) r2     // Catch:{ Exception -> 0x0059 }
            java.lang.Object r5 = r2.insert(r5, r0)     // Catch:{ Exception -> 0x0059 }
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
            Q5.a r5 = new Q5.a
            r5.<init>(r0)
            return r5
        */
        throw new UnsupportedOperationException("Method not decompiled: Q5.h.c(L5.a, N7.c):java.lang.Object");
    }
}
