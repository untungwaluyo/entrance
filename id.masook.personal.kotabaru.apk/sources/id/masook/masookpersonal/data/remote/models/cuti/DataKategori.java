package id.masook.masookpersonal.data.remote.models.cuti;

import T4.b;
import kotlin.jvm.internal.e;
import kotlin.jvm.internal.k;

public final class DataKategori {
    @b("cuti_kategori_id")
    private final Integer cutiKategoriId;
    @b("nama")
    private final String nama;
    @b("singkat")
    private final String singkat;

    public DataKategori() {
        this((String) null, (String) null, (Integer) null, 7, (e) null);
    }

    public static /* synthetic */ DataKategori copy$default(DataKategori dataKategori, String str, String str2, Integer num, int i6, Object obj) {
        if ((i6 & 1) != 0) {
            str = dataKategori.nama;
        }
        if ((i6 & 2) != 0) {
            str2 = dataKategori.singkat;
        }
        if ((i6 & 4) != 0) {
            num = dataKategori.cutiKategoriId;
        }
        return dataKategori.copy(str, str2, num);
    }

    public final String component1() {
        return this.nama;
    }

    public final String component2() {
        return this.singkat;
    }

    public final Integer component3() {
        return this.cutiKategoriId;
    }

    public final DataKategori copy(String str, String str2, Integer num) {
        return new DataKategori(str, str2, num);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof DataKategori)) {
            return false;
        }
        DataKategori dataKategori = (DataKategori) obj;
        return k.a(this.nama, dataKategori.nama) && k.a(this.singkat, dataKategori.singkat) && k.a(this.cutiKategoriId, dataKategori.cutiKategoriId);
    }

    public final Integer getCutiKategoriId() {
        return this.cutiKategoriId;
    }

    public final String getNama() {
        return this.nama;
    }

    public final String getSingkat() {
        return this.singkat;
    }

    public int hashCode() {
        String str = this.nama;
        int i6 = 0;
        int hashCode = (str == null ? 0 : str.hashCode()) * 31;
        String str2 = this.singkat;
        int hashCode2 = (hashCode + (str2 == null ? 0 : str2.hashCode())) * 31;
        Integer num = this.cutiKategoriId;
        if (num != null) {
            i6 = num.hashCode();
        }
        return hashCode2 + i6;
    }

    public String toString() {
        String str = this.nama;
        String str2 = this.singkat;
        Integer num = this.cutiKategoriId;
        return "DataKategori(nama=" + str + ", singkat=" + str2 + ", cutiKategoriId=" + num + ")";
    }

    public DataKategori(String str, String str2, Integer num) {
        this.nama = str;
        this.singkat = str2;
        this.cutiKategoriId = num;
    }

    /* JADX INFO: this call moved to the top of the method (can break code semantics) */
    public /* synthetic */ DataKategori(String str, String str2, Integer num, int i6, e eVar) {
        this((i6 & 1) != 0 ? null : str, (i6 & 2) != 0 ? null : str2, (i6 & 4) != 0 ? null : num);
    }
}
