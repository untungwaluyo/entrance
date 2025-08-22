package androidx.vectordrawable.graphics.drawable;

import V3.b;
import android.animation.FloatEvaluator;
import android.animation.TypeEvaluator;

public final class e implements TypeEvaluator {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ int f7836a;

    /* renamed from: b  reason: collision with root package name */
    public Object f7837b;

    public /* synthetic */ e(int i6) {
        this.f7836a = i6;
    }

    public final Object evaluate(float f9, Object obj, Object obj2) {
        switch (this.f7836a) {
            case 0:
                M.e[] eVarArr = (M.e[]) obj;
                M.e[] eVarArr2 = (M.e[]) obj2;
                if (b.d(eVarArr, eVarArr2)) {
                    if (!b.d((M.e[]) this.f7837b, eVarArr)) {
                        this.f7837b = b.j(eVarArr);
                    }
                    int i6 = 0;
                    while (i6 < eVarArr.length) {
                        M.e eVar = ((M.e[]) this.f7837b)[i6];
                        M.e eVar2 = eVarArr[i6];
                        M.e eVar3 = eVarArr2[i6];
                        eVar.getClass();
                        eVar.f3882a = eVar2.f3882a;
                        int i9 = 0;
                        while (true) {
                            float[] fArr = eVar2.f3883b;
                            if (i9 < fArr.length) {
                                eVar.f3883b[i9] = (eVar3.f3883b[i9] * f9) + ((1.0f - f9) * fArr[i9]);
                                i9++;
                            } else {
                                i6++;
                            }
                        }
                    }
                    return (M.e[]) this.f7837b;
                }
                throw new IllegalArgumentException("Can't interpolate between two incompatible pathData");
            default:
                float floatValue = ((FloatEvaluator) this.f7837b).evaluate(f9, (Float) obj, (Float) obj2).floatValue();
                if (floatValue < 0.1f) {
                    floatValue = 0.0f;
                }
                return Float.valueOf(floatValue);
        }
    }
}
