package h4;

import java.io.File;
import k4.C1323B;

/* renamed from: h4.a  reason: case insensitive filesystem */
public final class C1045a {

    /* renamed from: a  reason: collision with root package name */
    public final C1323B f16931a;

    /* renamed from: b  reason: collision with root package name */
    public final String f16932b;

    /* renamed from: c  reason: collision with root package name */
    public final File f16933c;

    public C1045a(C1323B b9, String str, File file) {
        this.f16931a = b9;
        if (str != null) {
            this.f16932b = str;
            this.f16933c = file;
            return;
        }
        throw new NullPointerException("Null sessionId");
    }

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof C1045a)) {
            return false;
        }
        C1045a aVar = (C1045a) obj;
        if (!this.f16931a.equals(aVar.f16931a) || !this.f16932b.equals(aVar.f16932b) || !this.f16933c.equals(aVar.f16933c)) {
            return false;
        }
        return true;
    }

    public final int hashCode() {
        return ((((this.f16931a.hashCode() ^ 1000003) * 1000003) ^ this.f16932b.hashCode()) * 1000003) ^ this.f16933c.hashCode();
    }

    public final String toString() {
        return "CrashlyticsReportWithSessionId{report=" + this.f16931a + ", sessionId=" + this.f16932b + ", reportFile=" + this.f16933c + "}";
    }
}
