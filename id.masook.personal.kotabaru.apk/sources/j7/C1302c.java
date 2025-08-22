package j7;

import D7.c;
import V7.l;
import kotlin.jvm.internal.k;

/* renamed from: j7.c  reason: case insensitive filesystem */
public final class C1302c implements C1301b {

    /* renamed from: a  reason: collision with root package name */
    public final c f19731a;

    public C1302c(c cVar) {
        this.f19731a = cVar;
    }

    public final l a() {
        return null;
    }

    public final l b() {
        return null;
    }

    public final l c() {
        return null;
    }

    public final l d() {
        return null;
    }

    public final l e() {
        return null;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C1302c)) {
            return false;
        }
        if (!this.f19731a.equals(((C1302c) obj).f19731a) || !k.a((Object) null, (Object) null) || !k.a((Object) null, (Object) null) || !k.a((Object) null, (Object) null) || !k.a((Object) null, (Object) null) || !k.a((Object) null, (Object) null) || !k.a((Object) null, (Object) null) || !k.a((Object) null, (Object) null) || !k.a((Object) null, (Object) null) || !k.a((Object) null, (Object) null)) {
            return false;
        }
        return true;
    }

    public final l f() {
        return this.f19731a;
    }

    public final l g() {
        return null;
    }

    public final l h() {
        return null;
    }

    public final int hashCode() {
        return this.f19731a.hashCode() * -196513505;
    }

    public final String toString() {
        return "UpdateConfiguration(flashMode=" + this.f19731a + ", focusMode=null, jpegQuality=null, exposureCompensation=null, frameProcessor=null, previewFpsRange=null, antiBandingMode=null, sensorSensitivity=null, previewResolution=null, pictureResolution=null)";
    }
}
