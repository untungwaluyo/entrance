package p1;

import android.os.Parcel;
import android.os.Parcelable;
import android.view.View;
import b3.C0362j;

/* renamed from: p1.e  reason: case insensitive filesystem */
public final class C1576e extends View.BaseSavedState {
    public static final Parcelable.Creator<C1576e> CREATOR = new C0362j(23);

    /* renamed from: a  reason: collision with root package name */
    public String f21981a;

    /* renamed from: b  reason: collision with root package name */
    public int f21982b;

    /* renamed from: c  reason: collision with root package name */
    public float f21983c;

    /* renamed from: d  reason: collision with root package name */
    public boolean f21984d;

    /* renamed from: e  reason: collision with root package name */
    public String f21985e;

    /* renamed from: f  reason: collision with root package name */
    public int f21986f;

    /* renamed from: g  reason: collision with root package name */
    public int f21987g;

    public final void writeToParcel(Parcel parcel, int i6) {
        super.writeToParcel(parcel, i6);
        parcel.writeString(this.f21981a);
        parcel.writeFloat(this.f21983c);
        parcel.writeInt(this.f21984d ? 1 : 0);
        parcel.writeString(this.f21985e);
        parcel.writeInt(this.f21986f);
        parcel.writeInt(this.f21987g);
    }
}
