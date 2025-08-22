package c0;

import E2.e;
import H0.N;
import android.content.Context;
import android.view.MotionEvent;
import android.view.VelocityTracker;
import android.view.View;
import android.view.ViewConfiguration;
import android.view.ViewGroup;
import android.view.ViewParent;
import android.widget.OverScroller;
import androidx.core.view.ViewCompat;
import c1.K;
import com.facebook.stetho.websocket.CloseCodes;
import java.util.Arrays;

public final class d {
    public static final N x = new N(3);

    /* renamed from: a  reason: collision with root package name */
    public int f8928a;

    /* renamed from: b  reason: collision with root package name */
    public int f8929b;

    /* renamed from: c  reason: collision with root package name */
    public int f8930c = -1;

    /* renamed from: d  reason: collision with root package name */
    public float[] f8931d;

    /* renamed from: e  reason: collision with root package name */
    public float[] f8932e;

    /* renamed from: f  reason: collision with root package name */
    public float[] f8933f;

    /* renamed from: g  reason: collision with root package name */
    public float[] f8934g;

    /* renamed from: h  reason: collision with root package name */
    public int[] f8935h;

    /* renamed from: i  reason: collision with root package name */
    public int[] f8936i;
    public int[] j;

    /* renamed from: k  reason: collision with root package name */
    public int f8937k;

    /* renamed from: l  reason: collision with root package name */
    public VelocityTracker f8938l;

    /* renamed from: m  reason: collision with root package name */
    public final float f8939m;

    /* renamed from: n  reason: collision with root package name */
    public float f8940n;

    /* renamed from: o  reason: collision with root package name */
    public int f8941o;

    /* renamed from: p  reason: collision with root package name */
    public final int f8942p;

    /* renamed from: q  reason: collision with root package name */
    public int f8943q;

    /* renamed from: r  reason: collision with root package name */
    public final OverScroller f8944r;

    /* renamed from: s  reason: collision with root package name */
    public final K f8945s;

    /* renamed from: t  reason: collision with root package name */
    public View f8946t;

    /* renamed from: u  reason: collision with root package name */
    public boolean f8947u;

    /* renamed from: v  reason: collision with root package name */
    public final ViewGroup f8948v;

    /* renamed from: w  reason: collision with root package name */
    public final e f8949w = new e((Object) this, 20);

    public d(Context context, ViewGroup viewGroup, K k2) {
        if (viewGroup == null) {
            throw new IllegalArgumentException("Parent view may not be null");
        } else if (k2 != null) {
            this.f8948v = viewGroup;
            this.f8945s = k2;
            ViewConfiguration viewConfiguration = ViewConfiguration.get(context);
            int i6 = (int) ((context.getResources().getDisplayMetrics().density * 20.0f) + 0.5f);
            this.f8942p = i6;
            this.f8941o = i6;
            this.f8929b = viewConfiguration.getScaledTouchSlop();
            this.f8939m = (float) viewConfiguration.getScaledMaximumFlingVelocity();
            this.f8940n = (float) viewConfiguration.getScaledMinimumFlingVelocity();
            this.f8944r = new OverScroller(context, x);
        } else {
            throw new IllegalArgumentException("Callback may not be null");
        }
    }

    public final void a() {
        this.f8930c = -1;
        float[] fArr = this.f8931d;
        if (fArr != null) {
            Arrays.fill(fArr, 0.0f);
            Arrays.fill(this.f8932e, 0.0f);
            Arrays.fill(this.f8933f, 0.0f);
            Arrays.fill(this.f8934g, 0.0f);
            Arrays.fill(this.f8935h, 0);
            Arrays.fill(this.f8936i, 0);
            Arrays.fill(this.j, 0);
            this.f8937k = 0;
        }
        VelocityTracker velocityTracker = this.f8938l;
        if (velocityTracker != null) {
            velocityTracker.recycle();
            this.f8938l = null;
        }
    }

    public final void b(View view, int i6) {
        ViewParent parent = view.getParent();
        ViewGroup viewGroup = this.f8948v;
        if (parent == viewGroup) {
            this.f8946t = view;
            this.f8930c = i6;
            this.f8945s.x(view, i6);
            o(1);
            return;
        }
        throw new IllegalArgumentException("captureChildView: parameter must be a descendant of the ViewDragHelper's tracked parent view (" + viewGroup + ")");
    }

    public final boolean c(float f9, float f10, int i6, int i9) {
        float abs = Math.abs(f9);
        float abs2 = Math.abs(f10);
        if ((this.f8935h[i6] & i9) != i9 || (this.f8943q & i9) == 0 || (this.j[i6] & i9) == i9 || (this.f8936i[i6] & i9) == i9) {
            return false;
        }
        float f11 = (float) this.f8929b;
        if (abs <= f11 && abs2 <= f11) {
            return false;
        }
        if (abs < abs2 * 0.5f) {
            this.f8945s.getClass();
        }
        if ((this.f8936i[i6] & i9) != 0 || abs <= ((float) this.f8929b)) {
            return false;
        }
        return true;
    }

    public final boolean d(View view, float f9, float f10) {
        boolean z9;
        boolean z10;
        if (view == null) {
            return false;
        }
        K k2 = this.f8945s;
        if (k2.n(view) > 0) {
            z9 = true;
        } else {
            z9 = false;
        }
        if (k2.o() > 0) {
            z10 = true;
        } else {
            z10 = false;
        }
        if (z9 && z10) {
            float f11 = f10 * f10;
            int i6 = this.f8929b;
            if (f11 + (f9 * f9) > ((float) (i6 * i6))) {
                return true;
            }
            return false;
        } else if (z9) {
            if (Math.abs(f9) > ((float) this.f8929b)) {
                return true;
            }
            return false;
        } else if (!z10 || Math.abs(f10) <= ((float) this.f8929b)) {
            return false;
        } else {
            return true;
        }
    }

    public final void e(int i6) {
        float[] fArr = this.f8931d;
        if (fArr != null) {
            int i9 = this.f8937k;
            int i10 = 1 << i6;
            if ((i9 & i10) != 0) {
                fArr[i6] = 0.0f;
                this.f8932e[i6] = 0.0f;
                this.f8933f[i6] = 0.0f;
                this.f8934g[i6] = 0.0f;
                this.f8935h[i6] = 0;
                this.f8936i[i6] = 0;
                this.j[i6] = 0;
                this.f8937k = (~i10) & i9;
            }
        }
    }

    public final int f(int i6, int i9, int i10) {
        int i11;
        if (i6 == 0) {
            return 0;
        }
        int width = this.f8948v.getWidth();
        float f9 = (float) (width / 2);
        float sin = (((float) Math.sin((double) ((Math.min(1.0f, ((float) Math.abs(i6)) / ((float) width)) - 0.5f) * 0.47123894f))) * f9) + f9;
        int abs = Math.abs(i9);
        if (abs > 0) {
            i11 = Math.round(Math.abs(sin / ((float) abs)) * 1000.0f) * 4;
        } else {
            i11 = (int) (((((float) Math.abs(i6)) / ((float) i10)) + 1.0f) * 256.0f);
        }
        return Math.min(i11, 600);
    }

    public final boolean g() {
        if (this.f8928a == 2) {
            OverScroller overScroller = this.f8944r;
            boolean computeScrollOffset = overScroller.computeScrollOffset();
            int currX = overScroller.getCurrX();
            int currY = overScroller.getCurrY();
            int left = currX - this.f8946t.getLeft();
            int top = currY - this.f8946t.getTop();
            if (left != 0) {
                ViewCompat.N(this.f8946t, left);
            }
            if (top != 0) {
                ViewCompat.O(this.f8946t, top);
            }
            if (!(left == 0 && top == 0)) {
                this.f8945s.z(this.f8946t, currX, currY);
            }
            if (computeScrollOffset && currX == overScroller.getFinalX() && currY == overScroller.getFinalY()) {
                overScroller.abortAnimation();
                computeScrollOffset = false;
            }
            if (!computeScrollOffset) {
                this.f8948v.post(this.f8949w);
            }
        }
        if (this.f8928a == 2) {
            return true;
        }
        return false;
    }

    public final View h(int i6, int i9) {
        ViewGroup viewGroup = this.f8948v;
        for (int childCount = viewGroup.getChildCount() - 1; childCount >= 0; childCount--) {
            this.f8945s.getClass();
            View childAt = viewGroup.getChildAt(childCount);
            if (i6 >= childAt.getLeft() && i6 < childAt.getRight() && i9 >= childAt.getTop() && i9 < childAt.getBottom()) {
                return childAt;
            }
        }
        return null;
    }

    public final boolean i(int i6, int i9, int i10, int i11) {
        float f9;
        float f10;
        float f11;
        float f12;
        int left = this.f8946t.getLeft();
        int top = this.f8946t.getTop();
        int i12 = i6 - left;
        int i13 = i9 - top;
        OverScroller overScroller = this.f8944r;
        if (i12 == 0 && i13 == 0) {
            overScroller.abortAnimation();
            o(0);
            return false;
        }
        View view = this.f8946t;
        int i14 = (int) this.f8940n;
        int i15 = (int) this.f8939m;
        int abs = Math.abs(i10);
        if (abs < i14) {
            i10 = 0;
        } else if (abs > i15) {
            if (i10 > 0) {
                i10 = i15;
            } else {
                i10 = -i15;
            }
        }
        int i16 = (int) this.f8940n;
        int abs2 = Math.abs(i11);
        if (abs2 < i16) {
            i11 = 0;
        } else if (abs2 > i15) {
            if (i11 > 0) {
                i11 = i15;
            } else {
                i11 = -i15;
            }
        }
        int abs3 = Math.abs(i12);
        int abs4 = Math.abs(i13);
        int abs5 = Math.abs(i10);
        int abs6 = Math.abs(i11);
        int i17 = abs5 + abs6;
        int i18 = abs3 + abs4;
        if (i10 != 0) {
            f9 = (float) abs5;
            f10 = (float) i17;
        } else {
            f9 = (float) abs3;
            f10 = (float) i18;
        }
        float f13 = f9 / f10;
        if (i11 != 0) {
            f11 = (float) abs6;
            f12 = (float) i17;
        } else {
            f11 = (float) abs4;
            f12 = (float) i18;
        }
        float f14 = f11 / f12;
        K k2 = this.f8945s;
        overScroller.startScroll(left, top, i12, i13, (int) ((((float) f(i13, i11, k2.o())) * f14) + (((float) f(i12, i10, k2.n(view))) * f13)));
        o(2);
        return true;
    }

    public final void j(MotionEvent motionEvent) {
        boolean z9;
        int i6;
        int actionMasked = motionEvent.getActionMasked();
        int actionIndex = motionEvent.getActionIndex();
        if (actionMasked == 0) {
            a();
        }
        if (this.f8938l == null) {
            this.f8938l = VelocityTracker.obtain();
        }
        this.f8938l.addMovement(motionEvent);
        K k2 = this.f8945s;
        int i9 = 0;
        if (actionMasked == 0) {
            float x9 = motionEvent.getX();
            float y8 = motionEvent.getY();
            int pointerId = motionEvent.getPointerId(0);
            View h5 = h((int) x9, (int) y8);
            m(x9, y8, pointerId);
            s(h5, pointerId);
            if ((this.f8935h[pointerId] & this.f8943q) != 0) {
                k2.u();
            }
        } else if (actionMasked == 1) {
            if (this.f8928a == 1) {
                k();
            }
            a();
        } else if (actionMasked != 2) {
            if (actionMasked == 3) {
                if (this.f8928a == 1) {
                    this.f8947u = true;
                    k2.A(this.f8946t, 0.0f, 0.0f);
                    this.f8947u = false;
                    if (this.f8928a == 1) {
                        o(0);
                    }
                }
                a();
            } else if (actionMasked == 5) {
                int pointerId2 = motionEvent.getPointerId(actionIndex);
                float x10 = motionEvent.getX(actionIndex);
                float y9 = motionEvent.getY(actionIndex);
                m(x10, y9, pointerId2);
                if (this.f8928a == 0) {
                    s(h((int) x10, (int) y9), pointerId2);
                    if ((this.f8935h[pointerId2] & this.f8943q) != 0) {
                        k2.u();
                        return;
                    }
                    return;
                }
                int i10 = (int) x10;
                int i11 = (int) y9;
                View view = this.f8946t;
                if (view != null && i10 >= view.getLeft() && i10 < view.getRight() && i11 >= view.getTop() && i11 < view.getBottom()) {
                    i9 = 1;
                }
                if (i9 != 0) {
                    s(this.f8946t, pointerId2);
                }
            } else if (actionMasked == 6) {
                int pointerId3 = motionEvent.getPointerId(actionIndex);
                if (this.f8928a == 1 && pointerId3 == this.f8930c) {
                    int pointerCount = motionEvent.getPointerCount();
                    while (true) {
                        if (i9 >= pointerCount) {
                            i6 = -1;
                            break;
                        }
                        int pointerId4 = motionEvent.getPointerId(i9);
                        if (pointerId4 != this.f8930c) {
                            View h9 = h((int) motionEvent.getX(i9), (int) motionEvent.getY(i9));
                            View view2 = this.f8946t;
                            if (h9 == view2 && s(view2, pointerId4)) {
                                i6 = this.f8930c;
                                break;
                            }
                        }
                        i9++;
                    }
                    if (i6 == -1) {
                        k();
                    }
                }
                e(pointerId3);
            }
        } else if (this.f8928a == 1) {
            int i12 = this.f8930c;
            if ((this.f8937k & (1 << i12)) != 0) {
                i9 = 1;
            }
            if (i9 != 0) {
                int findPointerIndex = motionEvent.findPointerIndex(i12);
                float x11 = motionEvent.getX(findPointerIndex);
                float y10 = motionEvent.getY(findPointerIndex);
                float[] fArr = this.f8933f;
                int i13 = this.f8930c;
                int i14 = (int) (x11 - fArr[i13]);
                int i15 = (int) (y10 - this.f8934g[i13]);
                int left = this.f8946t.getLeft() + i14;
                int top = this.f8946t.getTop() + i15;
                int left2 = this.f8946t.getLeft();
                int top2 = this.f8946t.getTop();
                if (i14 != 0) {
                    left = k2.f(this.f8946t, left);
                    ViewCompat.N(this.f8946t, left - left2);
                }
                if (i15 != 0) {
                    top = k2.g(this.f8946t, top);
                    ViewCompat.O(this.f8946t, top - top2);
                }
                if (!(i14 == 0 && i15 == 0)) {
                    k2.z(this.f8946t, left, top);
                }
                n(motionEvent);
            }
        } else {
            int pointerCount2 = motionEvent.getPointerCount();
            for (int i16 = 0; i16 < pointerCount2; i16++) {
                int pointerId5 = motionEvent.getPointerId(i16);
                if ((this.f8937k & (1 << pointerId5)) != 0) {
                    z9 = true;
                } else {
                    z9 = false;
                }
                if (z9) {
                    float x12 = motionEvent.getX(i16);
                    float y11 = motionEvent.getY(i16);
                    float f9 = x12 - this.f8931d[pointerId5];
                    float f10 = y11 - this.f8932e[pointerId5];
                    l(f9, f10, pointerId5);
                    if (this.f8928a != 1) {
                        View h10 = h((int) x12, (int) y11);
                        if (d(h10, f9, f10) && s(h10, pointerId5)) {
                            break;
                        }
                    } else {
                        break;
                    }
                }
            }
            n(motionEvent);
        }
    }

    public final void k() {
        VelocityTracker velocityTracker = this.f8938l;
        float f9 = this.f8939m;
        velocityTracker.computeCurrentVelocity(CloseCodes.NORMAL_CLOSURE, f9);
        float xVelocity = this.f8938l.getXVelocity(this.f8930c);
        float f10 = this.f8940n;
        float abs = Math.abs(xVelocity);
        float f11 = 0.0f;
        if (abs < f10) {
            xVelocity = 0.0f;
        } else if (abs > f9) {
            if (xVelocity > 0.0f) {
                xVelocity = f9;
            } else {
                xVelocity = -f9;
            }
        }
        float yVelocity = this.f8938l.getYVelocity(this.f8930c);
        float f12 = this.f8940n;
        float abs2 = Math.abs(yVelocity);
        if (abs2 >= f12) {
            if (abs2 > f9) {
                if (yVelocity <= 0.0f) {
                    f9 = -f9;
                }
                f11 = f9;
            } else {
                f11 = yVelocity;
            }
        }
        this.f8947u = true;
        this.f8945s.A(this.f8946t, xVelocity, f11);
        this.f8947u = false;
        if (this.f8928a == 1) {
            o(0);
        }
    }

    public final void l(float f9, float f10, int i6) {
        boolean c9 = c(f9, f10, i6, 1);
        if (c(f10, f9, i6, 4)) {
            c9 |= true;
        }
        if (c(f9, f10, i6, 2)) {
            c9 |= true;
        }
        if (c(f10, f9, i6, 8)) {
            c9 |= true;
        }
        if (c9) {
            int[] iArr = this.f8936i;
            iArr[i6] = iArr[i6] | c9;
            this.f8945s.t(c9 ? 1 : 0, i6);
        }
    }

    public final void m(float f9, float f10, int i6) {
        float[] fArr = this.f8931d;
        int i9 = 0;
        if (fArr == null || fArr.length <= i6) {
            int i10 = i6 + 1;
            float[] fArr2 = new float[i10];
            float[] fArr3 = new float[i10];
            float[] fArr4 = new float[i10];
            float[] fArr5 = new float[i10];
            int[] iArr = new int[i10];
            int[] iArr2 = new int[i10];
            int[] iArr3 = new int[i10];
            if (fArr != null) {
                System.arraycopy(fArr, 0, fArr2, 0, fArr.length);
                float[] fArr6 = this.f8932e;
                System.arraycopy(fArr6, 0, fArr3, 0, fArr6.length);
                float[] fArr7 = this.f8933f;
                System.arraycopy(fArr7, 0, fArr4, 0, fArr7.length);
                float[] fArr8 = this.f8934g;
                System.arraycopy(fArr8, 0, fArr5, 0, fArr8.length);
                int[] iArr4 = this.f8935h;
                System.arraycopy(iArr4, 0, iArr, 0, iArr4.length);
                int[] iArr5 = this.f8936i;
                System.arraycopy(iArr5, 0, iArr2, 0, iArr5.length);
                int[] iArr6 = this.j;
                System.arraycopy(iArr6, 0, iArr3, 0, iArr6.length);
            }
            this.f8931d = fArr2;
            this.f8932e = fArr3;
            this.f8933f = fArr4;
            this.f8934g = fArr5;
            this.f8935h = iArr;
            this.f8936i = iArr2;
            this.j = iArr3;
        }
        float[] fArr9 = this.f8931d;
        this.f8933f[i6] = f9;
        fArr9[i6] = f9;
        float[] fArr10 = this.f8932e;
        this.f8934g[i6] = f10;
        fArr10[i6] = f10;
        int[] iArr7 = this.f8935h;
        int i11 = (int) f9;
        int i12 = (int) f10;
        ViewGroup viewGroup = this.f8948v;
        if (i11 < viewGroup.getLeft() + this.f8941o) {
            i9 = 1;
        }
        if (i12 < viewGroup.getTop() + this.f8941o) {
            i9 |= 4;
        }
        if (i11 > viewGroup.getRight() - this.f8941o) {
            i9 |= 2;
        }
        if (i12 > viewGroup.getBottom() - this.f8941o) {
            i9 |= 8;
        }
        iArr7[i6] = i9;
        this.f8937k |= 1 << i6;
    }

    public final void n(MotionEvent motionEvent) {
        int pointerCount = motionEvent.getPointerCount();
        for (int i6 = 0; i6 < pointerCount; i6++) {
            int pointerId = motionEvent.getPointerId(i6);
            if ((this.f8937k & (1 << pointerId)) != 0) {
                float x9 = motionEvent.getX(i6);
                float y8 = motionEvent.getY(i6);
                this.f8933f[pointerId] = x9;
                this.f8934g[pointerId] = y8;
            }
        }
    }

    public final void o(int i6) {
        this.f8948v.removeCallbacks(this.f8949w);
        if (this.f8928a != i6) {
            this.f8928a = i6;
            this.f8945s.y(i6);
            if (this.f8928a == 0) {
                this.f8946t = null;
            }
        }
    }

    public final boolean p(int i6, int i9) {
        if (this.f8947u) {
            return i(i6, i9, (int) this.f8938l.getXVelocity(this.f8930c), (int) this.f8938l.getYVelocity(this.f8930c));
        }
        throw new IllegalStateException("Cannot settleCapturedViewAt outside of a call to Callback#onViewReleased");
    }

    /* JADX WARNING: Code restructure failed: missing block: B:44:0x00d4, code lost:
        if (r13 != r12) goto L_0x00dd;
     */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final boolean q(android.view.MotionEvent r19) {
        /*
            r18 = this;
            r0 = r18
            r1 = r19
            int r2 = r19.getActionMasked()
            int r3 = r19.getActionIndex()
            if (r2 != 0) goto L_0x0011
            r18.a()
        L_0x0011:
            android.view.VelocityTracker r4 = r0.f8938l
            if (r4 != 0) goto L_0x001b
            android.view.VelocityTracker r4 = android.view.VelocityTracker.obtain()
            r0.f8938l = r4
        L_0x001b:
            android.view.VelocityTracker r4 = r0.f8938l
            r4.addMovement(r1)
            r4 = 1
            r5 = 2
            r6 = 0
            c1.K r7 = r0.f8945s
            if (r2 == 0) goto L_0x00f9
            if (r2 == r4) goto L_0x00f5
            if (r2 == r5) goto L_0x0071
            r8 = 3
            if (r2 == r8) goto L_0x00f5
            r8 = 5
            if (r2 == r8) goto L_0x003f
            r5 = 6
            if (r2 == r5) goto L_0x0036
            goto L_0x0125
        L_0x0036:
            int r1 = r1.getPointerId(r3)
            r0.e(r1)
            goto L_0x0125
        L_0x003f:
            int r2 = r1.getPointerId(r3)
            float r8 = r1.getX(r3)
            float r1 = r1.getY(r3)
            r0.m(r8, r1, r2)
            int r3 = r0.f8928a
            if (r3 != 0) goto L_0x0060
            int[] r1 = r0.f8935h
            r1 = r1[r2]
            int r2 = r0.f8943q
            r1 = r1 & r2
            if (r1 == 0) goto L_0x0125
            r7.u()
            goto L_0x0125
        L_0x0060:
            if (r3 != r5) goto L_0x0125
            int r3 = (int) r8
            int r1 = (int) r1
            android.view.View r1 = r0.h(r3, r1)
            android.view.View r3 = r0.f8946t
            if (r1 != r3) goto L_0x0125
            r0.s(r1, r2)
            goto L_0x0125
        L_0x0071:
            float[] r2 = r0.f8931d
            if (r2 == 0) goto L_0x0125
            float[] r2 = r0.f8932e
            if (r2 != 0) goto L_0x007b
            goto L_0x0125
        L_0x007b:
            int r2 = r19.getPointerCount()
            r3 = 0
        L_0x0080:
            if (r3 >= r2) goto L_0x00f1
            int r5 = r1.getPointerId(r3)
            int r8 = r0.f8937k
            int r9 = r4 << r5
            r8 = r8 & r9
            if (r8 == 0) goto L_0x00ee
            float r8 = r1.getX(r3)
            float r9 = r1.getY(r3)
            float[] r10 = r0.f8931d
            r10 = r10[r5]
            float r10 = r8 - r10
            float[] r11 = r0.f8932e
            r11 = r11[r5]
            float r11 = r9 - r11
            int r8 = (int) r8
            int r9 = (int) r9
            android.view.View r8 = r0.h(r8, r9)
            if (r8 == 0) goto L_0x00b1
            boolean r9 = r0.d(r8, r10, r11)
            if (r9 == 0) goto L_0x00b1
            r9 = 1
            goto L_0x00b2
        L_0x00b1:
            r9 = 0
        L_0x00b2:
            if (r9 == 0) goto L_0x00dd
            int r12 = r8.getLeft()
            int r13 = (int) r10
            int r13 = r13 + r12
            int r13 = r7.f(r8, r13)
            int r14 = r8.getTop()
            int r15 = (int) r11
            int r15 = r15 + r14
            int r15 = r7.g(r8, r15)
            int r16 = r7.n(r8)
            int r17 = r7.o()
            if (r16 == 0) goto L_0x00d6
            if (r16 <= 0) goto L_0x00dd
            if (r13 != r12) goto L_0x00dd
        L_0x00d6:
            if (r17 == 0) goto L_0x00f1
            if (r17 <= 0) goto L_0x00dd
            if (r15 != r14) goto L_0x00dd
            goto L_0x00f1
        L_0x00dd:
            r0.l(r10, r11, r5)
            int r10 = r0.f8928a
            if (r10 != r4) goto L_0x00e5
            goto L_0x00f1
        L_0x00e5:
            if (r9 == 0) goto L_0x00ee
            boolean r5 = r0.s(r8, r5)
            if (r5 == 0) goto L_0x00ee
            goto L_0x00f1
        L_0x00ee:
            int r3 = r3 + 1
            goto L_0x0080
        L_0x00f1:
            r18.n(r19)
            goto L_0x0125
        L_0x00f5:
            r18.a()
            goto L_0x0125
        L_0x00f9:
            float r2 = r19.getX()
            float r3 = r19.getY()
            int r1 = r1.getPointerId(r6)
            r0.m(r2, r3, r1)
            int r2 = (int) r2
            int r3 = (int) r3
            android.view.View r2 = r0.h(r2, r3)
            android.view.View r3 = r0.f8946t
            if (r2 != r3) goto L_0x0119
            int r3 = r0.f8928a
            if (r3 != r5) goto L_0x0119
            r0.s(r2, r1)
        L_0x0119:
            int[] r2 = r0.f8935h
            r1 = r2[r1]
            int r2 = r0.f8943q
            r1 = r1 & r2
            if (r1 == 0) goto L_0x0125
            r7.u()
        L_0x0125:
            int r1 = r0.f8928a
            if (r1 != r4) goto L_0x012a
            goto L_0x012b
        L_0x012a:
            r4 = 0
        L_0x012b:
            return r4
        */
        throw new UnsupportedOperationException("Method not decompiled: c0.d.q(android.view.MotionEvent):boolean");
    }

    public final boolean r(View view, int i6, int i9) {
        this.f8946t = view;
        this.f8930c = -1;
        boolean i10 = i(i6, i9, 0, 0);
        if (!i10 && this.f8928a == 0 && this.f8946t != null) {
            this.f8946t = null;
        }
        return i10;
    }

    public final boolean s(View view, int i6) {
        if (view == this.f8946t && this.f8930c == i6) {
            return true;
        }
        if (view == null || !this.f8945s.B(view, i6)) {
            return false;
        }
        this.f8930c = i6;
        b(view, i6);
        return true;
    }
}
