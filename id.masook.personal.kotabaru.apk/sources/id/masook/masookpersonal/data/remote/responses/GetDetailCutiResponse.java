package id.masook.masookpersonal.data.remote.responses;

import T4.b;
import id.masook.masookpersonal.data.remote.models.cuti.DataDetailCuti;
import kotlin.jvm.internal.e;
import kotlin.jvm.internal.k;

public final class GetDetailCutiResponse {
    @b("code")
    private final Integer code;
    @b("data")
    private final DataDetailCuti data;
    @b("message")
    private final String message;
    @b("status")
    private final Boolean status;

    public GetDetailCutiResponse() {
        this((Integer) null, (DataDetailCuti) null, (String) null, (Boolean) null, 15, (e) null);
    }

    public static /* synthetic */ GetDetailCutiResponse copy$default(GetDetailCutiResponse getDetailCutiResponse, Integer num, DataDetailCuti dataDetailCuti, String str, Boolean bool, int i6, Object obj) {
        if ((i6 & 1) != 0) {
            num = getDetailCutiResponse.code;
        }
        if ((i6 & 2) != 0) {
            dataDetailCuti = getDetailCutiResponse.data;
        }
        if ((i6 & 4) != 0) {
            str = getDetailCutiResponse.message;
        }
        if ((i6 & 8) != 0) {
            bool = getDetailCutiResponse.status;
        }
        return getDetailCutiResponse.copy(num, dataDetailCuti, str, bool);
    }

    public final Integer component1() {
        return this.code;
    }

    public final DataDetailCuti component2() {
        return this.data;
    }

    public final String component3() {
        return this.message;
    }

    public final Boolean component4() {
        return this.status;
    }

    public final GetDetailCutiResponse copy(Integer num, DataDetailCuti dataDetailCuti, String str, Boolean bool) {
        return new GetDetailCutiResponse(num, dataDetailCuti, str, bool);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof GetDetailCutiResponse)) {
            return false;
        }
        GetDetailCutiResponse getDetailCutiResponse = (GetDetailCutiResponse) obj;
        return k.a(this.code, getDetailCutiResponse.code) && k.a(this.data, getDetailCutiResponse.data) && k.a(this.message, getDetailCutiResponse.message) && k.a(this.status, getDetailCutiResponse.status);
    }

    public final Integer getCode() {
        return this.code;
    }

    public final DataDetailCuti getData() {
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
        DataDetailCuti dataDetailCuti = this.data;
        int hashCode2 = (hashCode + (dataDetailCuti == null ? 0 : dataDetailCuti.hashCode())) * 31;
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
        DataDetailCuti dataDetailCuti = this.data;
        String str = this.message;
        Boolean bool = this.status;
        return "GetDetailCutiResponse(code=" + num + ", data=" + dataDetailCuti + ", message=" + str + ", status=" + bool + ")";
    }

    public GetDetailCutiResponse(Integer num, DataDetailCuti dataDetailCuti, String str, Boolean bool) {
        this.code = num;
        this.data = dataDetailCuti;
        this.message = str;
        this.status = bool;
    }

    /* JADX INFO: this call moved to the top of the method (can break code semantics) */
    public /* synthetic */ GetDetailCutiResponse(Integer num, DataDetailCuti dataDetailCuti, String str, Boolean bool, int i6, e eVar) {
        this((i6 & 1) != 0 ? null : num, (i6 & 2) != 0 ? null : dataDetailCuti, (i6 & 4) != 0 ? null : str, (i6 & 8) != 0 ? null : bool);
    }
}
