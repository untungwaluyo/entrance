package Q6;

import U8.a;
import V7.l;
import android.graphics.Bitmap;
import android.view.View;
import com.google.android.gms.internal.measurement.C0540e2;
import e7.e;
import g6.C0998n;
import h0.C1015a;
import h7.C1061b;
import id.masook.masookpersonal.ui.presensi.presensiManual.ManualAbsensiActivity;
import j7.C1300a;
import j7.C1302c;
import java.io.File;
import java.io.FileOutputStream;
import kotlin.jvm.internal.k;
import s7.C1725c;
import y1.C1868e;

public final /* synthetic */ class c implements View.OnClickListener {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ int f4871a;

    /* renamed from: b  reason: collision with root package name */
    public final /* synthetic */ ManualAbsensiActivity f4872b;

    public /* synthetic */ c(ManualAbsensiActivity manualAbsensiActivity, int i6) {
        this.f4871a = i6;
        this.f4872b = manualAbsensiActivity;
    }

    public final void onClick(View view) {
        boolean z9 = true;
        ManualAbsensiActivity manualAbsensiActivity = this.f4872b;
        switch (this.f4871a) {
            case 0:
                int i6 = ManualAbsensiActivity.f17898U;
                manualAbsensiActivity.getWindow().setFlags(16, 16);
                C0998n nVar = manualAbsensiActivity.f17900C;
                if (nVar != null) {
                    nVar.f16662C.setVisibility(0);
                    try {
                        File file = manualAbsensiActivity.f17908K;
                        if (file != null) {
                            FileOutputStream fileOutputStream = new FileOutputStream(file);
                            Bitmap bitmap = manualAbsensiActivity.f17906I;
                            k.c(bitmap);
                            bitmap.compress(Bitmap.CompressFormat.JPEG, 100, fileOutputStream);
                            fileOutputStream.flush();
                            fileOutputStream.close();
                            e eVar = manualAbsensiActivity.f17907J;
                            if (eVar != null) {
                                eVar.e(new C1302c(C0540e2.v()));
                                manualAbsensiActivity.f17910M = false;
                                manualAbsensiActivity.t();
                                return;
                            }
                            k.m("fotoapparat");
                            throw null;
                        }
                        k.m("dest");
                        throw null;
                    } catch (Exception e9) {
                        a.f5785a.getClass();
                        C1868e.j(new Object[0]);
                        e9.printStackTrace();
                        return;
                    }
                } else {
                    k.m("binding");
                    throw null;
                }
            case 1:
                int i9 = ManualAbsensiActivity.f17898U;
                try {
                    e eVar2 = manualAbsensiActivity.f17907J;
                    if (eVar2 != null) {
                        C1015a d9 = eVar2.d();
                        File file2 = manualAbsensiActivity.f17908K;
                        if (file2 != null) {
                            d9.i(file2);
                            C1015a.j(d9).d0(new a(manualAbsensiActivity, 1));
                            return;
                        }
                        k.m("dest");
                        throw null;
                    }
                    k.m("fotoapparat");
                    throw null;
                } catch (Exception e10) {
                    e10.printStackTrace();
                    return;
                }
            case 2:
                int i10 = ManualAbsensiActivity.f17898U;
                try {
                    if (manualAbsensiActivity.f17911N) {
                        e eVar3 = manualAbsensiActivity.f17907J;
                        if (eVar3 != null) {
                            eVar3.c(new D7.c(C1061b.f17142b, 1), new C1300a((l) null, (l) null, (l) null, (l) null, (l) null, (l) null, (l) null, (l) null, 1023));
                            z9 = false;
                        } else {
                            k.m("fotoapparat");
                            throw null;
                        }
                    } else {
                        e eVar4 = manualAbsensiActivity.f17907J;
                        if (eVar4 != null) {
                            eVar4.c(K5.e.l(), new C1300a((l) null, (l) null, (l) null, (l) null, (l) null, (l) null, (l) null, (l) null, 1023));
                            e eVar5 = manualAbsensiActivity.f17907J;
                            if (eVar5 != null) {
                                eVar5.e(new C1302c(C0540e2.v()));
                                manualAbsensiActivity.f17910M = false;
                            } else {
                                k.m("fotoapparat");
                                throw null;
                            }
                        } else {
                            k.m("fotoapparat");
                            throw null;
                        }
                    }
                    manualAbsensiActivity.f17911N = z9;
                    manualAbsensiActivity.v();
                    return;
                } catch (Exception e11) {
                    e11.printStackTrace();
                    return;
                }
            case 3:
                int i11 = ManualAbsensiActivity.f17898U;
                try {
                    if (manualAbsensiActivity.f17910M) {
                        e eVar6 = manualAbsensiActivity.f17907J;
                        if (eVar6 != null) {
                            eVar6.e(new C1302c(C0540e2.v()));
                            z9 = false;
                        } else {
                            k.m("fotoapparat");
                            throw null;
                        }
                    } else {
                        e eVar7 = manualAbsensiActivity.f17907J;
                        if (eVar7 != null) {
                            eVar7.e(new C1302c(new D7.c(C1725c.f23238f, 1)));
                        } else {
                            k.m("fotoapparat");
                            throw null;
                        }
                    }
                    manualAbsensiActivity.f17910M = z9;
                    return;
                } catch (Exception e12) {
                    e12.printStackTrace();
                    return;
                }
            case 4:
                int i12 = ManualAbsensiActivity.f17898U;
                a.f5785a.getClass();
                C1868e.j(new Object[0]);
                manualAbsensiActivity.onBackPressed();
                return;
            default:
                int i13 = ManualAbsensiActivity.f17898U;
                manualAbsensiActivity.getWindow().clearFlags(16);
                try {
                    C0998n nVar2 = manualAbsensiActivity.f17900C;
                    if (nVar2 != null) {
                        nVar2.f16663D.setVisibility(4);
                        C0998n nVar3 = manualAbsensiActivity.f17900C;
                        if (nVar3 != null) {
                            nVar3.f16667u.setVisibility(0);
                            C0998n nVar4 = manualAbsensiActivity.f17900C;
                            if (nVar4 != null) {
                                nVar4.f16661B.setVisibility(0);
                                C0998n nVar5 = manualAbsensiActivity.f17900C;
                                if (nVar5 != null) {
                                    nVar5.f16670y.setVisibility(0);
                                    C0998n nVar6 = manualAbsensiActivity.f17900C;
                                    if (nVar6 != null) {
                                        nVar6.x.setVisibility(0);
                                        C0998n nVar7 = manualAbsensiActivity.f17900C;
                                        if (nVar7 != null) {
                                            nVar7.f16671z.setVisibility(0);
                                            C0998n nVar8 = manualAbsensiActivity.f17900C;
                                            if (nVar8 != null) {
                                                nVar8.f16669w.setVisibility(8);
                                                C0998n nVar9 = manualAbsensiActivity.f17900C;
                                                if (nVar9 != null) {
                                                    nVar9.f16668v.setVisibility(0);
                                                    File file3 = manualAbsensiActivity.f17908K;
                                                    if (file3 != null) {
                                                        file3.delete();
                                                        return;
                                                    } else {
                                                        k.m("dest");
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
                        k.m("binding");
                        throw null;
                    }
                } catch (Exception e13) {
                    e13.printStackTrace();
                    return;
                }
        }
    }
}
