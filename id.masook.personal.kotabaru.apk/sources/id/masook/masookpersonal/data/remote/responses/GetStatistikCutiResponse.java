package id.masook.masookpersonal.data.remote.responses;

import T4.b;
import kotlin.jvm.internal.e;
import kotlin.jvm.internal.k;

public final class GetStatistikCutiResponse {
    @b("code")
    private final Integer code;
    @b("data")
    private final DataStatistikCuti data;
    @b("message")
    private final String message;
    @b("status")
    private final Boolean status;

    public GetStatistikCutiResponse() {
        this((Integer) null, (DataStatistikCuti) null, (String) null, (Boolean) null, 15, (e) null);
    }

    public static /* synthetic */ GetStatistikCutiResponse copy$default(GetStatistikCutiResponse getStatistikCutiResponse, Integer num, DataStatistikCuti dataStatistikCuti, String str, Boolean bool, int i6, Object obj) {
        if ((i6 & 1) != 0) {
            num = getStatistikCutiResponse.code;
        }
        if ((i6 & 2) != 0) {
            dataStatistikCuti = getStatistikCutiResponse.data;
        }
        if ((i6 & 4) != 0) {
            str = getStatistikCutiResponse.message;
        }
        if ((i6 & 8) != 0) {
            bool = getStatistikCutiResponse.status;
        }
        return getStatistikCutiResponse.copy(num, dataStatistikCuti, str, bool);
    }

    public final Integer component1() {
        return this.code;
    }

    public final DataStatistikCuti component2() {
        return this.data;
    }

    public final String component3() {
        return this.message;
    }

    public final Boolean component4() {
        return this.status;
    }

    public final GetStatistikCutiResponse copy(Integer num, DataStatistikCuti dataStatistikCuti, String str, Boolean bool) {
        return new GetStatistikCutiResponse(num, dataStatistikCuti, str, bool);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof GetStatistikCutiResponse)) {
            return false;
        }
        GetStatistikCutiResponse getStatistikCutiResponse = (GetStatistikCutiResponse) obj;
        return k.a(this.code, getStatistikCutiResponse.code) && k.a(this.data, getStatistikCutiResponse.data) && k.a(this.message, getStatistikCutiResponse.message) && k.a(this.status, getStatistikCutiResponse.status);
    }

    public final Integer getCode() {
        return this.code;
    }

    public final DataStatistikCuti getData() {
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
        DataStatistikCuti dataStatistikCuti = this.data;
        int hashCode2 = (hashCode + (dataStatistikCuti == null ? 0 : dataStatistikCuti.hashCode())) * 31;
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
        DataStatistikCuti dataStatistikCuti = this.data;
        String str = this.message;
        Boolean bool = this.status;
        return "GetStatistikCutiResponse(code=" + num + ", data=" + dataStatistikCuti + ", message=" + str + ", status=" + bool + ")";
    }

    public GetStatistikCutiResponse(Integer num, DataStatistikCuti dataStatistikCuti, String str, Boolean bool) {
        this.code = num;
        this.data = dataStatistikCuti;
        this.message = str;
        this.status = bool;
    }

    /* JADX INFO: this call moved to the top of the method (can break code semantics) */
    public /* synthetic */ GetStatistikCutiResponse(Integer num, DataStatistikCuti dataStatistikCuti, String str, Boolean bool, int i6, e eVar) {
        this((i6 & 1) != 0 ? null : num, (i6 & 2) != 0 ? null : dataStatistikCuti, (i6 & 4) != 0 ? null : str, (i6 & 8) != 0 ? null : bool);
    }
}
