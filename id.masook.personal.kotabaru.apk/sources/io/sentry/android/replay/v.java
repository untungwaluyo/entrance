package io.sentry.android.replay;

import android.support.v4.media.session.h;

public final class v {

    /* renamed from: a  reason: collision with root package name */
    public final int f18789a;

    /* renamed from: b  reason: collision with root package name */
    public final int f18790b;

    /* renamed from: c  reason: collision with root package name */
    public final float f18791c;

    /* renamed from: d  reason: collision with root package name */
    public final float f18792d;

    /* renamed from: e  reason: collision with root package name */
    public final int f18793e;

    /* renamed from: f  reason: collision with root package name */
    public final int f18794f;

    public v(int i6, int i9, float f9, float f10, int i10, int i11) {
        this.f18789a = i6;
        this.f18790b = i9;
        this.f18791c = f9;
        this.f18792d = f10;
        this.f18793e = i10;
        this.f18794f = i11;
    }

    /* JADX WARNING: Code restructure failed: missing block: B:6:0x000a, code lost:
        r5 = (io.sentry.android.replay.v) r5;
        r1 = r5.f18789a;
     */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final boolean equals(java.lang.Object r5) {
        /*
            r4 = this;
            r0 = 1
            if (r4 != r5) goto L_0x0004
            return r0
        L_0x0004:
            boolean r1 = r5 instanceof io.sentry.android.replay.v
            r2 = 0
            if (r1 != 0) goto L_0x000a
            return r2
        L_0x000a:
            io.sentry.android.replay.v r5 = (io.sentry.android.replay.v) r5
            int r1 = r5.f18789a
            int r3 = r4.f18789a
            if (r3 == r1) goto L_0x0013
            return r2
        L_0x0013:
            int r1 = r4.f18790b
            int r3 = r5.f18790b
            if (r1 == r3) goto L_0x001a
            return r2
        L_0x001a:
            float r1 = r4.f18791c
            float r3 = r5.f18791c
            int r1 = java.lang.Float.compare(r1, r3)
            if (r1 == 0) goto L_0x0025
            return r2
        L_0x0025:
            float r1 = r4.f18792d
            float r3 = r5.f18792d
            int r1 = java.lang.Float.compare(r1, r3)
            if (r1 == 0) goto L_0x0030
            return r2
        L_0x0030:
            int r1 = r4.f18793e
            int r3 = r5.f18793e
            if (r1 == r3) goto L_0x0037
            return r2
        L_0x0037:
            int r1 = r4.f18794f
            int r5 = r5.f18794f
            if (r1 == r5) goto L_0x003e
            return r2
        L_0x003e:
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: io.sentry.android.replay.v.equals(java.lang.Object):boolean");
    }

    public final int hashCode() {
        int floatToIntBits = Float.floatToIntBits(this.f18791c);
        return ((((Float.floatToIntBits(this.f18792d) + ((floatToIntBits + (((this.f18789a * 31) + this.f18790b) * 31)) * 31)) * 31) + this.f18793e) * 31) + this.f18794f;
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("ScreenshotRecorderConfig(recordingWidth=");
        sb.append(this.f18789a);
        sb.append(", recordingHeight=");
        sb.append(this.f18790b);
        sb.append(", scaleFactorX=");
        sb.append(this.f18791c);
        sb.append(", scaleFactorY=");
        sb.append(this.f18792d);
        sb.append(", frameRate=");
        sb.append(this.f18793e);
        sb.append(", bitRate=");
        return h.o(sb, this.f18794f, ')');
    }
}
