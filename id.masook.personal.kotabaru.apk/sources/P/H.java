package p;

import android.os.Parcel;
import android.os.Parcelable;
import android.view.View;
import b3.C0362j;

public final class H extends View.BaseSavedState {
    public static final Parcelable.Creator<H> CREATOR = new C0362j(22);

    /* renamed from: a  reason: collision with root package name */
    public boolean f21683a;

    public final void writeToParcel(Parcel parcel, int i6) {
        super.writeToParcel(parcel, i6);
        parcel.writeByte(this.f21683a ? (byte) 1 : 0);
    }
}
