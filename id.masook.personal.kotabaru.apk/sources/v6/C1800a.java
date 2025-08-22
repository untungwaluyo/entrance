package v6;

import W6.a;
import android.content.Intent;
import android.support.v4.media.session.i;
import android.view.View;
import androidx.appcompat.widget.LinearLayoutCompat;
import g6.H;
import id.masook.masookpersonal.ui.cuti.daftarAjuan.ListDaftarAjuanActivity;
import id.masook.masookpersonal.ui.cuti.detailCuti.DetailCutiActivity;
import id.masook.masookpersonal.ui.cuti.formPengajuan.FormPengajuanCutiActivity;
import id.masook.masookpersonal.ui.cuti.riwayat.approval.RiwayatApprovalActivity;
import id.masook.masookpersonal.ui.cuti.riwayat.cuti.RiwayatCutiActivity;
import id.masook.masookpersonal.ui.cuti.saldo.SaldoCutiActivity;
import kotlin.jvm.internal.k;

/* renamed from: v6.a  reason: case insensitive filesystem */
public final /* synthetic */ class C1800a implements View.OnClickListener {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ int f23679a;

    /* renamed from: b  reason: collision with root package name */
    public final /* synthetic */ C1802c f23680b;

    public /* synthetic */ C1800a(C1802c cVar, int i6) {
        this.f23679a = i6;
        this.f23680b = cVar;
    }

    public final void onClick(View view) {
        switch (this.f23679a) {
            case 0:
                C1802c cVar = this.f23680b;
                cVar.Z(2);
                H h5 = cVar.f23684X;
                k.c(h5);
                LinearLayoutCompat linearLayoutCompat = h5.f16388K;
                k.e(linearLayoutCompat, "llcAjuanCuti");
                H h9 = cVar.f23684X;
                k.c(h9);
                LinearLayoutCompat linearLayoutCompat2 = h9.f16392O;
                k.e(linearLayoutCompat2, "llcPersetujuanCutiCuti");
                a.e(linearLayoutCompat, linearLayoutCompat2);
                H h10 = cVar.f23684X;
                k.c(h10);
                LinearLayoutCompat linearLayoutCompat3 = h10.f16392O;
                k.e(linearLayoutCompat3, "llcPersetujuanCutiCuti");
                H h11 = cVar.f23684X;
                k.c(h11);
                LinearLayoutCompat linearLayoutCompat4 = h11.f16388K;
                k.e(linearLayoutCompat4, "llcAjuanCuti");
                a.t(linearLayoutCompat3, linearLayoutCompat4);
                return;
            case 1:
                C1802c cVar2 = this.f23680b;
                cVar2.Y(new Intent(cVar2.P(), RiwayatApprovalActivity.class));
                return;
            case 2:
                C1802c cVar3 = this.f23680b;
                Intent intent = new Intent(cVar3.P(), DetailCutiActivity.class);
                intent.putExtra("CutiID", String.valueOf(cVar3.f23687p0));
                intent.putExtra("Approv", "2");
                cVar3.Y(intent);
                return;
            case 3:
                C1802c cVar4 = this.f23680b;
                Intent intent2 = new Intent(cVar4.P(), DetailCutiActivity.class);
                intent2.putExtra("CutiID", String.valueOf(cVar4.f23688q0));
                intent2.putExtra("Approv", "2");
                cVar4.Y(intent2);
                return;
            case 4:
                C1802c cVar5 = this.f23680b;
                Intent intent3 = new Intent(cVar5.P(), FormPengajuanCutiActivity.class);
                intent3.putExtra("IsEdit", "0");
                cVar5.Y(intent3);
                return;
            case 5:
                C1802c cVar6 = this.f23680b;
                cVar6.Y(new Intent(cVar6.P(), ListDaftarAjuanActivity.class));
                return;
            case 6:
                try {
                    i.e(this.f23680b.R(), "https://t.me/tanyajawabmasook001");
                    return;
                } catch (Exception e9) {
                    e9.printStackTrace();
                    return;
                }
            case 7:
                C1802c cVar7 = this.f23680b;
                cVar7.Y(new Intent(cVar7.P(), SaldoCutiActivity.class));
                return;
            case 8:
                C1802c cVar8 = this.f23680b;
                cVar8.Y(new Intent(cVar8.P(), RiwayatCutiActivity.class));
                return;
            case 9:
                C1802c cVar9 = this.f23680b;
                Intent intent4 = new Intent(cVar9.P(), DetailCutiActivity.class);
                intent4.putExtra("CutiID", String.valueOf(cVar9.f23685Y));
                cVar9.Y(intent4);
                return;
            case 10:
                C1802c cVar10 = this.f23680b;
                Intent intent5 = new Intent(cVar10.P(), DetailCutiActivity.class);
                intent5.putExtra("CutiID", String.valueOf(cVar10.f23686Z));
                cVar10.Y(intent5);
                return;
            default:
                C1802c cVar11 = this.f23680b;
                cVar11.Z(1);
                H h12 = cVar11.f23684X;
                k.c(h12);
                LinearLayoutCompat linearLayoutCompat5 = h12.f16388K;
                k.e(linearLayoutCompat5, "llcAjuanCuti");
                H h13 = cVar11.f23684X;
                k.c(h13);
                LinearLayoutCompat linearLayoutCompat6 = h13.f16392O;
                k.e(linearLayoutCompat6, "llcPersetujuanCutiCuti");
                a.t(linearLayoutCompat5, linearLayoutCompat6);
                H h14 = cVar11.f23684X;
                k.c(h14);
                LinearLayoutCompat linearLayoutCompat7 = h14.f16392O;
                k.e(linearLayoutCompat7, "llcPersetujuanCutiCuti");
                H h15 = cVar11.f23684X;
                k.c(h15);
                LinearLayoutCompat linearLayoutCompat8 = h15.f16388K;
                k.e(linearLayoutCompat8, "llcAjuanCuti");
                a.e(linearLayoutCompat7, linearLayoutCompat8);
                return;
        }
    }
}
