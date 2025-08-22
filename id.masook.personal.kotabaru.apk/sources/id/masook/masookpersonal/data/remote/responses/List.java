package id.masook.masookpersonal.data.remote.responses;

import T4.b;
import id.masook.masookpersonal.data.remote.models.Aktivitas;
import java.util.ArrayList;

public final class List {
    @b("data")
    private ArrayList<Aktivitas> aktivitass;
    @b("current_page")
    private Integer current_page;

    public final ArrayList<Aktivitas> getAktivitass() {
        return this.aktivitass;
    }

    public final Integer getCurrent_page() {
        return this.current_page;
    }

    public final void setAktivitass(ArrayList<Aktivitas> arrayList) {
        this.aktivitass = arrayList;
    }

    public final void setCurrent_page(Integer num) {
        this.current_page = num;
    }
}
