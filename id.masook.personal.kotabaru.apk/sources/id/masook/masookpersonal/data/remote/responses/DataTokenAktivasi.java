package id.masook.masookpersonal.data.remote.responses;

import A1.c;
import T4.b;
import android.os.Parcel;
import android.os.Parcelable;
import kotlin.jvm.internal.k;

public final class DataTokenAktivasi implements Parcelable {
    public static final Parcelable.Creator<DataTokenAktivasi> CREATOR = new Creator();
    @b("email")
    private String email;
    @b("is_aktivasi")
    private Integer isAktivasi;
    @b("organisasi_id")
    private Integer organisasiId;
    @b("token")
    private String token;
    @b("user_aktivasi_id")
    private Integer userAktivasiId;
    @b("user_id")
    private Integer userId;

    public static final class Creator implements Parcelable.Creator<DataTokenAktivasi> {
        public final DataTokenAktivasi createFromParcel(Parcel parcel) {
            k.f(parcel, "parcel");
            return new DataTokenAktivasi(parcel.readInt() == 0 ? null : Integer.valueOf(parcel.readInt()), parcel.readString(), parcel.readString(), parcel.readInt() == 0 ? null : Integer.valueOf(parcel.readInt()), parcel.readInt() == 0 ? null : Integer.valueOf(parcel.readInt()), parcel.readInt() == 0 ? null : Integer.valueOf(parcel.readInt()));
        }

        public final DataTokenAktivasi[] newArray(int i6) {
            return new DataTokenAktivasi[i6];
        }
    }

    public DataTokenAktivasi(Integer num, String str, String str2, Integer num2, Integer num3, Integer num4) {
        this.userAktivasiId = num;
        this.email = str;
        this.token = str2;
        this.isAktivasi = num2;
        this.userId = num3;
        this.organisasiId = num4;
    }

    public static /* synthetic */ DataTokenAktivasi copy$default(DataTokenAktivasi dataTokenAktivasi, Integer num, String str, String str2, Integer num2, Integer num3, Integer num4, int i6, Object obj) {
        if ((i6 & 1) != 0) {
            num = dataTokenAktivasi.userAktivasiId;
        }
        if ((i6 & 2) != 0) {
            str = dataTokenAktivasi.email;
        }
        String str3 = str;
        if ((i6 & 4) != 0) {
            str2 = dataTokenAktivasi.token;
        }
        String str4 = str2;
        if ((i6 & 8) != 0) {
            num2 = dataTokenAktivasi.isAktivasi;
        }
        Integer num5 = num2;
        if ((i6 & 16) != 0) {
            num3 = dataTokenAktivasi.userId;
        }
        Integer num6 = num3;
        if ((i6 & 32) != 0) {
            num4 = dataTokenAktivasi.organisasiId;
        }
        return dataTokenAktivasi.copy(num, str3, str4, num5, num6, num4);
    }

    public final Integer component1() {
        return this.userAktivasiId;
    }

    public final String component2() {
        return this.email;
    }

    public final String component3() {
        return this.token;
    }

    public final Integer component4() {
        return this.isAktivasi;
    }

    public final Integer component5() {
        return this.userId;
    }

    public final Integer component6() {
        return this.organisasiId;
    }

    public final DataTokenAktivasi copy(Integer num, String str, String str2, Integer num2, Integer num3, Integer num4) {
        return new DataTokenAktivasi(num, str, str2, num2, num3, num4);
    }

    public final int describeContents() {
        return 0;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof DataTokenAktivasi)) {
            return false;
        }
        DataTokenAktivasi dataTokenAktivasi = (DataTokenAktivasi) obj;
        return k.a(this.userAktivasiId, dataTokenAktivasi.userAktivasiId) && k.a(this.email, dataTokenAktivasi.email) && k.a(this.token, dataTokenAktivasi.token) && k.a(this.isAktivasi, dataTokenAktivasi.isAktivasi) && k.a(this.userId, dataTokenAktivasi.userId) && k.a(this.organisasiId, dataTokenAktivasi.organisasiId);
    }

    public final String getEmail() {
        return this.email;
    }

    public final Integer getOrganisasiId() {
        return this.organisasiId;
    }

    public final String getToken() {
        return this.token;
    }

    public final Integer getUserAktivasiId() {
        return this.userAktivasiId;
    }

    public final Integer getUserId() {
        return this.userId;
    }

    public int hashCode() {
        Integer num = this.userAktivasiId;
        int i6 = 0;
        int hashCode = (num == null ? 0 : num.hashCode()) * 31;
        String str = this.email;
        int hashCode2 = (hashCode + (str == null ? 0 : str.hashCode())) * 31;
        String str2 = this.token;
        int hashCode3 = (hashCode2 + (str2 == null ? 0 : str2.hashCode())) * 31;
        Integer num2 = this.isAktivasi;
        int hashCode4 = (hashCode3 + (num2 == null ? 0 : num2.hashCode())) * 31;
        Integer num3 = this.userId;
        int hashCode5 = (hashCode4 + (num3 == null ? 0 : num3.hashCode())) * 31;
        Integer num4 = this.organisasiId;
        if (num4 != null) {
            i6 = num4.hashCode();
        }
        return hashCode5 + i6;
    }

    public final Integer isAktivasi() {
        return this.isAktivasi;
    }

    public final void setAktivasi(Integer num) {
        this.isAktivasi = num;
    }

    public final void setEmail(String str) {
        this.email = str;
    }

    public final void setOrganisasiId(Integer num) {
        this.organisasiId = num;
    }

    public final void setToken(String str) {
        this.token = str;
    }

    public final void setUserAktivasiId(Integer num) {
        this.userAktivasiId = num;
    }

    public final void setUserId(Integer num) {
        this.userId = num;
    }

    public String toString() {
        Integer num = this.userAktivasiId;
        String str = this.email;
        String str2 = this.token;
        Integer num2 = this.isAktivasi;
        Integer num3 = this.userId;
        Integer num4 = this.organisasiId;
        return "DataTokenAktivasi(userAktivasiId=" + num + ", email=" + str + ", token=" + str2 + ", isAktivasi=" + num2 + ", userId=" + num3 + ", organisasiId=" + num4 + ")";
    }

    public final void writeToParcel(Parcel parcel, int i6) {
        k.f(parcel, "dest");
        Integer num = this.userAktivasiId;
        if (num == null) {
            parcel.writeInt(0);
        } else {
            c.o(parcel, 1, num);
        }
        parcel.writeString(this.email);
        parcel.writeString(this.token);
        Integer num2 = this.isAktivasi;
        if (num2 == null) {
            parcel.writeInt(0);
        } else {
            c.o(parcel, 1, num2);
        }
        Integer num3 = this.userId;
        if (num3 == null) {
            parcel.writeInt(0);
        } else {
            c.o(parcel, 1, num3);
        }
        Integer num4 = this.organisasiId;
        if (num4 == null) {
            parcel.writeInt(0);
        } else {
            c.o(parcel, 1, num4);
        }
    }
}
