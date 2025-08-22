package H6;

import M5.b;
import U6.g;
import W6.a;
import androidx.lifecycle.G;
import id.masook.masookpersonal.data.remote.models.Organisasi;
import id.masook.masookpersonal.ui.enrollUser.CapturePhotoProfileActivity;
import id.masook.masookpersonal.ui.presensi.presensi3D.ScanAbsenUserActivity;
import id.masook.personal.kotabaru.R;
import java.io.File;
import kotlin.jvm.internal.k;
import n6.C1465r;
import y1.C1868e;

public final /* synthetic */ class e implements G {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ int f2014a;

    /* renamed from: b  reason: collision with root package name */
    public final /* synthetic */ Object f2015b;

    public /* synthetic */ e(Object obj, int i6) {
        this.f2014a = i6;
        this.f2015b = obj;
    }

    public final void a(Object obj) {
        Object obj2 = this.f2015b;
        switch (this.f2014a) {
            case 0:
                int i6 = CapturePhotoProfileActivity.Q;
                CapturePhotoProfileActivity capturePhotoProfileActivity = (CapturePhotoProfileActivity) obj2;
                if (((Boolean) obj).booleanValue()) {
                    File file = capturePhotoProfileActivity.f17789J;
                    String str = null;
                    if (file != null) {
                        file.delete();
                        C1465r rVar = (C1465r) capturePhotoProfileActivity.f17785F.getValue();
                        b bVar = capturePhotoProfileActivity.f17781B;
                        if (bVar != null) {
                            Organisasi h5 = bVar.h();
                            if (h5 != null) {
                                str = h5.getOrganisasiKode();
                            }
                            rVar.g(String.valueOf(str));
                            return;
                        }
                        k.m("sessionManager");
                        throw null;
                    }
                    k.m("dest");
                    throw null;
                }
                String string = capturePhotoProfileActivity.getResources().getString(R.string.unexpectedErrorMessage);
                k.e(string, "getString(...)");
                a.g(capturePhotoProfileActivity, string);
                return;
            case 1:
                String str2 = (String) obj;
                int i9 = ScanAbsenUserActivity.f17875Y;
                k.c(str2);
                if (str2.length() > 0) {
                    ScanAbsenUserActivity scanAbsenUserActivity = (ScanAbsenUserActivity) obj2;
                    a.g(scanAbsenUserActivity, str2);
                    scanAbsenUserActivity.finish();
                    return;
                }
                return;
            default:
                ((Integer) obj).intValue();
                ((g) obj2).getClass();
                U8.a.f5785a.getClass();
                C1868e.g(new Object[0]);
                return;
        }
    }
}
