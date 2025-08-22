package id.masook.masookpersonal.data.remote.responses;

import T4.b;
import id.masook.masookpersonal.data.remote.models.HistoryPresensi;
import java.util.ArrayList;

public final class DataPage {
    @b("current_page")
    private Integer current_page;
    @b("data")
    private ArrayList<HistoryPresensi> historyPresensis;

    public final Integer getCurrent_page() {
        return this.current_page;
    }

    public final ArrayList<HistoryPresensi> getHistoryPresensis() {
        return this.historyPresensis;
    }

    public final void setCurrent_page(Integer num) {
        this.current_page = num;
    }

    public final void setHistoryPresensis(ArrayList<HistoryPresensi> arrayList) {
        this.historyPresensis = arrayList;
    }
}
