package com.google.android.gms.internal.measurement;

import android.content.Intent;
import android.os.Bundle;
import android.os.Parcel;
import android.os.Parcelable;

public final class V implements Parcelable.Creator {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ int f13358a;

    public /* synthetic */ V(int i6) {
        this.f13358a = i6;
    }

    public final Object createFromParcel(Parcel parcel) {
        switch (this.f13358a) {
            case 0:
                int H8 = C0540e2.H(parcel);
                Bundle bundle = null;
                String str = null;
                long j = 0;
                long j5 = 0;
                boolean z9 = false;
                while (parcel.dataPosition() < H8) {
                    int readInt = parcel.readInt();
                    char c9 = (char) readInt;
                    if (c9 == 1) {
                        j = C0540e2.D(parcel, readInt);
                    } else if (c9 == 2) {
                        j5 = C0540e2.D(parcel, readInt);
                    } else if (c9 == 3) {
                        z9 = C0540e2.A(parcel, readInt);
                    } else if (c9 == 7) {
                        bundle = C0540e2.f(parcel, readInt);
                    } else if (c9 != 8) {
                        C0540e2.F(parcel, readInt);
                    } else {
                        str = C0540e2.i(parcel, readInt);
                    }
                }
                C0540e2.m(parcel, H8);
                return new U(j, j5, z9, bundle, str);
            default:
                int H9 = C0540e2.H(parcel);
                String str2 = null;
                Intent intent = null;
                int i6 = 0;
                while (parcel.dataPosition() < H9) {
                    int readInt2 = parcel.readInt();
                    char c10 = (char) readInt2;
                    if (c10 == 1) {
                        i6 = C0540e2.C(parcel, readInt2);
                    } else if (c10 == 2) {
                        str2 = C0540e2.i(parcel, readInt2);
                    } else if (c10 != 3) {
                        C0540e2.F(parcel, readInt2);
                    } else {
                        intent = (Intent) C0540e2.g(parcel, readInt2, Intent.CREATOR);
                    }
                }
                C0540e2.m(parcel, H9);
                return new W(i6, str2, intent);
        }
    }

    public final /* synthetic */ Object[] newArray(int i6) {
        switch (this.f13358a) {
            case 0:
                return new U[i6];
            default:
                return new W[i6];
        }
    }
}
