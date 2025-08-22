package h6;

import U6.g;
import id.masook.masookpersonal.ui.auth.lupaKataSandi.VerifikasiOtpActivity;
import id.masook.masookpersonal.ui.webview.WebviewActivity;
import o6.f;
import w5.C1828a;
import w5.C1829b;

/* renamed from: h6.l  reason: case insensitive filesystem */
public final class C1057l implements C1828a {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ int f17134a;

    /* renamed from: b  reason: collision with root package name */
    public final C1053h f17135b;

    public /* synthetic */ C1057l(C1053h hVar, int i6) {
        this.f17134a = i6;
        this.f17135b = hVar;
    }

    public final C1829b a(Object obj) {
        switch (this.f17134a) {
            case 0:
                g gVar = (g) obj;
                return new C1048c(this.f17135b, 15);
            case 1:
                f fVar = (f) obj;
                return new C1049d(this.f17135b, 15);
            case 2:
                VerifikasiOtpActivity verifikasiOtpActivity = (VerifikasiOtpActivity) obj;
                return new C1054i(this.f17135b, 15);
            default:
                WebviewActivity webviewActivity = (WebviewActivity) obj;
                return new C1055j(this.f17135b, 15);
        }
    }
}
