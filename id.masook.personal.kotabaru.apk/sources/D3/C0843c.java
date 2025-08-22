package d3;

import F2.b;
import H2.y;
import P3.d;
import U3.a;
import android.os.Parcel;
import com.google.android.gms.auth.api.signin.GoogleSignInAccount;
import com.google.android.gms.common.api.Status;

/* renamed from: d3.c  reason: case insensitive filesystem */
public abstract class C0843c extends d {
    public final boolean O(int i6, Parcel parcel, Parcel parcel2) {
        switch (i6) {
            case 3:
                b bVar = (b) S2.b.a(parcel, b.CREATOR);
                C0842b bVar2 = (C0842b) S2.b.a(parcel, C0842b.CREATOR);
                S2.b.b(parcel);
                break;
            case 4:
                Status status = (Status) S2.b.a(parcel, Status.CREATOR);
                S2.b.b(parcel);
                break;
            case 6:
                Status status2 = (Status) S2.b.a(parcel, Status.CREATOR);
                S2.b.b(parcel);
                break;
            case 7:
                Status status3 = (Status) S2.b.a(parcel, Status.CREATOR);
                GoogleSignInAccount googleSignInAccount = (GoogleSignInAccount) S2.b.a(parcel, GoogleSignInAccount.CREATOR);
                S2.b.b(parcel);
                break;
            case 8:
                S2.b.b(parcel);
                y yVar = (y) this;
                yVar.f1972i.post(new a(7, yVar, (f) S2.b.a(parcel, f.CREATOR), false));
                break;
            case 9:
                e eVar = (e) S2.b.a(parcel, e.CREATOR);
                S2.b.b(parcel);
                break;
            default:
                return false;
        }
        parcel2.writeNoException();
        return true;
    }
}
