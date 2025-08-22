package f;

import android.content.Intent;
import android.content.IntentSender;
import android.os.Parcel;
import android.os.Parcelable;
import b3.C0362j;
import kotlin.jvm.internal.k;

public final class i implements Parcelable {
    public static final Parcelable.Creator<i> CREATOR = new C0362j(19);

    /* renamed from: a  reason: collision with root package name */
    public final IntentSender f15929a;

    /* renamed from: b  reason: collision with root package name */
    public final Intent f15930b;

    /* renamed from: c  reason: collision with root package name */
    public final int f15931c;

    /* renamed from: d  reason: collision with root package name */
    public final int f15932d;

    public i(IntentSender intentSender, Intent intent, int i6, int i9) {
        this.f15929a = intentSender;
        this.f15930b = intent;
        this.f15931c = i6;
        this.f15932d = i9;
    }

    public final int describeContents() {
        return 0;
    }

    public final void writeToParcel(Parcel parcel, int i6) {
        k.f(parcel, "dest");
        parcel.writeParcelable(this.f15929a, i6);
        parcel.writeParcelable(this.f15930b, i6);
        parcel.writeInt(this.f15931c);
        parcel.writeInt(this.f15932d);
    }
}
