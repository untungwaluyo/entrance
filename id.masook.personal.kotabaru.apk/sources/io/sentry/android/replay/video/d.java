package io.sentry.android.replay.video;

import V7.a;
import android.media.MediaCodecInfo;
import android.media.MediaCodecList;
import kotlin.jvm.internal.k;
import kotlin.jvm.internal.l;

public final class d extends l implements a {

    /* renamed from: h  reason: collision with root package name */
    public static final d f18807h = new l(0);

    public final Object invoke() {
        boolean z9 = false;
        MediaCodecInfo[] codecInfos = new MediaCodecList(0).getCodecInfos();
        k.e(codecInfos, "MediaCodecList(MediaCode…EGULAR_CODECS).codecInfos");
        int length = codecInfos.length;
        int i6 = 0;
        while (true) {
            if (i6 >= length) {
                break;
            }
            String name = codecInfos[i6].getName();
            k.e(name, "it.name");
            if (d8.l.D(name, "c2.exynos", false)) {
                z9 = true;
                break;
            }
            i6++;
        }
        return Boolean.valueOf(z9);
    }
}
