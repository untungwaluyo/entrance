package A6;

import H7.r;
import V7.l;
import W6.a;
import android.widget.LinearLayout;
import android.widget.ProgressBar;
import g6.C0983b;
import id.masook.masookpersonal.data.remote.models.User;
import id.masook.masookpersonal.data.remote.models.cuti.DataDaftarAjuan;
import id.masook.masookpersonal.data.remote.models.cuti.PetugasSetujuCutiItem;
import id.masook.masookpersonal.data.remote.responses.DataStatistikCuti;
import id.masook.masookpersonal.data.remote.responses.GetDaftarAjuanResponse;
import id.masook.masookpersonal.data.remote.responses.GetStatistikCutiResponse;
import id.masook.masookpersonal.data.remote.responses.ItemDaftarAjuan;
import id.masook.masookpersonal.ui.cuti.riwayat.approval.RiwayatApprovalActivity;
import id.masook.personal.kotabaru.R;
import java.util.ArrayList;
import kotlin.jvm.internal.k;

public final /* synthetic */ class e implements l {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ int f138a;

    /* renamed from: b  reason: collision with root package name */
    public final /* synthetic */ RiwayatApprovalActivity f139b;

    public /* synthetic */ e(RiwayatApprovalActivity riwayatApprovalActivity, int i6) {
        this.f138a = i6;
        this.f139b = riwayatApprovalActivity;
    }

    public final Object invoke(Object obj) {
        Integer num;
        Integer num2;
        String str;
        ArrayList<DataDaftarAjuan> arrayList;
        Integer num3;
        ArrayList<DataDaftarAjuan> data;
        Integer num4 = null;
        r rVar = r.f2055a;
        RiwayatApprovalActivity riwayatApprovalActivity = this.f139b;
        switch (this.f138a) {
            case 0:
                GetStatistikCutiResponse getStatistikCutiResponse = (GetStatistikCutiResponse) obj;
                C0983b bVar = riwayatApprovalActivity.f17754C;
                if (bVar != null) {
                    DataStatistikCuti data2 = getStatistikCutiResponse.getData();
                    if (data2 != null) {
                        num = data2.getSemua();
                    } else {
                        num = null;
                    }
                    bVar.f16528c.setText(String.valueOf(num));
                    C0983b bVar2 = riwayatApprovalActivity.f17754C;
                    if (bVar2 != null) {
                        DataStatistikCuti data3 = getStatistikCutiResponse.getData();
                        if (data3 != null) {
                            num2 = data3.getDisetujui();
                        } else {
                            num2 = null;
                        }
                        bVar2.f16529d.setText(String.valueOf(num2));
                        C0983b bVar3 = riwayatApprovalActivity.f17754C;
                        if (bVar3 != null) {
                            DataStatistikCuti data4 = getStatistikCutiResponse.getData();
                            if (data4 != null) {
                                num4 = data4.getDitolak();
                            }
                            bVar3.f16537m.setText(String.valueOf(num4));
                            return rVar;
                        }
                        k.m("binding");
                        throw null;
                    }
                    k.m("binding");
                    throw null;
                }
                k.m("binding");
                throw null;
            case 1:
                String str2 = (String) obj;
                int i6 = RiwayatApprovalActivity.f17752L;
                k.c(str2);
                a.g(riwayatApprovalActivity, str2);
                return rVar;
            case 2:
                String str3 = (String) obj;
                C0983b bVar4 = riwayatApprovalActivity.f17754C;
                if (bVar4 != null) {
                    ((ProgressBar) bVar4.f16534i).setVisibility(8);
                    k.c(str3);
                    a.g(riwayatApprovalActivity, str3);
                    return rVar;
                }
                k.m("binding");
                throw null;
            default:
                GetDaftarAjuanResponse getDaftarAjuanResponse = (GetDaftarAjuanResponse) obj;
                int i9 = RiwayatApprovalActivity.f17752L;
                ItemDaftarAjuan data5 = getDaftarAjuanResponse.getData();
                if (!(data5 == null || (data = data5.getData()) == null)) {
                    riwayatApprovalActivity.f17756E.addAll(data);
                }
                C0983b bVar5 = riwayatApprovalActivity.f17754C;
                if (bVar5 != null) {
                    ((ProgressBar) bVar5.f16534i).setVisibility(8);
                    ItemDaftarAjuan data6 = getDaftarAjuanResponse.getData();
                    if (data6 != null) {
                        str = data6.getNextPageUrl();
                    } else {
                        str = null;
                    }
                    riwayatApprovalActivity.f17760I = String.valueOf(str);
                    int i10 = riwayatApprovalActivity.f17759H;
                    ItemDaftarAjuan data7 = getDaftarAjuanResponse.getData();
                    if (data7 != null) {
                        arrayList = data7.getData();
                    } else {
                        arrayList = null;
                    }
                    if (arrayList != null) {
                        for (DataDaftarAjuan dataDaftarAjuan : arrayList) {
                            ArrayList<PetugasSetujuCutiItem> petugasSetujus = dataDaftarAjuan.getPetugasSetujus();
                            if (petugasSetujus != null) {
                                for (PetugasSetujuCutiItem petugasSetujuCutiItem : petugasSetujus) {
                                    User i11 = riwayatApprovalActivity.t().i();
                                    if (i11 != null) {
                                        num3 = i11.getUserId();
                                    } else {
                                        num3 = null;
                                    }
                                    if (k.a(num3, petugasSetujuCutiItem.getUserId())) {
                                        dataDaftarAjuan.setMStatus(petugasSetujuCutiItem.getMStatus());
                                    }
                                }
                            }
                        }
                    }
                    if (i10 == 1) {
                        C0983b bVar6 = riwayatApprovalActivity.f17754C;
                        if (bVar6 != null) {
                            bVar6.f16526a.setVisibility(8);
                            C0983b bVar7 = riwayatApprovalActivity.f17754C;
                            if (bVar7 != null) {
                                ((LinearLayout) bVar7.f16536l).setVisibility(0);
                                if (riwayatApprovalActivity.f17762K != 1) {
                                    d dVar = riwayatApprovalActivity.f17755D;
                                    if (dVar != null) {
                                        dVar.k(arrayList);
                                    } else {
                                        k.m("approvalAdapter");
                                        throw null;
                                    }
                                } else if (arrayList != null) {
                                    d dVar2 = riwayatApprovalActivity.f17755D;
                                    if (dVar2 != null) {
                                        dVar2.l(arrayList);
                                    } else {
                                        k.m("approvalAdapter");
                                        throw null;
                                    }
                                }
                            } else {
                                k.m("binding");
                                throw null;
                            }
                        } else {
                            k.m("binding");
                            throw null;
                        }
                    } else if (i10 != 2) {
                        if (i10 != 3) {
                            C0983b bVar8 = riwayatApprovalActivity.f17754C;
                            if (bVar8 != null) {
                                bVar8.f16526a.setVisibility(8);
                                C0983b bVar9 = riwayatApprovalActivity.f17754C;
                                if (bVar9 != null) {
                                    ((LinearLayout) bVar9.f16536l).setVisibility(0);
                                    if (riwayatApprovalActivity.f17762K != 1) {
                                        d dVar3 = riwayatApprovalActivity.f17755D;
                                        if (dVar3 != null) {
                                            dVar3.k(arrayList);
                                        } else {
                                            k.m("approvalAdapter");
                                            throw null;
                                        }
                                    } else if (arrayList != null) {
                                        d dVar4 = riwayatApprovalActivity.f17755D;
                                        if (dVar4 != null) {
                                            dVar4.l(arrayList);
                                        } else {
                                            k.m("approvalAdapter");
                                            throw null;
                                        }
                                    }
                                } else {
                                    k.m("binding");
                                    throw null;
                                }
                            } else {
                                k.m("binding");
                                throw null;
                            }
                        } else if (riwayatApprovalActivity.f17762K == 1) {
                            if (arrayList != null) {
                                d dVar5 = riwayatApprovalActivity.f17755D;
                                if (dVar5 != null) {
                                    dVar5.l(arrayList);
                                } else {
                                    k.m("approvalAdapter");
                                    throw null;
                                }
                            }
                        } else if (arrayList == null || arrayList.isEmpty()) {
                            C0983b bVar10 = riwayatApprovalActivity.f17754C;
                            if (bVar10 != null) {
                                ((LinearLayout) bVar10.f16536l).setVisibility(8);
                                C0983b bVar11 = riwayatApprovalActivity.f17754C;
                                if (bVar11 != null) {
                                    bVar11.f16526a.setVisibility(0);
                                    C0983b bVar12 = riwayatApprovalActivity.f17754C;
                                    if (bVar12 != null) {
                                        bVar12.f16538n.setText(riwayatApprovalActivity.getString(R.string.title_riwayat_approval_ditolak));
                                        C0983b bVar13 = riwayatApprovalActivity.f17754C;
                                        if (bVar13 != null) {
                                            bVar13.f16527b.setText(riwayatApprovalActivity.getString(R.string.desc_riwayat_approval_ditolak));
                                        } else {
                                            k.m("binding");
                                            throw null;
                                        }
                                    } else {
                                        k.m("binding");
                                        throw null;
                                    }
                                } else {
                                    k.m("binding");
                                    throw null;
                                }
                            } else {
                                k.m("binding");
                                throw null;
                            }
                        } else {
                            C0983b bVar14 = riwayatApprovalActivity.f17754C;
                            if (bVar14 != null) {
                                bVar14.f16526a.setVisibility(8);
                                C0983b bVar15 = riwayatApprovalActivity.f17754C;
                                if (bVar15 != null) {
                                    ((LinearLayout) bVar15.f16536l).setVisibility(0);
                                    d dVar6 = riwayatApprovalActivity.f17755D;
                                    if (dVar6 != null) {
                                        dVar6.k(arrayList);
                                    } else {
                                        k.m("approvalAdapter");
                                        throw null;
                                    }
                                } else {
                                    k.m("binding");
                                    throw null;
                                }
                            } else {
                                k.m("binding");
                                throw null;
                            }
                        }
                    } else if (riwayatApprovalActivity.f17762K == 1) {
                        if (arrayList != null) {
                            d dVar7 = riwayatApprovalActivity.f17755D;
                            if (dVar7 != null) {
                                dVar7.l(arrayList);
                            } else {
                                k.m("approvalAdapter");
                                throw null;
                            }
                        }
                    } else if (arrayList == null || arrayList.isEmpty()) {
                        C0983b bVar16 = riwayatApprovalActivity.f17754C;
                        if (bVar16 != null) {
                            ((LinearLayout) bVar16.f16536l).setVisibility(8);
                            C0983b bVar17 = riwayatApprovalActivity.f17754C;
                            if (bVar17 != null) {
                                bVar17.f16526a.setVisibility(0);
                                C0983b bVar18 = riwayatApprovalActivity.f17754C;
                                if (bVar18 != null) {
                                    bVar18.f16538n.setText(riwayatApprovalActivity.getString(R.string.title_riwayat_approval_disetujui));
                                    C0983b bVar19 = riwayatApprovalActivity.f17754C;
                                    if (bVar19 != null) {
                                        bVar19.f16527b.setText(riwayatApprovalActivity.getString(R.string.desc_riwayat_ajuan_menunggu));
                                    } else {
                                        k.m("binding");
                                        throw null;
                                    }
                                } else {
                                    k.m("binding");
                                    throw null;
                                }
                            } else {
                                k.m("binding");
                                throw null;
                            }
                        } else {
                            k.m("binding");
                            throw null;
                        }
                    } else {
                        C0983b bVar20 = riwayatApprovalActivity.f17754C;
                        if (bVar20 != null) {
                            bVar20.f16526a.setVisibility(8);
                            C0983b bVar21 = riwayatApprovalActivity.f17754C;
                            if (bVar21 != null) {
                                ((LinearLayout) bVar21.f16536l).setVisibility(0);
                                d dVar8 = riwayatApprovalActivity.f17755D;
                                if (dVar8 != null) {
                                    dVar8.k(arrayList);
                                } else {
                                    k.m("approvalAdapter");
                                    throw null;
                                }
                            } else {
                                k.m("binding");
                                throw null;
                            }
                        } else {
                            k.m("binding");
                            throw null;
                        }
                    }
                    return rVar;
                }
                k.m("binding");
                throw null;
        }
    }
}
