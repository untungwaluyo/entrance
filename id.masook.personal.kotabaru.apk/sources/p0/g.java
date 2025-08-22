package p0;

import android.text.InputFilter;
import android.text.method.TransformationMethod;
import android.widget.TextView;
import k4.u0;
import n0.C1438h;

public final class g extends u0 {

    /* renamed from: a  reason: collision with root package name */
    public final f f21959a;

    public g(TextView textView) {
        this.f21959a = new f(textView);
    }

    public final void A(boolean z9) {
        boolean z10;
        if (C1438h.f20740k != null) {
            z10 = true;
        } else {
            z10 = false;
        }
        if (z10) {
            this.f21959a.A(z9);
        }
    }

    public final void D(boolean z9) {
        boolean z10;
        if (C1438h.f20740k != null) {
            z10 = true;
        } else {
            z10 = false;
        }
        f fVar = this.f21959a;
        if (!z10) {
            fVar.f21958c = z9;
        } else {
            fVar.D(z9);
        }
    }

    public final TransformationMethod E(TransformationMethod transformationMethod) {
        boolean z9;
        if (C1438h.f20740k != null) {
            z9 = true;
        } else {
            z9 = false;
        }
        if (!z9) {
            return transformationMethod;
        }
        return this.f21959a.E(transformationMethod);
    }

    public final InputFilter[] j(InputFilter[] inputFilterArr) {
        boolean z9;
        if (C1438h.f20740k != null) {
            z9 = true;
        } else {
            z9 = false;
        }
        if (!z9) {
            return inputFilterArr;
        }
        return this.f21959a.j(inputFilterArr);
    }

    public final boolean o() {
        return this.f21959a.f21958c;
    }
}
