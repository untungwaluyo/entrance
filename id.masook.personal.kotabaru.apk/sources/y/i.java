package Y;

import A1.c;
import N5.a;
import android.os.Parcel;
import android.os.Parcelable;
import android.view.View;

public final class i extends View.BaseSavedState {
    public static final Parcelable.Creator<i> CREATOR = new a(9);

    /* renamed from: a  reason: collision with root package name */
    public int f6429a;

    public final String toString() {
        StringBuilder sb = new StringBuilder("HorizontalScrollView.SavedState{");
        sb.append(Integer.toHexString(System.identityHashCode(this)));
        sb.append(" scrollPosition=");
        return c.l(sb, this.f6429a, "}");
    }

    public final void writeToParcel(Parcel parcel, int i6) {
        super.writeToParcel(parcel, i6);
        parcel.writeInt(this.f6429a);
    }
}
