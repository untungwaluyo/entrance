package G3;

import A3.r;
import android.os.Parcel;
import android.os.Parcelable;
import android.view.AbsSavedState;
import b0.C0330b;
import com.google.android.material.sidesheet.SideSheetBehavior;

public final class g extends C0330b {
    public static final Parcelable.Creator<g> CREATOR = new r(3);

    /* renamed from: c  reason: collision with root package name */
    public final int f1422c;

    public g(Parcel parcel, ClassLoader classLoader) {
        super(parcel, classLoader);
        this.f1422c = parcel.readInt();
    }

    public final void writeToParcel(Parcel parcel, int i6) {
        super.writeToParcel(parcel, i6);
        parcel.writeInt(this.f1422c);
    }

    public g(AbsSavedState absSavedState, SideSheetBehavior sideSheetBehavior) {
        super(absSavedState);
        this.f1422c = sideSheetBehavior.f14119h;
    }
}
