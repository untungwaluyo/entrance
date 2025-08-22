package io.sentry.android.replay.video;

import java.io.File;
import kotlin.jvm.internal.k;

public final class a {

    /* renamed from: a  reason: collision with root package name */
    public final File f18795a;

    /* renamed from: b  reason: collision with root package name */
    public final int f18796b;

    /* renamed from: c  reason: collision with root package name */
    public final int f18797c;

    /* renamed from: d  reason: collision with root package name */
    public final int f18798d;

    /* renamed from: e  reason: collision with root package name */
    public final int f18799e;

    /* renamed from: f  reason: collision with root package name */
    public final String f18800f = "video/avc";

    public a(File file, int i6, int i9, int i10, int i11) {
        this.f18795a = file;
        this.f18796b = i6;
        this.f18797c = i9;
        this.f18798d = i10;
        this.f18799e = i11;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof a)) {
            return false;
        }
        a aVar = (a) obj;
        return k.a(this.f18795a, aVar.f18795a) && this.f18796b == aVar.f18796b && this.f18797c == aVar.f18797c && this.f18798d == aVar.f18798d && this.f18799e == aVar.f18799e && k.a(this.f18800f, aVar.f18800f);
    }

    public final int hashCode() {
        return this.f18800f.hashCode() + (((((((((this.f18795a.hashCode() * 31) + this.f18796b) * 31) + this.f18797c) * 31) + this.f18798d) * 31) + this.f18799e) * 31);
    }

    public final String toString() {
        return "MuxerConfig(file=" + this.f18795a + ", recordingWidth=" + this.f18796b + ", recordingHeight=" + this.f18797c + ", frameRate=" + this.f18798d + ", bitRate=" + this.f18799e + ", mimeType=" + this.f18800f + ')';
    }
}
