package h1;

import H7.r;
import V7.a;
import android.graphics.RectF;
import android.media.MediaCodec;
import android.media.MediaCodecInfo;
import android.media.MediaFormat;
import com.google.android.material.datepicker.C0648c;
import h2.C1039b;
import i8.C1136g;
import io.sentry.ILogger;
import io.sentry.S1;
import io.sentry.m2;
import kotlin.jvm.internal.k;
import kotlin.jvm.internal.l;
import u5.C1769a;
import u5.C1772d;

/* renamed from: h1.l  reason: case insensitive filesystem */
public final class C1037l extends l implements a {

    /* renamed from: h  reason: collision with root package name */
    public final /* synthetic */ int f16891h;

    /* renamed from: i  reason: collision with root package name */
    public final /* synthetic */ Object f16892i;

    /* JADX INFO: super call moved to the top of the method (can break code semantics) */
    public /* synthetic */ C1037l(Object obj, int i6) {
        super(0);
        this.f16891h = i6;
        this.f16892i = obj;
    }

    public final Object invoke() {
        switch (this.f16891h) {
            case 0:
                return new C1028c[((C1136g[]) this.f16892i).length];
            case 1:
                RectF rectF = new RectF();
                C1039b bVar = (C1039b) this.f16892i;
                float f9 = bVar.f16905b / 2.0f;
                rectF.left = ((float) bVar.getBounds().left) + f9 + 0.5f;
                rectF.right = (((float) bVar.getBounds().right) - f9) - 0.5f;
                rectF.top = ((float) bVar.getBounds().top) + f9 + 0.5f;
                rectF.bottom = (((float) bVar.getBounds().bottom) - f9) - 0.5f;
                return rectF;
            case 2:
                C0648c cVar = (C0648c) this.f16892i;
                io.sentry.android.replay.video.a aVar = (io.sentry.android.replay.video.a) cVar.f13944b;
                m2 m2Var = (m2) cVar.f13943a;
                String str = aVar.f18800f;
                int i6 = aVar.f18799e;
                try {
                    MediaCodecInfo.VideoCapabilities videoCapabilities = ((MediaCodec) cVar.f13946d).getCodecInfo().getCapabilitiesForType(str).getVideoCapabilities();
                    if (!videoCapabilities.getBitrateRange().contains(Integer.valueOf(i6))) {
                        ILogger logger = m2Var.getLogger();
                        S1 s12 = S1.DEBUG;
                        logger.h(s12, "Encoder doesn't support the provided bitRate: " + i6 + ", the value will be clamped to the closest one", new Object[0]);
                        Integer clamp = videoCapabilities.getBitrateRange().clamp(Integer.valueOf(i6));
                        k.e(clamp, "videoCapabilities.bitrateRange.clamp(bitRate)");
                        i6 = clamp.intValue();
                    }
                } catch (Throwable th) {
                    m2Var.getLogger().q(S1.DEBUG, "Could not retrieve MediaCodec info", th);
                }
                MediaFormat createVideoFormat = MediaFormat.createVideoFormat(str, aVar.f18796b, aVar.f18797c);
                k.e(createVideoFormat, "createVideoFormat(\n     …ecordingHeight,\n        )");
                createVideoFormat.setInteger("color-format", 2130708361);
                createVideoFormat.setInteger("bitrate", i6);
                createVideoFormat.setFloat("frame-rate", (float) aVar.f18798d);
                createVideoFormat.setInteger("i-frame-interval", 6);
                return createVideoFormat;
            default:
                C1772d dVar = (C1772d) this.f16892i;
                dVar.post(new C1769a(dVar, 3));
                return r.f2055a;
        }
    }
}
