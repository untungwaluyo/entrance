package I3;

import A3.r;
import android.os.Bundle;
import android.os.Parcel;
import android.os.Parcelable;
import b0.C0330b;
import u.i;

public final class a extends C0330b {
    public static final Parcelable.Creator<a> CREATOR = new r(5);

    /* renamed from: c  reason: collision with root package name */
    public final i f2573c;

    public a(Parcelable parcelable) {
        super(parcelable);
        this.f2573c = new i(0);
    }

    public final String toString() {
        return "ExtendableSavedState{" + Integer.toHexString(System.identityHashCode(this)) + " states=" + this.f2573c + "}";
    }

    public final void writeToParcel(Parcel parcel, int i6) {
        super.writeToParcel(parcel, i6);
        i iVar = this.f2573c;
        int i9 = iVar.f23408c;
        parcel.writeInt(i9);
        String[] strArr = new String[i9];
        Bundle[] bundleArr = new Bundle[i9];
        for (int i10 = 0; i10 < i9; i10++) {
            strArr[i10] = (String) iVar.f(i10);
            bundleArr[i10] = (Bundle) iVar.j(i10);
        }
        parcel.writeStringArray(strArr);
        parcel.writeTypedArray(bundleArr, 0);
    }

    public a(Parcel parcel, ClassLoader classLoader) {
        super(parcel, classLoader);
        int readInt = parcel.readInt();
        String[] strArr = new String[readInt];
        parcel.readStringArray(strArr);
        Bundle[] bundleArr = new Bundle[readInt];
        parcel.readTypedArray(bundleArr, Bundle.CREATOR);
        this.f2573c = new i(readInt);
        for (int i6 = 0; i6 < readInt; i6++) {
            this.f2573c.put(strArr[i6], bundleArr[i6]);
        }
    }
}
