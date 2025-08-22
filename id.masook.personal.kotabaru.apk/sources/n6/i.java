package N6;

import android.view.View;
import g6.T;
import java.time.YearMonth;
import kotlin.jvm.internal.k;

public final /* synthetic */ class i implements View.OnClickListener {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ int f4329a;

    /* renamed from: b  reason: collision with root package name */
    public final /* synthetic */ m f4330b;

    /* renamed from: c  reason: collision with root package name */
    public final /* synthetic */ YearMonth f4331c;

    public /* synthetic */ i(m mVar, YearMonth yearMonth, int i6) {
        this.f4329a = i6;
        this.f4330b = mVar;
        this.f4331c = yearMonth;
    }

    public final void onClick(View view) {
        switch (this.f4329a) {
            case 0:
                YearMonth yearMonth = this.f4331c;
                m mVar = this.f4330b;
                mVar.f4347t0--;
                T t2 = mVar.f4340X;
                k.c(t2);
                YearMonth B9 = yearMonth.plusMonths(mVar.f4347t0);
                k.e(B9, "plusMonths(...)");
                t2.f16472t.r0(B9);
                return;
            default:
                YearMonth yearMonth2 = this.f4331c;
                m mVar2 = this.f4330b;
                mVar2.f4347t0++;
                T t4 = mVar2.f4340X;
                k.c(t4);
                YearMonth B10 = yearMonth2.plusMonths(mVar2.f4347t0);
                k.e(B10, "plusMonths(...)");
                t4.f16472t.r0(B10);
                return;
        }
    }
}
