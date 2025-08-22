package android.support.v4.media.session;

import N5.a;
import android.os.Bundle;
import android.os.Parcel;
import android.os.Parcelable;
import android.text.TextUtils;
import java.util.ArrayList;

public final class PlaybackStateCompat implements Parcelable {
    public static final Parcelable.Creator<PlaybackStateCompat> CREATOR = new a(27);

    /* renamed from: a  reason: collision with root package name */
    public final int f6802a;

    /* renamed from: b  reason: collision with root package name */
    public final long f6803b;

    /* renamed from: c  reason: collision with root package name */
    public final long f6804c;

    /* renamed from: d  reason: collision with root package name */
    public final float f6805d;

    /* renamed from: e  reason: collision with root package name */
    public final long f6806e;

    /* renamed from: f  reason: collision with root package name */
    public final int f6807f;

    /* renamed from: g  reason: collision with root package name */
    public final CharSequence f6808g;

    /* renamed from: h  reason: collision with root package name */
    public final long f6809h;

    /* renamed from: i  reason: collision with root package name */
    public final ArrayList f6810i;
    public final long j;

    /* renamed from: k  reason: collision with root package name */
    public final Bundle f6811k;

    public static final class CustomAction implements Parcelable {
        public static final Parcelable.Creator<CustomAction> CREATOR = new Object();

        /* renamed from: a  reason: collision with root package name */
        public final String f6812a;

        /* renamed from: b  reason: collision with root package name */
        public final CharSequence f6813b;

        /* renamed from: c  reason: collision with root package name */
        public final int f6814c;

        /* renamed from: d  reason: collision with root package name */
        public final Bundle f6815d;

        public CustomAction(Parcel parcel) {
            this.f6812a = parcel.readString();
            this.f6813b = (CharSequence) TextUtils.CHAR_SEQUENCE_CREATOR.createFromParcel(parcel);
            this.f6814c = parcel.readInt();
            this.f6815d = parcel.readBundle(i.class.getClassLoader());
        }

        public final int describeContents() {
            return 0;
        }

        public final String toString() {
            return "Action:mName='" + this.f6813b + ", mIcon=" + this.f6814c + ", mExtras=" + this.f6815d;
        }

        public final void writeToParcel(Parcel parcel, int i6) {
            parcel.writeString(this.f6812a);
            TextUtils.writeToParcel(this.f6813b, parcel, i6);
            parcel.writeInt(this.f6814c);
            parcel.writeBundle(this.f6815d);
        }
    }

    public PlaybackStateCompat(Parcel parcel) {
        this.f6802a = parcel.readInt();
        this.f6803b = parcel.readLong();
        this.f6805d = parcel.readFloat();
        this.f6809h = parcel.readLong();
        this.f6804c = parcel.readLong();
        this.f6806e = parcel.readLong();
        this.f6808g = (CharSequence) TextUtils.CHAR_SEQUENCE_CREATOR.createFromParcel(parcel);
        this.f6810i = parcel.createTypedArrayList(CustomAction.CREATOR);
        this.j = parcel.readLong();
        this.f6811k = parcel.readBundle(i.class.getClassLoader());
        this.f6807f = parcel.readInt();
    }

    public final int describeContents() {
        return 0;
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("PlaybackState {state=");
        sb.append(this.f6802a);
        sb.append(", position=");
        sb.append(this.f6803b);
        sb.append(", buffered position=");
        sb.append(this.f6804c);
        sb.append(", speed=");
        sb.append(this.f6805d);
        sb.append(", updated=");
        sb.append(this.f6809h);
        sb.append(", actions=");
        sb.append(this.f6806e);
        sb.append(", error code=");
        sb.append(this.f6807f);
        sb.append(", error message=");
        sb.append(this.f6808g);
        sb.append(", custom actions=");
        sb.append(this.f6810i);
        sb.append(", active item id=");
        return h.p(sb, this.j, "}");
    }

    public final void writeToParcel(Parcel parcel, int i6) {
        parcel.writeInt(this.f6802a);
        parcel.writeLong(this.f6803b);
        parcel.writeFloat(this.f6805d);
        parcel.writeLong(this.f6809h);
        parcel.writeLong(this.f6804c);
        parcel.writeLong(this.f6806e);
        TextUtils.writeToParcel(this.f6808g, parcel, i6);
        parcel.writeTypedList(this.f6810i);
        parcel.writeLong(this.j);
        parcel.writeBundle(this.f6811k);
        parcel.writeInt(this.f6807f);
    }
}
