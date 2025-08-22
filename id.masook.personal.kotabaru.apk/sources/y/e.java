package Y;

import android.content.res.Resources;
import android.view.View;
import android.view.ViewConfiguration;
import android.view.animation.AccelerateInterpolator;
import android.view.animation.AnimationUtils;
import android.widget.ListView;
import com.facebook.stetho.server.http.HttpStatus;
import p.C1536l0;

public final class e implements View.OnTouchListener {

    /* renamed from: r  reason: collision with root package name */
    public static final int f6412r = ViewConfiguration.getTapTimeout();

    /* renamed from: a  reason: collision with root package name */
    public final a f6413a;

    /* renamed from: b  reason: collision with root package name */
    public final AccelerateInterpolator f6414b = new AccelerateInterpolator();

    /* renamed from: c  reason: collision with root package name */
    public final ListView f6415c;

    /* renamed from: d  reason: collision with root package name */
    public E2.e f6416d;

    /* renamed from: e  reason: collision with root package name */
    public final float[] f6417e;

    /* renamed from: f  reason: collision with root package name */
    public final float[] f6418f;

    /* renamed from: g  reason: collision with root package name */
    public final int f6419g;

    /* renamed from: h  reason: collision with root package name */
    public final int f6420h;

    /* renamed from: i  reason: collision with root package name */
    public final float[] f6421i;
    public final float[] j;

    /* renamed from: k  reason: collision with root package name */
    public final float[] f6422k;

    /* renamed from: l  reason: collision with root package name */
    public boolean f6423l;

    /* renamed from: m  reason: collision with root package name */
    public boolean f6424m;

    /* renamed from: n  reason: collision with root package name */
    public boolean f6425n;

    /* renamed from: o  reason: collision with root package name */
    public boolean f6426o;

    /* renamed from: p  reason: collision with root package name */
    public boolean f6427p;

    /* renamed from: q  reason: collision with root package name */
    public final C1536l0 f6428q;

    /* JADX WARNING: type inference failed for: r1v0, types: [java.lang.Object, Y.a] */
    public e(C1536l0 l0Var) {
        ? obj = new Object();
        obj.f6407e = Long.MIN_VALUE;
        obj.f6409g = -1;
        obj.f6408f = 0;
        this.f6413a = obj;
        float[] fArr = {0.0f, 0.0f};
        this.f6417e = fArr;
        float[] fArr2 = {Float.MAX_VALUE, Float.MAX_VALUE};
        this.f6418f = fArr2;
        float[] fArr3 = {0.0f, 0.0f};
        this.f6421i = fArr3;
        float[] fArr4 = {0.0f, 0.0f};
        this.j = fArr4;
        float[] fArr5 = {Float.MAX_VALUE, Float.MAX_VALUE};
        this.f6422k = fArr5;
        this.f6415c = l0Var;
        float f9 = Resources.getSystem().getDisplayMetrics().density;
        float f10 = ((float) ((int) ((1575.0f * f9) + 0.5f))) / 1000.0f;
        fArr5[0] = f10;
        fArr5[1] = f10;
        float f11 = ((float) ((int) ((f9 * 315.0f) + 0.5f))) / 1000.0f;
        fArr4[0] = f11;
        fArr4[1] = f11;
        this.f6419g = 1;
        fArr2[0] = Float.MAX_VALUE;
        fArr2[1] = Float.MAX_VALUE;
        fArr[0] = 0.2f;
        fArr[1] = 0.2f;
        fArr3[0] = 0.001f;
        fArr3[1] = 0.001f;
        this.f6420h = f6412r;
        obj.f6403a = HttpStatus.HTTP_INTERNAL_SERVER_ERROR;
        obj.f6404b = HttpStatus.HTTP_INTERNAL_SERVER_ERROR;
        this.f6428q = l0Var;
    }

    public static float b(float f9, float f10, float f11) {
        if (f9 > f11) {
            return f11;
        }
        if (f9 < f10) {
            return f10;
        }
        return f9;
    }

    /* JADX WARNING: Removed duplicated region for block: B:10:0x003c A[RETURN] */
    /* JADX WARNING: Removed duplicated region for block: B:11:0x003d  */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final float a(int r4, float r5, float r6, float r7) {
        /*
            r3 = this;
            float[] r0 = r3.f6417e
            r0 = r0[r4]
            float[] r1 = r3.f6418f
            r1 = r1[r4]
            float r0 = r0 * r6
            r2 = 0
            float r0 = b(r0, r2, r1)
            float r1 = r3.c(r5, r0)
            float r6 = r6 - r5
            float r5 = r3.c(r6, r0)
            float r5 = r5 - r1
            android.view.animation.AccelerateInterpolator r6 = r3.f6414b
            int r0 = (r5 > r2 ? 1 : (r5 == r2 ? 0 : -1))
            if (r0 >= 0) goto L_0x0026
            float r5 = -r5
            float r5 = r6.getInterpolation(r5)
            float r5 = -r5
            goto L_0x002e
        L_0x0026:
            int r0 = (r5 > r2 ? 1 : (r5 == r2 ? 0 : -1))
            if (r0 <= 0) goto L_0x0037
            float r5 = r6.getInterpolation(r5)
        L_0x002e:
            r6 = -1082130432(0xffffffffbf800000, float:-1.0)
            r0 = 1065353216(0x3f800000, float:1.0)
            float r5 = b(r5, r6, r0)
            goto L_0x0038
        L_0x0037:
            r5 = 0
        L_0x0038:
            int r6 = (r5 > r2 ? 1 : (r5 == r2 ? 0 : -1))
            if (r6 != 0) goto L_0x003d
            return r2
        L_0x003d:
            float[] r0 = r3.f6421i
            r0 = r0[r4]
            float[] r1 = r3.j
            r1 = r1[r4]
            float[] r2 = r3.f6422k
            r4 = r2[r4]
            float r0 = r0 * r7
            if (r6 <= 0) goto L_0x0054
            float r5 = r5 * r0
            float r4 = b(r5, r1, r4)
            return r4
        L_0x0054:
            float r5 = -r5
            float r5 = r5 * r0
            float r4 = b(r5, r1, r4)
            float r4 = -r4
            return r4
        */
        throw new UnsupportedOperationException("Method not decompiled: Y.e.a(int, float, float, float):float");
    }

    public final float c(float f9, float f10) {
        if (f10 == 0.0f) {
            return 0.0f;
        }
        int i6 = this.f6419g;
        if (i6 == 0 || i6 == 1) {
            if (f9 < f10) {
                if (f9 >= 0.0f) {
                    return 1.0f - (f9 / f10);
                }
                if (!this.f6426o || i6 != 1) {
                    return 0.0f;
                }
                return 1.0f;
            }
        } else if (i6 == 2 && f9 < 0.0f) {
            return f9 / (-f10);
        }
        return 0.0f;
    }

    public final void d() {
        int i6 = 0;
        if (this.f6424m) {
            this.f6426o = false;
            return;
        }
        a aVar = this.f6413a;
        long currentAnimationTimeMillis = AnimationUtils.currentAnimationTimeMillis();
        int i9 = (int) (currentAnimationTimeMillis - aVar.f6407e);
        int i10 = aVar.f6404b;
        if (i9 > i10) {
            i6 = i10;
        } else if (i9 >= 0) {
            i6 = i9;
        }
        aVar.f6411i = i6;
        aVar.f6410h = aVar.a(currentAnimationTimeMillis);
        aVar.f6409g = currentAnimationTimeMillis;
    }

    /* JADX WARNING: Code restructure failed: missing block: B:2:0x0012, code lost:
        r2 = r8.f6428q;
     */
    /* JADX WARNING: Removed duplicated region for block: B:13:0x0049 A[ORIG_RETURN, RETURN, SYNTHETIC] */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final boolean e() {
        /*
            r8 = this;
            Y.a r0 = r8.f6413a
            float r1 = r0.f6406d
            float r2 = java.lang.Math.abs(r1)
            float r1 = r1 / r2
            int r1 = (int) r1
            float r0 = r0.f6405c
            java.lang.Math.abs(r0)
            r0 = 0
            if (r1 == 0) goto L_0x004a
            p.l0 r2 = r8.f6428q
            int r3 = r2.getCount()
            if (r3 != 0) goto L_0x001b
            goto L_0x004a
        L_0x001b:
            int r4 = r2.getChildCount()
            int r5 = r2.getFirstVisiblePosition()
            int r6 = r5 + r4
            r7 = 1
            if (r1 <= 0) goto L_0x003a
            if (r6 < r3) goto L_0x0049
            int r4 = r4 - r7
            android.view.View r1 = r2.getChildAt(r4)
            int r1 = r1.getBottom()
            int r2 = r2.getHeight()
            if (r1 > r2) goto L_0x0049
            goto L_0x004a
        L_0x003a:
            if (r1 >= 0) goto L_0x004a
            if (r5 > 0) goto L_0x0049
            android.view.View r1 = r2.getChildAt(r0)
            int r1 = r1.getTop()
            if (r1 < 0) goto L_0x0049
            goto L_0x004a
        L_0x0049:
            r0 = 1
        L_0x004a:
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: Y.e.e():boolean");
    }

    /* JADX WARNING: Code restructure failed: missing block: B:9:0x0013, code lost:
        if (r0 != 3) goto L_0x007b;
     */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final boolean onTouch(android.view.View r8, android.view.MotionEvent r9) {
        /*
            r7 = this;
            boolean r0 = r7.f6427p
            r1 = 0
            if (r0 != 0) goto L_0x0006
            return r1
        L_0x0006:
            int r0 = r9.getActionMasked()
            r2 = 1
            if (r0 == 0) goto L_0x001a
            if (r0 == r2) goto L_0x0016
            r3 = 2
            if (r0 == r3) goto L_0x001e
            r8 = 3
            if (r0 == r8) goto L_0x0016
            goto L_0x007b
        L_0x0016:
            r7.d()
            goto L_0x007b
        L_0x001a:
            r7.f6425n = r2
            r7.f6423l = r1
        L_0x001e:
            float r0 = r9.getX()
            int r3 = r8.getWidth()
            float r3 = (float) r3
            android.widget.ListView r4 = r7.f6415c
            int r5 = r4.getWidth()
            float r5 = (float) r5
            float r0 = r7.a(r1, r0, r3, r5)
            float r9 = r9.getY()
            int r8 = r8.getHeight()
            float r8 = (float) r8
            int r3 = r4.getHeight()
            float r3 = (float) r3
            float r8 = r7.a(r2, r9, r8, r3)
            Y.a r9 = r7.f6413a
            r9.f6405c = r0
            r9.f6406d = r8
            boolean r8 = r7.f6426o
            if (r8 != 0) goto L_0x007b
            boolean r8 = r7.e()
            if (r8 == 0) goto L_0x007b
            E2.e r8 = r7.f6416d
            if (r8 != 0) goto L_0x0061
            E2.e r8 = new E2.e
            r9 = 9
            r8.<init>((java.lang.Object) r7, (int) r9)
            r7.f6416d = r8
        L_0x0061:
            r7.f6426o = r2
            r7.f6424m = r2
            boolean r8 = r7.f6423l
            if (r8 != 0) goto L_0x0074
            int r8 = r7.f6420h
            if (r8 <= 0) goto L_0x0074
            E2.e r9 = r7.f6416d
            long r5 = (long) r8
            androidx.core.view.ViewCompat.V(r4, r9, r5)
            goto L_0x0079
        L_0x0074:
            E2.e r8 = r7.f6416d
            r8.run()
        L_0x0079:
            r7.f6423l = r2
        L_0x007b:
            return r1
        */
        throw new UnsupportedOperationException("Method not decompiled: Y.e.onTouch(android.view.View, android.view.MotionEvent):boolean");
    }
}
