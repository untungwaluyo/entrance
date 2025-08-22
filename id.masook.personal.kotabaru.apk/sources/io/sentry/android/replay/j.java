package io.sentry.android.replay;

import java.io.File;
import kotlin.jvm.internal.k;

public final class j {

    /* renamed from: a  reason: collision with root package name */
    public final File f18753a;

    /* renamed from: b  reason: collision with root package name */
    public final long f18754b;

    /* renamed from: c  reason: collision with root package name */
    public final String f18755c;

    public j(File file, long j, String str) {
        this.f18753a = file;
        this.f18754b = j;
        this.f18755c = str;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof j)) {
            return false;
        }
        j jVar = (j) obj;
        return k.a(this.f18753a, jVar.f18753a) && this.f18754b == jVar.f18754b && k.a(this.f18755c, jVar.f18755c);
    }

    public final int hashCode() {
        int i6;
        long j = this.f18754b;
        int hashCode = ((this.f18753a.hashCode() * 31) + ((int) (j ^ (j >>> 32)))) * 31;
        String str = this.f18755c;
        if (str == null) {
            i6 = 0;
        } else {
            i6 = str.hashCode();
        }
        return hashCode + i6;
    }

    public final String toString() {
        return "ReplayFrame(screenshot=" + this.f18753a + ", timestamp=" + this.f18754b + ", screen=" + this.f18755c + ')';
    }
}
