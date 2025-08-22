package id.masook.masookpersonal.data.remote.responses;

import A1.c;
import T4.b;
import android.os.Parcel;
import android.os.Parcelable;
import kotlin.jvm.internal.k;

public final class DataAktivasiUser implements Parcelable {
    public static final Parcelable.Creator<DataAktivasiUser> CREATOR = new Creator();
    @b("email")
    private String email;
    @b("nama")
    private String nama;
    @b("user_id")
    private Integer userId;

    public static final class Creator implements Parcelable.Creator<DataAktivasiUser> {
        public final DataAktivasiUser createFromParcel(Parcel parcel) {
            k.f(parcel, "parcel");
            return new DataAktivasiUser(parcel.readInt() == 0 ? null : Integer.valueOf(parcel.readInt()), parcel.readString(), parcel.readString());
        }

        public final DataAktivasiUser[] newArray(int i6) {
            return new DataAktivasiUser[i6];
        }
    }

    public DataAktivasiUser(Integer num, String str, String str2) {
        this.userId = num;
        this.nama = str;
        this.email = str2;
    }

    public static /* synthetic */ DataAktivasiUser copy$default(DataAktivasiUser dataAktivasiUser, Integer num, String str, String str2, int i6, Object obj) {
        if ((i6 & 1) != 0) {
            num = dataAktivasiUser.userId;
        }
        if ((i6 & 2) != 0) {
            str = dataAktivasiUser.nama;
        }
        if ((i6 & 4) != 0) {
            str2 = dataAktivasiUser.email;
        }
        return dataAktivasiUser.copy(num, str, str2);
    }

    public final Integer component1() {
        return this.userId;
    }

    public final String component2() {
        return this.nama;
    }

    public final String component3() {
        return this.email;
    }

    public final DataAktivasiUser copy(Integer num, String str, String str2) {
        return new DataAktivasiUser(num, str, str2);
    }

    public final int describeContents() {
        return 0;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof DataAktivasiUser)) {
            return false;
        }
        DataAktivasiUser dataAktivasiUser = (DataAktivasiUser) obj;
        return k.a(this.userId, dataAktivasiUser.userId) && k.a(this.nama, dataAktivasiUser.nama) && k.a(this.email, dataAktivasiUser.email);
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

    public int hashCode() {
        Integer num = this.userId;
        int i6 = 0;
        int hashCode = (num == null ? 0 : num.hashCode()) * 31;
        String str = this.nama;
        int hashCode2 = (hashCode + (str == null ? 0 : str.hashCode())) * 31;
        String str2 = this.email;
        if (str2 != null) {
            i6 = str2.hashCode();
        }
        return hashCode2 + i6;
    }

    public final void setEmail(String str) {
        this.email = str;
    }

    public final void setNama(String str) {
        this.nama = str;
    }

    public final void setUserId(Integer num) {
        this.userId = num;
    }

    public String toString() {
        Integer num = this.userId;
        String str = this.nama;
        String str2 = this.email;
        StringBuilder sb = new StringBuilder("DataAktivasiUser(userId=");
        sb.append(num);
        sb.append(", nama=");
        sb.append(str);
        sb.append(", email=");
        return c.n(sb, str2, ")");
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
