package id.masook.masookpersonal.data.remote.responses;

import T4.b;
import java.util.ArrayList;
import kotlin.jvm.internal.e;
import kotlin.jvm.internal.k;

public final class RiwayatPresensiByDateResponse {
    @b("code")
    private final Integer code;
    @b("data")
    private final ArrayList<DataItemRiwayatPresensiByDate> data;
    @b("message")
    private final String message;
    @b("status")
    private final Boolean status;

    public RiwayatPresensiByDateResponse() {
        this((Integer) null, (ArrayList) null, (String) null, (Boolean) null, 15, (e) null);
    }

    public static /* synthetic */ RiwayatPresensiByDateResponse copy$default(RiwayatPresensiByDateResponse riwayatPresensiByDateResponse, Integer num, ArrayList<DataItemRiwayatPresensiByDate> arrayList, String str, Boolean bool, int i6, Object obj) {
        if ((i6 & 1) != 0) {
            num = riwayatPresensiByDateResponse.code;
        }
        if ((i6 & 2) != 0) {
            arrayList = riwayatPresensiByDateResponse.data;
        }
        if ((i6 & 4) != 0) {
            str = riwayatPresensiByDateResponse.message;
        }
        if ((i6 & 8) != 0) {
            bool = riwayatPresensiByDateResponse.status;
        }
        return riwayatPresensiByDateResponse.copy(num, arrayList, str, bool);
    }

    public final Integer component1() {
        return this.code;
    }

    public final ArrayList<DataItemRiwayatPresensiByDate> component2() {
        return this.data;
    }

    public final String component3() {
        return this.message;
    }

    public final Boolean component4() {
        return this.status;
    }

    public final RiwayatPresensiByDateResponse copy(Integer num, ArrayList<DataItemRiwayatPresensiByDate> arrayList, String str, Boolean bool) {
        return new RiwayatPresensiByDateResponse(num, arrayList, str, bool);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof RiwayatPresensiByDateResponse)) {
            return false;
        }
        RiwayatPresensiByDateResponse riwayatPresensiByDateResponse = (RiwayatPresensiByDateResponse) obj;
        return k.a(this.code, riwayatPresensiByDateResponse.code) && k.a(this.data, riwayatPresensiByDateResponse.data) && k.a(this.message, riwayatPresensiByDateResponse.message) && k.a(this.status, riwayatPresensiByDateResponse.status);
    }

    public final Integer getCode() {
        return this.code;
    }

    public final ArrayList<DataItemRiwayatPresensiByDate> getData() {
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
        ArrayList<DataItemRiwayatPresensiByDate> arrayList = this.data;
        int hashCode2 = (hashCode + (arrayList == null ? 0 : arrayList.hashCode())) * 31;
        String str = this.message;
        int hashCode3 = (hashCode2 + (str == null ? 0 : str.hashCode())) * 31;
        Boolean bool = this.status;
        if (bool != null) {
            i6 = bool.hashCode();
        }
        return hashCode3 + i6;
    }

    public String toString() {
        Integer num = this.code;
        ArrayList<DataItemRiwayatPresensiByDate> arrayList = this.data;
        String str = this.message;
        Boolean bool = this.status;
        return "RiwayatPresensiByDateResponse(code=" + num + ", data=" + arrayList + ", message=" + str + ", status=" + bool + ")";
    }

    public RiwayatPresensiByDateResponse(Integer num, ArrayList<DataItemRiwayatPresensiByDate> arrayList, String str, Boolean bool) {
        this.code = num;
        this.data = arrayList;
        this.message = str;
        this.status = bool;
    }

    /* JADX INFO: this call moved to the top of the method (can break code semantics) */
    public /* synthetic */ RiwayatPresensiByDateResponse(Integer num, ArrayList arrayList, String str, Boolean bool, int i6, e eVar) {
        this((i6 & 1) != 0 ? null : num, (i6 & 2) != 0 ? null : arrayList, (i6 & 4) != 0 ? null : str, (i6 & 8) != 0 ? null : bool);
    }
}
