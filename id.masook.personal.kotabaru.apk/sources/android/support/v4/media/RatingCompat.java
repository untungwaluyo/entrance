package android.support.v4.media;

import N5.a;
import android.os.Parcel;
import android.os.Parcelable;

public final class RatingCompat implements Parcelable {
    public static final Parcelable.Creator<RatingCompat> CREATOR = new a(22);

    /* renamed from: a  reason: collision with root package name */
    public final int f6776a;

    /* renamed from: b  reason: collision with root package name */
    public final float f6777b;

    public RatingCompat(int i6, float f9) {
        this.f6776a = i6;
        this.f6777b = f9;
    }

    public final int describeContents() {
        return this.f6776a;
    }

    public final String toString() {
        String str;
        StringBuilder sb = new StringBuilder("Rating:style=");
        sb.append(this.f6776a);
        sb.append(" rating=");
        float f9 = this.f6777b;
        if (f9 < 0.0f) {
            str = "unrated";
        } else {
            str = String.valueOf(f9);
        }
        sb.append(str);
        return sb.toString();
    }

    public final void writeToParcel(Parcel parcel, int i6) {
        parcel.writeInt(this.f6776a);
        parcel.writeFloat(this.f6777b);
    }
}
