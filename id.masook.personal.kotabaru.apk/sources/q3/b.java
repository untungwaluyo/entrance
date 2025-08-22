package q3;

import A1.c;
import android.os.Parcel;
import android.os.Parcelable;
import android.view.View;
import b3.C0362j;

public final class b extends View.BaseSavedState {
    public static final Parcelable.Creator<b> CREATOR = new C0362j(24);

    /* renamed from: a  reason: collision with root package name */
    public int f22338a;

    public final String toString() {
        String str;
        StringBuilder sb = new StringBuilder("MaterialCheckBox.SavedState{");
        sb.append(Integer.toHexString(System.identityHashCode(this)));
        sb.append(" CheckedState=");
        int i6 = this.f22338a;
        if (i6 == 1) {
            str = "checked";
        } else if (i6 != 2) {
            str = "unchecked";
        } else {
            str = "indeterminate";
        }
        return c.n(sb, str, "}");
    }

    public final void writeToParcel(Parcel parcel, int i6) {
        super.writeToParcel(parcel, i6);
        parcel.writeValue(Integer.valueOf(this.f22338a));
    }
}
