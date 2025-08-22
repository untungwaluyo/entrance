package A3;

import G.g;
import H0.h0;
import I3.a;
import K3.B;
import android.os.Parcel;
import android.os.Parcelable;
import b0.C0330b;
import l0.C1386e;
import n3.C1442b;
import o3.C1498b;
import p.N0;
import p.b1;
import y3.C1874a;
import y3.u;

public final class r implements Parcelable.ClassLoaderCreator {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ int f115a;

    public /* synthetic */ r(int i6) {
        this.f115a = i6;
    }

    public final Object createFromParcel(Parcel parcel, ClassLoader classLoader) {
        switch (this.f115a) {
            case 0:
                return new s(parcel, classLoader);
            case 1:
                return new y(parcel, classLoader);
            case 2:
                return new g(parcel, classLoader);
            case 3:
                return new G3.g(parcel, classLoader);
            case 4:
                return new h0(parcel, classLoader);
            case 5:
                return new a(parcel, classLoader);
            case 6:
                return new B(parcel, classLoader);
            case 7:
                return new a1.g(parcel, classLoader);
            case 8:
                if (parcel.readParcelable(classLoader) == null) {
                    return C0330b.f7979b;
                }
                throw new IllegalStateException("superState must be null");
            case 9:
                return new C1386e(parcel, classLoader);
            case 10:
                return new l3.g(parcel, classLoader);
            case 11:
                return new C1442b(parcel, classLoader);
            case 12:
                return new C1498b(parcel, classLoader);
            case 13:
                return new N0(parcel, classLoader);
            case 14:
                return new b1(parcel, classLoader);
            case 15:
                return new C1874a(parcel, classLoader);
            default:
                return new u(parcel, classLoader);
        }
    }

    public final Object[] newArray(int i6) {
        switch (this.f115a) {
            case 0:
                return new s[i6];
            case 1:
                return new y[i6];
            case 2:
                return new g[i6];
            case 3:
                return new G3.g[i6];
            case 4:
                return new h0[i6];
            case 5:
                return new a[i6];
            case 6:
                return new B[i6];
            case 7:
                return new a1.g[i6];
            case 8:
                return new C0330b[i6];
            case 9:
                return new C1386e[i6];
            case 10:
                return new l3.g[i6];
            case 11:
                return new C1442b[i6];
            case 12:
                return new C1498b[i6];
            case 13:
                return new N0[i6];
            case 14:
                return new b1[i6];
            case 15:
                return new C1874a[i6];
            default:
                return new u[i6];
        }
    }

    public final Object createFromParcel(Parcel parcel) {
        switch (this.f115a) {
            case 0:
                return new s(parcel, (ClassLoader) null);
            case 1:
                return new y(parcel, (ClassLoader) null);
            case 2:
                return new g(parcel, (ClassLoader) null);
            case 3:
                return new G3.g(parcel, (ClassLoader) null);
            case 4:
                return new h0(parcel, (ClassLoader) null);
            case 5:
                return new a(parcel, (ClassLoader) null);
            case 6:
                return new B(parcel, (ClassLoader) null);
            case 7:
                return new a1.g(parcel, (ClassLoader) null);
            case 8:
                if (parcel.readParcelable((ClassLoader) null) == null) {
                    return C0330b.f7979b;
                }
                throw new IllegalStateException("superState must be null");
            case 9:
                return new C1386e(parcel, (ClassLoader) null);
            case 10:
                return new l3.g(parcel, (ClassLoader) null);
            case 11:
                return new C1442b(parcel, (ClassLoader) null);
            case 12:
                return new C1498b(parcel, (ClassLoader) null);
            case 13:
                return new N0(parcel, (ClassLoader) null);
            case 14:
                return new b1(parcel, (ClassLoader) null);
            case 15:
                return new C1874a(parcel, (ClassLoader) null);
            default:
                return new u(parcel, (ClassLoader) null);
        }
    }
}
