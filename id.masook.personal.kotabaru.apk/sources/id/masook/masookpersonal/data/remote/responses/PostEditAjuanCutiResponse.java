package id.masook.masookpersonal.data.remote.responses;

import T4.b;
import kotlin.jvm.internal.e;
import kotlin.jvm.internal.k;

public final class PostEditAjuanCutiResponse {
    @b("code")
    private final Integer code;
    @b("data")
    private final DataEditAjuan data;
    @b("message")
    private final String message;
    @b("status")
    private final Boolean status;

    public PostEditAjuanCutiResponse() {
        this((Integer) null, (DataEditAjuan) null, (String) null, (Boolean) null, 15, (e) null);
    }

    public static /* synthetic */ PostEditAjuanCutiResponse copy$default(PostEditAjuanCutiResponse postEditAjuanCutiResponse, Integer num, DataEditAjuan dataEditAjuan, String str, Boolean bool, int i6, Object obj) {
        if ((i6 & 1) != 0) {
            num = postEditAjuanCutiResponse.code;
        }
        if ((i6 & 2) != 0) {
            dataEditAjuan = postEditAjuanCutiResponse.data;
        }
        if ((i6 & 4) != 0) {
            str = postEditAjuanCutiResponse.message;
        }
        if ((i6 & 8) != 0) {
            bool = postEditAjuanCutiResponse.status;
        }
        return postEditAjuanCutiResponse.copy(num, dataEditAjuan, str, bool);
    }

    public final Integer component1() {
        return this.code;
    }

    public final DataEditAjuan component2() {
        return this.data;
    }

    public final String component3() {
        return this.message;
    }

    public final Boolean component4() {
        return this.status;
    }

    public final PostEditAjuanCutiResponse copy(Integer num, DataEditAjuan dataEditAjuan, String str, Boolean bool) {
        return new PostEditAjuanCutiResponse(num, dataEditAjuan, str, bool);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof PostEditAjuanCutiResponse)) {
            return false;
        }
        PostEditAjuanCutiResponse postEditAjuanCutiResponse = (PostEditAjuanCutiResponse) obj;
        return k.a(this.code, postEditAjuanCutiResponse.code) && k.a(this.data, postEditAjuanCutiResponse.data) && k.a(this.message, postEditAjuanCutiResponse.message) && k.a(this.status, postEditAjuanCutiResponse.status);
    }

    public final Integer getCode() {
        return this.code;
    }

    public final DataEditAjuan getData() {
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
        DataEditAjuan dataEditAjuan = this.data;
        int hashCode2 = (hashCode + (dataEditAjuan == null ? 0 : dataEditAjuan.hashCode())) * 31;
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
        DataEditAjuan dataEditAjuan = this.data;
        String str = this.message;
        Boolean bool = this.status;
        return "PostEditAjuanCutiResponse(code=" + num + ", data=" + dataEditAjuan + ", message=" + str + ", status=" + bool + ")";
    }

    public PostEditAjuanCutiResponse(Integer num, DataEditAjuan dataEditAjuan, String str, Boolean bool) {
        this.code = num;
        this.data = dataEditAjuan;
        this.message = str;
        this.status = bool;
    }

    /* JADX INFO: this call moved to the top of the method (can break code semantics) */
    public /* synthetic */ PostEditAjuanCutiResponse(Integer num, DataEditAjuan dataEditAjuan, String str, Boolean bool, int i6, e eVar) {
        this((i6 & 1) != 0 ? null : num, (i6 & 2) != 0 ? null : dataEditAjuan, (i6 & 4) != 0 ? null : str, (i6 & 8) != 0 ? null : bool);
    }
}
