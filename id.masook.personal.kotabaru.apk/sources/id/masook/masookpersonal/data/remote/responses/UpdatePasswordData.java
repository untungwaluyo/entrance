package id.masook.masookpersonal.data.remote.responses;

import A1.c;
import T4.b;
import android.os.Parcel;
import android.os.Parcelable;
import kotlin.jvm.internal.k;

public final class UpdatePasswordData implements Parcelable {
    public static final Parcelable.Creator<UpdatePasswordData> CREATOR = new Creator();
    @b("email")
    private String email;
    @b("nama")
    private String nama;
    @b("user_id")
    private Integer userId;

    public static final class Creator implements Parcelable.Creator<UpdatePasswordData> {
        public final UpdatePasswordData createFromParcel(Parcel parcel) {
            k.f(parcel, "parcel");
            return new UpdatePasswordData(parcel.readInt() == 0 ? null : Integer.valueOf(parcel.readInt()), parcel.readString(), parcel.readString());
        }

        public final UpdatePasswordData[] newArray(int i6) {
            return new UpdatePasswordData[i6];
        }
    }

    public UpdatePasswordData(Integer num, String str, String str2) {
        k.f(str, "nama");
        this.userId = num;
        this.nama = str;
        this.email = str2;
    }

    public final int describeContents() {
        return 0;
    }

    public final String getEmail() {
        return this.email;
    }

    public final String getNama() {
        return this.nama;
    }

    public final Integer getUserId() {
        return this.userId;
    }

    public final void setEmail(String str) {
        this.email = str;
    }

    public final void setNama(String str) {
        k.f(str, "<set-?>");
        this.nama = str;
    }

    public final void setUserId(Integer num) {
        this.userId = num;
    }

    public final void writeToParcel(Parcel parcel, int i6) {
        k.f(parcel, "dest");
        Integer num = this.userId;
        if (num == null) {
            parcel.writeInt(0);
        } else {
            c.o(parcel, 1, num);
        }
        parcel.writeString(this.nama);
        parcel.writeString(this.email);
    }
}
