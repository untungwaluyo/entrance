package H6;

import V7.a;
import androidx.lifecycle.Z;
import id.masook.masookpersonal.ui.enrollUser.CapturePhotoProfileActivity;
import kotlin.jvm.internal.d;
import kotlin.jvm.internal.k;
import kotlin.jvm.internal.u;
import n6.C1465r;
import q4.C1613b;

public final /* synthetic */ class g implements a {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ int f2018a;

    /* renamed from: b  reason: collision with root package name */
    public final /* synthetic */ CapturePhotoProfileActivity f2019b;

    public /* synthetic */ g(CapturePhotoProfileActivity capturePhotoProfileActivity, int i6) {
        this.f2018a = i6;
        this.f2019b = capturePhotoProfileActivity;
    }

    public final Object invoke() {
        CapturePhotoProfileActivity capturePhotoProfileActivity = this.f2019b;
        switch (this.f2018a) {
            case 0:
                int i6 = CapturePhotoProfileActivity.Q;
                Z z9 = capturePhotoProfileActivity.f17783D;
                if (z9 != null) {
                    C1613b bVar = new C1613b(capturePhotoProfileActivity.f(), z9, capturePhotoProfileActivity.e());
                    d a3 = u.a(b.class);
                    String c9 = a3.c();
                    if (c9 != null) {
                        return (b) bVar.m(a3, "androidx.lifecycle.ViewModelProvider.DefaultKey:".concat(c9));
                    }
                    throw new IllegalArgumentException("Local and anonymous classes can not be ViewModels");
                }
                k.m("viewModelFactory");
                throw null;
            default:
                int i9 = CapturePhotoProfileActivity.Q;
                Z z10 = capturePhotoProfileActivity.f17783D;
                if (z10 != null) {
                    C1613b bVar2 = new C1613b(capturePhotoProfileActivity.f(), z10, capturePhotoProfileActivity.e());
                    d a7 = u.a(C1465r.class);
                    String c10 = a7.c();
                    if (c10 != null) {
                        return (C1465r) bVar2.m(a7, "androidx.lifecycle.ViewModelProvider.DefaultKey:".concat(c10));
                    }
                    throw new IllegalArgumentException("Local and anonymous classes can not be ViewModels");
                }
                k.m("viewModelFactory");
                throw null;
        }
    }
}
