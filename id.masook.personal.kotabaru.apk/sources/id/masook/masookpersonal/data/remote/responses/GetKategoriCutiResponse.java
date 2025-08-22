package id.masook.masookpersonal.data.remote.responses;

import T4.b;
import id.masook.masookpersonal.data.remote.models.cuti.DataKategori;
import java.util.ArrayList;
import kotlin.jvm.internal.e;
import kotlin.jvm.internal.k;

public final class GetKategoriCutiResponse {
    @b("code")
    private final Integer code;
    @b("data")
    private final ArrayList<DataKategori> data;
    @b("message")
    private final String message;
    @b("status")
    private final Boolean status;

    public GetKategoriCutiResponse() {
        this((Integer) null, (ArrayList) null, (String) null, (Boolean) null, 15, (e) null);
    }

    public static /* synthetic */ GetKategoriCutiResponse copy$default(GetKategoriCutiResponse getKategoriCutiResponse, Integer num, ArrayList<DataKategori> arrayList, String str, Boolean bool, int i6, Object obj) {
        if ((i6 & 1) != 0) {
            num = getKategoriCutiResponse.code;
        }
        if ((i6 & 2) != 0) {
            arrayList = getKategoriCutiResponse.data;
        }
        if ((i6 & 4) != 0) {
            str = getKategoriCutiResponse.message;
        }
        if ((i6 & 8) != 0) {
            bool = getKategoriCutiResponse.status;
        }
        return getKategoriCutiResponse.copy(num, arrayList, str, bool);
    }

    public final Integer component1() {
        return this.code;
    }

    public final ArrayList<DataKategori> component2() {
        return this.data;
    }

    public final String component3() {
        return this.message;
    }

    public final Boolean component4() {
        return this.status;
    }

    public final GetKategoriCutiResponse copy(Integer num, ArrayList<DataKategori> arrayList, String str, Boolean bool) {
        return new GetKategoriCutiResponse(num, arrayList, str, bool);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof GetKategoriCutiResponse)) {
            return false;
        }
        GetKategoriCutiResponse getKategoriCutiResponse = (GetKategoriCutiResponse) obj;
        return k.a(this.code, getKategoriCutiResponse.code) && k.a(this.data, getKategoriCutiResponse.data) && k.a(this.message, getKategoriCutiResponse.message) && k.a(this.status, getKategoriCutiResponse.status);
    }

    public final Integer getCode() {
        return this.code;
    }

    public final ArrayList<DataKategori> getData() {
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
        ArrayList<DataKategori> arrayList = this.data;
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
        ArrayList<DataKategori> arrayList = this.data;
        String str = this.message;
        Boolean bool = this.status;
        return "GetKategoriCutiResponse(code=" + num + ", data=" + arrayList + ", message=" + str + ", status=" + bool + ")";
    }

    public GetKategoriCutiResponse(Integer num, ArrayList<DataKategori> arrayList, String str, Boolean bool) {
        this.code = num;
        this.data = arrayList;
        this.message = str;
        this.status = bool;
    }

    /* JADX INFO: this call moved to the top of the method (can break code semantics) */
    public /* synthetic */ GetKategoriCutiResponse(Integer num, ArrayList arrayList, String str, Boolean bool, int i6, e eVar) {
        this((i6 & 1) != 0 ? null : num, (i6 & 2) != 0 ? null : arrayList, (i6 & 4) != 0 ? null : str, (i6 & 8) != 0 ? null : bool);
    }
}
