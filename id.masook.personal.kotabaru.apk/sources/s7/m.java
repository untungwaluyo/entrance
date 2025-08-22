package s7;

import H7.j;
import android.hardware.Camera;
import b8.C0420h;
import kotlin.jvm.internal.o;
import kotlin.jvm.internal.u;

public final class m {

    /* renamed from: o  reason: collision with root package name */
    public static final /* synthetic */ C0420h[] f23257o;

    /* renamed from: a  reason: collision with root package name */
    public final j f23258a = new j(new k(this, 1));

    /* renamed from: b  reason: collision with root package name */
    public final j f23259b = new j(new k(this, 2));

    /* renamed from: c  reason: collision with root package name */
    public final j f23260c = new j(new k(this, 6));

    /* renamed from: d  reason: collision with root package name */
    public final j f23261d = new j(new k(this, 5));

    /* renamed from: e  reason: collision with root package name */
    public final j f23262e = new j(new k(this, 9));

    /* renamed from: f  reason: collision with root package name */
    public final j f23263f = new j(new k(this, 7));

    /* renamed from: g  reason: collision with root package name */
    public final j f23264g = new j(new k(this, 11));

    /* renamed from: h  reason: collision with root package name */
    public final j f23265h = new j(new k(this, 10));

    /* renamed from: i  reason: collision with root package name */
    public final j f23266i = new j(new k(this, 8));
    public final j j = new j(l.f23256h);

    /* renamed from: k  reason: collision with root package name */
    public final j f23267k = new j(new k(this, 0));

    /* renamed from: l  reason: collision with root package name */
    public final j f23268l = new j(new k(this, 3));

    /* renamed from: m  reason: collision with root package name */
    public final j f23269m = new j(new k(this, 4));

    /* renamed from: n  reason: collision with root package name */
    public final Camera.Parameters f23270n;

    static {
        Class<m> cls = m.class;
        o oVar = new o(u.a(cls), "flashModes", "getFlashModes()Ljava/util/List;");
        u.f20331a.getClass();
        f23257o = new C0420h[]{oVar, new o(u.a(cls), "focusModes", "getFocusModes()Ljava/util/List;"), new o(u.a(cls), "previewResolutions", "getPreviewResolutions()Ljava/util/List;"), new o(u.a(cls), "pictureResolutions", "getPictureResolutions()Ljava/util/List;"), new o(u.a(cls), "supportedPreviewFpsRanges", "getSupportedPreviewFpsRanges()Ljava/util/List;"), new o(u.a(cls), "sensorSensitivities", "getSensorSensitivities()Ljava/util/List;"), new o(u.a(cls), "supportedZoom", "getSupportedZoom()Lio/fotoapparat/parameter/Zoom;"), new o(u.a(cls), "supportedSmoothZoom", "getSupportedSmoothZoom()Z"), new o(u.a(cls), "supportedAutoBandingModes", "getSupportedAutoBandingModes()Ljava/util/List;"), new o(u.a(cls), "jpegQualityRange", "getJpegQualityRange()Lkotlin/ranges/IntRange;"), new o(u.a(cls), "exposureCompensationRange", "getExposureCompensationRange()Lkotlin/ranges/IntRange;"), new o(u.a(cls), "maxNumFocusAreas", "getMaxNumFocusAreas()I"), new o(u.a(cls), "maxNumMeteringAreas", "getMaxNumMeteringAreas()I")};
    }

    public m(Camera.Parameters parameters) {
        this.f23270n = parameters;
    }
}
