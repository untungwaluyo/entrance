package id.masook.masookpersonal.data.remote.responses;

import A1.c;
import T4.b;
import android.os.Parcel;
import android.os.Parcelable;
import kotlin.jvm.internal.k;

public final class AktivasiUserResponse implements Parcelable {
    public static final Parcelable.Creator<AktivasiUserResponse> CREATOR = new Creator();
    @b("code")
    private Integer code;
    @b("data")
    private DataAktivasiUser data;
    @b("message")
    private String message;
    @b("status")
    private Boolean status;

    public static final class Creator implements Parcelable.Creator<AktivasiUserResponse> {
        public final AktivasiUserResponse createFromParcel(Parcel parcel) {
            Boolean bool;
            k.f(parcel, "parcel");
            DataAktivasiUser dataAktivasiUser = null;
            Integer valueOf = parcel.readInt() == 0 ? null : Integer.valueOf(parcel.readInt());
            if (parcel.readInt() == 0) {
                bool = null;
            } else {
                bool = Boolean.valueOf(parcel.readInt() != 0);
            }
            String readString = parcel.readString();
            if (parcel.readInt() != 0) {
                dataAktivasiUser = DataAktivasiUser.CREATOR.createFromParcel(parcel);
            }
            return new AktivasiUserResponse(valueOf, bool, readString, dataAktivasiUser);
        }

        public final AktivasiUserResponse[] newArray(int i6) {
            return new AktivasiUserResponse[i6];
        }
    }

    public AktivasiUserResponse(Integer num, Boolean bool, String str, DataAktivasiUser dataAktivasiUser) {
        this.code = num;
        this.status = bool;
        this.message = str;
        this.data = dataAktivasiUser;
    }

    public static /* synthetic */ AktivasiUserResponse copy$default(AktivasiUserResponse aktivasiUserResponse, Integer num, Boolean bool, String str, DataAktivasiUser dataAktivasiUser, int i6, Object obj) {
        if ((i6 & 1) != 0) {
            num = aktivasiUserResponse.code;
        }
        if ((i6 & 2) != 0) {
            bool = aktivasiUserResponse.status;
        }
        if ((i6 & 4) != 0) {
            str = aktivasiUserResponse.message;
        }
        if ((i6 & 8) != 0) {
            dataAktivasiUser = aktivasiUserResponse.data;
        }
        return aktivasiUserResponse.copy(num, bool, str, dataAktivasiUser);
    }

    public final Integer component1() {
        return this.code;
    }

    public final Boolean component2() {
        return this.status;
    }

    public final String component3() {
        return this.message;
    }

    public final DataAktivasiUser component4() {
        return this.data;
    }

    public final AktivasiUserResponse copy(Integer num, Boolean bool, String str, DataAktivasiUser dataAktivasiUser) {
        return new AktivasiUserResponse(num, bool, str, dataAktivasiUser);
    }

    public final int describeContents() {
        return 0;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof AktivasiUserResponse)) {
            return false;
        }
        AktivasiUserResponse aktivasiUserResponse = (AktivasiUserResponse) obj;
        return k.a(this.code, aktivasiUserResponse.code) && k.a(this.status, aktivasiUserResponse.status) && k.a(this.message, aktivasiUserResponse.message) && k.a(this.data, aktivasiUserResponse.data);
    }

    public final Integer getCode() {
        return this.code;
    }

    public final DataAktivasiUser getData() {
        return this.data;
    }

    public final String getMessage() {
        return this.message;
    }

    public final Boolean getStatus() {
        return this.status;
    }

    public int hashCode() {
        Integer num = this.code;
        int i6 = 0;
        int hashCode = (num == null ? 0 : num.hashCode()) * 31;
        Boolean bool = this.status;
        int hashCode2 = (hashCode + (bool == null ? 0 : bool.hashCode())) * 31;
        String str = this.message;
        int hashCode3 = (hashCode2 + (str == null ? 0 : str.hashCode())) * 31;
        DataAktivasiUser dataAktivasiUser = this.data;
        if (dataAktivasiUser != null) {
            i6 = dataAktivasiUser.hashCode();
        }
        return hashCode3 + i6;
    }

    public final void setCode(Integer num) {
        this.code = num;
    }

    public final void setData(DataAktivasiUser dataAktivasiUser) {
        this.data = dataAktivasiUser;
    }

    public final void setMessage(String str) {
        this.message = str;
    }

    public final void setStatus(Boolean bool) {
        this.status = bool;
    }

    public String toString() {
        Integer num = this.code;
        Boolean bool = this.status;
        String str = this.message;
        DataAktivasiUser dataAktivasiUser = this.data;
        return "AktivasiUserResponse(code=" + num + ", status=" + bool + ", message=" + str + ", data=" + dataAktivasiUser + ")";
    }

    public final void writeToParcel(Parcel parcel, int i6) {
        k.f(parcel, "dest");
        Integer num = this.code;
        if (num == null) {
            parcel.writeInt(0);
        } else {
            c.o(parcel, 1, num);
        }
        Boolean bool = this.status;
        if (bool == null) {
            parcel.writeInt(0);
        } else {
            parcel.writeInt(1);
            parcel.writeInt(bool.booleanValue() ? 1 : 0);
        }
        parcel.writeString(this.message);
        DataAktivasiUser dataAktivasiUser = this.data;
        if (dataAktivasiUser == null) {
            parcel.writeInt(0);
            return;
        }
        parcel.writeInt(1);
        dataAktivasiUser.writeToParcel(parcel, i6);
    }
}
