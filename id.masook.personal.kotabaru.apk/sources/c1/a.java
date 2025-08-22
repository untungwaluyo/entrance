package C1;

import android.graphics.PointF;
import android.view.animation.Interpolator;
import p1.h;
import w1.C1811c;

public class a {

    /* renamed from: a  reason: collision with root package name */
    public final h f514a;

    /* renamed from: b  reason: collision with root package name */
    public final Object f515b;

    /* renamed from: c  reason: collision with root package name */
    public Object f516c;

    /* renamed from: d  reason: collision with root package name */
    public final Interpolator f517d;

    /* renamed from: e  reason: collision with root package name */
    public final Interpolator f518e;

    /* renamed from: f  reason: collision with root package name */
    public final Interpolator f519f;

    /* renamed from: g  reason: collision with root package name */
    public final float f520g;

    /* renamed from: h  reason: collision with root package name */
    public Float f521h;

    /* renamed from: i  reason: collision with root package name */
    public float f522i;
    public float j;

    /* renamed from: k  reason: collision with root package name */
    public int f523k;

    /* renamed from: l  reason: collision with root package name */
    public int f524l;

    /* renamed from: m  reason: collision with root package name */
    public float f525m;

    /* renamed from: n  reason: collision with root package name */
    public float f526n;

    /* renamed from: o  reason: collision with root package name */
    public PointF f527o;

    /* renamed from: p  reason: collision with root package name */
    public PointF f528p;

    public a(h hVar, Object obj, Object obj2, Interpolator interpolator, float f9, Float f10) {
        this.f522i = -3987645.8f;
        this.j = -3987645.8f;
        this.f523k = 784923401;
        this.f524l = 784923401;
        this.f525m = Float.MIN_VALUE;
        this.f526n = Float.MIN_VALUE;
        this.f527o = null;
        this.f528p = null;
        this.f514a = hVar;
        this.f515b = obj;
        this.f516c = obj2;
        this.f517d = interpolator;
        this.f518e = null;
        this.f519f = null;
        this.f520g = f9;
        this.f521h = f10;
    }

    public final float a() {
        h hVar = this.f514a;
        if (hVar == null) {
            return 1.0f;
        }
        if (this.f526n == Float.MIN_VALUE) {
            if (this.f521h == null) {
                this.f526n = 1.0f;
            } else {
                this.f526n = (float) (((double) b()) + (((double) (this.f521h.floatValue() - this.f520g)) / ((double) (hVar.f22008m - hVar.f22007l))));
            }
        }
        return this.f526n;
    }

    public final float b() {
        h hVar = this.f514a;
        if (hVar == null) {
            return 0.0f;
        }
        if (this.f525m == Float.MIN_VALUE) {
            float f9 = hVar.f22007l;
            this.f525m = (this.f520g - f9) / (hVar.f22008m - f9);
        }
        return this.f525m;
    }

    public final boolean c() {
        if (this.f517d == null && this.f518e == null && this.f519f == null) {
            return true;
        }
        return false;
    }

    public final String toString() {
        return "Keyframe{startValue=" + this.f515b + ", endValue=" + this.f516c + ", startFrame=" + this.f520g + ", endFrame=" + this.f521h + ", interpolator=" + this.f517d + '}';
    }

    public a(h hVar, Object obj, Object obj2, Interpolator interpolator, Interpolator interpolator2, float f9) {
        this.f522i = -3987645.8f;
        this.j = -3987645.8f;
        this.f523k = 784923401;
        this.f524l = 784923401;
        this.f525m = Float.MIN_VALUE;
        this.f526n = Float.MIN_VALUE;
        this.f527o = null;
        this.f528p = null;
        this.f514a = hVar;
        this.f515b = obj;
        this.f516c = obj2;
        this.f517d = null;
        this.f518e = interpolator;
        this.f519f = interpolator2;
        this.f520g = f9;
        this.f521h = null;
    }

    public a(h hVar, Object obj, Object obj2, Interpolator interpolator, Interpolator interpolator2, Interpolator interpolator3, float f9, Float f10) {
        this.f522i = -3987645.8f;
        this.j = -3987645.8f;
        this.f523k = 784923401;
        this.f524l = 784923401;
        this.f525m = Float.MIN_VALUE;
        this.f526n = Float.MIN_VALUE;
        this.f527o = null;
        this.f528p = null;
        this.f514a = hVar;
        this.f515b = obj;
        this.f516c = obj2;
        this.f517d = interpolator;
        this.f518e = interpolator2;
        this.f519f = interpolator3;
        this.f520g = f9;
        this.f521h = f10;
    }

    public a(Object obj) {
        this.f522i = -3987645.8f;
        this.j = -3987645.8f;
        this.f523k = 784923401;
        this.f524l = 784923401;
        this.f525m = Float.MIN_VALUE;
        this.f526n = Float.MIN_VALUE;
        this.f527o = null;
        this.f528p = null;
        this.f514a = null;
        this.f515b = obj;
        this.f516c = obj;
        this.f517d = null;
        this.f518e = null;
        this.f519f = null;
        this.f520g = Float.MIN_VALUE;
        this.f521h = Float.valueOf(Float.MAX_VALUE);
    }

    public a(C1811c cVar, C1811c cVar2) {
        this.f522i = -3987645.8f;
        this.j = -3987645.8f;
        this.f523k = 784923401;
        this.f524l = 784923401;
        this.f525m = Float.MIN_VALUE;
        this.f526n = Float.MIN_VALUE;
        this.f527o = null;
        this.f528p = null;
        this.f514a = null;
        this.f515b = cVar;
        this.f516c = cVar2;
        this.f517d = null;
        this.f518e = null;
        this.f519f = null;
        this.f520g = Float.MIN_VALUE;
        this.f521h = Float.valueOf(Float.MAX_VALUE);
    }
}
