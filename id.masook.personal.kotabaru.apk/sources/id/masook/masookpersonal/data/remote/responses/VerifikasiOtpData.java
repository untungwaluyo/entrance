package id.masook.masookpersonal.data.remote.responses;

import A1.c;
import T4.b;
import android.os.Parcel;
import android.os.Parcelable;
import kotlin.jvm.internal.k;

public final class VerifikasiOtpData implements Parcelable {
    public static final Parcelable.Creator<VerifikasiOtpData> CREATOR = new Creator();
    @b("email")
    private String email;
    @b("nama")
    private String nama;
    @b("otp")
    private String otp;
    @b("user_id")
    private Integer userId;

    public static final class Creator implements Parcelable.Creator<VerifikasiOtpData> {
        public final VerifikasiOtpData createFromParcel(Parcel parcel) {
            k.f(parcel, "parcel");
            return new VerifikasiOtpData(parcel.readInt() == 0 ? null : Integer.valueOf(parcel.readInt()), parcel.readString(), parcel.readString(), parcel.readString());
        }

        public final VerifikasiOtpData[] newArray(int i6) {
            return new VerifikasiOtpData[i6];
        }
    }

    public VerifikasiOtpData(Integer num, String str, String str2, String str3) {
        k.f(str, "nama");
        k.f(str3, "otp");
        this.userId = num;
        this.nama = str;
        this.email = str2;
        this.otp = str3;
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

    public final String getOtp() {
        return this.otp;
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

    public final void setOtp(String str) {
        k.f(str, "<set-?>");
        this.otp = str;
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
        parcel.writeString(this.otp);
    }
}
