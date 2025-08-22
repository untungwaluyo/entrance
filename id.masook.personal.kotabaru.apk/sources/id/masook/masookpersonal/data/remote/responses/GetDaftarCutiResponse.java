package id.masook.masookpersonal.data.remote.responses;

import T4.b;
import id.masook.masookpersonal.data.remote.models.cuti.DataDaftarCuti;
import kotlin.jvm.internal.e;
import kotlin.jvm.internal.k;

public final class GetDaftarCutiResponse {
    @b("code")
    private final Integer code;
    @b("data")
    private final DataDaftarCuti data;
    @b("message")
    private final String message;
    @b("status")
    private final Boolean status;

    public GetDaftarCutiResponse() {
        this((Integer) null, (DataDaftarCuti) null, (String) null, (Boolean) null, 15, (e) null);
    }

    public static /* synthetic */ GetDaftarCutiResponse copy$default(GetDaftarCutiResponse getDaftarCutiResponse, Integer num, DataDaftarCuti dataDaftarCuti, String str, Boolean bool, int i6, Object obj) {
        if ((i6 & 1) != 0) {
            num = getDaftarCutiResponse.code;
        }
        if ((i6 & 2) != 0) {
            dataDaftarCuti = getDaftarCutiResponse.data;
        }
        if ((i6 & 4) != 0) {
            str = getDaftarCutiResponse.message;
        }
        if ((i6 & 8) != 0) {
            bool = getDaftarCutiResponse.status;
        }
        return getDaftarCutiResponse.copy(num, dataDaftarCuti, str, bool);
    }

    public final Integer component1() {
        return this.code;
    }

    public final DataDaftarCuti component2() {
        return this.data;
    }

    public final String component3() {
        return this.message;
    }

    public final Boolean component4() {
        return this.status;
    }

    public final GetDaftarCutiResponse copy(Integer num, DataDaftarCuti dataDaftarCuti, String str, Boolean bool) {
        return new GetDaftarCutiResponse(num, dataDaftarCuti, str, bool);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof GetDaftarCutiResponse)) {
            return false;
        }
        GetDaftarCutiResponse getDaftarCutiResponse = (GetDaftarCutiResponse) obj;
        return k.a(this.code, getDaftarCutiResponse.code) && k.a(this.data, getDaftarCutiResponse.data) && k.a(this.message, getDaftarCutiResponse.message) && k.a(this.status, getDaftarCutiResponse.status);
    }

    public final Integer getCode() {
        return this.code;
    }

    public final DataDaftarCuti getData() {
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
        DataDaftarCuti dataDaftarCuti = this.data;
        int hashCode2 = (hashCode + (dataDaftarCuti == null ? 0 : dataDaftarCuti.hashCode())) * 31;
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
        DataDaftarCuti dataDaftarCuti = this.data;
        String str = this.message;
        Boolean bool = this.status;
        return "GetDaftarCutiResponse(code=" + num + ", data=" + dataDaftarCuti + ", message=" + str + ", status=" + bool + ")";
    }

    public GetDaftarCutiResponse(Integer num, DataDaftarCuti dataDaftarCuti, String str, Boolean bool) {
        this.code = num;
        this.data = dataDaftarCuti;
        this.message = str;
        this.status = bool;
    }

    /* JADX INFO: this call moved to the top of the method (can break code semantics) */
    public /* synthetic */ GetDaftarCutiResponse(Integer num, DataDaftarCuti dataDaftarCuti, String str, Boolean bool, int i6, e eVar) {
        this((i6 & 1) != 0 ? null : num, (i6 & 2) != 0 ? null : dataDaftarCuti, (i6 & 4) != 0 ? null : str, (i6 & 8) != 0 ? null : bool);
    }
}
