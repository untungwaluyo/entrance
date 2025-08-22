package Q4;

import L7.d;
import L7.j;
import com.facebook.stetho.websocket.CloseCodes;
import f0.C0901h;
import f8.C0966w;
import j0.b;
import j0.f;
import kotlin.jvm.internal.k;

public final class n {

    /* renamed from: c  reason: collision with root package name */
    public static final f f4812c = new f("firebase_sessions_enabled");

    /* renamed from: d  reason: collision with root package name */
    public static final f f4813d = new f("firebase_sessions_sampling_rate");

    /* renamed from: e  reason: collision with root package name */
    public static final f f4814e = new f("firebase_sessions_restart_timeout");

    /* renamed from: f  reason: collision with root package name */
    public static final f f4815f = new f("firebase_sessions_cache_duration");

    /* renamed from: g  reason: collision with root package name */
    public static final f f4816g = new f("firebase_sessions_cache_updated_time");

    /* renamed from: a  reason: collision with root package name */
    public final C0901h f4817a;

    /* renamed from: b  reason: collision with root package name */
    public h f4818b;

    public n(C0901h hVar) {
        k.f(hVar, "dataStore");
        this.f4817a = hVar;
        Object unused = C0966w.u(j.f3822a, new k(this, (d) null));
    }

    public static final void a(n nVar, b bVar) {
        nVar.getClass();
        nVar.f4818b = new h((Boolean) bVar.c(f4812c), (Double) bVar.c(f4813d), (Integer) bVar.c(f4814e), (Integer) bVar.c(f4815f), (Long) bVar.c(f4816g));
    }

    public final boolean b() {
        Integer num;
        h hVar = this.f4818b;
        if (hVar == null) {
            k.m("sessionConfigs");
            throw null;
        } else if (hVar != null) {
            Long l5 = hVar.f4795e;
            if (l5 == null || (num = hVar.f4794d) == null || (System.currentTimeMillis() - l5.longValue()) / ((long) CloseCodes.NORMAL_CLOSURE) >= ((long) num.intValue())) {
                return true;
            }
            return false;
        } else {
            k.m("sessionConfigs");
            throw null;
        }
    }

    /* JADX WARNING: Removed duplicated region for block: B:14:0x0031  */
    /* JADX WARNING: Removed duplicated region for block: B:8:0x0021  */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final java.lang.Object c(j0.f r6, java.lang.Object r7, N7.c r8) {
        /*
            r5 = this;
            boolean r0 = r8 instanceof Q4.l
            if (r0 == 0) goto L_0x0013
            r0 = r8
            Q4.l r0 = (Q4.l) r0
            int r1 = r0.f4807f
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L_0x0013
            int r1 = r1 - r2
            r0.f4807f = r1
            goto L_0x0018
        L_0x0013:
            Q4.l r0 = new Q4.l
            r0.<init>(r5, r8)
        L_0x0018:
            java.lang.Object r8 = r0.f4805d
            M7.a r1 = M7.a.f4149a
            int r2 = r0.f4807f
            r3 = 1
            if (r2 == 0) goto L_0x0031
            if (r2 != r3) goto L_0x0029
            com.bumptech.glide.c.p(r8)     // Catch:{ IOException -> 0x0027 }
            goto L_0x004d
        L_0x0027:
            r6 = move-exception
            goto L_0x004a
        L_0x0029:
            java.lang.IllegalStateException r6 = new java.lang.IllegalStateException
            java.lang.String r7 = "call to 'resume' before 'invoke' with coroutine"
            r6.<init>(r7)
            throw r6
        L_0x0031:
            com.bumptech.glide.c.p(r8)
            f0.h r8 = r5.f4817a     // Catch:{ IOException -> 0x0027 }
            Q4.m r2 = new Q4.m     // Catch:{ IOException -> 0x0027 }
            r4 = 0
            r2.<init>(r7, r6, r5, r4)     // Catch:{ IOException -> 0x0027 }
            r0.f4807f = r3     // Catch:{ IOException -> 0x0027 }
            j0.h r6 = new j0.h     // Catch:{ IOException -> 0x0027 }
            r6.<init>(r2, r4)     // Catch:{ IOException -> 0x0027 }
            java.lang.Object r6 = r8.a(r6, r0)     // Catch:{ IOException -> 0x0027 }
            if (r6 != r1) goto L_0x004d
            return r1
        L_0x004a:
            r6.toString()
        L_0x004d:
            H7.r r6 = H7.r.f2055a
            return r6
        */
        throw new UnsupportedOperationException("Method not decompiled: Q4.n.c(j0.f, java.lang.Object, N7.c):java.lang.Object");
    }
}
