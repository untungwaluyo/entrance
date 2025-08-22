package K3;

import A3.r;
import android.os.Parcel;
import android.os.Parcelable;
import android.text.TextUtils;
import b0.C0330b;

public final class B extends C0330b {
    public static final Parcelable.Creator<B> CREATOR = new r(6);

    /* renamed from: c  reason: collision with root package name */
    public CharSequence f3413c;

    /* renamed from: d  reason: collision with root package name */
    public boolean f3414d;

    public B(Parcel parcel, ClassLoader classLoader) {
        super(parcel, classLoader);
        this.f3413c = (CharSequence) TextUtils.CHAR_SEQUENCE_CREATOR.createFromParcel(parcel);
        this.f3414d = parcel.readInt() != 1 ? false : true;
    }

    public final String toString() {
        return "TextInputLayout.SavedState{" + Integer.toHexString(System.identityHashCode(this)) + " error=" + this.f3413c + "}";
    }

    public final void writeToParcel(Parcel parcel, int i6) {
        super.writeToParcel(parcel, i6);
        TextUtils.writeToParcel(this.f3413c, parcel, i6);
        parcel.writeInt(this.f3414d ? 1 : 0);
    }
}
