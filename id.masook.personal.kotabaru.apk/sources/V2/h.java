package V2;

import P3.d;
import S2.b;
import a.C0252a;
import android.os.Parcel;
import com.google.android.gms.common.api.Status;
import f3.C0933j;

public final class h extends d {

    /* renamed from: h  reason: collision with root package name */
    public final /* synthetic */ Boolean f5915h;

    /* renamed from: i  reason: collision with root package name */
    public final /* synthetic */ C0933j f5916i;

    /* JADX INFO: super call moved to the top of the method (can break code semantics) */
    public h(Boolean bool, C0933j jVar) {
        super("com.google.android.gms.common.api.internal.IStatusCallback", 1);
        this.f5915h = bool;
        this.f5916i = jVar;
    }

    public final boolean O(int i6, Parcel parcel, Parcel parcel2) {
        if (i6 != 1) {
            return false;
        }
        b.b(parcel);
        C0252a.z((Status) b.a(parcel, Status.CREATOR), this.f5915h, this.f5916i);
        return true;
    }
}
