package L5;

import A3.m;
import android.os.Parcel;
import android.os.Parcelable;
import kotlin.jvm.internal.k;

public final class h implements Parcelable {
    public static final Parcelable.Creator<h> CREATOR = new m(25);

    /* renamed from: a  reason: collision with root package name */
    public final Long f3775a;

    /* renamed from: b  reason: collision with root package name */
    public final Long f3776b;

    /* renamed from: c  reason: collision with root package name */
    public final String f3777c;

    /* renamed from: d  reason: collision with root package name */
    public final String f3778d;

    /* renamed from: e  reason: collision with root package name */
    public final String f3779e;

    /* renamed from: f  reason: collision with root package name */
    public final String f3780f;

    /* renamed from: g  reason: collision with root package name */
    public final String f3781g;

    /* renamed from: h  reason: collision with root package name */
    public final String f3782h;

    /* renamed from: i  reason: collision with root package name */
    public final String f3783i;

    public h(Long l5, Long l7, String str, String str2, String str3, String str4, String str5, String str6, String str7) {
        this.f3775a = l5;
        this.f3776b = l7;
        this.f3777c = str;
        this.f3778d = str2;
        this.f3779e = str3;
        this.f3780f = str4;
        this.f3781g = str5;
        this.f3782h = str6;
        this.f3783i = str7;
    }

    public final int describeContents() {
        return 0;
    }

    public final void writeToParcel(Parcel parcel, int i6) {
        k.f(parcel, "dest");
        Long l5 = this.f3775a;
        if (l5 == null) {
            parcel.writeInt(0);
        } else {
            parcel.writeInt(1);
            parcel.writeLong(l5.longValue());
        }
        Long l7 = this.f3776b;
        if (l7 == null) {
            parcel.writeInt(0);
        } else {
            parcel.writeInt(1);
            parcel.writeLong(l7.longValue());
        }
        parcel.writeString(this.f3777c);
        parcel.writeString(this.f3778d);
        parcel.writeString(this.f3779e);
        parcel.writeString(this.f3780f);
        parcel.writeString(this.f3781g);
        parcel.writeString(this.f3782h);
        parcel.writeString(this.f3783i);
    }
}
