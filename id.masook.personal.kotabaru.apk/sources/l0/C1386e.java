package l0;

import A3.r;
import android.os.Parcel;
import android.os.Parcelable;
import b0.C0330b;

/* renamed from: l0.e  reason: case insensitive filesystem */
public final class C1386e extends C0330b {
    public static final Parcelable.Creator<C1386e> CREATOR = new r(9);

    /* renamed from: c  reason: collision with root package name */
    public int f20341c = 0;

    /* renamed from: d  reason: collision with root package name */
    public int f20342d;

    /* renamed from: e  reason: collision with root package name */
    public int f20343e;

    /* renamed from: f  reason: collision with root package name */
    public int f20344f;

    /* renamed from: g  reason: collision with root package name */
    public int f20345g;

    public C1386e(Parcel parcel, ClassLoader classLoader) {
        super(parcel, classLoader);
        this.f20341c = parcel.readInt();
        this.f20342d = parcel.readInt();
        this.f20343e = parcel.readInt();
        this.f20344f = parcel.readInt();
        this.f20345g = parcel.readInt();
    }

    public final void writeToParcel(Parcel parcel, int i6) {
        super.writeToParcel(parcel, i6);
        parcel.writeInt(this.f20341c);
        parcel.writeInt(this.f20342d);
        parcel.writeInt(this.f20343e);
        parcel.writeInt(this.f20344f);
        parcel.writeInt(this.f20345g);
    }
}
