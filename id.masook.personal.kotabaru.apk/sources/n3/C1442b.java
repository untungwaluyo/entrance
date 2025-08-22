package n3;

import A3.r;
import android.os.Parcel;
import android.os.Parcelable;
import android.view.AbsSavedState;
import b0.C0330b;
import com.google.android.material.bottomsheet.BottomSheetBehavior;

/* renamed from: n3.b  reason: case insensitive filesystem */
public final class C1442b extends C0330b {
    public static final Parcelable.Creator<C1442b> CREATOR = new r(11);

    /* renamed from: c  reason: collision with root package name */
    public final int f20802c;

    /* renamed from: d  reason: collision with root package name */
    public final int f20803d;

    /* renamed from: e  reason: collision with root package name */
    public final boolean f20804e;

    /* renamed from: f  reason: collision with root package name */
    public final boolean f20805f;

    /* renamed from: g  reason: collision with root package name */
    public final boolean f20806g;

    public C1442b(Parcel parcel, ClassLoader classLoader) {
        super(parcel, classLoader);
        this.f20802c = parcel.readInt();
        this.f20803d = parcel.readInt();
        boolean z9 = false;
        this.f20804e = parcel.readInt() == 1;
        this.f20805f = parcel.readInt() == 1;
        this.f20806g = parcel.readInt() == 1 ? true : z9;
    }

    public final void writeToParcel(Parcel parcel, int i6) {
        super.writeToParcel(parcel, i6);
        parcel.writeInt(this.f20802c);
        parcel.writeInt(this.f20803d);
        parcel.writeInt(this.f20804e ? 1 : 0);
        parcel.writeInt(this.f20805f ? 1 : 0);
        parcel.writeInt(this.f20806g ? 1 : 0);
    }

    public C1442b(AbsSavedState absSavedState, BottomSheetBehavior bottomSheetBehavior) {
        super(absSavedState);
        this.f20802c = bottomSheetBehavior.f13826L;
        this.f20803d = bottomSheetBehavior.f13844e;
        this.f20804e = bottomSheetBehavior.f13841b;
        this.f20805f = bottomSheetBehavior.f13823I;
        this.f20806g = bottomSheetBehavior.f13824J;
    }
}
