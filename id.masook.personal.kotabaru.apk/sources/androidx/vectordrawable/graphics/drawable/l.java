package androidx.vectordrawable.graphics.drawable;

import M.e;
import V3.b;

public abstract class l extends k {

    /* renamed from: a  reason: collision with root package name */
    public e[] f7860a = null;

    /* renamed from: b  reason: collision with root package name */
    public String f7861b;

    /* renamed from: c  reason: collision with root package name */
    public int f7862c = 0;

    public l() {
    }

    public e[] getPathData() {
        return this.f7860a;
    }

    public String getPathName() {
        return this.f7861b;
    }

    public void setPathData(e[] eVarArr) {
        if (!b.d(this.f7860a, eVarArr)) {
            this.f7860a = b.j(eVarArr);
            return;
        }
        e[] eVarArr2 = this.f7860a;
        for (int i6 = 0; i6 < eVarArr.length; i6++) {
            eVarArr2[i6].f3882a = eVarArr[i6].f3882a;
            int i9 = 0;
            while (true) {
                float[] fArr = eVarArr[i6].f3883b;
                if (i9 >= fArr.length) {
                    break;
                }
                eVarArr2[i6].f3883b[i9] = fArr[i9];
                i9++;
            }
        }
    }

    public l(l lVar) {
        this.f7861b = lVar.f7861b;
        this.f7860a = b.j(lVar.f7860a);
    }
}
