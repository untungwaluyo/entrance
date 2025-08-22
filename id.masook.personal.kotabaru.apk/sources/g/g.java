package G;

import A3.r;
import android.os.Parcel;
import android.os.Parcelable;
import android.util.SparseArray;
import b0.C0330b;

public final class g extends C0330b {
    public static final Parcelable.Creator<g> CREATOR = new r(2);

    /* renamed from: c  reason: collision with root package name */
    public SparseArray f1377c;

    public g(Parcel parcel, ClassLoader classLoader) {
        super(parcel, classLoader);
        int readInt = parcel.readInt();
        int[] iArr = new int[readInt];
        parcel.readIntArray(iArr);
        Parcelable[] readParcelableArray = parcel.readParcelableArray(classLoader);
        this.f1377c = new SparseArray(readInt);
        for (int i6 = 0; i6 < readInt; i6++) {
            this.f1377c.append(iArr[i6], readParcelableArray[i6]);
        }
    }

    public final void writeToParcel(Parcel parcel, int i6) {
        int i9;
        super.writeToParcel(parcel, i6);
        SparseArray sparseArray = this.f1377c;
        if (sparseArray != null) {
            i9 = sparseArray.size();
        } else {
            i9 = 0;
        }
        parcel.writeInt(i9);
        int[] iArr = new int[i9];
        Parcelable[] parcelableArr = new Parcelable[i9];
        for (int i10 = 0; i10 < i9; i10++) {
            iArr[i10] = this.f1377c.keyAt(i10);
            parcelableArr[i10] = (Parcelable) this.f1377c.valueAt(i10);
        }
        parcel.writeIntArray(iArr);
        parcel.writeParcelableArray(parcelableArr, i6);
    }
}
