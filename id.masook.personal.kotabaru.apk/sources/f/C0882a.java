package f;

import android.content.Intent;
import android.os.Parcel;
import android.os.Parcelable;
import b3.C0362j;
import kotlin.jvm.internal.k;

/* renamed from: f.a  reason: case insensitive filesystem */
public final class C0882a implements Parcelable {
    public static final Parcelable.Creator<C0882a> CREATOR = new C0362j(18);

    /* renamed from: a  reason: collision with root package name */
    public final int f15914a;

    /* renamed from: b  reason: collision with root package name */
    public final Intent f15915b;

    public C0882a(Intent intent, int i6) {
        this.f15914a = i6;
        this.f15915b = intent;
    }

    public final int describeContents() {
        return 0;
    }

    public final String toString() {
        String str;
        StringBuilder sb = new StringBuilder("ActivityResult{resultCode=");
        int i6 = this.f15914a;
        if (i6 == -1) {
            str = "RESULT_OK";
        } else if (i6 != 0) {
            str = String.valueOf(i6);
        } else {
            str = "RESULT_CANCELED";
        }
        sb.append(str);
        sb.append(", data=");
        sb.append(this.f15915b);
        sb.append('}');
        return sb.toString();
    }

    public final void writeToParcel(Parcel parcel, int i6) {
        int i9;
        k.f(parcel, "dest");
        parcel.writeInt(this.f15914a);
        Intent intent = this.f15915b;
        if (intent == null) {
            i9 = 0;
        } else {
            i9 = 1;
        }
        parcel.writeInt(i9);
        if (intent != null) {
            intent.writeToParcel(parcel, i6);
        }
    }
}
