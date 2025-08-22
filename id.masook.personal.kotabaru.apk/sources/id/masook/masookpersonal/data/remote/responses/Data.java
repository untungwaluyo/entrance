package id.masook.masookpersonal.data.remote.responses;

import T4.b;
import id.masook.masookpersonal.data.remote.models.Organisasi;
import java.util.ArrayList;

public final class Data {
    @b("current_page")
    private Integer current_page;
    @b("data")
    private ArrayList<Organisasi> organisasis;

    public final Integer getCurrent_page() {
        return this.current_page;
    }

    public final ArrayList<Organisasi> getOrganisasis() {
        return this.organisasis;
    }

    public final void setCurrent_page(Integer num) {
        this.current_page = num;
    }

    public final void setOrganisasis(ArrayList<Organisasi> arrayList) {
        this.organisasis = arrayList;
    }
}
