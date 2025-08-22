package p0;

import android.text.InputFilter;
import android.text.method.PasswordTransformationMethod;
import android.text.method.TransformationMethod;
import android.util.SparseArray;
import android.widget.TextView;
import k4.u0;

public final class f extends u0 {

    /* renamed from: a  reason: collision with root package name */
    public final TextView f21956a;

    /* renamed from: b  reason: collision with root package name */
    public final C1567d f21957b;

    /* renamed from: c  reason: collision with root package name */
    public boolean f21958c = true;

    public f(TextView textView) {
        this.f21956a = textView;
        this.f21957b = new C1567d(textView);
    }

    public final void A(boolean z9) {
        if (z9) {
            TextView textView = this.f21956a;
            textView.setTransformationMethod(E(textView.getTransformationMethod()));
        }
    }

    public final void D(boolean z9) {
        this.f21958c = z9;
        TextView textView = this.f21956a;
        textView.setTransformationMethod(E(textView.getTransformationMethod()));
        textView.setFilters(j(textView.getFilters()));
    }

    public final TransformationMethod E(TransformationMethod transformationMethod) {
        if (this.f21958c) {
            if (!(transformationMethod instanceof i) && !(transformationMethod instanceof PasswordTransformationMethod)) {
                return new i(transformationMethod);
            }
            return transformationMethod;
        } else if (transformationMethod instanceof i) {
            return ((i) transformationMethod).f21963a;
        } else {
            return transformationMethod;
        }
    }

    public final InputFilter[] j(InputFilter[] inputFilterArr) {
        if (!this.f21958c) {
            SparseArray sparseArray = new SparseArray(1);
            for (int i6 = 0; i6 < inputFilterArr.length; i6++) {
                InputFilter inputFilter = inputFilterArr[i6];
                if (inputFilter instanceof C1567d) {
                    sparseArray.put(i6, inputFilter);
                }
            }
            if (sparseArray.size() == 0) {
                return inputFilterArr;
            }
            int length = inputFilterArr.length;
            InputFilter[] inputFilterArr2 = new InputFilter[(inputFilterArr.length - sparseArray.size())];
            int i9 = 0;
            for (int i10 = 0; i10 < length; i10++) {
                if (sparseArray.indexOfKey(i10) < 0) {
                    inputFilterArr2[i9] = inputFilterArr[i10];
                    i9++;
                }
            }
            return inputFilterArr2;
        }
        int length2 = inputFilterArr.length;
        int i11 = 0;
        while (true) {
            C1567d dVar = this.f21957b;
            if (i11 >= length2) {
                InputFilter[] inputFilterArr3 = new InputFilter[(inputFilterArr.length + 1)];
                System.arraycopy(inputFilterArr, 0, inputFilterArr3, 0, length2);
                inputFilterArr3[length2] = dVar;
                return inputFilterArr3;
            } else if (inputFilterArr[i11] == dVar) {
                return inputFilterArr;
            } else {
                i11++;
            }
        }
    }

    public final boolean o() {
        return this.f21958c;
    }
}
