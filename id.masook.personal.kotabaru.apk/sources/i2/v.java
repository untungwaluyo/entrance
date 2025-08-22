package I2;

import A3.m;
import J2.a;
import K5.e;
import android.accounts.Account;
import android.os.Parcel;
import android.os.Parcelable;
import com.google.android.gms.auth.api.signin.GoogleSignInAccount;

public final class v extends a {
    public static final Parcelable.Creator<v> CREATOR = new m(15);

    /* renamed from: a  reason: collision with root package name */
    public final int f2557a;

    /* renamed from: b  reason: collision with root package name */
    public final Account f2558b;

    /* renamed from: c  reason: collision with root package name */
    public final int f2559c;

    /* renamed from: d  reason: collision with root package name */
    public final GoogleSignInAccount f2560d;

    public v(int i6, Account account, int i9, GoogleSignInAccount googleSignInAccount) {
        this.f2557a = i6;
        this.f2558b = account;
        this.f2559c = i9;
        this.f2560d = googleSignInAccount;
    }

    public final void writeToParcel(Parcel parcel, int i6) {
        int E9 = e.E(parcel, 20293);
        e.G(parcel, 1, 4);
        parcel.writeInt(this.f2557a);
        e.A(parcel, 2, this.f2558b, i6);
        e.G(parcel, 3, 4);
        parcel.writeInt(this.f2559c);
        e.A(parcel, 4, this.f2560d, i6);
        e.F(parcel, E9);
    }
}
