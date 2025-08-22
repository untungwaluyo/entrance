package id.masook.masookpersonal.data.remote.responses;

import A1.c;
import T4.b;
import android.os.Parcel;
import android.os.Parcelable;
import kotlin.jvm.internal.k;

public final class GetVerifikasiOtpResponse implements Parcelable {
    public static final Parcelable.Creator<GetVerifikasiOtpResponse> CREATOR = new Creator();
    @b("code")
    private Integer code;
    @b("data")
    private VerifikasiOtpData data;
    @b("message")
    private String message;
    @b("status")
    private boolean status;

    public static final class Creator implements Parcelable.Creator<GetVerifikasiOtpResponse> {
        public final GetVerifikasiOtpResponse createFromParcel(Parcel parcel) {
            k.f(parcel, "parcel");
            return new GetVerifikasiOtpResponse(parcel.readInt() == 0 ? null : Integer.valueOf(parcel.readInt()), parcel.readInt() != 0, parcel.readString(), VerifikasiOtpData.CREATOR.createFromParcel(parcel));
        }

        public final GetVerifikasiOtpResponse[] newArray(int i6) {
            return new GetVerifikasiOtpResponse[i6];
        }
    }

    public GetVerifikasiOtpResponse(Integer num, boolean z9, String str, VerifikasiOtpData verifikasiOtpData) {
        k.f(verifikasiOtpData, "data");
        this.code = num;
        this.status = z9;
        this.message = str;
        this.data = verifikasiOtpData;
    }

    public final int describeContents() {
        return 0;
    }

    public final Integer getCode() {
        return this.code;
    }

    public final VerifikasiOtpData getData() {
        return this.data;
    }

    public final String getMessage() {
        return this.message;
    }

    public final boolean getStatus() {
        return this.status;
    }

    public final void setCode(Integer num) {
        this.code = num;
    }

    public final void setData(VerifikasiOtpData verifikasiOtpData) {
        k.f(verifikasiOtpData, "<set-?>");
        this.data = verifikasiOtpData;
    }

    public final void setMessage(String str) {
        this.message = str;
    }

    public final void setStatus(boolean z9) {
        this.status = z9;
    }

    public final void writeToParcel(Parcel parcel, int i6) {
        k.f(parcel, "dest");
        Integer num = this.code;
        if (num == null) {
            parcel.writeInt(0);
        } else {
            c.o(parcel, 1, num);
        }
        parcel.writeInt(this.status ? 1 : 0);
        parcel.writeString(this.message);
        this.data.writeToParcel(parcel, i6);
    }
}
