package io.sentry.android.replay.util;

import I7.s;
import android.graphics.Canvas;
import android.graphics.Color;
import android.graphics.ColorFilter;
import android.graphics.Paint;
import android.graphics.Rect;
import android.graphics.drawable.Drawable;
import kotlin.jvm.internal.k;

public final class a extends Drawable {

    /* renamed from: d  reason: collision with root package name */
    public static final int f18783d = Color.argb(32, 255, 20, 20);

    /* renamed from: e  reason: collision with root package name */
    public static final int f18784e = Color.argb(128, 255, 20, 20);

    /* renamed from: a  reason: collision with root package name */
    public final Paint f18785a = new Paint(1);

    /* renamed from: b  reason: collision with root package name */
    public final Rect f18786b = new Rect();

    /* renamed from: c  reason: collision with root package name */
    public final Object f18787c = s.f2836a;

    /* JADX WARNING: type inference failed for: r2v1, types: [java.util.List, java.lang.Object] */
    public final void draw(Canvas canvas) {
        k.f(canvas, "canvas");
        Paint paint = this.f18785a;
        paint.setTextSize(32.0f);
        paint.setColor(-16777216);
        paint.setStrokeWidth(6.0f);
        for (Rect rect : this.f18787c) {
            paint.setColor(f18783d);
            Paint.Style style = Paint.Style.FILL;
            paint.setStyle(style);
            canvas.drawRect(rect, paint);
            paint.setColor(f18784e);
            Paint.Style style2 = Paint.Style.STROKE;
            paint.setStyle(style2);
            canvas.drawRect(rect, paint);
            StringBuilder sb = new StringBuilder();
            sb.append(rect.left);
            sb.append('/');
            sb.append(rect.top);
            String sb2 = sb.toString();
            int length = sb2.length();
            Rect rect2 = this.f18786b;
            paint.getTextBounds(sb2, 0, length, rect2);
            float f9 = (float) rect.left;
            float f10 = (float) rect.top;
            paint.setColor(-1);
            paint.setStyle(style2);
            canvas.drawText(sb2, f9, f10, paint);
            paint.setColor(-16777216);
            paint.setStyle(style);
            canvas.drawText(sb2, f9, f10, paint);
            StringBuilder sb3 = new StringBuilder();
            sb3.append(rect.right);
            sb3.append('/');
            sb3.append(rect.bottom);
            String sb4 = sb3.toString();
            paint.getTextBounds(sb4, 0, sb4.length(), rect2);
            float width = ((float) rect.right) - ((float) rect2.width());
            float height = ((float) rect.bottom) + ((float) rect2.height());
            paint.setColor(-1);
            paint.setStyle(style2);
            canvas.drawText(sb4, width, height, paint);
            paint.setColor(-16777216);
            paint.setStyle(style);
            canvas.drawText(sb4, width, height, paint);
        }
    }

    public final int getOpacity() {
        return -3;
    }

    public final void setAlpha(int i6) {
    }

    public final void setColorFilter(ColorFilter colorFilter) {
    }
}
