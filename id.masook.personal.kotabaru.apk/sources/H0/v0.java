package H0;

import A3.m;
import android.os.Parcel;
import android.os.Parcelable;
import java.util.ArrayList;

public final class v0 implements Parcelable {
    public static final Parcelable.Creator<v0> CREATOR = new m(11);

    /* renamed from: a  reason: collision with root package name */
    public int f1826a;

    /* renamed from: b  reason: collision with root package name */
    public int f1827b;

    /* renamed from: c  reason: collision with root package name */
    public int f1828c;

    /* renamed from: d  reason: collision with root package name */
    public int[] f1829d;

    /* renamed from: e  reason: collision with root package name */
    public int f1830e;

    /* renamed from: f  reason: collision with root package name */
    public int[] f1831f;

    /* renamed from: g  reason: collision with root package name */
    public ArrayList f1832g;

    /* renamed from: h  reason: collision with root package name */
    public boolean f1833h;

    /* renamed from: i  reason: collision with root package name */
    public boolean f1834i;
    public boolean j;

    public final int describeContents() {
        return 0;
    }

    public final void writeToParcel(Parcel parcel, int i6) {
        parcel.writeInt(this.f1826a);
        parcel.writeInt(this.f1827b);
        parcel.writeInt(this.f1828c);
        if (this.f1828c > 0) {
            parcel.writeIntArray(this.f1829d);
        }
        parcel.writeInt(this.f1830e);
        if (this.f1830e > 0) {
            parcel.writeIntArray(this.f1831f);
        }
        parcel.writeInt(this.f1833h ? 1 : 0);
        parcel.writeInt(this.f1834i ? 1 : 0);
        parcel.writeInt(this.j ? 1 : 0);
        parcel.writeList(this.f1832g);
    }
}
