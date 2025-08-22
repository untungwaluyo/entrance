package s1;

import C1.a;
import android.graphics.PointF;
import io.sentry.internal.debugmeta.c;
import java.util.ArrayList;
import java.util.Collections;

public final class o extends e {

    /* renamed from: i  reason: collision with root package name */
    public final PointF f23168i = new PointF();
    public final PointF j = new PointF();

    /* renamed from: k  reason: collision with root package name */
    public final i f23169k;

    /* renamed from: l  reason: collision with root package name */
    public final i f23170l;

    /* renamed from: m  reason: collision with root package name */
    public c f23171m;

    /* renamed from: n  reason: collision with root package name */
    public c f23172n;

    public o(i iVar, i iVar2) {
        super(Collections.emptyList());
        this.f23169k = iVar;
        this.f23170l = iVar2;
        i(this.f23142d);
    }

    public final Object e() {
        return l();
    }

    public final /* bridge */ /* synthetic */ Object f(a aVar, float f9) {
        return l();
    }

    public final void i(float f9) {
        i iVar = this.f23169k;
        iVar.i(f9);
        i iVar2 = this.f23170l;
        iVar2.i(f9);
        this.f23168i.set(((Float) iVar.e()).floatValue(), ((Float) iVar2.e()).floatValue());
        int i6 = 0;
        while (true) {
            ArrayList arrayList = this.f23139a;
            if (i6 < arrayList.size()) {
                ((C1710a) arrayList.get(i6)).b();
                i6++;
            } else {
                return;
            }
        }
    }

    /* JADX WARNING: Removed duplicated region for block: B:12:0x003e  */
    /* JADX WARNING: Removed duplicated region for block: B:21:0x0078  */
    /* JADX WARNING: Removed duplicated region for block: B:22:0x007e  */
    /* JADX WARNING: Removed duplicated region for block: B:24:0x0087  */
    /* JADX WARNING: Removed duplicated region for block: B:25:0x008f  */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final android.graphics.PointF l() {
        /*
            r12 = this;
            io.sentry.internal.debugmeta.c r0 = r12.f23171m
            r1 = 0
            if (r0 == 0) goto L_0x0039
            s1.i r0 = r12.f23169k
            s1.b r2 = r0.f23141c
            C1.a r2 = r2.e()
            if (r2 == 0) goto L_0x0039
            java.lang.Float r3 = r2.f521h
            io.sentry.internal.debugmeta.c r4 = r12.f23171m
            float r5 = r2.f520g
            if (r3 != 0) goto L_0x0019
            r6 = r5
            goto L_0x001e
        L_0x0019:
            float r3 = r3.floatValue()
            r6 = r3
        L_0x001e:
            java.lang.Object r3 = r2.f515b
            r7 = r3
            java.lang.Float r7 = (java.lang.Float) r7
            java.lang.Object r2 = r2.f516c
            r8 = r2
            java.lang.Float r8 = (java.lang.Float) r8
            float r9 = r0.c()
            float r10 = r0.d()
            float r11 = r0.f23142d
            java.lang.Object r0 = r4.t(r5, r6, r7, r8, r9, r10, r11)
            java.lang.Float r0 = (java.lang.Float) r0
            goto L_0x003a
        L_0x0039:
            r0 = r1
        L_0x003a:
            io.sentry.internal.debugmeta.c r2 = r12.f23172n
            if (r2 == 0) goto L_0x0071
            s1.i r2 = r12.f23170l
            s1.b r3 = r2.f23141c
            C1.a r3 = r3.e()
            if (r3 == 0) goto L_0x0071
            java.lang.Float r1 = r3.f521h
            io.sentry.internal.debugmeta.c r4 = r12.f23172n
            float r5 = r3.f520g
            if (r1 != 0) goto L_0x0052
            r6 = r5
            goto L_0x0057
        L_0x0052:
            float r1 = r1.floatValue()
            r6 = r1
        L_0x0057:
            java.lang.Object r1 = r3.f515b
            r7 = r1
            java.lang.Float r7 = (java.lang.Float) r7
            java.lang.Object r1 = r3.f516c
            r8 = r1
            java.lang.Float r8 = (java.lang.Float) r8
            float r9 = r2.c()
            float r10 = r2.d()
            float r11 = r2.f23142d
            java.lang.Object r1 = r4.t(r5, r6, r7, r8, r9, r10, r11)
            java.lang.Float r1 = (java.lang.Float) r1
        L_0x0071:
            android.graphics.PointF r2 = r12.f23168i
            android.graphics.PointF r3 = r12.j
            r4 = 0
            if (r0 != 0) goto L_0x007e
            float r0 = r2.x
            r3.set(r0, r4)
            goto L_0x0085
        L_0x007e:
            float r0 = r0.floatValue()
            r3.set(r0, r4)
        L_0x0085:
            if (r1 != 0) goto L_0x008f
            float r0 = r3.x
            float r1 = r2.y
            r3.set(r0, r1)
            goto L_0x0098
        L_0x008f:
            float r0 = r3.x
            float r1 = r1.floatValue()
            r3.set(r0, r1)
        L_0x0098:
            return r3
        */
        throw new UnsupportedOperationException("Method not decompiled: s1.o.l():android.graphics.PointF");
    }
}
