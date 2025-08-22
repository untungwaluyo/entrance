package F3;

import android.content.res.ColorStateList;
import android.graphics.Paint;
import android.graphics.PorterDuff;
import android.graphics.Rect;
import android.graphics.drawable.Drawable;
import v3.C1797a;

public class f extends Drawable.ConstantState {

    /* renamed from: a  reason: collision with root package name */
    public k f1191a;

    /* renamed from: b  reason: collision with root package name */
    public C1797a f1192b;

    /* renamed from: c  reason: collision with root package name */
    public ColorStateList f1193c = null;

    /* renamed from: d  reason: collision with root package name */
    public ColorStateList f1194d = null;

    /* renamed from: e  reason: collision with root package name */
    public ColorStateList f1195e = null;

    /* renamed from: f  reason: collision with root package name */
    public PorterDuff.Mode f1196f = PorterDuff.Mode.SRC_IN;

    /* renamed from: g  reason: collision with root package name */
    public Rect f1197g = null;

    /* renamed from: h  reason: collision with root package name */
    public final float f1198h = 1.0f;

    /* renamed from: i  reason: collision with root package name */
    public float f1199i = 1.0f;
    public float j;

    /* renamed from: k  reason: collision with root package name */
    public int f1200k = 255;

    /* renamed from: l  reason: collision with root package name */
    public float f1201l = 0.0f;

    /* renamed from: m  reason: collision with root package name */
    public float f1202m = 0.0f;

    /* renamed from: n  reason: collision with root package name */
    public int f1203n = 0;

    /* renamed from: o  reason: collision with root package name */
    public int f1204o = 0;

    /* renamed from: p  reason: collision with root package name */
    public int f1205p = 0;

    /* renamed from: q  reason: collision with root package name */
    public final int f1206q = 0;

    /* renamed from: r  reason: collision with root package name */
    public Paint.Style f1207r = Paint.Style.FILL_AND_STROKE;

    public f(k kVar) {
        this.f1191a = kVar;
        this.f1192b = null;
    }

    public final int getChangingConfigurations() {
        return 0;
    }

    public Drawable newDrawable() {
        g gVar = new g(this);
        gVar.f1213e = true;
        return gVar;
    }

    public f(f fVar) {
        this.f1191a = fVar.f1191a;
        this.f1192b = fVar.f1192b;
        this.j = fVar.j;
        this.f1193c = fVar.f1193c;
        this.f1194d = fVar.f1194d;
        this.f1196f = fVar.f1196f;
        this.f1195e = fVar.f1195e;
        this.f1200k = fVar.f1200k;
        this.f1198h = fVar.f1198h;
        this.f1205p = fVar.f1205p;
        this.f1203n = fVar.f1203n;
        this.f1199i = fVar.f1199i;
        this.f1201l = fVar.f1201l;
        this.f1202m = fVar.f1202m;
        this.f1204o = fVar.f1204o;
        this.f1206q = fVar.f1206q;
        this.f1207r = fVar.f1207r;
        if (fVar.f1197g != null) {
            this.f1197g = new Rect(fVar.f1197g);
        }
    }
}
