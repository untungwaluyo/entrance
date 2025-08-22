package A6;

import I7.s;
import android.view.View;
import android.widget.TextView;
import com.google.android.material.chip.Chip;
import g6.C0983b;
import id.masook.masookpersonal.data.remote.models.Organisasi;
import id.masook.masookpersonal.ui.cuti.riwayat.approval.RiwayatApprovalActivity;
import java.util.ArrayList;
import kotlin.jvm.internal.k;
import v6.o;

public final /* synthetic */ class g implements View.OnClickListener {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ int f142a;

    /* renamed from: b  reason: collision with root package name */
    public final /* synthetic */ RiwayatApprovalActivity f143b;

    public /* synthetic */ g(RiwayatApprovalActivity riwayatApprovalActivity, int i6) {
        this.f142a = i6;
        this.f143b = riwayatApprovalActivity;
    }

    public final void onClick(View view) {
        String str;
        String str2;
        s sVar = s.f2836a;
        String str3 = null;
        RiwayatApprovalActivity riwayatApprovalActivity = this.f143b;
        switch (this.f142a) {
            case 0:
                int i6 = RiwayatApprovalActivity.f17752L;
                riwayatApprovalActivity.onBackPressed();
                return;
            case 1:
                C0983b bVar = riwayatApprovalActivity.f17754C;
                if (bVar != null) {
                    TextView textView = bVar.f16528c;
                    if (bVar != null) {
                        TextView textView2 = bVar.f16537m;
                        if (bVar != null) {
                            TextView textView3 = bVar.f16529d;
                            if (bVar != null) {
                                Chip chip = (Chip) bVar.f16532g;
                                if (bVar != null) {
                                    Chip chip2 = (Chip) bVar.f16530e;
                                    if (bVar != null) {
                                        RiwayatApprovalActivity.v(textView, textView2, textView3, chip, chip2, (Chip) bVar.f16531f);
                                        riwayatApprovalActivity.r();
                                        riwayatApprovalActivity.f17759H = 1;
                                        d dVar = riwayatApprovalActivity.f17755D;
                                        if (dVar != null) {
                                            dVar.k(sVar);
                                            ((ArrayList) dVar.f137f).clear();
                                            o s3 = riwayatApprovalActivity.s();
                                            Organisasi h5 = riwayatApprovalActivity.t().h();
                                            if (h5 != null) {
                                                str3 = h5.getOrganisasiKode();
                                            }
                                            o.f(s3, String.valueOf(str3), "5", "6", 8);
                                            return;
                                        }
                                        k.m("approvalAdapter");
                                        throw null;
                                    }
                                    k.m("binding");
                                    throw null;
                                }
                                k.m("binding");
                                throw null;
                            }
                            k.m("binding");
                            throw null;
                        }
                        k.m("binding");
                        throw null;
                    }
                    k.m("binding");
                    throw null;
                }
                k.m("binding");
                throw null;
            case 2:
                C0983b bVar2 = riwayatApprovalActivity.f17754C;
                if (bVar2 != null) {
                    TextView textView4 = bVar2.f16529d;
                    if (bVar2 != null) {
                        TextView textView5 = bVar2.f16537m;
                        if (bVar2 != null) {
                            TextView textView6 = bVar2.f16528c;
                            if (bVar2 != null) {
                                Chip chip3 = (Chip) bVar2.f16530e;
                                if (bVar2 != null) {
                                    Chip chip4 = (Chip) bVar2.f16531f;
                                    if (bVar2 != null) {
                                        RiwayatApprovalActivity.v(textView4, textView5, textView6, chip3, chip4, (Chip) bVar2.f16532g);
                                        riwayatApprovalActivity.r();
                                        riwayatApprovalActivity.f17759H = 2;
                                        d dVar2 = riwayatApprovalActivity.f17755D;
                                        if (dVar2 != null) {
                                            dVar2.k(sVar);
                                            ((ArrayList) dVar2.f137f).clear();
                                            o s9 = riwayatApprovalActivity.s();
                                            Organisasi h9 = riwayatApprovalActivity.t().h();
                                            if (h9 != null) {
                                                str = h9.getOrganisasiKode();
                                            } else {
                                                str = null;
                                            }
                                            o.f(s9, String.valueOf(str), "5", (String) null, 12);
                                            return;
                                        }
                                        k.m("approvalAdapter");
                                        throw null;
                                    }
                                    k.m("binding");
                                    throw null;
                                }
                                k.m("binding");
                                throw null;
                            }
                            k.m("binding");
                            throw null;
                        }
                        k.m("binding");
                        throw null;
                    }
                    k.m("binding");
                    throw null;
                }
                k.m("binding");
                throw null;
            default:
                C0983b bVar3 = riwayatApprovalActivity.f17754C;
                if (bVar3 != null) {
                    TextView textView7 = bVar3.f16537m;
                    if (bVar3 != null) {
                        TextView textView8 = bVar3.f16529d;
                        if (bVar3 != null) {
                            TextView textView9 = bVar3.f16528c;
                            if (bVar3 != null) {
                                Chip chip5 = (Chip) bVar3.f16531f;
                                if (bVar3 != null) {
                                    Chip chip6 = (Chip) bVar3.f16532g;
                                    if (bVar3 != null) {
                                        RiwayatApprovalActivity.v(textView7, textView8, textView9, chip5, chip6, (Chip) bVar3.f16530e);
                                        riwayatApprovalActivity.r();
                                        riwayatApprovalActivity.f17759H = 3;
                                        d dVar3 = riwayatApprovalActivity.f17755D;
                                        if (dVar3 != null) {
                                            dVar3.k(sVar);
                                            ((ArrayList) dVar3.f137f).clear();
                                            o s10 = riwayatApprovalActivity.s();
                                            Organisasi h10 = riwayatApprovalActivity.t().h();
                                            if (h10 != null) {
                                                str2 = h10.getOrganisasiKode();
                                            } else {
                                                str2 = null;
                                            }
                                            o.f(s10, String.valueOf(str2), "6", (String) null, 12);
                                            return;
                                        }
                                        k.m("approvalAdapter");
                                        throw null;
                                    }
                                    k.m("binding");
                                    throw null;
                                }
                                k.m("binding");
                                throw null;
                            }
                            k.m("binding");
                            throw null;
                        }
                        k.m("binding");
                        throw null;
                    }
                    k.m("binding");
                    throw null;
                }
                k.m("binding");
                throw null;
        }
    }
}
