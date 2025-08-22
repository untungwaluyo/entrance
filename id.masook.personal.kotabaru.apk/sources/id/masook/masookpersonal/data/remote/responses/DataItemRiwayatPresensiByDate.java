package id.masook.masookpersonal.data.remote.responses;

import A1.c;
import T4.b;
import java.util.ArrayList;
import kotlin.jvm.internal.e;
import kotlin.jvm.internal.k;

public final class DataItemRiwayatPresensiByDate {
    @b("aktivitas")
    private final ArrayList<AktivitasModel> aktivitas;
    @b("presensis")
    private final ArrayList<PresensisItem> presensis;
    @b("tanggal")
    private final String tanggal;

    public DataItemRiwayatPresensiByDate() {
        this((ArrayList) null, (ArrayList) null, (String) null, 7, (e) null);
    }

    public static /* synthetic */ DataItemRiwayatPresensiByDate copy$default(DataItemRiwayatPresensiByDate dataItemRiwayatPresensiByDate, ArrayList<PresensisItem> arrayList, ArrayList<AktivitasModel> arrayList2, String str, int i6, Object obj) {
        if ((i6 & 1) != 0) {
            arrayList = dataItemRiwayatPresensiByDate.presensis;
        }
        if ((i6 & 2) != 0) {
            arrayList2 = dataItemRiwayatPresensiByDate.aktivitas;
        }
        if ((i6 & 4) != 0) {
            str = dataItemRiwayatPresensiByDate.tanggal;
        }
        return dataItemRiwayatPresensiByDate.copy(arrayList, arrayList2, str);
    }

    public final ArrayList<PresensisItem> component1() {
        return this.presensis;
    }

    public final ArrayList<AktivitasModel> component2() {
        return this.aktivitas;
    }

    public final String component3() {
        return this.tanggal;
    }

    public final DataItemRiwayatPresensiByDate copy(ArrayList<PresensisItem> arrayList, ArrayList<AktivitasModel> arrayList2, String str) {
        return new DataItemRiwayatPresensiByDate(arrayList, arrayList2, str);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof DataItemRiwayatPresensiByDate)) {
            return false;
        }
        DataItemRiwayatPresensiByDate dataItemRiwayatPresensiByDate = (DataItemRiwayatPresensiByDate) obj;
        return k.a(this.presensis, dataItemRiwayatPresensiByDate.presensis) && k.a(this.aktivitas, dataItemRiwayatPresensiByDate.aktivitas) && k.a(this.tanggal, dataItemRiwayatPresensiByDate.tanggal);
    }

    public final ArrayList<AktivitasModel> getAktivitas() {
        return this.aktivitas;
    }

    public final ArrayList<PresensisItem> getPresensis() {
        return this.presensis;
    }

    public final String getTanggal() {
        return this.tanggal;
    }

    public int hashCode() {
        ArrayList<PresensisItem> arrayList = this.presensis;
        int i6 = 0;
        int hashCode = (arrayList == null ? 0 : arrayList.hashCode()) * 31;
        ArrayList<AktivitasModel> arrayList2 = this.aktivitas;
        int hashCode2 = (hashCode + (arrayList2 == null ? 0 : arrayList2.hashCode())) * 31;
        String str = this.tanggal;
        if (str != null) {
            i6 = str.hashCode();
        }
        return hashCode2 + i6;
    }

    public String toString() {
        ArrayList<PresensisItem> arrayList = this.presensis;
        ArrayList<AktivitasModel> arrayList2 = this.aktivitas;
        String str = this.tanggal;
        StringBuilder sb = new StringBuilder("DataItemRiwayatPresensiByDate(presensis=");
        sb.append(arrayList);
        sb.append(", aktivitas=");
        sb.append(arrayList2);
        sb.append(", tanggal=");
        return c.n(sb, str, ")");
    }

    public DataItemRiwayatPresensiByDate(ArrayList<PresensisItem> arrayList, ArrayList<AktivitasModel> arrayList2, String str) {
        this.presensis = arrayList;
        this.aktivitas = arrayList2;
        this.tanggal = str;
    }

    /* JADX INFO: this call moved to the top of the method (can break code semantics) */
    public /* synthetic */ DataItemRiwayatPresensiByDate(ArrayList arrayList, ArrayList arrayList2, String str, int i6, e eVar) {
        this((i6 & 1) != 0 ? null : arrayList, (i6 & 2) != 0 ? null : arrayList2, (i6 & 4) != 0 ? null : str);
    }
}
