package id.masook.masookpersonal.data.remote.responses;

import T4.b;
import kotlin.jvm.internal.e;
import kotlin.jvm.internal.k;

public final class PostApprovResponse {
    @b("code")
    private final Integer code;
    @b("dataApprov")
    private final DataApprov dataApprov;
    @b("message")
    private final String message;
    @b("status")
    private final Boolean status;

    public PostApprovResponse() {
        this((Integer) null, (String) null, (DataApprov) null, (Boolean) null, 15, (e) null);
    }

    public static /* synthetic */ PostApprovResponse copy$default(PostApprovResponse postApprovResponse, Integer num, String str, DataApprov dataApprov2, Boolean bool, int i6, Object obj) {
        if ((i6 & 1) != 0) {
            num = postApprovResponse.code;
        }
        if ((i6 & 2) != 0) {
            str = postApprovResponse.message;
        }
        if ((i6 & 4) != 0) {
            dataApprov2 = postApprovResponse.dataApprov;
        }
        if ((i6 & 8) != 0) {
            bool = postApprovResponse.status;
        }
        return postApprovResponse.copy(num, str, dataApprov2, bool);
    }

    public final Integer component1() {
        return this.code;
    }

    public final String component2() {
        return this.message;
    }

    public final DataApprov component3() {
        return this.dataApprov;
    }

    public final Boolean component4() {
        return this.status;
    }

    public final PostApprovResponse copy(Integer num, String str, DataApprov dataApprov2, Boolean bool) {
        return new PostApprovResponse(num, str, dataApprov2, bool);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof PostApprovResponse)) {
            return false;
        }
        PostApprovResponse postApprovResponse = (PostApprovResponse) obj;
        return k.a(this.code, postApprovResponse.code) && k.a(this.message, postApprovResponse.message) && k.a(this.dataApprov, postApprovResponse.dataApprov) && k.a(this.status, postApprovResponse.status);
    }

    public final Integer getCode() {
        return this.code;
    }

    public final DataApprov getDataApprov() {
        return this.dataApprov;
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
        DataApprov dataApprov2 = this.dataApprov;
        int hashCode3 = (hashCode2 + (dataApprov2 == null ? 0 : dataApprov2.hashCode())) * 31;
        Boolean bool = this.status;
        if (bool != null) {
            i6 = bool.hashCode();
        }
        return hashCode3 + i6;
    }

    public String toString() {
        Integer num = this.code;
        String str = this.message;
        DataApprov dataApprov2 = this.dataApprov;
        Boolean bool = this.status;
        return "PostApprovResponse(code=" + num + ", message=" + str + ", dataApprov=" + dataApprov2 + ", status=" + bool + ")";
    }

    public PostApprovResponse(Integer num, String str, DataApprov dataApprov2, Boolean bool) {
        this.code = num;
        this.message = str;
        this.dataApprov = dataApprov2;
        this.status = bool;
    }

    /* JADX INFO: this call moved to the top of the method (can break code semantics) */
    public /* synthetic */ PostApprovResponse(Integer num, String str, DataApprov dataApprov2, Boolean bool, int i6, e eVar) {
        this((i6 & 1) != 0 ? null : num, (i6 & 2) != 0 ? null : str, (i6 & 4) != 0 ? null : dataApprov2, (i6 & 8) != 0 ? null : bool);
    }
}
