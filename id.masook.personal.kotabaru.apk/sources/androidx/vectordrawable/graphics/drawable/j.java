package androidx.vectordrawable.graphics.drawable;

import android.graphics.Matrix;
import android.graphics.Paint;
import java.util.ArrayList;
import u.e;

public final class j extends k {

    /* renamed from: a  reason: collision with root package name */
    public final Matrix f7850a;

    /* renamed from: b  reason: collision with root package name */
    public final ArrayList f7851b;

    /* renamed from: c  reason: collision with root package name */
    public float f7852c;

    /* renamed from: d  reason: collision with root package name */
    public float f7853d;

    /* renamed from: e  reason: collision with root package name */
    public float f7854e;

    /* renamed from: f  reason: collision with root package name */
    public float f7855f;

    /* renamed from: g  reason: collision with root package name */
    public float f7856g;

    /* renamed from: h  reason: collision with root package name */
    public float f7857h;

    /* renamed from: i  reason: collision with root package name */
    public float f7858i;
    public final Matrix j;

    /* renamed from: k  reason: collision with root package name */
    public String f7859k;

    public j() {
        this.f7850a = new Matrix();
        this.f7851b = new ArrayList();
        this.f7852c = 0.0f;
        this.f7853d = 0.0f;
        this.f7854e = 0.0f;
        this.f7855f = 1.0f;
        this.f7856g = 1.0f;
        this.f7857h = 0.0f;
        this.f7858i = 0.0f;
        this.j = new Matrix();
        this.f7859k = null;
    }

    public final boolean a() {
        int i6 = 0;
        while (true) {
            ArrayList arrayList = this.f7851b;
            if (i6 >= arrayList.size()) {
                return false;
            }
            if (((k) arrayList.get(i6)).a()) {
                return true;
            }
            i6++;
        }
    }

    public final boolean b(int[] iArr) {
        int i6 = 0;
        boolean z9 = false;
        while (true) {
            ArrayList arrayList = this.f7851b;
            if (i6 >= arrayList.size()) {
                return z9;
            }
            z9 |= ((k) arrayList.get(i6)).b(iArr);
            i6++;
        }
    }

    public final void c() {
        Matrix matrix = this.j;
        matrix.reset();
        matrix.postTranslate(-this.f7853d, -this.f7854e);
        matrix.postScale(this.f7855f, this.f7856g);
        matrix.postRotate(this.f7852c, 0.0f, 0.0f);
        matrix.postTranslate(this.f7857h + this.f7853d, this.f7858i + this.f7854e);
    }

    public String getGroupName() {
        return this.f7859k;
    }

    public Matrix getLocalMatrix() {
        return this.j;
    }

    public float getPivotX() {
        return this.f7853d;
    }

    public float getPivotY() {
        return this.f7854e;
    }

    public float getRotation() {
        return this.f7852c;
    }

    public float getScaleX() {
        return this.f7855f;
    }

    public float getScaleY() {
        return this.f7856g;
    }

    public float getTranslateX() {
        return this.f7857h;
    }

    public float getTranslateY() {
        return this.f7858i;
    }

    public void setPivotX(float f9) {
        if (f9 != this.f7853d) {
            this.f7853d = f9;
            c();
        }
    }

    public void setPivotY(float f9) {
        if (f9 != this.f7854e) {
            this.f7854e = f9;
            c();
        }
    }

    public void setRotation(float f9) {
        if (f9 != this.f7852c) {
            this.f7852c = f9;
            c();
        }
    }

    public void setScaleX(float f9) {
        if (f9 != this.f7855f) {
            this.f7855f = f9;
            c();
        }
    }

    public void setScaleY(float f9) {
        if (f9 != this.f7856g) {
            this.f7856g = f9;
            c();
        }
    }

    public void setTranslateX(float f9) {
        if (f9 != this.f7857h) {
            this.f7857h = f9;
            c();
        }
    }

    public void setTranslateY(float f9) {
        if (f9 != this.f7858i) {
            this.f7858i = f9;
            c();
        }
    }

    /* JADX WARNING: type inference failed for: r4v5, types: [androidx.vectordrawable.graphics.drawable.l, androidx.vectordrawable.graphics.drawable.i] */
    public j(j jVar, e eVar) {
        l lVar;
        this.f7850a = new Matrix();
        this.f7851b = new ArrayList();
        this.f7852c = 0.0f;
        this.f7853d = 0.0f;
        this.f7854e = 0.0f;
        this.f7855f = 1.0f;
        this.f7856g = 1.0f;
        this.f7857h = 0.0f;
        this.f7858i = 0.0f;
        Matrix matrix = new Matrix();
        this.j = matrix;
        this.f7859k = null;
        this.f7852c = jVar.f7852c;
        this.f7853d = jVar.f7853d;
        this.f7854e = jVar.f7854e;
        this.f7855f = jVar.f7855f;
        this.f7856g = jVar.f7856g;
        this.f7857h = jVar.f7857h;
        this.f7858i = jVar.f7858i;
        String str = jVar.f7859k;
        this.f7859k = str;
        if (str != null) {
            eVar.put(str, this);
        }
        matrix.set(jVar.j);
        ArrayList arrayList = jVar.f7851b;
        for (int i6 = 0; i6 < arrayList.size(); i6++) {
            Object obj = arrayList.get(i6);
            if (obj instanceof j) {
                this.f7851b.add(new j((j) obj, eVar));
            } else {
                if (obj instanceof i) {
                    i iVar = (i) obj;
                    ? lVar2 = new l(iVar);
                    lVar2.f7841e = 0.0f;
                    lVar2.f7843g = 1.0f;
                    lVar2.f7844h = 1.0f;
                    lVar2.f7845i = 0.0f;
                    lVar2.j = 1.0f;
                    lVar2.f7846k = 0.0f;
                    lVar2.f7847l = Paint.Cap.BUTT;
                    lVar2.f7848m = Paint.Join.MITER;
                    lVar2.f7849n = 4.0f;
                    lVar2.f7840d = iVar.f7840d;
                    lVar2.f7841e = iVar.f7841e;
                    lVar2.f7843g = iVar.f7843g;
                    lVar2.f7842f = iVar.f7842f;
                    lVar2.f7862c = iVar.f7862c;
                    lVar2.f7844h = iVar.f7844h;
                    lVar2.f7845i = iVar.f7845i;
                    lVar2.j = iVar.j;
                    lVar2.f7846k = iVar.f7846k;
                    lVar2.f7847l = iVar.f7847l;
                    lVar2.f7848m = iVar.f7848m;
                    lVar2.f7849n = iVar.f7849n;
                    lVar = lVar2;
                } else if (obj instanceof h) {
                    lVar = new l((h) obj);
                } else {
                    throw new IllegalStateException("Unknown object in the tree!");
                }
                this.f7851b.add(lVar);
                String str2 = lVar.f7861b;
                if (str2 != null) {
                    eVar.put(str2, lVar);
                }
            }
        }
    }
}
