package H6;

import D7.c;
import H5.b;
import L7.i;
import U8.a;
import V7.l;
import W6.f;
import android.graphics.Bitmap;
import android.view.View;
import androidx.lifecycle.Q;
import com.google.android.gms.internal.measurement.C0540e2;
import e7.e;
import f8.C0965v;
import f8.C0966w;
import g6.C0998n;
import h0.C1015a;
import h7.C1061b;
import id.masook.masookpersonal.ui.enrollUser.CapturePhotoProfileActivity;
import j7.C1300a;
import j7.C1302c;
import java.io.File;
import java.io.FileOutputStream;
import kotlin.jvm.internal.k;
import q8.C1660z;
import s7.C1725c;
import y1.C1868e;

public final /* synthetic */ class d implements View.OnClickListener {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ int f2012a;

    /* renamed from: b  reason: collision with root package name */
    public final /* synthetic */ CapturePhotoProfileActivity f2013b;

    public /* synthetic */ d(CapturePhotoProfileActivity capturePhotoProfileActivity, int i6) {
        this.f2012a = i6;
        this.f2013b = capturePhotoProfileActivity;
    }

    public final void onClick(View view) {
        boolean z9 = false;
        CapturePhotoProfileActivity capturePhotoProfileActivity = this.f2013b;
        switch (this.f2012a) {
            case 0:
                int i6 = CapturePhotoProfileActivity.Q;
                try {
                    e eVar = capturePhotoProfileActivity.f17788I;
                    if (eVar != null) {
                        C1015a d9 = eVar.d();
                        File file = capturePhotoProfileActivity.f17789J;
                        if (file != null) {
                            d9.i(file);
                            C1015a.j(d9).d0(new f(capturePhotoProfileActivity, 1));
                            return;
                        }
                        k.m("dest");
                        throw null;
                    }
                    k.m("fotoapparat");
                    throw null;
                } catch (Exception e9) {
                    e9.printStackTrace();
                    return;
                }
            case 1:
                int i9 = CapturePhotoProfileActivity.Q;
                try {
                    if (capturePhotoProfileActivity.f17792M) {
                        e eVar2 = capturePhotoProfileActivity.f17788I;
                        if (eVar2 != null) {
                            eVar2.c(new c(C1061b.f17142b, 1), new C1300a((l) null, (l) null, (l) null, (l) null, (l) null, (l) null, (l) null, (l) null, 1023));
                        } else {
                            k.m("fotoapparat");
                            throw null;
                        }
                    } else {
                        e eVar3 = capturePhotoProfileActivity.f17788I;
                        if (eVar3 != null) {
                            c l5 = K5.e.l();
                            C1300a aVar = r8;
                            C1300a aVar2 = new C1300a((l) null, (l) null, (l) null, (l) null, (l) null, (l) null, (l) null, (l) null, 1023);
                            eVar3.c(l5, aVar);
                            e eVar4 = capturePhotoProfileActivity.f17788I;
                            if (eVar4 != null) {
                                eVar4.e(new C1302c(C0540e2.v()));
                                capturePhotoProfileActivity.f17791L = false;
                                z9 = true;
                            } else {
                                k.m("fotoapparat");
                                throw null;
                            }
                        } else {
                            k.m("fotoapparat");
                            throw null;
                        }
                    }
                    capturePhotoProfileActivity.f17792M = z9;
                    capturePhotoProfileActivity.t();
                    return;
                } catch (Exception e10) {
                    e10.printStackTrace();
                    return;
                }
            case 2:
                int i10 = CapturePhotoProfileActivity.Q;
                try {
                    if (capturePhotoProfileActivity.f17791L) {
                        e eVar5 = capturePhotoProfileActivity.f17788I;
                        if (eVar5 != null) {
                            eVar5.e(new C1302c(C0540e2.v()));
                        } else {
                            k.m("fotoapparat");
                            throw null;
                        }
                    } else {
                        e eVar6 = capturePhotoProfileActivity.f17788I;
                        if (eVar6 != null) {
                            eVar6.e(new C1302c(new c(C1725c.f23238f, 1)));
                            z9 = true;
                        } else {
                            k.m("fotoapparat");
                            throw null;
                        }
                    }
                    capturePhotoProfileActivity.f17791L = z9;
                    return;
                } catch (Exception e11) {
                    e11.printStackTrace();
                    return;
                }
            case 3:
                int i11 = CapturePhotoProfileActivity.Q;
                capturePhotoProfileActivity.getWindow().clearFlags(16);
                try {
                    C0998n nVar = capturePhotoProfileActivity.f17782C;
                    if (nVar != null) {
                        nVar.f16663D.setVisibility(4);
                        C0998n nVar2 = capturePhotoProfileActivity.f17782C;
                        if (nVar2 != null) {
                            nVar2.f16667u.setVisibility(0);
                            C0998n nVar3 = capturePhotoProfileActivity.f17782C;
                            if (nVar3 != null) {
                                nVar3.f16661B.setVisibility(0);
                                C0998n nVar4 = capturePhotoProfileActivity.f17782C;
                                if (nVar4 != null) {
                                    nVar4.f16670y.setVisibility(0);
                                    C0998n nVar5 = capturePhotoProfileActivity.f17782C;
                                    if (nVar5 != null) {
                                        nVar5.x.setVisibility(0);
                                        C0998n nVar6 = capturePhotoProfileActivity.f17782C;
                                        if (nVar6 != null) {
                                            nVar6.f16671z.setVisibility(0);
                                            C0998n nVar7 = capturePhotoProfileActivity.f17782C;
                                            if (nVar7 != null) {
                                                nVar7.f16669w.setVisibility(8);
                                                C0998n nVar8 = capturePhotoProfileActivity.f17782C;
                                                if (nVar8 != null) {
                                                    nVar8.f16668v.setVisibility(0);
                                                    File file2 = capturePhotoProfileActivity.f17789J;
                                                    if (file2 != null) {
                                                        file2.delete();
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
                } catch (Exception e12) {
                    e12.printStackTrace();
                    return;
                }
            default:
                int i12 = CapturePhotoProfileActivity.Q;
                try {
                    File file3 = capturePhotoProfileActivity.f17789J;
                    if (file3 != null) {
                        FileOutputStream fileOutputStream = new FileOutputStream(file3);
                        Bitmap bitmap = capturePhotoProfileActivity.f17787H;
                        k.c(bitmap);
                        bitmap.compress(Bitmap.CompressFormat.JPEG, 100, fileOutputStream);
                        fileOutputStream.flush();
                        fileOutputStream.close();
                        e eVar7 = capturePhotoProfileActivity.f17788I;
                        if (eVar7 != null) {
                            eVar7.e(new C1302c(C0540e2.v()));
                            capturePhotoProfileActivity.f17791L = false;
                            try {
                                a.f5785a.getClass();
                                C1868e.g(new Object[0]);
                                File file4 = new File(capturePhotoProfileActivity.s());
                                b bVar = capturePhotoProfileActivity.f17795P;
                                if (bVar != null) {
                                    bVar.show();
                                }
                                b bVar2 = (b) capturePhotoProfileActivity.f17784E.getValue();
                                int i13 = capturePhotoProfileActivity.f17793N;
                                if (capturePhotoProfileActivity.f17786G != null) {
                                    C1660z b9 = f.b(file4, "file");
                                    bVar2.getClass();
                                    try {
                                        C0966w.q(Q.g(bVar2), (i) null, (C0965v) null, new a(bVar2, i13, b9, (L7.d) null), 3).d(new G6.c(bVar2, 1));
                                        return;
                                    } catch (Exception e13) {
                                        e13.printStackTrace();
                                        return;
                                    }
                                } else {
                                    k.m("multipartRequestUtils");
                                    throw null;
                                }
                            } catch (Exception e14) {
                                e14.printStackTrace();
                                return;
                            }
                        } else {
                            k.m("fotoapparat");
                            throw null;
                        }
                    } else {
                        k.m("dest");
                        throw null;
                    }
                } catch (Exception e15) {
                    C1868e eVar8 = a.f5785a;
                    e15.toString();
                    eVar8.getClass();
                    C1868e.g(new Object[0]);
                }
        }
    }
}
