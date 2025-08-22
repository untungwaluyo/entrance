package c1;

import android.net.Uri;
import kotlin.jvm.internal.k;

/* renamed from: c1.d  reason: case insensitive filesystem */
public final class C0435d {

    /* renamed from: a  reason: collision with root package name */
    public final Uri f9016a;

    /* renamed from: b  reason: collision with root package name */
    public final boolean f9017b;

    public C0435d(Uri uri, boolean z9) {
        this.f9016a = uri;
        this.f9017b = z9;
    }

    public final boolean equals(Object obj) {
        Class<?> cls;
        if (this == obj) {
            return true;
        }
        if (obj != null) {
            cls = obj.getClass();
        } else {
            cls = null;
        }
        if (!C0435d.class.equals(cls)) {
            return false;
        }
        k.d(obj, "null cannot be cast to non-null type androidx.work.Constraints.ContentUriTrigger");
        C0435d dVar = (C0435d) obj;
        if (k.a(this.f9016a, dVar.f9016a) && this.f9017b == dVar.f9017b) {
            return true;
        }
        return false;
    }

    public final int hashCode() {
        int i6;
        int hashCode = this.f9016a.hashCode() * 31;
        if (this.f9017b) {
            i6 = 1231;
        } else {
            i6 = 1237;
        }
        return hashCode + i6;
    }
}
