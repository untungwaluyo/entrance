package S4;

import a5.C0263a;
import a5.b;

public final class j extends B {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ int f5292a;

    public /* synthetic */ j(int i6) {
        this.f5292a = i6;
    }

    public final Object b(C0263a aVar) {
        switch (this.f5292a) {
            case 0:
                if (aVar.z0() != 9) {
                    return Double.valueOf(aVar.q0());
                }
                aVar.v0();
                return null;
            case 1:
                if (aVar.z0() != 9) {
                    return Float.valueOf((float) aVar.q0());
                }
                aVar.v0();
                return null;
            default:
                aVar.G0();
                return null;
        }
    }

    public final void c(b bVar, Object obj) {
        switch (this.f5292a) {
            case 0:
                Number number = (Number) obj;
                if (number == null) {
                    bVar.w();
                    return;
                }
                double doubleValue = number.doubleValue();
                n.a(doubleValue);
                bVar.q0(doubleValue);
                return;
            case 1:
                Number number2 = (Number) obj;
                if (number2 == null) {
                    bVar.w();
                    return;
                }
                float floatValue = number2.floatValue();
                n.a((double) floatValue);
                if (!(number2 instanceof Float)) {
                    number2 = Float.valueOf(floatValue);
                }
                bVar.s0(number2);
                return;
            default:
                bVar.w();
                return;
        }
    }

    public String toString() {
        switch (this.f5292a) {
            case 2:
                return "AnonymousOrNonStaticLocalClassAdapter";
            default:
                return super.toString();
        }
    }
}
