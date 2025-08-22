package id.masook.masookpersonal.data.remote.responses;

import T4.b;
import kotlin.jvm.internal.e;
import kotlin.jvm.internal.k;

public final class GetDaftarAjuanResponse {
    @b("code")
    private final Integer code;
    @b("data")
    private final ItemDaftarAjuan data;
    @b("message")
    private final String message;
    @b("status")
    private final Boolean status;

    public GetDaftarAjuanResponse() {
        this((Integer) null, (ItemDaftarAjuan) null, (String) null, (Boolean) null, 15, (e) null);
    }

    public static /* synthetic */ GetDaftarAjuanResponse copy$default(GetDaftarAjuanResponse getDaftarAjuanResponse, Integer num, ItemDaftarAjuan itemDaftarAjuan, String str, Boolean bool, int i6, Object obj) {
        if ((i6 & 1) != 0) {
            num = getDaftarAjuanResponse.code;
        }
        if ((i6 & 2) != 0) {
            itemDaftarAjuan = getDaftarAjuanResponse.data;
        }
        if ((i6 & 4) != 0) {
            str = getDaftarAjuanResponse.message;
        }
        if ((i6 & 8) != 0) {
            bool = getDaftarAjuanResponse.status;
        }
        return getDaftarAjuanResponse.copy(num, itemDaftarAjuan, str, bool);
    }

    public final Integer component1() {
        return this.code;
    }

    public final ItemDaftarAjuan component2() {
        return this.data;
    }

    public final String component3() {
        return this.message;
    }

    public final Boolean component4() {
        return this.status;
    }

    public final GetDaftarAjuanResponse copy(Integer num, ItemDaftarAjuan itemDaftarAjuan, String str, Boolean bool) {
        return new GetDaftarAjuanResponse(num, itemDaftarAjuan, str, bool);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof GetDaftarAjuanResponse)) {
            return false;
        }
        GetDaftarAjuanResponse getDaftarAjuanResponse = (GetDaftarAjuanResponse) obj;
        return k.a(this.code, getDaftarAjuanResponse.code) && k.a(this.data, getDaftarAjuanResponse.data) && k.a(this.message, getDaftarAjuanResponse.message) && k.a(this.status, getDaftarAjuanResponse.status);
    }

    public final Integer getCode() {
        return this.code;
    }

    public final ItemDaftarAjuan getData() {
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
        ItemDaftarAjuan itemDaftarAjuan = this.data;
        int hashCode2 = (hashCode + (itemDaftarAjuan == null ? 0 : itemDaftarAjuan.hashCode())) * 31;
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
        ItemDaftarAjuan itemDaftarAjuan = this.data;
        String str = this.message;
        Boolean bool = this.status;
        return "GetDaftarAjuanResponse(code=" + num + ", data=" + itemDaftarAjuan + ", message=" + str + ", status=" + bool + ")";
    }

    public GetDaftarAjuanResponse(Integer num, ItemDaftarAjuan itemDaftarAjuan, String str, Boolean bool) {
        this.code = num;
        this.data = itemDaftarAjuan;
        this.message = str;
        this.status = bool;
    }

    /* JADX INFO: this call moved to the top of the method (can break code semantics) */
    public /* synthetic */ GetDaftarAjuanResponse(Integer num, ItemDaftarAjuan itemDaftarAjuan, String str, Boolean bool, int i6, e eVar) {
        this((i6 & 1) != 0 ? null : num, (i6 & 2) != 0 ? null : itemDaftarAjuan, (i6 & 4) != 0 ? null : str, (i6 & 8) != 0 ? null : bool);
    }
}
