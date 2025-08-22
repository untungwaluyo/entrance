package s0;

import android.os.Parcel;
import android.os.Parcelable;
import b3.C0362j;
import java.util.ArrayList;

/* renamed from: s0.G  reason: case insensitive filesystem */
public final class C1691G implements Parcelable {
    public static final Parcelable.Creator<C1691G> CREATOR = new C0362j(28);

    /* renamed from: a  reason: collision with root package name */
    public ArrayList f22932a;

    /* renamed from: b  reason: collision with root package name */
    public ArrayList f22933b;

    /* renamed from: c  reason: collision with root package name */
    public C1694b[] f22934c;

    /* renamed from: d  reason: collision with root package name */
    public int f22935d;

    /* renamed from: e  reason: collision with root package name */
    public String f22936e;

    /* renamed from: f  reason: collision with root package name */
    public ArrayList f22937f;

    /* renamed from: g  reason: collision with root package name */
    public ArrayList f22938g;

    /* renamed from: h  reason: collision with root package name */
    public ArrayList f22939h;

    public final int describeContents() {
        return 0;
    }

    public final void writeToParcel(Parcel parcel, int i6) {
        parcel.writeStringList(this.f22932a);
        parcel.writeStringList(this.f22933b);
        parcel.writeTypedArray(this.f22934c, i6);
        parcel.writeInt(this.f22935d);
        parcel.writeString(this.f22936e);
        parcel.writeStringList(this.f22937f);
        parcel.writeTypedList(this.f22938g);
        parcel.writeTypedList(this.f22939h);
    }
}
