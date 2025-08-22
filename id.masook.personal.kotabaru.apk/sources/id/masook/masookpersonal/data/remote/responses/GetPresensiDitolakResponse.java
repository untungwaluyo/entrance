package id.masook.masookpersonal.data.remote.responses;

import T4.b;
import id.masook.masookpersonal.data.remote.models.PresensiDitolak;
import java.util.ArrayList;

public final class GetPresensiDitolakResponse {
    @b("code")
    private Integer code;
    @b("data")
    private PageData data;
    @b("message")
    private String message;
    @b("status")
    private Boolean status;

    public final class PageData {
        @b("current_page")
        private Integer currPage;
        @b("data")
        private ArrayList<PresensiDitolak> listPresensiDitolak;

        public PageData() {
        }

        public final Integer getCurrPage() {
            return this.currPage;
        }

        public final ArrayList<PresensiDitolak> getListPresensiDitolak() {
            return this.listPresensiDitolak;
        }

        public final void setCurrPage(Integer num) {
            this.currPage = num;
        }

        public final void setListPresensiDitolak(ArrayList<PresensiDitolak> arrayList) {
            this.listPresensiDitolak = arrayList;
        }
    }

    public final Integer getCode() {
        return this.code;
    }

    public final PageData getData() {
        return this.data;
    }

    public final String getMessage() {
        return this.message;
    }

    public final Boolean getStatus() {
        return this.status;
    }

    public final void setCode(Integer num) {
        this.code = num;
    }

    public final void setData(PageData pageData) {
        this.data = pageData;
    }

    public final void setMessage(String str) {
        this.message = str;
    }

    public final void setStatus(Boolean bool) {
        this.status = bool;
    }
}
