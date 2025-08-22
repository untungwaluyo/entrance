package F3;

import B8.g;
import android.content.Context;
import android.content.res.TypedArray;
import android.graphics.RectF;
import android.util.AttributeSet;
import android.util.TypedValue;
import android.view.ContextThemeWrapper;
import androidx.datastore.preferences.protobuf.i0;
import g3.C0975a;

public final class k {

    /* renamed from: m  reason: collision with root package name */
    public static final h f1242m = new h(0.5f);

    /* renamed from: a  reason: collision with root package name */
    public g f1243a = new Object();

    /* renamed from: b  reason: collision with root package name */
    public g f1244b = new Object();

    /* renamed from: c  reason: collision with root package name */
    public g f1245c = new Object();

    /* renamed from: d  reason: collision with root package name */
    public g f1246d = new Object();

    /* renamed from: e  reason: collision with root package name */
    public c f1247e = new a(0.0f);

    /* renamed from: f  reason: collision with root package name */
    public c f1248f = new a(0.0f);

    /* renamed from: g  reason: collision with root package name */
    public c f1249g = new a(0.0f);

    /* renamed from: h  reason: collision with root package name */
    public c f1250h = new a(0.0f);

    /* renamed from: i  reason: collision with root package name */
    public e f1251i = new e(0);
    public e j = new e(0);

    /* renamed from: k  reason: collision with root package name */
    public e f1252k = new e(0);

    /* renamed from: l  reason: collision with root package name */
    public e f1253l = new e(0);

    public static j a(Context context, int i6, int i9) {
        return b(context, i6, i9, new a((float) 0));
    }

    public static j b(Context context, int i6, int i9, c cVar) {
        ContextThemeWrapper contextThemeWrapper = new ContextThemeWrapper(context, i6);
        if (i9 != 0) {
            contextThemeWrapper = new ContextThemeWrapper(contextThemeWrapper, i9);
        }
        TypedArray obtainStyledAttributes = contextThemeWrapper.obtainStyledAttributes(C0975a.f16311G);
        try {
            int i10 = obtainStyledAttributes.getInt(0, 0);
            int i11 = obtainStyledAttributes.getInt(3, i10);
            int i12 = obtainStyledAttributes.getInt(4, i10);
            int i13 = obtainStyledAttributes.getInt(2, i10);
            int i14 = obtainStyledAttributes.getInt(1, i10);
            c d9 = d(obtainStyledAttributes, 5, cVar);
            c d10 = d(obtainStyledAttributes, 8, d9);
            c d11 = d(obtainStyledAttributes, 9, d9);
            c d12 = d(obtainStyledAttributes, 7, d9);
            c d13 = d(obtainStyledAttributes, 6, d9);
            j jVar = new j();
            g c9 = i0.c(i11);
            jVar.f1231a = c9;
            j.b(c9);
            jVar.f1235e = d10;
            g c10 = i0.c(i12);
            jVar.f1232b = c10;
            j.b(c10);
            jVar.f1236f = d11;
            g c11 = i0.c(i13);
            jVar.f1233c = c11;
            j.b(c11);
            jVar.f1237g = d12;
            g c12 = i0.c(i14);
            jVar.f1234d = c12;
            j.b(c12);
            jVar.f1238h = d13;
            return jVar;
        } finally {
            obtainStyledAttributes.recycle();
        }
    }

    public static j c(Context context, AttributeSet attributeSet, int i6, int i9) {
        a aVar = new a((float) 0);
        TypedArray obtainStyledAttributes = context.obtainStyledAttributes(attributeSet, C0975a.f16340w, i6, i9);
        int resourceId = obtainStyledAttributes.getResourceId(0, 0);
        int resourceId2 = obtainStyledAttributes.getResourceId(1, 0);
        obtainStyledAttributes.recycle();
        return b(context, resourceId, resourceId2, aVar);
    }

    public static c d(TypedArray typedArray, int i6, c cVar) {
        TypedValue peekValue = typedArray.peekValue(i6);
        if (peekValue == null) {
            return cVar;
        }
        int i9 = peekValue.type;
        if (i9 == 5) {
            return new a((float) TypedValue.complexToDimensionPixelSize(peekValue.data, typedArray.getResources().getDisplayMetrics()));
        }
        if (i9 == 6) {
            return new h(peekValue.getFraction(1.0f, 1.0f));
        }
        return cVar;
    }

    public final boolean e(RectF rectF) {
        boolean z9;
        boolean z10;
        boolean z11;
        Class<e> cls = e.class;
        if (!this.f1253l.getClass().equals(cls) || !this.j.getClass().equals(cls) || !this.f1251i.getClass().equals(cls) || !this.f1252k.getClass().equals(cls)) {
            z9 = false;
        } else {
            z9 = true;
        }
        float a3 = this.f1247e.a(rectF);
        if (this.f1248f.a(rectF) == a3 && this.f1250h.a(rectF) == a3 && this.f1249g.a(rectF) == a3) {
            z10 = true;
        } else {
            z10 = false;
        }
        if (!(this.f1244b instanceof i) || !(this.f1243a instanceof i) || !(this.f1245c instanceof i) || !(this.f1246d instanceof i)) {
            z11 = false;
        } else {
            z11 = true;
        }
        if (!z9 || !z10 || !z11) {
            return false;
        }
        return true;
    }

    /* JADX WARNING: type inference failed for: r0v0, types: [F3.j, java.lang.Object] */
    public final j f() {
        ? obj = new Object();
        obj.f1231a = this.f1243a;
        obj.f1232b = this.f1244b;
        obj.f1233c = this.f1245c;
        obj.f1234d = this.f1246d;
        obj.f1235e = this.f1247e;
        obj.f1236f = this.f1248f;
        obj.f1237g = this.f1249g;
        obj.f1238h = this.f1250h;
        obj.f1239i = this.f1251i;
        obj.j = this.j;
        obj.f1240k = this.f1252k;
        obj.f1241l = this.f1253l;
        return obj;
    }
}
