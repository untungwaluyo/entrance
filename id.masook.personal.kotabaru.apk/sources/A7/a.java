package A7;

import H7.r;
import L7.d;
import N7.j;
import V7.l;
import V7.p;
import f8.C0964u;
import kotlin.jvm.internal.k;
import o7.C1510b;
import o7.e;

public final class a extends j implements p {

    /* renamed from: e  reason: collision with root package name */
    public l f148e;

    /* renamed from: f  reason: collision with root package name */
    public int f149f;

    /* renamed from: g  reason: collision with root package name */
    public final /* synthetic */ e f150g;

    /* renamed from: h  reason: collision with root package name */
    public final /* synthetic */ C1510b f151h;

    /* JADX INFO: super call moved to the top of the method (can break code semantics) */
    public a(e eVar, C1510b bVar, d dVar) {
        super(2, dVar);
        this.f150g = eVar;
        this.f151h = bVar;
    }

    public final d d(d dVar, Object obj) {
        k.g(dVar, "completion");
        C0964u uVar = (C0964u) obj;
        return new a(this.f150g, this.f151h, dVar);
    }

    /* JADX WARNING: Removed duplicated region for block: B:25:0x0066  */
    /* JADX WARNING: Removed duplicated region for block: B:42:0x00da  */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final java.lang.Object g(java.lang.Object r7) {
        /*
            r6 = this;
            M7.a r0 = M7.a.f4149a
            int r1 = r6.f149f
            r2 = 2
            r3 = 1
            if (r1 == 0) goto L_0x002a
            if (r1 == r3) goto L_0x0020
            if (r1 != r2) goto L_0x0018
            V7.l r0 = r6.f148e
            boolean r1 = r7 instanceof H7.h
            if (r1 != 0) goto L_0x0013
            goto L_0x0057
        L_0x0013:
            H7.h r7 = (H7.h) r7
            java.lang.Throwable r7 = r7.f2049a
            throw r7
        L_0x0018:
            java.lang.IllegalStateException r7 = new java.lang.IllegalStateException
            java.lang.String r0 = "call to 'resume' before 'invoke' with coroutine"
            r7.<init>(r0)
            throw r7
        L_0x0020:
            boolean r1 = r7 instanceof H7.h
            if (r1 != 0) goto L_0x0025
            goto L_0x003e
        L_0x0025:
            H7.h r7 = (H7.h) r7
            java.lang.Throwable r7 = r7.f2049a
            throw r7
        L_0x002a:
            boolean r1 = r7 instanceof H7.h
            if (r1 != 0) goto L_0x00e0
            o7.e r7 = r6.f150g
            o7.b r1 = r6.f151h
            r6.f149f = r3
            r7.getClass()
            java.lang.Object r7 = o7.e.a(r7, r1, r6)
            if (r7 != r0) goto L_0x003e
            return r0
        L_0x003e:
            t7.a r7 = (t7.a) r7
            o7.e r1 = r6.f150g
            j7.a r1 = r1.f21350d
            V7.l r1 = r1.f19726e
            o7.b r3 = r6.f151h
            r6.f148e = r1
            r6.f149f = r2
            r3.getClass()
            java.lang.Object r7 = o7.C1510b.d(r3, r7, r6)
            if (r7 != r0) goto L_0x0056
            return r0
        L_0x0056:
            r0 = r1
        L_0x0057:
            o7.b r7 = r6.f151h
            b3.A r1 = r7.j
            r1.getClass()
            b3.C0334A.h()
            q4.b r7 = r7.f21332c
            r1 = 0
            if (r7 == 0) goto L_0x00da
            java.lang.Object r2 = r7.f22361a
            java.util.LinkedHashSet r2 = (java.util.LinkedHashSet) r2
            monitor-enter(r2)
            java.lang.Object r3 = r7.f22361a     // Catch:{ all -> 0x00d7 }
            java.util.LinkedHashSet r3 = (java.util.LinkedHashSet) r3     // Catch:{ all -> 0x00d7 }
            r3.clear()     // Catch:{ all -> 0x00d7 }
            monitor-exit(r2)
            if (r0 != 0) goto L_0x007d
            java.lang.Object r7 = r7.f22364d
            android.hardware.Camera r7 = (android.hardware.Camera) r7
            r7.setPreviewCallbackWithBuffer(r1)
            goto L_0x00cc
        L_0x007d:
            r7.d(r0)
            java.lang.Object r0 = r7.f22364d
            android.hardware.Camera r0 = (android.hardware.Camera) r0
            android.hardware.Camera$Parameters r1 = r0.getParameters()
            java.lang.String r2 = "parameters"
            kotlin.jvm.internal.k.b(r1, r2)
            int r2 = r1.getPreviewFormat()
            r3 = 17
            if (r2 != r3) goto L_0x00cf
            s7.i r2 = new s7.i
            android.hardware.Camera$Size r4 = r1.getPreviewSize()
            int r4 = r4.width
            android.hardware.Camera$Size r5 = r1.getPreviewSize()
            int r5 = r5.height
            r2.<init>(r4, r5)
            r7.f22362b = r2
            android.hardware.Camera$Size r1 = r1.getPreviewSize()
            java.lang.String r2 = "previewSize"
            kotlin.jvm.internal.k.b(r1, r2)
            int r2 = r1.width
            int r1 = r1.height
            int r2 = r2 * r1
            int r1 = android.graphics.ImageFormat.getBitsPerPixel(r3)
            int r1 = r1 * r2
            int r1 = r1 / 8
            byte[] r1 = new byte[r1]
            r0.addCallbackBuffer(r1)
            x7.b r1 = new x7.b
            r1.<init>(r7)
            r0.setPreviewCallbackWithBuffer(r1)
        L_0x00cc:
            H7.r r7 = H7.r.f2055a
            return r7
        L_0x00cf:
            java.lang.UnsupportedOperationException r7 = new java.lang.UnsupportedOperationException
            java.lang.String r0 = "Only NV21 preview format is supported"
            r7.<init>(r0)
            throw r7
        L_0x00d7:
            r7 = move-exception
            monitor-exit(r2)
            throw r7
        L_0x00da:
            java.lang.String r7 = "previewStream"
            kotlin.jvm.internal.k.m(r7)
            throw r1
        L_0x00e0:
            H7.h r7 = (H7.h) r7
            java.lang.Throwable r7 = r7.f2049a
            throw r7
        */
        throw new UnsupportedOperationException("Method not decompiled: A7.a.g(java.lang.Object):java.lang.Object");
    }

    public final Object invoke(Object obj, Object obj2) {
        return ((a) d((d) obj2, obj)).g(r.f2055a);
    }
}
