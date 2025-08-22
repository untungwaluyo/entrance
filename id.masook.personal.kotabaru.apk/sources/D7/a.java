package D7;

import kotlin.jvm.internal.k;
import kotlin.jvm.internal.l;
import s7.C1731i;

public final class a extends l implements V7.l {

    /* renamed from: h  reason: collision with root package name */
    public final /* synthetic */ double f661h;

    /* renamed from: i  reason: collision with root package name */
    public final /* synthetic */ float f662i;

    /* JADX INFO: super call moved to the top of the method (can break code semantics) */
    public a(double d9, float f9) {
        super(1);
        this.f661h = d9;
        this.f662i = f9;
    }

    public final Object invoke(Object obj) {
        boolean z9;
        int i6;
        C1731i iVar = (C1731i) obj;
        k.g(iVar, "it");
        float f9 = Float.NaN;
        int i9 = iVar.f23250a;
        if (!(i9 == 0 || (i6 = iVar.f23251b) == 0)) {
            f9 = ((float) i9) / ((float) i6);
        }
        if (((double) Math.abs(this.f662i - f9)) <= this.f661h) {
            z9 = true;
        } else {
            z9 = false;
        }
        return Boolean.valueOf(z9);
    }
}
