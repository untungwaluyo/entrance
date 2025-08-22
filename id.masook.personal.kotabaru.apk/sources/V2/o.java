package V2;

import J2.a;
import K5.e;
import android.app.PendingIntent;
import android.os.IBinder;
import android.os.Parcel;
import android.os.Parcelable;

public final class o extends a {
    public static final Parcelable.Creator<o> CREATOR = new N5.a(4);

    /* renamed from: a  reason: collision with root package name */
    public final int f5932a;

    /* renamed from: b  reason: collision with root package name */
    public final IBinder f5933b;

    /* renamed from: c  reason: collision with root package name */
    public final IBinder f5934c;

    /* renamed from: d  reason: collision with root package name */
    public final PendingIntent f5935d;

    /* renamed from: e  reason: collision with root package name */
    public final String f5936e;

    public o(int i6, IBinder iBinder, IBinder iBinder2, PendingIntent pendingIntent, String str) {
        this.f5932a = i6;
        this.f5933b = iBinder;
        this.f5934c = iBinder2;
        this.f5935d = pendingIntent;
        this.f5936e = str;
    }

    public final void writeToParcel(Parcel parcel, int i6) {
        int E9 = e.E(parcel, 20293);
        e.G(parcel, 1, 4);
        parcel.writeInt(this.f5932a);
        e.z(parcel, 2, this.f5933b);
        e.z(parcel, 3, this.f5934c);
        e.A(parcel, 4, this.f5935d, i6);
        e.B(parcel, 6, this.f5936e);
        e.F(parcel, E9);
    }
}
