package Q1;

import H1.h;
import H1.j;
import android.content.res.Resources;
import android.net.Uri;
import java.io.InputStream;

/* renamed from: Q1.a  reason: case insensitive filesystem */
public final class C0149a implements j {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ int f4689a;

    /* renamed from: b  reason: collision with root package name */
    public final Object f4690b;

    /* renamed from: c  reason: collision with root package name */
    public final Object f4691c;

    public /* synthetic */ C0149a(Object obj, Object obj2, int i6) {
        this.f4689a = i6;
        this.f4690b = obj;
        this.f4691c = obj2;
    }

    /* JADX WARNING: type inference failed for: r2v3, types: [java.io.InputStream] */
    /* JADX WARNING: Multi-variable type inference failed */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final J1.z a(java.lang.Object r10, int r11, int r12, H1.h r13) {
        /*
            r9 = this;
            int r0 = r9.f4689a
            switch(r0) {
                case 0: goto L_0x0083;
                case 1: goto L_0x0064;
                default: goto L_0x0005;
            }
        L_0x0005:
            java.io.InputStream r10 = (java.io.InputStream) r10
            boolean r0 = r10 instanceof Q1.y
            if (r0 == 0) goto L_0x000f
            Q1.y r10 = (Q1.y) r10
            r0 = 0
            goto L_0x001b
        L_0x000f:
            Q1.y r0 = new Q1.y
            java.lang.Object r1 = r9.f4691c
            K1.f r1 = (K1.f) r1
            r0.<init>(r10, r1)
            r10 = 1
            r10 = r0
            r0 = 1
        L_0x001b:
            java.util.ArrayDeque r1 = d2.e.f15657c
            monitor-enter(r1)
            java.lang.Object r2 = r1.poll()     // Catch:{ all -> 0x0061 }
            d2.e r2 = (d2.e) r2     // Catch:{ all -> 0x0061 }
            monitor-exit(r1)     // Catch:{ all -> 0x0061 }
            if (r2 != 0) goto L_0x002c
            d2.e r2 = new d2.e
            r2.<init>()
        L_0x002c:
            r2.f15658a = r10
            com.google.protobuf.a r1 = new com.google.protobuf.a
            r1.<init>(r2)
            K5.h r8 = new K5.h
            r3 = 18
            r8.<init>((java.lang.Object) r10, (java.lang.Object) r2, (int) r3)
            java.lang.Object r3 = r9.f4690b     // Catch:{ all -> 0x0057 }
            Q1.r r3 = (Q1.r) r3     // Catch:{ all -> 0x0057 }
            C.c r4 = new C.c     // Catch:{ all -> 0x0057 }
            java.util.ArrayList r5 = r3.f4728d     // Catch:{ all -> 0x0057 }
            K1.f r6 = r3.f4727c     // Catch:{ all -> 0x0057 }
            r4.<init>((com.google.protobuf.C0652a) r1, (java.util.ArrayList) r5, (K1.f) r6)     // Catch:{ all -> 0x0057 }
            r5 = r11
            r6 = r12
            r7 = r13
            Q1.d r11 = r3.a(r4, r5, r6, r7, r8)     // Catch:{ all -> 0x0057 }
            r2.b()
            if (r0 == 0) goto L_0x0056
            r10.b()
        L_0x0056:
            return r11
        L_0x0057:
            r11 = move-exception
            r2.b()
            if (r0 == 0) goto L_0x0060
            r10.b()
        L_0x0060:
            throw r11
        L_0x0061:
            r10 = move-exception
            monitor-exit(r1)     // Catch:{ all -> 0x0061 }
            throw r10
        L_0x0064:
            android.net.Uri r10 = (android.net.Uri) r10
            java.lang.Object r0 = r9.f4690b
            S1.c r0 = (S1.c) r0
            J1.z r10 = r0.c(r10, r13)
            if (r10 != 0) goto L_0x0072
            r10 = 0
            goto L_0x0082
        L_0x0072:
            S1.b r10 = (S1.b) r10
            java.lang.Object r10 = r10.get()
            android.graphics.drawable.Drawable r10 = (android.graphics.drawable.Drawable) r10
            java.lang.Object r13 = r9.f4691c
            K1.a r13 = (K1.a) r13
            Q1.d r10 = Q1.t.a(r13, r10, r11, r12)
        L_0x0082:
            return r10
        L_0x0083:
            java.lang.Object r0 = r9.f4690b
            H1.j r0 = (H1.j) r0
            J1.z r10 = r0.a(r10, r11, r12, r13)
            if (r10 != 0) goto L_0x008f
            r10 = 0
            goto L_0x0099
        L_0x008f:
            Q1.d r11 = new Q1.d
            java.lang.Object r12 = r9.f4691c
            android.content.res.Resources r12 = (android.content.res.Resources) r12
            r11.<init>((android.content.res.Resources) r12, (J1.z) r10)
            r10 = r11
        L_0x0099:
            return r10
        */
        throw new UnsupportedOperationException("Method not decompiled: Q1.C0149a.a(java.lang.Object, int, int, H1.h):J1.z");
    }

    public final boolean b(Object obj, h hVar) {
        switch (this.f4689a) {
            case 0:
                return ((j) this.f4690b).b(obj, hVar);
            case 1:
                return "android.resource".equals(((Uri) obj).getScheme());
            default:
                InputStream inputStream = (InputStream) obj;
                ((r) this.f4690b).getClass();
                return true;
        }
    }

    public C0149a(Resources resources, j jVar) {
        this.f4689a = 0;
        this.f4691c = resources;
        this.f4690b = jVar;
    }
}
