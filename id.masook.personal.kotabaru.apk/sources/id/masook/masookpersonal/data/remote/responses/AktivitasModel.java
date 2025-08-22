package id.masook.masookpersonal.data.remote.responses;

import T4.b;
import kotlin.jvm.internal.e;
import kotlin.jvm.internal.k;

public final class AktivitasModel {
    @b("aktivitas")
    private final String aktivitas;
    @b("aktivitas_id")
    private final Integer aktivitas_id;
    @b("tanggal")
    private final String tanggal;
    @b("waktu")
    private final String waktu;

    public AktivitasModel() {
        this((Integer) null, (String) null, (String) null, (String) null, 15, (e) null);
    }

    public static /* synthetic */ AktivitasModel copy$default(AktivitasModel aktivitasModel, Integer num, String str, String str2, String str3, int i6, Object obj) {
        if ((i6 & 1) != 0) {
            num = aktivitasModel.aktivitas_id;
        }
        if ((i6 & 2) != 0) {
            str = aktivitasModel.tanggal;
        }
        if ((i6 & 4) != 0) {
            str2 = aktivitasModel.waktu;
        }
        if ((i6 & 8) != 0) {
            str3 = aktivitasModel.aktivitas;
        }
        return aktivitasModel.copy(num, str, str2, str3);
    }

    public final Integer component1() {
        return this.aktivitas_id;
    }

    public final String component2() {
        return this.tanggal;
    }

    public final String component3() {
        return this.waktu;
    }

    public final String component4() {
        return this.aktivitas;
    }

    public final AktivitasModel copy(Integer num, String str, String str2, String str3) {
        return new AktivitasModel(num, str, str2, str3);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof AktivitasModel)) {
            return false;
        }
        AktivitasModel aktivitasModel = (AktivitasModel) obj;
        return k.a(this.aktivitas_id, aktivitasModel.aktivitas_id) && k.a(this.tanggal, aktivitasModel.tanggal) && k.a(this.waktu, aktivitasModel.waktu) && k.a(this.aktivitas, aktivitasModel.aktivitas);
    }

    public final String getAktivitas() {
        return this.aktivitas;
    }

    public final Integer getAktivitas_id() {
        return this.aktivitas_id;
    }

    public final String getTanggal() {
        return this.tanggal;
    }

    public final String getWaktu() {
        return this.waktu;
    }

    public int hashCode() {
        Integer num = this.aktivitas_id;
        int i6 = 0;
        int hashCode = (num == null ? 0 : num.hashCode()) * 31;
        String str = this.tanggal;
        int hashCode2 = (hashCode + (str == null ? 0 : str.hashCode())) * 31;
        String str2 = this.waktu;
        int hashCode3 = (hashCode2 + (str2 == null ? 0 : str2.hashCode())) * 31;
        String str3 = this.aktivitas;
        if (str3 != null) {
            i6 = str3.hashCode();
        }
        return hashCode3 + i6;
    }

    public String toString() {
        Integer num = this.aktivitas_id;
        String str = this.tanggal;
        String str2 = this.waktu;
        String str3 = this.aktivitas;
        return "AktivitasModel(aktivitas_id=" + num + ", tanggal=" + str + ", waktu=" + str2 + ", aktivitas=" + str3 + ")";
    }

    public AktivitasModel(Integer num, String str, String str2, String str3) {
        this.aktivitas_id = num;
        this.tanggal = str;
        this.waktu = str2;
        this.aktivitas = str3;
    }

    /* JADX INFO: this call moved to the top of the method (can break code semantics) */
    public /* synthetic */ AktivitasModel(Integer num, String str, String str2, String str3, int i6, e eVar) {
        this((i6 & 1) != 0 ? null : num, (i6 & 2) != 0 ? null : str, (i6 & 4) != 0 ? null : str2, (i6 & 8) != 0 ? null : str3);
    }
}
