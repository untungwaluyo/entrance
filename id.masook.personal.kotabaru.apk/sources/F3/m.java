package F3;

import B8.g;
import C1.b;
import android.graphics.Matrix;
import android.graphics.Path;
import android.graphics.PointF;
import android.graphics.RectF;
import java.util.ArrayList;
import java.util.BitSet;
import y1.C1868e;

public final class m {

    /* renamed from: a  reason: collision with root package name */
    public final b[] f1255a = new b[4];

    /* renamed from: b  reason: collision with root package name */
    public final Matrix[] f1256b = new Matrix[4];

    /* renamed from: c  reason: collision with root package name */
    public final Matrix[] f1257c = new Matrix[4];

    /* renamed from: d  reason: collision with root package name */
    public final PointF f1258d = new PointF();

    /* renamed from: e  reason: collision with root package name */
    public final Path f1259e = new Path();

    /* renamed from: f  reason: collision with root package name */
    public final Path f1260f = new Path();

    /* renamed from: g  reason: collision with root package name */
    public final b f1261g = new b();

    /* renamed from: h  reason: collision with root package name */
    public final float[] f1262h = new float[2];

    /* renamed from: i  reason: collision with root package name */
    public final float[] f1263i = new float[2];
    public final Path j = new Path();

    /* renamed from: k  reason: collision with root package name */
    public final Path f1264k = new Path();

    /* renamed from: l  reason: collision with root package name */
    public final boolean f1265l = true;

    public m() {
        for (int i6 = 0; i6 < 4; i6++) {
            this.f1255a[i6] = new b();
            this.f1256b[i6] = new Matrix();
            this.f1257c[i6] = new Matrix();
        }
    }

    public final void a(k kVar, float f9, RectF rectF, C1868e eVar, Path path) {
        Matrix[] matrixArr;
        Matrix[] matrixArr2;
        b[] bVarArr;
        int i6;
        float[] fArr;
        float f10;
        e eVar2;
        Path path2;
        c cVar;
        g gVar;
        Path path3;
        m mVar = this;
        k kVar2 = kVar;
        float f11 = f9;
        RectF rectF2 = rectF;
        C1868e eVar3 = eVar;
        Path path4 = path;
        path.rewind();
        Path path5 = mVar.f1259e;
        path5.rewind();
        Path path6 = mVar.f1260f;
        path6.rewind();
        path6.addRect(rectF2, Path.Direction.CW);
        int i9 = 0;
        while (true) {
            matrixArr = mVar.f1257c;
            matrixArr2 = mVar.f1256b;
            bVarArr = mVar.f1255a;
            i6 = 4;
            fArr = mVar.f1262h;
            if (i9 >= 4) {
                break;
            }
            if (i9 == 1) {
                cVar = kVar2.f1249g;
            } else if (i9 == 2) {
                cVar = kVar2.f1250h;
            } else if (i9 != 3) {
                cVar = kVar2.f1248f;
            } else {
                cVar = kVar2.f1247e;
            }
            if (i9 == 1) {
                gVar = kVar2.f1245c;
            } else if (i9 == 2) {
                gVar = kVar2.f1246d;
            } else if (i9 != 3) {
                gVar = kVar2.f1244b;
            } else {
                gVar = kVar2.f1243a;
            }
            b bVar = bVarArr[i9];
            gVar.getClass();
            gVar.i(bVar, f11, cVar.a(rectF2));
            int i10 = i9 + 1;
            float f12 = (float) ((i10 % 4) * 90);
            matrixArr2[i9].reset();
            PointF pointF = mVar.f1258d;
            int i11 = i10;
            if (i9 == 1) {
                path3 = path5;
                pointF.set(rectF2.right, rectF2.bottom);
            } else if (i9 == 2) {
                path3 = path5;
                pointF.set(rectF2.left, rectF2.bottom);
            } else if (i9 != 3) {
                path3 = path5;
                pointF.set(rectF2.right, rectF2.top);
            } else {
                path3 = path5;
                pointF.set(rectF2.left, rectF2.top);
            }
            matrixArr2[i9].setTranslate(pointF.x, pointF.y);
            matrixArr2[i9].preRotate(f12);
            b bVar2 = bVarArr[i9];
            fArr[0] = bVar2.f530b;
            fArr[1] = bVar2.f531c;
            matrixArr2[i9].mapPoints(fArr);
            matrixArr[i9].reset();
            matrixArr[i9].setTranslate(fArr[0], fArr[1]);
            matrixArr[i9].preRotate(f12);
            i9 = i11;
            path5 = path3;
        }
        Path path7 = path5;
        int i12 = 0;
        while (i12 < i6) {
            b bVar3 = bVarArr[i12];
            bVar3.getClass();
            fArr[0] = 0.0f;
            fArr[1] = bVar3.f529a;
            matrixArr2[i12].mapPoints(fArr);
            if (i12 == 0) {
                path4.moveTo(fArr[0], fArr[1]);
            } else {
                path4.lineTo(fArr[0], fArr[1]);
            }
            bVarArr[i12].c(matrixArr2[i12], path4);
            if (eVar3 != null) {
                b bVar4 = bVarArr[i12];
                Matrix matrix = matrixArr2[i12];
                g gVar2 = (g) eVar3.f24377b;
                BitSet bitSet = gVar2.f1212d;
                bVar4.getClass();
                bitSet.set(i12, false);
                bVar4.b(bVar4.f533e);
                gVar2.f1210b[i12] = new n(new ArrayList((ArrayList) bVar4.f535g), new Matrix(matrix));
            }
            int i13 = i12 + 1;
            int i14 = i13 % 4;
            b bVar5 = bVarArr[i12];
            fArr[0] = bVar5.f530b;
            fArr[1] = bVar5.f531c;
            matrixArr2[i12].mapPoints(fArr);
            b bVar6 = bVarArr[i14];
            bVar6.getClass();
            float[] fArr2 = mVar.f1263i;
            fArr2[0] = 0.0f;
            fArr2[1] = bVar6.f529a;
            matrixArr2[i14].mapPoints(fArr2);
            int i15 = i13;
            float max = Math.max(((float) Math.hypot((double) (fArr[0] - fArr2[0]), (double) (fArr[1] - fArr2[1]))) - 0.001f, 0.0f);
            b bVar7 = bVarArr[i12];
            fArr[0] = bVar7.f530b;
            fArr[1] = bVar7.f531c;
            matrixArr2[i12].mapPoints(fArr);
            if (i12 == 1 || i12 == 3) {
                f10 = Math.abs(rectF.centerX() - fArr[0]);
            } else {
                f10 = Math.abs(rectF.centerY() - fArr[1]);
            }
            b bVar8 = mVar.f1261g;
            bVar8.e(0.0f, 270.0f, 0.0f);
            if (i12 == 1) {
                eVar2 = kVar2.f1252k;
            } else if (i12 == 2) {
                eVar2 = kVar2.f1253l;
            } else if (i12 != 3) {
                eVar2 = kVar2.j;
            } else {
                eVar2 = kVar2.f1251i;
            }
            eVar2.o(max, f10, f11, bVar8);
            Path path8 = mVar.j;
            path8.reset();
            bVar8.c(matrixArr[i12], path8);
            if (!mVar.f1265l || (!mVar.b(path8, i12) && !mVar.b(path8, i14))) {
                path2 = path7;
                bVar8.c(matrixArr[i12], path4);
            } else {
                path8.op(path8, path6, Path.Op.DIFFERENCE);
                fArr[0] = 0.0f;
                fArr[1] = bVar8.f529a;
                matrixArr[i12].mapPoints(fArr);
                path2 = path7;
                path2.moveTo(fArr[0], fArr[1]);
                bVar8.c(matrixArr[i12], path2);
            }
            C1868e eVar4 = eVar;
            if (eVar4 != null) {
                Matrix matrix2 = matrixArr[i12];
                g gVar3 = (g) eVar4.f24377b;
                gVar3.f1212d.set(i12 + 4, false);
                bVar8.b(bVar8.f533e);
                gVar3.f1211c[i12] = new n(new ArrayList((ArrayList) bVar8.f535g), new Matrix(matrix2));
            }
            mVar = this;
            kVar2 = kVar;
            eVar3 = eVar4;
            path7 = path2;
            i12 = i15;
            i6 = 4;
            RectF rectF3 = rectF;
        }
        Path path9 = path7;
        path.close();
        path9.close();
        if (!path9.isEmpty()) {
            path4.op(path9, Path.Op.UNION);
        }
    }

    public final boolean b(Path path, int i6) {
        Path path2 = this.f1264k;
        path2.reset();
        this.f1255a[i6].c(this.f1256b[i6], path2);
        RectF rectF = new RectF();
        path.computeBounds(rectF, true);
        path2.computeBounds(rectF, true);
        path.op(path2, Path.Op.INTERSECT);
        path.computeBounds(rectF, true);
        if (!rectF.isEmpty()) {
            return true;
        }
        if (rectF.width() <= 1.0f || rectF.height() <= 1.0f) {
            return false;
        }
        return true;
    }
}
