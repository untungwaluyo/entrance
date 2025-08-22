package io.sentry.android.replay.video;

import android.media.MediaMuxer;
import java.util.concurrent.TimeUnit;

public final class b {

    /* renamed from: a  reason: collision with root package name */
    public final long f18801a;

    /* renamed from: b  reason: collision with root package name */
    public final MediaMuxer f18802b;

    /* renamed from: c  reason: collision with root package name */
    public boolean f18803c;

    /* renamed from: d  reason: collision with root package name */
    public int f18804d;

    /* renamed from: e  reason: collision with root package name */
    public int f18805e;

    /* renamed from: f  reason: collision with root package name */
    public long f18806f;

    public b(String str, float f9) {
        this.f18801a = (long) (((float) TimeUnit.SECONDS.toMicros(1)) / f9);
        this.f18802b = new MediaMuxer(str, 0);
    }
}
