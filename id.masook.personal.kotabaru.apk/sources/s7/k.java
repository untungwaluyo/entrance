package s7;

import I7.s;
import V3.b;
import V7.a;
import a8.C0271a;
import android.hardware.Camera;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.regex.Matcher;
import java.util.regex.Pattern;
import kotlin.jvm.internal.l;

public final class k extends l implements a {

    /* renamed from: h  reason: collision with root package name */
    public final /* synthetic */ int f23254h;

    /* renamed from: i  reason: collision with root package name */
    public final /* synthetic */ m f23255i;

    /* JADX INFO: super call moved to the top of the method (can break code semantics) */
    public /* synthetic */ k(m mVar, int i6) {
        super(0);
        this.f23254h = i6;
        this.f23255i = mVar;
    }

    public final Object invoke() {
        Iterable<String> iterable;
        Integer num;
        switch (this.f23254h) {
            case 0:
                m mVar = this.f23255i;
                return new C0271a(mVar.f23270n.getMinExposureCompensation(), mVar.f23270n.getMaxExposureCompensation(), 1);
            case 1:
                List<String> supportedFlashModes = this.f23255i.f23270n.getSupportedFlashModes();
                if (supportedFlashModes != null) {
                    return supportedFlashModes;
                }
                return b.F("off");
            case 2:
                return this.f23255i.f23270n.getSupportedFocusModes();
            case 3:
                return Integer.valueOf(this.f23255i.f23270n.getMaxNumFocusAreas());
            case 4:
                return Integer.valueOf(this.f23255i.f23270n.getMaxNumMeteringAreas());
            case 5:
                return this.f23255i.f23270n.getSupportedPictureSizes();
            case 6:
                return this.f23255i.f23270n.getSupportedPreviewSizes();
            case 7:
                Camera.Parameters parameters = this.f23255i.f23270n;
                List list = n.f23271a;
                kotlin.jvm.internal.k.g(list, "keys");
                Iterator it = list.iterator();
                while (true) {
                    if (it.hasNext()) {
                        String str = parameters.get((String) it.next());
                        if (str != null) {
                            Pattern compile = Pattern.compile(",");
                            kotlin.jvm.internal.k.e(compile, "compile(...)");
                            int i6 = 0;
                            d8.l.V(0);
                            Matcher matcher = compile.matcher(str);
                            if (!matcher.find()) {
                                iterable = b.F(str.toString());
                                continue;
                            } else {
                                ArrayList arrayList = new ArrayList(10);
                                do {
                                    arrayList.add(str.subSequence(i6, matcher.start()).toString());
                                    i6 = matcher.end();
                                } while (matcher.find());
                                arrayList.add(str.subSequence(i6, str.length()).toString());
                                iterable = arrayList;
                                continue;
                            }
                        } else {
                            iterable = null;
                            continue;
                        }
                        if (iterable != null) {
                        }
                    } else {
                        iterable = s.f2836a;
                    }
                }
                ArrayList arrayList2 = new ArrayList();
                for (String str2 : iterable) {
                    if (str2 != null) {
                        try {
                            num = Integer.valueOf(Integer.parseInt(d8.l.e0(str2).toString()));
                        } catch (NumberFormatException unused) {
                            num = null;
                        }
                        if (num != null) {
                            arrayList2.add(num);
                        }
                    } else {
                        throw new ClassCastException("null cannot be cast to non-null type kotlin.CharSequence");
                    }
                }
                return arrayList2;
            case 8:
                List<String> supportedAntibanding = this.f23255i.f23270n.getSupportedAntibanding();
                if (supportedAntibanding != null) {
                    return supportedAntibanding;
                }
                return b.F("off");
            case 9:
                return this.f23255i.f23270n.getSupportedPreviewFpsRange();
            case 10:
                return Boolean.valueOf(this.f23255i.f23270n.isSmoothZoomSupported());
            default:
                m mVar2 = this.f23255i;
                if (!mVar2.f23270n.isZoomSupported()) {
                    return o.f23272a;
                }
                Camera.Parameters parameters2 = mVar2.f23270n;
                int maxZoom = parameters2.getMaxZoom();
                List<Integer> zoomRatios = parameters2.getZoomRatios();
                kotlin.jvm.internal.k.b(zoomRatios, "cameraParameters.zoomRatios");
                return new p(maxZoom, zoomRatios);
        }
    }
}
