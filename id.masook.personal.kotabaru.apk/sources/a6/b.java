package A6;

import H0.C0005c;
import L5.g;
import L5.j;
import id.masook.masookpersonal.data.remote.models.Aktivitas;
import id.masook.masookpersonal.data.remote.models.AktivitasPresensiManual;
import id.masook.masookpersonal.data.remote.models.PilihanJawaban;
import id.masook.masookpersonal.data.remote.models.PresensiDitolak;
import id.masook.masookpersonal.data.remote.models.TipePresensi;
import id.masook.masookpersonal.data.remote.models.cuti.DataDaftarAjuan;
import id.masook.masookpersonal.data.remote.models.cuti.DataKategori;
import id.masook.masookpersonal.data.remote.models.cuti.ItemDaftarCuti;
import id.masook.masookpersonal.data.remote.models.cuti.PetugasSetujuCutiItem;
import id.masook.masookpersonal.data.remote.responses.AktivitasModel;
import id.masook.masookpersonal.data.remote.responses.DataItemRiwayatPresensiByDate;
import id.masook.masookpersonal.data.remote.responses.PresensisItem;
import kotlin.jvm.internal.k;

public final class b extends C0005c {

    /* renamed from: d  reason: collision with root package name */
    public final /* synthetic */ int f134d;

    public /* synthetic */ b(int i6) {
        this.f134d = i6;
    }

    public final boolean a(Object obj, Object obj2) {
        switch (this.f134d) {
            case 0:
                return k.a(((DataDaftarAjuan) obj2).getCutiId(), ((DataDaftarAjuan) obj).getCutiId());
            case 1:
                return k.a(((ItemDaftarCuti) obj2).getCutiId(), ((ItemDaftarCuti) obj).getCutiId());
            case 2:
                return k.a(((DataKategori) obj2).getCutiKategoriId(), ((DataKategori) obj).getCutiKategoriId());
            case 3:
                return k.a(((L5.k) obj2).f3801a, ((L5.k) obj).f3801a);
            case 4:
                return ((AktivitasModel) obj).equals((AktivitasModel) obj2);
            case 5:
                return ((PresensisItem) obj2).equals((PresensisItem) obj);
            case 6:
                return k.a(((DataItemRiwayatPresensiByDate) obj2).getTanggal(), ((DataItemRiwayatPresensiByDate) obj).getTanggal());
            case 7:
                return ((Aktivitas) obj).equals((Aktivitas) obj2);
            case 8:
                return ((PresensiDitolak) obj).equals((PresensiDitolak) obj2);
            case 9:
                return ((AktivitasPresensiManual) obj).equals((AktivitasPresensiManual) obj2);
            case 10:
                return ((j) obj).equals((j) obj2);
            case 11:
                return ((g) obj).equals((g) obj2);
            case 12:
                return ((PilihanJawaban) obj).equals((PilihanJawaban) obj2);
            case 13:
                return ((TipePresensi) obj).equals((TipePresensi) obj2);
            case 14:
                return k.a(((DataDaftarAjuan) obj2).getCutiId(), ((DataDaftarAjuan) obj).getCutiId());
            case 15:
                return ((DataDaftarAjuan) obj).equals((DataDaftarAjuan) obj2);
            default:
                return k.a(((PetugasSetujuCutiItem) obj2).getCutiId(), ((PetugasSetujuCutiItem) obj).getCutiId());
        }
    }

    public final boolean b(Object obj, Object obj2) {
        switch (this.f134d) {
            case 0:
                return k.a(((DataDaftarAjuan) obj2).getCutiId(), ((DataDaftarAjuan) obj).getCutiId());
            case 1:
                return k.a(((ItemDaftarCuti) obj2).getCutiId(), ((ItemDaftarCuti) obj).getCutiId());
            case 2:
                return k.a(((DataKategori) obj2).getCutiKategoriId(), ((DataKategori) obj).getCutiKategoriId());
            case 3:
                return k.a(((L5.k) obj2).f3801a, ((L5.k) obj).f3801a);
            case 4:
                return ((AktivitasModel) obj).equals((AktivitasModel) obj2);
            case 5:
                return ((PresensisItem) obj2).equals((PresensisItem) obj);
            case 6:
                return k.a(((DataItemRiwayatPresensiByDate) obj2).getTanggal(), ((DataItemRiwayatPresensiByDate) obj).getTanggal());
            case 7:
                return k.a(((Aktivitas) obj).getAktivitasId(), ((Aktivitas) obj2).getAktivitasId());
            case 8:
                return k.a(((PresensiDitolak) obj).getPresensiManualId(), ((PresensiDitolak) obj2).getPresensiManualId());
            case 9:
                return k.a(((AktivitasPresensiManual) obj).getPresensiManual().f3784a, ((AktivitasPresensiManual) obj2).getPresensiManual().f3784a);
            case 10:
                return k.a(((j) obj).f3793a, ((j) obj2).f3793a);
            case 11:
                return k.a(((g) obj).f3766a, ((g) obj2).f3766a);
            case 12:
                return k.a(((PilihanJawaban) obj).getLabel(), ((PilihanJawaban) obj2).getLabel());
            case 13:
                return k.a(((TipePresensi) obj).getKey(), ((TipePresensi) obj2).getKey());
            case 14:
                return k.a(((DataDaftarAjuan) obj2).getCutiId(), ((DataDaftarAjuan) obj).getCutiId());
            case 15:
                return k.a(((DataDaftarAjuan) obj).getCutiId(), ((DataDaftarAjuan) obj2).getCutiId());
            default:
                return k.a(((PetugasSetujuCutiItem) obj2).getCutiId(), ((PetugasSetujuCutiItem) obj).getCutiId());
        }
    }
}
