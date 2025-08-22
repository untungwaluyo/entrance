package V2;

import P3.d;
import Y2.g;
import a.C0252a;
import android.location.Location;
import android.os.Parcel;
import com.google.android.gms.common.api.Status;
import f3.C0933j;

public final class f extends d {

    /* renamed from: h  reason: collision with root package name */
    public final /* synthetic */ int f5910h;

    /* renamed from: i  reason: collision with root package name */
    public final /* synthetic */ C0933j f5911i;

    /* JADX INFO: super call moved to the top of the method (can break code semantics) */
    public f(int i6, C0933j jVar) {
        super("com.google.android.gms.location.internal.ISettingsCallbacks", 3);
        this.f5910h = i6;
        switch (i6) {
            case 1:
                this.f5911i = jVar;
                super("com.google.android.gms.location.internal.ILocationStatusCallback", 3);
                return;
            default:
                this.f5911i = jVar;
                return;
        }
    }

    public final boolean Q(Parcel parcel, int i6) {
        switch (this.f5910h) {
            case 0:
                if (i6 != 1) {
                    return false;
                }
                C0218c.c(parcel);
                C0252a.z(((g) C0218c.a(parcel, g.CREATOR)).f6482a, new Object(), this.f5911i);
                return true;
            default:
                if (i6 != 1) {
                    return false;
                }
                C0218c.c(parcel);
                C0252a.z((Status) C0218c.a(parcel, Status.CREATOR), (Location) C0218c.a(parcel, Location.CREATOR), this.f5911i);
                return true;
        }
    }
}
