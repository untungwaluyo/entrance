package io.sentry.android.replay;

import java.io.File;
import kotlin.jvm.internal.k;

public final class c {

    /* renamed from: a  reason: collision with root package name */
    public final File f18669a;

    /* renamed from: b  reason: collision with root package name */
    public final int f18670b;

    /* renamed from: c  reason: collision with root package name */
    public final long f18671c;

    public c(File file, int i6, long j) {
        this.f18669a = file;
        this.f18670b = i6;
        this.f18671c = j;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof c)) {
            return false;
        }
        c cVar = (c) obj;
        return k.a(this.f18669a, cVar.f18669a) && this.f18670b == cVar.f18670b && this.f18671c == cVar.f18671c;
    }

    public final int hashCode() {
        long j = this.f18671c;
        return (((this.f18669a.hashCode() * 31) + this.f18670b) * 31) + ((int) (j ^ (j >>> 32)));
    }

    public final String toString() {
        return "GeneratedVideo(video=" + this.f18669a + ", frameCount=" + this.f18670b + ", duration=" + this.f18671c + ')';
    }
}
