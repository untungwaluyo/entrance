package U1;

import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.graphics.ColorFilter;
import android.graphics.Paint;
import android.graphics.Rect;
import android.graphics.drawable.Animatable;
import android.graphics.drawable.Drawable;
import android.view.Gravity;
import d2.f;
import java.util.ArrayList;

public final class c extends Drawable implements f, Animatable {

    /* renamed from: a  reason: collision with root package name */
    public final b f5531a;

    /* renamed from: b  reason: collision with root package name */
    public boolean f5532b;

    /* renamed from: c  reason: collision with root package name */
    public boolean f5533c;

    /* renamed from: d  reason: collision with root package name */
    public boolean f5534d;

    /* renamed from: e  reason: collision with root package name */
    public boolean f5535e = true;

    /* renamed from: f  reason: collision with root package name */
    public int f5536f;

    /* renamed from: g  reason: collision with root package name */
    public final int f5537g = -1;

    /* renamed from: h  reason: collision with root package name */
    public boolean f5538h;

    /* renamed from: i  reason: collision with root package name */
    public Paint f5539i;
    public Rect j;

    public c(b bVar) {
        this.f5531a = bVar;
    }

    public final void a() {
        f.a("You cannot start a recycled Drawable. Ensure thatyou clear any references to the Drawable when clearing the corresponding request.", !this.f5534d);
        g gVar = (g) this.f5531a.f5530b;
        if (gVar.f5548a.f1119l.f1097c == 1) {
            invalidateSelf();
        } else if (!this.f5532b) {
            this.f5532b = true;
            if (!gVar.j) {
                ArrayList arrayList = gVar.f5550c;
                if (!arrayList.contains(this)) {
                    boolean isEmpty = arrayList.isEmpty();
                    arrayList.add(this);
                    if (isEmpty && !gVar.f5553f) {
                        gVar.f5553f = true;
                        gVar.j = false;
                        gVar.a();
                    }
                    invalidateSelf();
                    return;
                }
                throw new IllegalStateException("Cannot subscribe twice in a row");
            }
            throw new IllegalStateException("Cannot subscribe to a cleared frame loader");
        }
    }

    public final void draw(Canvas canvas) {
        Bitmap bitmap;
        if (!this.f5534d) {
            if (this.f5538h) {
                int intrinsicWidth = getIntrinsicWidth();
                int intrinsicHeight = getIntrinsicHeight();
                Rect bounds = getBounds();
                if (this.j == null) {
                    this.j = new Rect();
                }
                Gravity.apply(119, intrinsicWidth, intrinsicHeight, bounds, this.j);
                this.f5538h = false;
            }
            g gVar = (g) this.f5531a.f5530b;
            e eVar = gVar.f5556i;
            if (eVar != null) {
                bitmap = eVar.f5547g;
            } else {
                bitmap = gVar.f5558l;
            }
            if (this.j == null) {
                this.j = new Rect();
            }
            Rect rect = this.j;
            if (this.f5539i == null) {
                this.f5539i = new Paint(2);
            }
            canvas.drawBitmap(bitmap, (Rect) null, rect, this.f5539i);
        }
    }

    public final Drawable.ConstantState getConstantState() {
        return this.f5531a;
    }

    public final int getIntrinsicHeight() {
        return ((g) this.f5531a.f5530b).f5562p;
    }

    public final int getIntrinsicWidth() {
        return ((g) this.f5531a.f5530b).f5561o;
    }

    public final int getOpacity() {
        return -2;
    }

    public final boolean isRunning() {
        return this.f5532b;
    }

    public final void onBoundsChange(Rect rect) {
        super.onBoundsChange(rect);
        this.f5538h = true;
    }

    public final void setAlpha(int i6) {
        if (this.f5539i == null) {
            this.f5539i = new Paint(2);
        }
        this.f5539i.setAlpha(i6);
    }

    public final void setColorFilter(ColorFilter colorFilter) {
        if (this.f5539i == null) {
            this.f5539i = new Paint(2);
        }
        this.f5539i.setColorFilter(colorFilter);
    }

    public final boolean setVisible(boolean z9, boolean z10) {
        f.a("Cannot change the visibility of a recycled resource. Ensure that you unset the Drawable from your View before changing the View's visibility.", !this.f5534d);
        this.f5535e = z9;
        if (!z9) {
            this.f5532b = false;
            g gVar = (g) this.f5531a.f5530b;
            ArrayList arrayList = gVar.f5550c;
            arrayList.remove(this);
            if (arrayList.isEmpty()) {
                gVar.f5553f = false;
            }
        } else if (this.f5533c) {
            a();
        }
        return super.setVisible(z9, z10);
    }

    public final void start() {
        this.f5533c = true;
        this.f5536f = 0;
        if (this.f5535e) {
            a();
        }
    }

    public final void stop() {
        this.f5533c = false;
        this.f5532b = false;
        g gVar = (g) this.f5531a.f5530b;
        ArrayList arrayList = gVar.f5550c;
        arrayList.remove(this);
        if (arrayList.isEmpty()) {
            gVar.f5553f = false;
        }
    }
}
