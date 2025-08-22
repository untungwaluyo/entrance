package com.google.android.material.timepicker;

import android.animation.ValueAnimator;
import android.content.Context;
import android.content.res.Resources;
import android.content.res.TypedArray;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.RectF;
import android.util.AttributeSet;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewConfiguration;
import androidx.core.view.ViewCompat;
import com.facebook.stetho.server.http.HttpStatus;
import g3.C0975a;
import h3.C1041a;
import id.masook.personal.kotabaru.R;
import java.util.ArrayList;
import java.util.Iterator;
import l1.C1393f;
import y3.D;

class ClockHandView extends View {

    /* renamed from: a  reason: collision with root package name */
    public final ValueAnimator f14274a = new ValueAnimator();

    /* renamed from: b  reason: collision with root package name */
    public boolean f14275b;

    /* renamed from: c  reason: collision with root package name */
    public final ArrayList f14276c = new ArrayList();

    /* renamed from: d  reason: collision with root package name */
    public final int f14277d;

    /* renamed from: e  reason: collision with root package name */
    public final float f14278e;

    /* renamed from: f  reason: collision with root package name */
    public final Paint f14279f;

    /* renamed from: g  reason: collision with root package name */
    public final RectF f14280g;

    /* renamed from: h  reason: collision with root package name */
    public final int f14281h;

    /* renamed from: i  reason: collision with root package name */
    public float f14282i;
    public boolean j;

    /* renamed from: k  reason: collision with root package name */
    public double f14283k;

    /* renamed from: l  reason: collision with root package name */
    public int f14284l;

    /* renamed from: m  reason: collision with root package name */
    public int f14285m;

    public ClockHandView(Context context, AttributeSet attributeSet) {
        super(context, attributeSet, R.attr.materialClockStyle);
        Paint paint = new Paint();
        this.f14279f = paint;
        this.f14280g = new RectF();
        this.f14285m = 1;
        TypedArray obtainStyledAttributes = context.obtainStyledAttributes(attributeSet, C0975a.f16327i, R.attr.materialClockStyle, 2131887224);
        C1393f.t(context, R.attr.motionDurationLong2, HttpStatus.HTTP_OK);
        C1393f.u(context, R.attr.motionEasingEmphasizedInterpolator, C1041a.f16919b);
        this.f14284l = obtainStyledAttributes.getDimensionPixelSize(1, 0);
        this.f14277d = obtainStyledAttributes.getDimensionPixelSize(2, 0);
        Resources resources = getResources();
        this.f14281h = resources.getDimensionPixelSize(R.dimen.material_clock_hand_stroke_width);
        this.f14278e = (float) resources.getDimensionPixelSize(R.dimen.material_clock_hand_center_dot_radius);
        int color = obtainStyledAttributes.getColor(0, 0);
        paint.setAntiAlias(true);
        paint.setColor(color);
        b(0.0f);
        ViewConfiguration.get(context).getScaledTouchSlop();
        ViewCompat.j0(this, 2);
        obtainStyledAttributes.recycle();
    }

    public final int a(int i6) {
        if (i6 == 2) {
            return Math.round(((float) this.f14284l) * 0.66f);
        }
        return this.f14284l;
    }

    public final void b(float f9) {
        ValueAnimator valueAnimator = this.f14274a;
        if (valueAnimator != null) {
            valueAnimator.cancel();
        }
        float f10 = f9 % 360.0f;
        this.f14282i = f10;
        this.f14283k = Math.toRadians((double) (f10 - 90.0f));
        float a3 = (float) a(this.f14285m);
        float cos = (((float) Math.cos(this.f14283k)) * a3) + ((float) (getWidth() / 2));
        float sin = (a3 * ((float) Math.sin(this.f14283k))) + ((float) (getHeight() / 2));
        float f11 = (float) this.f14277d;
        this.f14280g.set(cos - f11, sin - f11, cos + f11, sin + f11);
        Iterator it = this.f14276c.iterator();
        while (it.hasNext()) {
            ClockFaceView clockFaceView = (ClockFaceView) ((d) it.next());
            if (Math.abs(clockFaceView.f14266G - f10) > 0.001f) {
                clockFaceView.f14266G = f10;
                clockFaceView.n();
            }
        }
        invalidate();
    }

    public final void onDraw(Canvas canvas) {
        super.onDraw(canvas);
        int height = getHeight() / 2;
        int width = getWidth() / 2;
        int a3 = a(this.f14285m);
        float f9 = (float) width;
        float f10 = (float) a3;
        float f11 = (float) height;
        Paint paint = this.f14279f;
        paint.setStrokeWidth(0.0f);
        int i6 = this.f14277d;
        canvas.drawCircle((((float) Math.cos(this.f14283k)) * f10) + f9, (f10 * ((float) Math.sin(this.f14283k))) + f11, (float) i6, paint);
        double sin = Math.sin(this.f14283k);
        double d9 = (double) ((float) (a3 - i6));
        paint.setStrokeWidth((float) this.f14281h);
        canvas.drawLine(f9, f11, (float) (width + ((int) (Math.cos(this.f14283k) * d9))), (float) (height + ((int) (d9 * sin))), paint);
        canvas.drawCircle(f9, f11, this.f14278e, paint);
    }

    public final void onLayout(boolean z9, int i6, int i9, int i10, int i11) {
        super.onLayout(z9, i6, i9, i10, i11);
        if (!this.f14274a.isRunning()) {
            b(this.f14282i);
        }
    }

    public final boolean onTouchEvent(MotionEvent motionEvent) {
        boolean z9;
        boolean z10;
        boolean z11;
        int i6;
        int actionMasked = motionEvent.getActionMasked();
        float x = motionEvent.getX();
        float y8 = motionEvent.getY();
        boolean z12 = false;
        if (actionMasked != 0) {
            if (actionMasked == 1 || actionMasked == 2) {
                z10 = this.j;
                if (this.f14275b) {
                    if (((float) Math.hypot((double) (x - ((float) (getWidth() / 2))), (double) (y8 - ((float) (getHeight() / 2))))) <= ((float) a(2)) + D.e(getContext(), 12)) {
                        i6 = 2;
                    } else {
                        i6 = 1;
                    }
                    this.f14285m = i6;
                }
            } else {
                z10 = false;
            }
            z9 = false;
        } else {
            this.j = false;
            z10 = false;
            z9 = true;
        }
        boolean z13 = this.j;
        int degrees = (int) Math.toDegrees(Math.atan2((double) (y8 - ((float) (getHeight() / 2))), (double) (x - ((float) (getWidth() / 2)))));
        int i9 = degrees + 90;
        if (i9 < 0) {
            i9 = degrees + 450;
        }
        float f9 = (float) i9;
        if (this.f14282i != f9) {
            z11 = true;
        } else {
            z11 = false;
        }
        if (!z9 || !z11) {
            if (z11 || z10) {
                b(f9);
            }
            this.j = z13 | z12;
            return true;
        }
        z12 = true;
        this.j = z13 | z12;
        return true;
    }
}
