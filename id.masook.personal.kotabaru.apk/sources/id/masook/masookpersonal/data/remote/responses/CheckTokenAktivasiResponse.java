package id.masook.masookpersonal.data.remote.responses;

import A1.c;
import T4.b;
import android.os.Parcel;
import android.os.Parcelable;
import kotlin.jvm.internal.k;

public final class CheckTokenAktivasiResponse implements Parcelable {
    public static final Parcelable.Creator<CheckTokenAktivasiResponse> CREATOR = new Creator();
    @b("code")
    private Integer code;
    @b("data")
    private DataTokenAktivasi data;
    @b("message")
    private String message;
    @b("status")
    private Boolean status;

    public static final class Creator implements Parcelable.Creator<CheckTokenAktivasiResponse> {
        public final CheckTokenAktivasiResponse createFromParcel(Parcel parcel) {
            Boolean bool;
            k.f(parcel, "parcel");
            DataTokenAktivasi dataTokenAktivasi = null;
            Integer valueOf = parcel.readInt() == 0 ? null : Integer.valueOf(parcel.readInt());
            if (parcel.readInt() == 0) {
                bool = null;
            } else {
                bool = Boolean.valueOf(parcel.readInt() != 0);
            }
            String readString = parcel.readString();
            if (parcel.readInt() != 0) {
                dataTokenAktivasi = DataTokenAktivasi.CREATOR.createFromParcel(parcel);
            }
            return new CheckTokenAktivasiResponse(valueOf, bool, readString, dataTokenAktivasi);
        }

        public final CheckTokenAktivasiResponse[] newArray(int i6) {
            return new CheckTokenAktivasiResponse[i6];
        }
    }

    public CheckTokenAktivasiResponse(Integer num, Boolean bool, String str, DataTokenAktivasi dataTokenAktivasi) {
        this.code = num;
        this.status = bool;
        this.message = str;
        this.data = dataTokenAktivasi;
    }

    public static /* synthetic */ CheckTokenAktivasiResponse copy$default(CheckTokenAktivasiResponse checkTokenAktivasiResponse, Integer num, Boolean bool, String str, DataTokenAktivasi dataTokenAktivasi, int i6, Object obj) {
        if ((i6 & 1) != 0) {
            num = checkTokenAktivasiResponse.code;
        }
        if ((i6 & 2) != 0) {
            bool = checkTokenAktivasiResponse.status;
        }
        if ((i6 & 4) != 0) {
            str = checkTokenAktivasiResponse.message;
        }
        if ((i6 & 8) != 0) {
            dataTokenAktivasi = checkTokenAktivasiResponse.data;
        }
        return checkTokenAktivasiResponse.copy(num, bool, str, dataTokenAktivasi);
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

    public final DataTokenAktivasi component4() {
        return this.data;
    }

    public final CheckTokenAktivasiResponse copy(Integer num, Boolean bool, String str, DataTokenAktivasi dataTokenAktivasi) {
        return new CheckTokenAktivasiResponse(num, bool, str, dataTokenAktivasi);
    }

    public final int describeContents() {
        return 0;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof CheckTokenAktivasiResponse)) {
            return false;
        }
        CheckTokenAktivasiResponse checkTokenAktivasiResponse = (CheckTokenAktivasiResponse) obj;
        return k.a(this.code, checkTokenAktivasiResponse.code) && k.a(this.status, checkTokenAktivasiResponse.status) && k.a(this.message, checkTokenAktivasiResponse.message) && k.a(this.data, checkTokenAktivasiResponse.data);
    }

    public final Integer getCode() {
        return this.code;
    }

    public final DataTokenAktivasi getData() {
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
        DataTokenAktivasi dataTokenAktivasi = this.data;
        if (dataTokenAktivasi != null) {
            i6 = dataTokenAktivasi.hashCode();
        }
        return hashCode3 + i6;
    }

    public final void setCode(Integer num) {
        this.code = num;
    }

    public final void setData(DataTokenAktivasi dataTokenAktivasi) {
        this.data = dataTokenAktivasi;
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
        DataTokenAktivasi dataTokenAktivasi = this.data;
        return "CheckTokenAktivasiResponse(code=" + num + ", status=" + bool + ", message=" + str + ", data=" + dataTokenAktivasi + ")";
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
        DataTokenAktivasi dataTokenAktivasi = this.data;
        if (dataTokenAktivasi == null) {
            parcel.writeInt(0);
            return;
        }
        parcel.writeInt(1);
        dataTokenAktivasi.writeToParcel(parcel, i6);
    }
}
