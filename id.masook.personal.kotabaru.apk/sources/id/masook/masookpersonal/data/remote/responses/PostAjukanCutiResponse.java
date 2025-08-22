package id.masook.masookpersonal.data.remote.responses;

import T4.b;
import id.masook.masookpersonal.data.remote.models.cuti.DataPostAjukanCuti;
import kotlin.jvm.internal.e;
import kotlin.jvm.internal.k;

public final class PostAjukanCutiResponse {
    @b("code")
    private final Integer code;
    @b("data")
    private final DataPostAjukanCuti data;
    @b("message")
    private final String message;
    @b("status")
    private final Boolean status;

    public PostAjukanCutiResponse() {
        this((Integer) null, (String) null, (Boolean) null, (DataPostAjukanCuti) null, 15, (e) null);
    }

    public static /* synthetic */ PostAjukanCutiResponse copy$default(PostAjukanCutiResponse postAjukanCutiResponse, Integer num, String str, Boolean bool, DataPostAjukanCuti dataPostAjukanCuti, int i6, Object obj) {
        if ((i6 & 1) != 0) {
            num = postAjukanCutiResponse.code;
        }
        if ((i6 & 2) != 0) {
            str = postAjukanCutiResponse.message;
        }
        if ((i6 & 4) != 0) {
            bool = postAjukanCutiResponse.status;
        }
        if ((i6 & 8) != 0) {
            dataPostAjukanCuti = postAjukanCutiResponse.data;
        }
        return postAjukanCutiResponse.copy(num, str, bool, dataPostAjukanCuti);
    }

    public final Integer component1() {
        return this.code;
    }

    public final String component2() {
        return this.message;
    }

    public final Boolean component3() {
        return this.status;
    }

    public final DataPostAjukanCuti component4() {
        return this.data;
    }

    public final PostAjukanCutiResponse copy(Integer num, String str, Boolean bool, DataPostAjukanCuti dataPostAjukanCuti) {
        return new PostAjukanCutiResponse(num, str, bool, dataPostAjukanCuti);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof PostAjukanCutiResponse)) {
            return false;
        }
        PostAjukanCutiResponse postAjukanCutiResponse = (PostAjukanCutiResponse) obj;
        return k.a(this.code, postAjukanCutiResponse.code) && k.a(this.message, postAjukanCutiResponse.message) && k.a(this.status, postAjukanCutiResponse.status) && k.a(this.data, postAjukanCutiResponse.data);
    }

    public final Integer getCode() {
        return this.code;
    }

    public final DataPostAjukanCuti getData() {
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
        String str = this.message;
        int hashCode2 = (hashCode + (str == null ? 0 : str.hashCode())) * 31;
        Boolean bool = this.status;
        int hashCode3 = (hashCode2 + (bool == null ? 0 : bool.hashCode())) * 31;
        DataPostAjukanCuti dataPostAjukanCuti = this.data;
        if (dataPostAjukanCuti != null) {
            i6 = dataPostAjukanCuti.hashCode();
        }
        return hashCode3 + i6;
    }

    public String toString() {
        Integer num = this.code;
        String str = this.message;
        Boolean bool = this.status;
        DataPostAjukanCuti dataPostAjukanCuti = this.data;
        return "PostAjukanCutiResponse(code=" + num + ", message=" + str + ", status=" + bool + ", data=" + dataPostAjukanCuti + ")";
    }

    public PostAjukanCutiResponse(Integer num, String str, Boolean bool, DataPostAjukanCuti dataPostAjukanCuti) {
        this.code = num;
        this.message = str;
        this.status = bool;
        this.data = dataPostAjukanCuti;
    }

    /* JADX INFO: this call moved to the top of the method (can break code semantics) */
    public /* synthetic */ PostAjukanCutiResponse(Integer num, String str, Boolean bool, DataPostAjukanCuti dataPostAjukanCuti, int i6, e eVar) {
        this((i6 & 1) != 0 ? null : num, (i6 & 2) != 0 ? null : str, (i6 & 4) != 0 ? null : bool, (i6 & 8) != 0 ? null : dataPostAjukanCuti);
    }
}
