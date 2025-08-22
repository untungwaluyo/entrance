package id.masook.masookpersonal.data.remote.models.cuti;

import T4.b;
import kotlin.jvm.internal.e;
import kotlin.jvm.internal.k;

public final class CutiKategori {
    @b("cuti_kategori_id")
    private final Integer cutiKategoriId;
    @b("jumlah")
    private final Integer jumlah;
    @b("maks_ajuan")
    private final Integer maksAjuan;
    @b("nama")
    private final String nama;
    @b("singkat")
    private final String singkat;

    public CutiKategori() {
        this((String) null, (Integer) null, (Integer) null, (String) null, (Integer) null, 31, (e) null);
    }

    public static /* synthetic */ CutiKategori copy$default(CutiKategori cutiKategori, String str, Integer num, Integer num2, String str2, Integer num3, int i6, Object obj) {
        if ((i6 & 1) != 0) {
            str = cutiKategori.nama;
        }
        if ((i6 & 2) != 0) {
            num = cutiKategori.maksAjuan;
        }
        Integer num4 = num;
        if ((i6 & 4) != 0) {
            num2 = cutiKategori.jumlah;
        }
        Integer num5 = num2;
        if ((i6 & 8) != 0) {
            str2 = cutiKategori.singkat;
        }
        String str3 = str2;
        if ((i6 & 16) != 0) {
            num3 = cutiKategori.cutiKategoriId;
        }
        return cutiKategori.copy(str, num4, num5, str3, num3);
    }

    public final String component1() {
        return this.nama;
    }

    public final Integer component2() {
        return this.maksAjuan;
    }

    public final Integer component3() {
        return this.jumlah;
    }

    public final String component4() {
        return this.singkat;
    }

    public final Integer component5() {
        return this.cutiKategoriId;
    }

    public final CutiKategori copy(String str, Integer num, Integer num2, String str2, Integer num3) {
        return new CutiKategori(str, num, num2, str2, num3);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof CutiKategori)) {
            return false;
        }
        CutiKategori cutiKategori = (CutiKategori) obj;
        return k.a(this.nama, cutiKategori.nama) && k.a(this.maksAjuan, cutiKategori.maksAjuan) && k.a(this.jumlah, cutiKategori.jumlah) && k.a(this.singkat, cutiKategori.singkat) && k.a(this.cutiKategoriId, cutiKategori.cutiKategoriId);
    }

    public final Integer getCutiKategoriId() {
        return this.cutiKategoriId;
    }

    public final Integer getJumlah() {
        return this.jumlah;
    }

    public final Integer getMaksAjuan() {
        return this.maksAjuan;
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
        Integer num = this.maksAjuan;
        int hashCode2 = (hashCode + (num == null ? 0 : num.hashCode())) * 31;
        Integer num2 = this.jumlah;
        int hashCode3 = (hashCode2 + (num2 == null ? 0 : num2.hashCode())) * 31;
        String str2 = this.singkat;
        int hashCode4 = (hashCode3 + (str2 == null ? 0 : str2.hashCode())) * 31;
        Integer num3 = this.cutiKategoriId;
        if (num3 != null) {
            i6 = num3.hashCode();
        }
        return hashCode4 + i6;
    }

    public String toString() {
        String str = this.nama;
        Integer num = this.maksAjuan;
        Integer num2 = this.jumlah;
        String str2 = this.singkat;
        Integer num3 = this.cutiKategoriId;
        return "CutiKategori(nama=" + str + ", maksAjuan=" + num + ", jumlah=" + num2 + ", singkat=" + str2 + ", cutiKategoriId=" + num3 + ")";
    }

    public CutiKategori(String str, Integer num, Integer num2, String str2, Integer num3) {
        this.nama = str;
        this.maksAjuan = num;
        this.jumlah = num2;
        this.singkat = str2;
        this.cutiKategoriId = num3;
    }

    /* JADX WARNING: Illegal instructions before constructor call */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public /* synthetic */ CutiKategori(java.lang.String r5, java.lang.Integer r6, java.lang.Integer r7, java.lang.String r8, java.lang.Integer r9, int r10, kotlin.jvm.internal.e r11) {
        /*
            r4 = this;
            r11 = r10 & 1
            r0 = 0
            if (r11 == 0) goto L_0x0007
            r11 = r0
            goto L_0x0008
        L_0x0007:
            r11 = r5
        L_0x0008:
            r5 = r10 & 2
            if (r5 == 0) goto L_0x000e
            r1 = r0
            goto L_0x000f
        L_0x000e:
            r1 = r6
        L_0x000f:
            r5 = r10 & 4
            if (r5 == 0) goto L_0x0015
            r2 = r0
            goto L_0x0016
        L_0x0015:
            r2 = r7
        L_0x0016:
            r5 = r10 & 8
            if (r5 == 0) goto L_0x001c
            r3 = r0
            goto L_0x001d
        L_0x001c:
            r3 = r8
        L_0x001d:
            r5 = r10 & 16
            if (r5 == 0) goto L_0x0023
            r10 = r0
            goto L_0x0024
        L_0x0023:
            r10 = r9
        L_0x0024:
            r5 = r4
            r6 = r11
            r7 = r1
            r8 = r2
            r9 = r3
            r5.<init>(r6, r7, r8, r9, r10)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: id.masook.masookpersonal.data.remote.models.cuti.CutiKategori.<init>(java.lang.String, java.lang.Integer, java.lang.Integer, java.lang.String, java.lang.Integer, int, kotlin.jvm.internal.e):void");
    }
}
