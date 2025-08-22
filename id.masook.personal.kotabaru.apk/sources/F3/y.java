package F3;

import android.view.View;
import com.google.android.material.navigation.NavigationView;

public final class y extends v {

    /* renamed from: f  reason: collision with root package name */
    public boolean f1291f = false;

    /* renamed from: g  reason: collision with root package name */
    public float f1292g = 0.0f;

    public y(NavigationView navigationView) {
        d(navigationView);
    }

    private void d(View view) {
        view.setOutlineProvider(new x(this, 0));
    }

    /* JADX WARNING: Removed duplicated region for block: B:60:0x0107  */
    /* JADX WARNING: Removed duplicated region for block: B:61:0x010b  */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final void a(com.google.android.material.navigation.NavigationView r10) {
        /*
            r9 = this;
            F3.k r0 = r9.f1286c
            r1 = 0
            if (r0 == 0) goto L_0x0011
            android.graphics.RectF r2 = r9.f1287d
            if (r2 != 0) goto L_0x000a
            goto L_0x0011
        L_0x000a:
            F3.c r0 = r0.f1248f
            float r0 = r0.a(r2)
            goto L_0x0012
        L_0x0011:
            r0 = 0
        L_0x0012:
            r9.f1292g = r0
            android.graphics.RectF r0 = r9.f1287d
            boolean r0 = r0.isEmpty()
            r2 = 0
            if (r0 != 0) goto L_0x0029
            F3.k r0 = r9.f1286c
            if (r0 != 0) goto L_0x0022
            goto L_0x0029
        L_0x0022:
            android.graphics.RectF r3 = r9.f1287d
            boolean r0 = r0.e(r3)
            goto L_0x002a
        L_0x0029:
            r0 = 0
        L_0x002a:
            r3 = 1
            if (r0 != 0) goto L_0x00f6
            android.graphics.RectF r0 = r9.f1287d
            boolean r0 = r0.isEmpty()
            if (r0 != 0) goto L_0x00f7
            F3.k r0 = r9.f1286c
            if (r0 == 0) goto L_0x00f7
            boolean r4 = r9.f1285b
            if (r4 == 0) goto L_0x00f7
            android.graphics.RectF r4 = r9.f1287d
            boolean r0 = r0.e(r4)
            if (r0 != 0) goto L_0x00f7
            F3.k r0 = r9.f1286c
            B8.g r4 = r0.f1243a
            boolean r4 = r4 instanceof F3.i
            if (r4 == 0) goto L_0x00f7
            B8.g r4 = r0.f1244b
            boolean r4 = r4 instanceof F3.i
            if (r4 == 0) goto L_0x00f7
            B8.g r4 = r0.f1246d
            boolean r4 = r4 instanceof F3.i
            if (r4 == 0) goto L_0x00f7
            B8.g r4 = r0.f1245c
            boolean r4 = r4 instanceof F3.i
            if (r4 == 0) goto L_0x00f7
            android.graphics.RectF r4 = r9.f1287d
            F3.c r0 = r0.f1247e
            float r0 = r0.a(r4)
            F3.k r4 = r9.f1286c
            F3.c r4 = r4.f1248f
            android.graphics.RectF r5 = r9.f1287d
            float r4 = r4.a(r5)
            F3.k r5 = r9.f1286c
            F3.c r5 = r5.f1250h
            android.graphics.RectF r6 = r9.f1287d
            float r5 = r5.a(r6)
            F3.k r6 = r9.f1286c
            F3.c r6 = r6.f1249g
            android.graphics.RectF r7 = r9.f1287d
            float r6 = r6.a(r7)
            int r7 = (r0 > r1 ? 1 : (r0 == r1 ? 0 : -1))
            if (r7 != 0) goto L_0x00a2
            int r8 = (r5 > r1 ? 1 : (r5 == r1 ? 0 : -1))
            if (r8 != 0) goto L_0x00a2
            int r8 = (r4 > r6 ? 1 : (r4 == r6 ? 0 : -1))
            if (r8 != 0) goto L_0x00a2
            android.graphics.RectF r0 = r9.f1287d
            float r1 = r0.left
            float r1 = r1 - r4
            float r2 = r0.top
            float r5 = r0.right
            float r6 = r0.bottom
            r0.set(r1, r2, r5, r6)
            r9.f1292g = r4
            goto L_0x00f6
        L_0x00a2:
            if (r7 != 0) goto L_0x00bd
            int r7 = (r4 > r1 ? 1 : (r4 == r1 ? 0 : -1))
            if (r7 != 0) goto L_0x00bd
            int r7 = (r5 > r6 ? 1 : (r5 == r6 ? 0 : -1))
            if (r7 != 0) goto L_0x00bd
            android.graphics.RectF r0 = r9.f1287d
            float r1 = r0.left
            float r2 = r0.top
            float r2 = r2 - r5
            float r4 = r0.right
            float r6 = r0.bottom
            r0.set(r1, r2, r4, r6)
            r9.f1292g = r5
            goto L_0x00f6
        L_0x00bd:
            int r7 = (r4 > r1 ? 1 : (r4 == r1 ? 0 : -1))
            if (r7 != 0) goto L_0x00da
            int r7 = (r6 > r1 ? 1 : (r6 == r1 ? 0 : -1))
            if (r7 != 0) goto L_0x00da
            int r7 = (r0 > r5 ? 1 : (r0 == r5 ? 0 : -1))
            if (r7 != 0) goto L_0x00da
            android.graphics.RectF r1 = r9.f1287d
            float r2 = r1.left
            float r4 = r1.top
            float r5 = r1.right
            float r5 = r5 + r0
            float r6 = r1.bottom
            r1.set(r2, r4, r5, r6)
            r9.f1292g = r0
            goto L_0x00f6
        L_0x00da:
            int r5 = (r5 > r1 ? 1 : (r5 == r1 ? 0 : -1))
            if (r5 != 0) goto L_0x00f7
            int r1 = (r6 > r1 ? 1 : (r6 == r1 ? 0 : -1))
            if (r1 != 0) goto L_0x00f7
            int r1 = (r0 > r4 ? 1 : (r0 == r4 ? 0 : -1))
            if (r1 != 0) goto L_0x00f7
            android.graphics.RectF r1 = r9.f1287d
            float r2 = r1.left
            float r4 = r1.top
            float r5 = r1.right
            float r6 = r1.bottom
            float r6 = r6 + r0
            r1.set(r2, r4, r5, r6)
            r9.f1292g = r0
        L_0x00f6:
            r2 = 1
        L_0x00f7:
            r9.f1291f = r2
            boolean r0 = r9.b()
            r0 = r0 ^ r3
            r10.setClipToOutline(r0)
            boolean r0 = r9.b()
            if (r0 == 0) goto L_0x010b
            r10.invalidate()
            goto L_0x010e
        L_0x010b:
            r10.invalidateOutline()
        L_0x010e:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: F3.y.a(com.google.android.material.navigation.NavigationView):void");
    }

    public final boolean b() {
        if (!this.f1291f || this.f1284a) {
            return true;
        }
        return false;
    }
}
