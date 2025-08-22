package I4;

import A3.m;
import J2.a;
import K4.c;
import android.os.Bundle;
import android.os.Parcel;
import android.os.Parcelable;
import java.util.Map;
import u.e;
import u.i;

public final class v extends a {
    public static final Parcelable.Creator<v> CREATOR = new m(21);

    /* renamed from: a  reason: collision with root package name */
    public final Bundle f2678a;

    /* renamed from: b  reason: collision with root package name */
    public e f2679b;

    /* renamed from: c  reason: collision with root package name */
    public k f2680c;

    public v(Bundle bundle) {
        this.f2678a = bundle;
    }

    /* JADX WARNING: type inference failed for: r0v2, types: [u.i, u.e] */
    public final Map a() {
        if (this.f2679b == null) {
            ? iVar = new i(0);
            Bundle bundle = this.f2678a;
            for (String next : bundle.keySet()) {
                Object obj = bundle.get(next);
                if (obj instanceof String) {
                    String str = (String) obj;
                    if (!next.startsWith("google.") && !next.startsWith("gcm.") && !next.equals("from") && !next.equals("message_type") && !next.equals("collapse_key")) {
                        iVar.put(next, str);
                    }
                }
            }
            this.f2679b = iVar;
        }
        return this.f2679b;
    }

    public final k b() {
        if (this.f2680c == null) {
            Bundle bundle = this.f2678a;
            if (c.G(bundle)) {
                this.f2680c = new k(new c(bundle));
            }
        }
        return this.f2680c;
    }

    public final void writeToParcel(Parcel parcel, int i6) {
        int E9 = K5.e.E(parcel, 20293);
        K5.e.y(parcel, 2, this.f2678a);
        K5.e.F(parcel, E9);
    }
}
