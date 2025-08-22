package id.jagr.mod.hanggar.carouselview;

import C5.b;
import I6.B;
import a1.f;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.os.Parcelable;
import android.os.SystemClock;
import android.view.MotionEvent;
import android.view.VelocityTracker;
import android.view.View;
import androidx.viewpager.widget.ViewPager;

public class CirclePageIndicator extends View implements f {

    /* renamed from: a  reason: collision with root package name */
    public float f17572a;

    /* renamed from: b  reason: collision with root package name */
    public final Paint f17573b;

    /* renamed from: c  reason: collision with root package name */
    public final Paint f17574c;

    /* renamed from: d  reason: collision with root package name */
    public final Paint f17575d;

    /* renamed from: e  reason: collision with root package name */
    public ViewPager f17576e;

    /* renamed from: f  reason: collision with root package name */
    public f f17577f;

    /* renamed from: g  reason: collision with root package name */
    public int f17578g;

    /* renamed from: h  reason: collision with root package name */
    public int f17579h;

    /* renamed from: i  reason: collision with root package name */
    public float f17580i;
    public int j;

    /* renamed from: k  reason: collision with root package name */
    public int f17581k;

    /* renamed from: l  reason: collision with root package name */
    public boolean f17582l;

    /* renamed from: m  reason: collision with root package name */
    public boolean f17583m;

    /* renamed from: n  reason: collision with root package name */
    public final int f17584n;

    /* renamed from: o  reason: collision with root package name */
    public float f17585o = -1.0f;

    /* renamed from: p  reason: collision with root package name */
    public int f17586p = -1;

    /* renamed from: q  reason: collision with root package name */
    public boolean f17587q;

    /* JADX WARNING: Illegal instructions before constructor call */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public CirclePageIndicator(android.content.Context r18, android.util.AttributeSet r19) {
        /*
            r17 = this;
            r0 = r17
            r1 = r18
            r2 = r19
            r3 = 2130904421(0x7f030565, float:1.7415688E38)
            r0.<init>(r1, r2, r3)
            android.graphics.Paint r4 = new android.graphics.Paint
            r5 = 1
            r4.<init>(r5)
            r0.f17573b = r4
            android.graphics.Paint r6 = new android.graphics.Paint
            r6.<init>(r5)
            r0.f17574c = r6
            android.graphics.Paint r7 = new android.graphics.Paint
            r7.<init>(r5)
            r0.f17575d = r7
            r8 = -1082130432(0xffffffffbf800000, float:-1.0)
            r0.f17585o = r8
            r8 = -1
            r0.f17586p = r8
            boolean r8 = r17.isInEditMode()
            if (r8 == 0) goto L_0x0031
            goto L_0x00da
        L_0x0031:
            android.content.res.Resources r8 = r17.getResources()
            r9 = 2131034211(0x7f050063, float:1.7678933E38)
            int r9 = r8.getColor(r9)
            r10 = 2131034210(0x7f050062, float:1.7678931E38)
            int r10 = r8.getColor(r10)
            r11 = 2131296262(0x7f090006, float:1.8210436E38)
            int r11 = r8.getInteger(r11)
            r12 = 2131034212(0x7f050064, float:1.7678935E38)
            int r12 = r8.getColor(r12)
            r13 = 2131100410(0x7f0602fa, float:1.78132E38)
            float r13 = r8.getDimension(r13)
            r14 = 2131100409(0x7f0602f9, float:1.7813199E38)
            float r14 = r8.getDimension(r14)
            r15 = 2130968578(0x7f040002, float:1.7545814E38)
            boolean r15 = r8.getBoolean(r15)
            r5 = 2130968579(0x7f040003, float:1.7545816E38)
            boolean r5 = r8.getBoolean(r5)
            int[] r8 = A5.a.f128a
            r16 = r5
            r5 = 0
            android.content.res.TypedArray r2 = r1.obtainStyledAttributes(r2, r8, r3, r5)
            r3 = 2
            boolean r3 = r2.getBoolean(r3, r15)
            r0.f17582l = r3
            int r3 = r2.getInt(r5, r11)
            r0.f17581k = r3
            android.graphics.Paint$Style r3 = android.graphics.Paint.Style.FILL
            r4.setStyle(r3)
            r5 = 4
            int r5 = r2.getColor(r5, r9)
            r4.setColor(r5)
            android.graphics.Paint$Style r4 = android.graphics.Paint.Style.STROKE
            r6.setStyle(r4)
            r4 = 7
            int r4 = r2.getColor(r4, r12)
            r6.setColor(r4)
            r4 = 8
            float r4 = r2.getDimension(r4, r13)
            r6.setStrokeWidth(r4)
            r7.setStyle(r3)
            r3 = 3
            int r3 = r2.getColor(r3, r10)
            r7.setColor(r3)
            r3 = 5
            float r3 = r2.getDimension(r3, r14)
            r0.f17572a = r3
            r3 = 6
            r4 = r16
            boolean r3 = r2.getBoolean(r3, r4)
            r0.f17583m = r3
            r3 = 1
            android.graphics.drawable.Drawable r3 = r2.getDrawable(r3)
            if (r3 == 0) goto L_0x00cb
            r0.setBackgroundDrawable(r3)
        L_0x00cb:
            r2.recycle()
            android.view.ViewConfiguration r1 = android.view.ViewConfiguration.get(r18)
            java.lang.reflect.Method r2 = V.L.f5792a
            int r1 = r1.getScaledPagingTouchSlop()
            r0.f17584n = r1
        L_0x00da:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: id.jagr.mod.hanggar.carouselview.CirclePageIndicator.<init>(android.content.Context, android.util.AttributeSet):void");
    }

    public final void a(int i6) {
        this.j = i6;
        f fVar = this.f17577f;
        if (fVar != null) {
            fVar.a(i6);
        }
    }

    public final void b(int i6) {
        if (this.f17583m || this.j == 0) {
            this.f17578g = i6;
            this.f17579h = i6;
            invalidate();
        }
        f fVar = this.f17577f;
        if (fVar != null) {
            fVar.b(i6);
        }
    }

    public final void c(float f9, int i6, int i9) {
        this.f17578g = i6;
        this.f17580i = f9;
        invalidate();
        f fVar = this.f17577f;
        if (fVar != null) {
            fVar.c(f9, i6, i9);
        }
    }

    public final int d(int i6) {
        ViewPager viewPager;
        int mode = View.MeasureSpec.getMode(i6);
        int size = View.MeasureSpec.getSize(i6);
        if (mode == 1073741824 || (viewPager = this.f17576e) == null) {
            return size;
        }
        int size2 = ((B) viewPager.getAdapter()).f2703g.size();
        float paddingRight = (float) (getPaddingRight() + getPaddingLeft());
        float f9 = this.f17572a;
        int i9 = (int) ((((float) (size2 - 1)) * f9) + (((float) (size2 * 2)) * f9) + paddingRight + 1.0f);
        if (mode == Integer.MIN_VALUE) {
            return Math.min(i9, size);
        }
        return i9;
    }

    public final int e(int i6) {
        int mode = View.MeasureSpec.getMode(i6);
        int size = View.MeasureSpec.getSize(i6);
        if (mode == 1073741824) {
            return size;
        }
        int paddingTop = (int) ((this.f17572a * 2.0f) + ((float) getPaddingTop()) + ((float) getPaddingBottom()) + 1.0f);
        if (mode == Integer.MIN_VALUE) {
            return Math.min(paddingTop, size);
        }
        return paddingTop;
    }

    public int getFillColor() {
        return this.f17575d.getColor();
    }

    public int getOrientation() {
        return this.f17581k;
    }

    public int getPageColor() {
        return this.f17573b.getColor();
    }

    public float getRadius() {
        return this.f17572a;
    }

    public int getStrokeColor() {
        return this.f17574c.getColor();
    }

    public float getStrokeWidth() {
        return this.f17574c.getStrokeWidth();
    }

    public final void onDraw(Canvas canvas) {
        int size;
        int i6;
        int i9;
        int i10;
        int i11;
        int i12;
        float f9;
        float f10;
        super.onDraw(canvas);
        ViewPager viewPager = this.f17576e;
        if (viewPager != null && (size = ((B) viewPager.getAdapter()).f2703g.size()) != 0) {
            if (this.f17578g >= size) {
                setCurrentItem(size - 1);
                return;
            }
            if (this.f17581k == 0) {
                i11 = getWidth();
                i10 = getPaddingLeft();
                i9 = getPaddingRight();
                i6 = getPaddingTop();
            } else {
                i11 = getHeight();
                i10 = getPaddingTop();
                i9 = getPaddingBottom();
                i6 = getPaddingLeft();
            }
            float f11 = this.f17572a;
            float f12 = 3.0f * f11;
            float f13 = ((float) i6) + f11;
            float f14 = ((float) i10) + f11;
            if (this.f17582l) {
                f14 += (((float) ((i11 - i10) - i9)) / 2.0f) - ((((float) size) * f12) / 2.0f);
            }
            Paint paint = this.f17574c;
            if (paint.getStrokeWidth() > 0.0f) {
                f11 -= paint.getStrokeWidth() / 2.0f;
            }
            for (int i13 = 0; i13 < size; i13++) {
                float f15 = (((float) i13) * f12) + f14;
                if (this.f17581k == 0) {
                    f10 = f13;
                } else {
                    f10 = f15;
                    f15 = f13;
                }
                Paint paint2 = this.f17573b;
                if (paint2.getAlpha() > 0) {
                    canvas.drawCircle(f15, f10, f11, paint2);
                }
                float f16 = this.f17572a;
                if (f11 != f16) {
                    canvas.drawCircle(f15, f10, f16, paint);
                }
            }
            boolean z9 = this.f17583m;
            if (z9) {
                i12 = this.f17579h;
            } else {
                i12 = this.f17578g;
            }
            float f17 = ((float) i12) * f12;
            if (!z9) {
                f17 += this.f17580i * f12;
            }
            if (this.f17581k == 0) {
                float f18 = f14 + f17;
                f9 = f13;
                f13 = f18;
            } else {
                f9 = f14 + f17;
            }
            canvas.drawCircle(f13, f9, this.f17572a, this.f17575d);
        }
    }

    public final void onMeasure(int i6, int i9) {
        if (this.f17581k == 0) {
            setMeasuredDimension(d(i6), e(i9));
        } else {
            setMeasuredDimension(e(i6), d(i9));
        }
    }

    public final void onRestoreInstanceState(Parcelable parcelable) {
        b bVar = (b) parcelable;
        super.onRestoreInstanceState(bVar.getSuperState());
        int i6 = bVar.f590a;
        this.f17578g = i6;
        this.f17579h = i6;
        requestLayout();
    }

    /* JADX WARNING: type inference failed for: r1v0, types: [android.view.View$BaseSavedState, android.os.Parcelable, C5.b] */
    public final Parcelable onSaveInstanceState() {
        ? baseSavedState = new View.BaseSavedState(super.onSaveInstanceState());
        baseSavedState.f590a = this.f17578g;
        return baseSavedState;
    }

    public final boolean onTouchEvent(MotionEvent motionEvent) {
        if (super.onTouchEvent(motionEvent)) {
            return true;
        }
        ViewPager viewPager = this.f17576e;
        int i6 = 0;
        if (viewPager == null || ((B) viewPager.getAdapter()).f2703g.size() == 0) {
            return false;
        }
        int action = motionEvent.getAction() & 255;
        if (action != 0) {
            if (action != 1) {
                if (action == 2) {
                    float x = motionEvent.getX(motionEvent.findPointerIndex(this.f17586p));
                    float f9 = x - this.f17585o;
                    if (!this.f17587q && Math.abs(f9) > ((float) this.f17584n)) {
                        this.f17587q = true;
                    }
                    if (this.f17587q) {
                        this.f17585o = x;
                        ViewPager viewPager2 = this.f17576e;
                        if (!viewPager2.f7913L) {
                            if (!viewPager2.f7945w) {
                                viewPager2.f7913L = true;
                                viewPager2.setScrollState(1);
                                viewPager2.f7903B = 0.0f;
                                viewPager2.f7905D = 0.0f;
                                VelocityTracker velocityTracker = viewPager2.f7908G;
                                if (velocityTracker == null) {
                                    viewPager2.f7908G = VelocityTracker.obtain();
                                } else {
                                    velocityTracker.clear();
                                }
                                long uptimeMillis = SystemClock.uptimeMillis();
                                MotionEvent obtain = MotionEvent.obtain(uptimeMillis, uptimeMillis, 0, 0.0f, 0.0f, 0);
                                viewPager2.f7908G.addMovement(obtain);
                                obtain.recycle();
                                viewPager2.f7914M = uptimeMillis;
                            }
                        }
                        this.f17576e.j(f9);
                    }
                } else if (action != 3) {
                    if (action == 5) {
                        int actionIndex = motionEvent.getActionIndex();
                        this.f17585o = motionEvent.getX(actionIndex);
                        this.f17586p = motionEvent.getPointerId(actionIndex);
                    } else if (action == 6) {
                        int actionIndex2 = motionEvent.getActionIndex();
                        if (motionEvent.getPointerId(actionIndex2) == this.f17586p) {
                            if (actionIndex2 == 0) {
                                i6 = 1;
                            }
                            this.f17586p = motionEvent.getPointerId(i6);
                        }
                        this.f17585o = motionEvent.getX(motionEvent.findPointerIndex(this.f17586p));
                    }
                }
            }
            if (!this.f17587q) {
                int size = ((B) this.f17576e.getAdapter()).f2703g.size();
                float width = (float) getWidth();
                float f10 = width / 2.0f;
                float f11 = width / 6.0f;
                if (this.f17578g > 0 && motionEvent.getX() < f10 - f11) {
                    if (action != 3) {
                        this.f17576e.setCurrentItem(this.f17578g - 1);
                    }
                    return true;
                } else if (this.f17578g < size - 1 && motionEvent.getX() > f10 + f11) {
                    if (action != 3) {
                        this.f17576e.setCurrentItem(this.f17578g + 1);
                    }
                    return true;
                }
            }
            this.f17587q = false;
            this.f17586p = -1;
            ViewPager viewPager3 = this.f17576e;
            if (viewPager3.f7913L) {
                viewPager3.i();
            }
        } else {
            this.f17586p = motionEvent.getPointerId(0);
            this.f17585o = motionEvent.getX();
        }
        return true;
    }

    public void setCentered(boolean z9) {
        this.f17582l = z9;
        invalidate();
    }

    public void setCurrentItem(int i6) {
        ViewPager viewPager = this.f17576e;
        if (viewPager != null) {
            viewPager.setCurrentItem(i6);
            this.f17578g = i6;
            invalidate();
            return;
        }
        throw new IllegalStateException("ViewPager has not been bound.");
    }

    public void setFillColor(int i6) {
        this.f17575d.setColor(i6);
        invalidate();
    }

    public void setOnPageChangeListener(f fVar) {
        this.f17577f = fVar;
    }

    public void setOrientation(int i6) {
        if (i6 == 0 || i6 == 1) {
            this.f17581k = i6;
            requestLayout();
            return;
        }
        throw new IllegalArgumentException("Orientation must be either HORIZONTAL or VERTICAL.");
    }

    public void setPageColor(int i6) {
        this.f17573b.setColor(i6);
        invalidate();
    }

    public void setRadius(float f9) {
        this.f17572a = f9;
        invalidate();
    }

    public void setSnap(boolean z9) {
        this.f17583m = z9;
        invalidate();
    }

    public void setStrokeColor(int i6) {
        this.f17574c.setColor(i6);
        invalidate();
    }

    public void setStrokeWidth(float f9) {
        this.f17574c.setStrokeWidth(f9);
        invalidate();
    }

    public void setViewPager(ViewPager viewPager) {
        ViewPager viewPager2 = this.f17576e;
        if (viewPager2 != viewPager) {
            if (viewPager2 != null) {
                viewPager2.b((f) null);
            }
            if (viewPager.getAdapter() != null) {
                this.f17576e = viewPager;
                viewPager.b(this);
                invalidate();
                return;
            }
            throw new IllegalStateException("ViewPager does not have adapter instance.");
        }
    }
}
