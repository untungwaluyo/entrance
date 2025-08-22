package J1;

import H1.e;
import N1.q;
import android.util.Log;
import io.sentry.internal.debugmeta.c;
import java.io.IOException;
import java.util.ArrayList;

public final class D implements h, g {

    /* renamed from: a  reason: collision with root package name */
    public final i f2958a;

    /* renamed from: b  reason: collision with root package name */
    public final k f2959b;

    /* renamed from: c  reason: collision with root package name */
    public volatile int f2960c;

    /* renamed from: d  reason: collision with root package name */
    public volatile e f2961d;

    /* renamed from: e  reason: collision with root package name */
    public volatile Object f2962e;

    /* renamed from: f  reason: collision with root package name */
    public volatile q f2963f;

    /* renamed from: g  reason: collision with root package name */
    public volatile f f2964g;

    public D(i iVar, k kVar) {
        this.f2958a = iVar;
        this.f2959b = kVar;
    }

    public final void a(e eVar, Object obj, com.bumptech.glide.load.data.e eVar2, int i6, e eVar3) {
        this.f2959b.a(eVar, obj, eVar2, this.f2963f.f4238c.f(), eVar);
    }

    public final boolean b() {
        if (this.f2962e != null) {
            Object obj = this.f2962e;
            this.f2962e = null;
            try {
                if (!d(obj)) {
                    return true;
                }
            } catch (IOException unused) {
                Log.isLoggable("SourceGenerator", 3);
            }
        }
        if (this.f2961d != null && this.f2961d.b()) {
            return true;
        }
        this.f2961d = null;
        this.f2963f = null;
        boolean z9 = false;
        while (!z9 && this.f2960c < this.f2958a.b().size()) {
            ArrayList b9 = this.f2958a.b();
            int i6 = this.f2960c;
            this.f2960c = i6 + 1;
            this.f2963f = (q) b9.get(i6);
            if (this.f2963f != null && (this.f2958a.f2996p.a(this.f2963f.f4238c.f()) || this.f2958a.c(this.f2963f.f4238c.a()) != null)) {
                this.f2963f.f4238c.g(this.f2958a.f2995o, new c(26, this, this.f2963f, false));
                z9 = true;
            }
        }
        return z9;
    }

    public final void c(e eVar, Exception exc, com.bumptech.glide.load.data.e eVar2, int i6) {
        this.f2959b.c(eVar, exc, eVar2, this.f2963f.f4238c.f());
    }

    public final void cancel() {
        q qVar = this.f2963f;
        if (qVar != null) {
            qVar.f4238c.cancel();
        }
    }

    /* JADX WARNING: Removed duplicated region for block: B:23:0x00a7  */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final boolean d(java.lang.Object r13) {
        /*
            r12 = this;
            java.lang.String r0 = "SourceGenerator"
            int r1 = d2.h.f15662a
            android.os.SystemClock.elapsedRealtimeNanos()
            r1 = 0
            J1.i r2 = r12.f2958a     // Catch:{ all -> 0x0052 }
            com.bumptech.glide.e r2 = r2.f2984c     // Catch:{ all -> 0x0052 }
            com.bumptech.glide.i r2 = r2.b()     // Catch:{ all -> 0x0052 }
            com.bumptech.glide.load.data.g r2 = r2.h(r13)     // Catch:{ all -> 0x0052 }
            java.lang.Object r3 = r2.a()     // Catch:{ all -> 0x0052 }
            J1.i r4 = r12.f2958a     // Catch:{ all -> 0x0052 }
            H1.b r4 = r4.d(r3)     // Catch:{ all -> 0x0052 }
            C.c r5 = new C.c     // Catch:{ all -> 0x0052 }
            J1.i r6 = r12.f2958a     // Catch:{ all -> 0x0052 }
            H1.h r6 = r6.f2990i     // Catch:{ all -> 0x0052 }
            r7 = 5
            r5.<init>(r4, r3, r6, r7)     // Catch:{ all -> 0x0052 }
            J1.f r3 = new J1.f     // Catch:{ all -> 0x0052 }
            N1.q r6 = r12.f2963f     // Catch:{ all -> 0x0052 }
            H1.e r6 = r6.f4236a     // Catch:{ all -> 0x0052 }
            J1.i r7 = r12.f2958a     // Catch:{ all -> 0x0052 }
            H1.e r8 = r7.f2994n     // Catch:{ all -> 0x0052 }
            r3.<init>(r6, r8)     // Catch:{ all -> 0x0052 }
            F2.h r6 = r7.f2989h     // Catch:{ all -> 0x0052 }
            L1.a r6 = r6.a()     // Catch:{ all -> 0x0052 }
            r6.n(r3, r5)     // Catch:{ all -> 0x0052 }
            r5 = 2
            boolean r5 = android.util.Log.isLoggable(r0, r5)     // Catch:{ all -> 0x0052 }
            if (r5 == 0) goto L_0x0054
            r3.toString()     // Catch:{ all -> 0x0052 }
            r13.toString()     // Catch:{ all -> 0x0052 }
            r4.toString()     // Catch:{ all -> 0x0052 }
            android.os.SystemClock.elapsedRealtimeNanos()     // Catch:{ all -> 0x0052 }
            goto L_0x0054
        L_0x0052:
            r13 = move-exception
            goto L_0x00a5
        L_0x0054:
            java.io.File r4 = r6.j(r3)     // Catch:{ all -> 0x0052 }
            r5 = 1
            if (r4 == 0) goto L_0x0076
            r12.f2964g = r3     // Catch:{ all -> 0x0052 }
            J1.e r13 = new J1.e     // Catch:{ all -> 0x0052 }
            N1.q r0 = r12.f2963f     // Catch:{ all -> 0x0052 }
            H1.e r0 = r0.f4236a     // Catch:{ all -> 0x0052 }
            java.util.List r0 = java.util.Collections.singletonList(r0)     // Catch:{ all -> 0x0052 }
            J1.i r2 = r12.f2958a     // Catch:{ all -> 0x0052 }
            r13.<init>(r0, r2, r12)     // Catch:{ all -> 0x0052 }
            r12.f2961d = r13     // Catch:{ all -> 0x0052 }
            N1.q r13 = r12.f2963f
            com.bumptech.glide.load.data.e r13 = r13.f4238c
            r13.b()
            return r5
        L_0x0076:
            r3 = 3
            boolean r0 = android.util.Log.isLoggable(r0, r3)     // Catch:{ all -> 0x0052 }
            if (r0 == 0) goto L_0x0085
            J1.f r0 = r12.f2964g     // Catch:{ all -> 0x0052 }
            java.util.Objects.toString(r0)     // Catch:{ all -> 0x0052 }
            r13.toString()     // Catch:{ all -> 0x0052 }
        L_0x0085:
            J1.k r6 = r12.f2959b     // Catch:{ all -> 0x00a3 }
            N1.q r13 = r12.f2963f     // Catch:{ all -> 0x00a3 }
            H1.e r7 = r13.f4236a     // Catch:{ all -> 0x00a3 }
            java.lang.Object r8 = r2.a()     // Catch:{ all -> 0x00a3 }
            N1.q r13 = r12.f2963f     // Catch:{ all -> 0x00a3 }
            com.bumptech.glide.load.data.e r9 = r13.f4238c     // Catch:{ all -> 0x00a3 }
            N1.q r13 = r12.f2963f     // Catch:{ all -> 0x00a3 }
            com.bumptech.glide.load.data.e r13 = r13.f4238c     // Catch:{ all -> 0x00a3 }
            int r10 = r13.f()     // Catch:{ all -> 0x00a3 }
            N1.q r13 = r12.f2963f     // Catch:{ all -> 0x00a3 }
            H1.e r11 = r13.f4236a     // Catch:{ all -> 0x00a3 }
            r6.a(r7, r8, r9, r10, r11)     // Catch:{ all -> 0x00a3 }
            return r1
        L_0x00a3:
            r13 = move-exception
            r1 = 1
        L_0x00a5:
            if (r1 != 0) goto L_0x00ae
            N1.q r0 = r12.f2963f
            com.bumptech.glide.load.data.e r0 = r0.f4238c
            r0.b()
        L_0x00ae:
            throw r13
        */
        throw new UnsupportedOperationException("Method not decompiled: J1.D.d(java.lang.Object):boolean");
    }
}
