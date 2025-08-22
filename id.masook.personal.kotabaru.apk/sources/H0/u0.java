package H0;

import A3.m;
import android.os.Parcel;
import android.os.Parcelable;
import java.util.Arrays;

public final class u0 implements Parcelable {
    public static final Parcelable.Creator<u0> CREATOR = new m(10);

    /* renamed from: a  reason: collision with root package name */
    public int f1794a;

    /* renamed from: b  reason: collision with root package name */
    public int f1795b;

    /* renamed from: c  reason: collision with root package name */
    public int[] f1796c;

    /* renamed from: d  reason: collision with root package name */
    public boolean f1797d;

    public final int describeContents() {
        return 0;
    }

    public final String toString() {
        return "FullSpanItem{mPosition=" + this.f1794a + ", mGapDir=" + this.f1795b + ", mHasUnwantedGapAfter=" + this.f1797d + ", mGapPerSpan=" + Arrays.toString(this.f1796c) + '}';
    }

    public final void writeToParcel(Parcel parcel, int i6) {
        parcel.writeInt(this.f1794a);
        parcel.writeInt(this.f1795b);
        parcel.writeInt(this.f1797d ? 1 : 0);
        int[] iArr = this.f1796c;
        if (iArr == null || iArr.length <= 0) {
            parcel.writeInt(0);
            return;
        }
        parcel.writeInt(iArr.length);
        parcel.writeIntArray(this.f1796c);
    }
}
