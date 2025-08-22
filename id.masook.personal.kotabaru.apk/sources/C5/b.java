package C5;

import A3.m;
import android.os.Parcel;
import android.os.Parcelable;
import android.view.View;

public final class b extends View.BaseSavedState {
    public static final Parcelable.Creator<b> CREATOR = new m(2);

    /* renamed from: a  reason: collision with root package name */
    public int f590a;

    public final void writeToParcel(Parcel parcel, int i6) {
        super.writeToParcel(parcel, i6);
        parcel.writeInt(this.f590a);
    }
}
