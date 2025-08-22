package J5;

import I0.I;
import K5.a;
import K5.g;
import K5.i;
import K5.n;
import K5.p;
import K5.r;
import K5.t;
import K5.u;
import K5.x;
import android.content.Context;
import id.masook.masookpersonal.data.local.db.MasookDB;
import k4.u0;
import kotlin.jvm.internal.k;

public final class b {

    /* renamed from: a  reason: collision with root package name */
    public final a f3164a;

    /* renamed from: b  reason: collision with root package name */
    public final g f3165b;

    /* renamed from: c  reason: collision with root package name */
    public final i f3166c;

    /* renamed from: d  reason: collision with root package name */
    public final n f3167d;

    /* renamed from: e  reason: collision with root package name */
    public final p f3168e;

    /* renamed from: f  reason: collision with root package name */
    public final r f3169f;

    /* renamed from: g  reason: collision with root package name */
    public final t f3170g;

    /* renamed from: h  reason: collision with root package name */
    public final u f3171h;

    /* renamed from: i  reason: collision with root package name */
    public final x f3172i;

    public b(Context context) {
        k.f(context, "_context");
        if (MasookDB.f17615m == null) {
            synchronized (kotlin.jvm.internal.u.a(MasookDB.class)) {
                Context applicationContext = context.getApplicationContext();
                k.e(applicationContext, "getApplicationContext(...)");
                I c9 = u0.c(applicationContext, MasookDB.class, "masookdata.db");
                c9.a(MasookDB.f17616n);
                c9.a(MasookDB.f17617o);
                c9.a(MasookDB.f17618p);
                c9.a(MasookDB.f17619q);
                c9.a(MasookDB.f17620r);
                c9.a(MasookDB.f17621s);
                c9.f2191r = false;
                c9.f2192s = true;
                MasookDB.f17615m = (MasookDB) c9.b();
            }
        }
        MasookDB masookDB = MasookDB.f17615m;
        k.c(masookDB);
        this.f3164a = masookDB.v();
        masookDB.w();
        this.f3165b = masookDB.x();
        this.f3166c = masookDB.y();
        this.f3167d = masookDB.z();
        this.f3168e = masookDB.A();
        this.f3169f = masookDB.B();
        this.f3170g = masookDB.C();
        this.f3171h = masookDB.D();
        this.f3172i = masookDB.E();
    }

    /* JADX WARNING: Removed duplicated region for block: B:14:0x0038  */
    /* JADX WARNING: Removed duplicated region for block: B:20:0x004f  */
    /* JADX WARNING: Removed duplicated region for block: B:25:? A[RETURN, SYNTHETIC] */
    /* JADX WARNING: Removed duplicated region for block: B:8:0x0022  */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final java.lang.Object a(int r6, N7.c r7) {
        /*
            r5 = this;
            boolean r0 = r7 instanceof J5.a
            if (r0 == 0) goto L_0x0013
            r0 = r7
            J5.a r0 = (J5.a) r0
            int r1 = r0.f3163g
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L_0x0013
            int r1 = r1 - r2
            r0.f3163g = r1
            goto L_0x0018
        L_0x0013:
            J5.a r0 = new J5.a
            r0.<init>(r5, r7)
        L_0x0018:
            java.lang.Object r7 = r0.f3161e
            M7.a r1 = M7.a.f4149a
            int r2 = r0.f3163g
            r3 = 2
            r4 = 1
            if (r2 == 0) goto L_0x0038
            if (r2 == r4) goto L_0x0032
            if (r2 != r3) goto L_0x002a
            com.bumptech.glide.c.p(r7)
            goto L_0x005f
        L_0x002a:
            java.lang.IllegalStateException r6 = new java.lang.IllegalStateException
            java.lang.String r7 = "call to 'resume' before 'invoke' with coroutine"
            r6.<init>(r7)
            throw r6
        L_0x0032:
            J5.b r6 = r0.f3160d
            com.bumptech.glide.c.p(r7)
            goto L_0x004b
        L_0x0038:
            com.bumptech.glide.c.p(r7)
            r0.f3160d = r5
            r0.f3163g = r4
            K5.i r7 = r5.f3166c
            I4.w r7 = (I4.w) r7
            java.lang.Object r7 = r7.getJadwalUser(r6, r0)
            if (r7 != r1) goto L_0x004a
            return r1
        L_0x004a:
            r6 = r5
        L_0x004b:
            L5.f r7 = (L5.f) r7
            if (r7 != 0) goto L_0x0061
            K5.i r6 = r6.f3166c
            r7 = 0
            r0.f3160d = r7
            r0.f3163g = r3
            I4.w r6 = (I4.w) r6
            java.lang.Object r7 = r6.getJadwalReguler(r0)
            if (r7 != r1) goto L_0x005f
            return r1
        L_0x005f:
            L5.f r7 = (L5.f) r7
        L_0x0061:
            return r7
        */
        throw new UnsupportedOperationException("Method not decompiled: J5.b.a(int, N7.c):java.lang.Object");
    }
}
