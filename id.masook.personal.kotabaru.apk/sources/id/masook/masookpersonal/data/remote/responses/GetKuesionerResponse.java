package id.masook.masookpersonal.data.remote.responses;

import T4.b;
import id.masook.masookpersonal.data.remote.models.KuesionersItem;
import kotlin.jvm.internal.e;
import kotlin.jvm.internal.k;

public final class GetKuesionerResponse {
    @b("code")
    private final Integer code;
    @b("data")
    private final KuesionersItem data;
    @b("message")
    private final String message;
    @b("status")
    private final Boolean status;

    public GetKuesionerResponse() {
        this((Integer) null, (KuesionersItem) null, (String) null, (Boolean) null, 15, (e) null);
    }

    public static /* synthetic */ GetKuesionerResponse copy$default(GetKuesionerResponse getKuesionerResponse, Integer num, KuesionersItem kuesionersItem, String str, Boolean bool, int i6, Object obj) {
        if ((i6 & 1) != 0) {
            num = getKuesionerResponse.code;
        }
        if ((i6 & 2) != 0) {
            kuesionersItem = getKuesionerResponse.data;
        }
        if ((i6 & 4) != 0) {
            str = getKuesionerResponse.message;
        }
        if ((i6 & 8) != 0) {
            bool = getKuesionerResponse.status;
        }
        return getKuesionerResponse.copy(num, kuesionersItem, str, bool);
    }

    public final Integer component1() {
        return this.code;
    }

    public final KuesionersItem component2() {
        return this.data;
    }

    public final String component3() {
        return this.message;
    }

    public final Boolean component4() {
        return this.status;
    }

    public final GetKuesionerResponse copy(Integer num, KuesionersItem kuesionersItem, String str, Boolean bool) {
        return new GetKuesionerResponse(num, kuesionersItem, str, bool);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof GetKuesionerResponse)) {
            return false;
        }
        GetKuesionerResponse getKuesionerResponse = (GetKuesionerResponse) obj;
        return k.a(this.code, getKuesionerResponse.code) && k.a(this.data, getKuesionerResponse.data) && k.a(this.message, getKuesionerResponse.message) && k.a(this.status, getKuesionerResponse.status);
    }

    public final Integer getCode() {
        return this.code;
    }

    public final KuesionersItem getData() {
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
        KuesionersItem kuesionersItem = this.data;
        int hashCode2 = (hashCode + (kuesionersItem == null ? 0 : kuesionersItem.hashCode())) * 31;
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
        KuesionersItem kuesionersItem = this.data;
        String str = this.message;
        Boolean bool = this.status;
        return "GetKuesionerResponse(code=" + num + ", data=" + kuesionersItem + ", message=" + str + ", status=" + bool + ")";
    }

    public GetKuesionerResponse(Integer num, KuesionersItem kuesionersItem, String str, Boolean bool) {
        this.code = num;
        this.data = kuesionersItem;
        this.message = str;
        this.status = bool;
    }

    /* JADX INFO: this call moved to the top of the method (can break code semantics) */
    public /* synthetic */ GetKuesionerResponse(Integer num, KuesionersItem kuesionersItem, String str, Boolean bool, int i6, e eVar) {
        this((i6 & 1) != 0 ? null : num, (i6 & 2) != 0 ? null : kuesionersItem, (i6 & 4) != 0 ? null : str, (i6 & 8) != 0 ? null : bool);
    }
}
