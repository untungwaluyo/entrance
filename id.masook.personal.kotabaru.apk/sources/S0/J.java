package s0;

import android.os.Bundle;
import android.os.Parcel;
import android.os.Parcelable;
import b3.C0362j;

public final class J implements Parcelable {
    public static final Parcelable.Creator<J> CREATOR = new C0362j(29);

    /* renamed from: a  reason: collision with root package name */
    public final String f22947a;

    /* renamed from: b  reason: collision with root package name */
    public final String f22948b;

    /* renamed from: c  reason: collision with root package name */
    public final boolean f22949c;

    /* renamed from: d  reason: collision with root package name */
    public final int f22950d;

    /* renamed from: e  reason: collision with root package name */
    public final int f22951e;

    /* renamed from: f  reason: collision with root package name */
    public final String f22952f;

    /* renamed from: g  reason: collision with root package name */
    public final boolean f22953g;

    /* renamed from: h  reason: collision with root package name */
    public final boolean f22954h;

    /* renamed from: i  reason: collision with root package name */
    public final boolean f22955i;
    public final Bundle j;

    /* renamed from: k  reason: collision with root package name */
    public final boolean f22956k;

    /* renamed from: l  reason: collision with root package name */
    public final int f22957l;

    /* renamed from: m  reason: collision with root package name */
    public Bundle f22958m;

    public J(C1709q qVar) {
        this.f22947a = qVar.getClass().getName();
        this.f22948b = qVar.f23094f;
        this.f22949c = qVar.f23101n;
        this.f22950d = qVar.f23110w;
        this.f22951e = qVar.x;
        this.f22952f = qVar.f23111y;
        this.f22953g = qVar.f23071B;
        this.f22954h = qVar.f23100m;
        this.f22955i = qVar.f23070A;
        this.j = qVar.f23095g;
        this.f22956k = qVar.f23112z;
        this.f22957l = qVar.f23083N.ordinal();
    }

    public final int describeContents() {
        return 0;
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder(128);
        sb.append("FragmentState{");
        sb.append(this.f22947a);
        sb.append(" (");
        sb.append(this.f22948b);
        sb.append(")}:");
        if (this.f22949c) {
            sb.append(" fromLayout");
        }
        int i6 = this.f22951e;
        if (i6 != 0) {
            sb.append(" id=0x");
            sb.append(Integer.toHexString(i6));
        }
        String str = this.f22952f;
        if (str != null && !str.isEmpty()) {
            sb.append(" tag=");
            sb.append(str);
        }
        if (this.f22953g) {
            sb.append(" retainInstance");
        }
        if (this.f22954h) {
            sb.append(" removing");
        }
        if (this.f22955i) {
            sb.append(" detached");
        }
        if (this.f22956k) {
            sb.append(" hidden");
        }
        return sb.toString();
    }

    public final void writeToParcel(Parcel parcel, int i6) {
        parcel.writeString(this.f22947a);
        parcel.writeString(this.f22948b);
        parcel.writeInt(this.f22949c ? 1 : 0);
        parcel.writeInt(this.f22950d);
        parcel.writeInt(this.f22951e);
        parcel.writeString(this.f22952f);
        parcel.writeInt(this.f22953g ? 1 : 0);
        parcel.writeInt(this.f22954h ? 1 : 0);
        parcel.writeInt(this.f22955i ? 1 : 0);
        parcel.writeBundle(this.j);
        parcel.writeInt(this.f22956k ? 1 : 0);
        parcel.writeBundle(this.f22958m);
        parcel.writeInt(this.f22957l);
    }

    public J(Parcel parcel) {
        this.f22947a = parcel.readString();
        this.f22948b = parcel.readString();
        boolean z9 = false;
        this.f22949c = parcel.readInt() != 0;
        this.f22950d = parcel.readInt();
        this.f22951e = parcel.readInt();
        this.f22952f = parcel.readString();
        this.f22953g = parcel.readInt() != 0;
        this.f22954h = parcel.readInt() != 0;
        this.f22955i = parcel.readInt() != 0;
        this.j = parcel.readBundle();
        this.f22956k = parcel.readInt() != 0 ? true : z9;
        this.f22958m = parcel.readBundle();
        this.f22957l = parcel.readInt();
    }
}
