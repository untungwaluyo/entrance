package A6;

import L8.d;
import android.view.View;
import id.masook.masookpersonal.data.remote.models.cuti.DataDaftarAjuan;
import kotlin.jvm.internal.k;
import v6.p;

public final /* synthetic */ class a implements View.OnClickListener {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ int f132a;

    /* renamed from: b  reason: collision with root package name */
    public final /* synthetic */ DataDaftarAjuan f133b;

    public /* synthetic */ a(DataDaftarAjuan dataDaftarAjuan, int i6) {
        this.f132a = i6;
        this.f133b = dataDaftarAjuan;
    }

    /* JADX WARNING: type inference failed for: r0v2, types: [w6.a, java.lang.Object] */
    public final void onClick(View view) {
        switch (this.f132a) {
            case 0:
                d b9 = d.b();
                Integer cutiId = this.f133b.getCutiId();
                k.c(cutiId);
                b9.e(new p(cutiId.intValue()));
                return;
            case 1:
                d b10 = d.b();
                Integer cutiId2 = this.f133b.getCutiId();
                k.c(cutiId2);
                b10.e(new p(cutiId2.intValue()));
                return;
            default:
                d b11 = d.b();
                Integer cutiId3 = this.f133b.getCutiId();
                k.c(cutiId3);
                int intValue = cutiId3.intValue();
                ? obj = new Object();
                obj.f23926a = intValue;
                b11.e(obj);
                return;
        }
    }
}
