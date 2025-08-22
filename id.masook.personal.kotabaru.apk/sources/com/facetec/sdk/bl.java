package com.facetec.sdk;

import android.animation.Animator;
import android.animation.ValueAnimator;
import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.os.SystemClock;
import android.util.AttributeSet;
import android.view.View;
import android.view.animation.DecelerateInterpolator;
import com.facebook.stetho.server.http.HttpStatus;
import java.util.ArrayList;
import java.util.Iterator;

final class bl extends View {

    /* renamed from: a  reason: collision with root package name */
    private final ArrayList<b> f10104a = new ArrayList<>();

    /* renamed from: b  reason: collision with root package name */
    private int f10105b;

    /* renamed from: c  reason: collision with root package name */
    private final int f10106c = HttpStatus.HTTP_INTERNAL_SERVER_ERROR;

    /* renamed from: d  reason: collision with root package name */
    private final int f10107d = 5;

    /* renamed from: e  reason: collision with root package name */
    private int f10108e;

    /* renamed from: i  reason: collision with root package name */
    private boolean f10109i = false;

    public static class a {

        /* renamed from: c  reason: collision with root package name */
        public static int f10110c;

        /* renamed from: d  reason: collision with root package name */
        public static int f10111d;

        /* renamed from: a  reason: collision with root package name */
        float f10112a = 0.0f;

        /* renamed from: b  reason: collision with root package name */
        float f10113b;

        /* renamed from: e  reason: collision with root package name */
        float f10114e;

        public a(float f9, float f10) {
            this.f10113b = f9;
            this.f10114e = f10;
        }

        public static int e() {
            int i6 = f10110c;
            int i9 = i6 % 5835045;
            f10110c = i6 + 1;
            if (i9 != 0) {
                return f10111d;
            }
            int activeCount = Thread.activeCount();
            f10111d = activeCount;
            return activeCount;
        }
    }

    public class b {

        /* renamed from: d  reason: collision with root package name */
        public static int f10115d;
        public static int j;

        /* renamed from: a  reason: collision with root package name */
        Paint f10116a;

        /* renamed from: b  reason: collision with root package name */
        a f10117b;

        /* renamed from: c  reason: collision with root package name */
        ArrayList<Animator> f10118c = new ArrayList<>();

        /* renamed from: e  reason: collision with root package name */
        float f10119e = 0.0f;

        /* renamed from: g  reason: collision with root package name */
        private int f10120g = -1;

        public b(float f9, float f10) {
            this.f10117b = new a(f9, f10);
            bl.this.setLayerType(2, (Paint) null);
            Paint paint = new Paint(1);
            this.f10116a = paint;
            paint.setStyle(Paint.Style.STROKE);
            this.f10116a.setStrokeWidth(this.f10119e);
            this.f10116a.setColor(this.f10120g);
        }

        public static int e() {
            int i6 = f10115d;
            int i9 = i6 % 9223946;
            f10115d = i6 + 1;
            if (i9 != 0) {
                return j;
            }
            int elapsedRealtime = (int) SystemClock.elapsedRealtime();
            j = elapsedRealtime;
            return elapsedRealtime;
        }
    }

    public bl(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        post(new C(this, 1));
    }

    private void d() {
        this.f10109i = true;
        postInvalidate();
    }

    public final void e(float f9, float f10) {
        if (this.f10104a.size() <= 5) {
            b bVar = new b(f9, f10);
            ValueAnimator ofFloat = ValueAnimator.ofFloat(new float[]{bVar.f10117b.f10112a, (float) this.f10108e});
            ofFloat.setDuration(500);
            ofFloat.setInterpolator(new DecelerateInterpolator());
            ofFloat.addUpdateListener(new C0466a0(this, bVar, 4));
            ofFloat.addListener(new C0516z0(this, bVar, ofFloat));
            ofFloat.start();
            bVar.f10118c.add(ofFloat);
            this.f10104a.add(bVar);
        }
    }

    public final void onDraw(Canvas canvas) {
        ArrayList<b> arrayList;
        if (this.f10109i && (arrayList = this.f10104a) != null && arrayList.size() > 0) {
            Iterator<b> it = this.f10104a.iterator();
            while (it.hasNext()) {
                b next = it.next();
                a aVar = next.f10117b;
                canvas.drawCircle(aVar.f10113b, aVar.f10114e, aVar.f10112a, next.f10116a);
            }
            this.f10109i = false;
        }
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void a(b bVar, ValueAnimator valueAnimator) {
        bVar.f10117b.f10112a = ((Float) valueAnimator.getAnimatedValue()).floatValue();
        float min = Math.min((float) this.f10105b, bVar.f10117b.f10112a);
        bVar.f10119e = min;
        Paint paint = bVar.f10116a;
        if (paint != null) {
            paint.setStrokeWidth(min);
        }
        bVar.f10116a.setAlpha(Math.round((1.0f - valueAnimator.getAnimatedFraction()) * 255.0f));
        d();
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void e(b bVar, ValueAnimator valueAnimator, Animator animator) {
        bVar.f10116a.setAlpha(0);
        d();
        bVar.f10118c.remove(valueAnimator);
        this.f10104a.remove(bVar);
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void e() {
        this.f10108e = Math.round(ba.d(50) * di.e() * di.a());
        this.f10105b = Math.round(ba.d(3) * di.e() * di.a());
    }
}
