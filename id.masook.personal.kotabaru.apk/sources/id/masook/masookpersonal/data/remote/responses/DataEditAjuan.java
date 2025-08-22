package id.masook.masookpersonal.data.remote.responses;

import T4.b;
import kotlin.jvm.internal.e;
import kotlin.jvm.internal.k;

public final class DataEditAjuan {
    @b("cuti_id")
    private final Integer cutiId;
    @b("cuti_kategori_id")
    private final Integer cutiKategoriId;
    @b("jumlah")
    private final Integer jumlah;
    @b("k_status")
    private final Integer kStatus;
    @b("keterangan")
    private final String keterangan;
    @b("lampiran")
    private final Object lampiran;
    @b("tgl_akhir")
    private final String tglAkhir;
    @b("tgl_awal")
    private final String tglAwal;
    @b("tingkat")
    private final Object tingkat;
    @b("user_id")
    private final Integer userId;

    public DataEditAjuan() {
        this((Integer) null, (String) null, (String) null, (Integer) null, (Integer) null, (String) null, (Object) null, (Integer) null, (Integer) null, (Object) null, 1023, (e) null);
    }

    public static /* synthetic */ DataEditAjuan copy$default(DataEditAjuan dataEditAjuan, Integer num, String str, String str2, Integer num2, Integer num3, String str3, Object obj, Integer num4, Integer num5, Object obj2, int i6, Object obj3) {
        DataEditAjuan dataEditAjuan2 = dataEditAjuan;
        int i9 = i6;
        return dataEditAjuan.copy((i9 & 1) != 0 ? dataEditAjuan2.cutiId : num, (i9 & 2) != 0 ? dataEditAjuan2.tglAkhir : str, (i9 & 4) != 0 ? dataEditAjuan2.keterangan : str2, (i9 & 8) != 0 ? dataEditAjuan2.jumlah : num2, (i9 & 16) != 0 ? dataEditAjuan2.userId : num3, (i9 & 32) != 0 ? dataEditAjuan2.tglAwal : str3, (i9 & 64) != 0 ? dataEditAjuan2.lampiran : obj, (i9 & 128) != 0 ? dataEditAjuan2.cutiKategoriId : num4, (i9 & 256) != 0 ? dataEditAjuan2.kStatus : num5, (i9 & 512) != 0 ? dataEditAjuan2.tingkat : obj2);
    }

    public final Integer component1() {
        return this.cutiId;
    }

    public final Object component10() {
        return this.tingkat;
    }

    public final String component2() {
        return this.tglAkhir;
    }

    public final String component3() {
        return this.keterangan;
    }

    public final Integer component4() {
        return this.jumlah;
    }

    public final Integer component5() {
        return this.userId;
    }

    public final String component6() {
        return this.tglAwal;
    }

    public final Object component7() {
        return this.lampiran;
    }

    public final Integer component8() {
        return this.cutiKategoriId;
    }

    public final Integer component9() {
        return this.kStatus;
    }

    public final DataEditAjuan copy(Integer num, String str, String str2, Integer num2, Integer num3, String str3, Object obj, Integer num4, Integer num5, Object obj2) {
        return new DataEditAjuan(num, str, str2, num2, num3, str3, obj, num4, num5, obj2);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof DataEditAjuan)) {
            return false;
        }
        DataEditAjuan dataEditAjuan = (DataEditAjuan) obj;
        return k.a(this.cutiId, dataEditAjuan.cutiId) && k.a(this.tglAkhir, dataEditAjuan.tglAkhir) && k.a(this.keterangan, dataEditAjuan.keterangan) && k.a(this.jumlah, dataEditAjuan.jumlah) && k.a(this.userId, dataEditAjuan.userId) && k.a(this.tglAwal, dataEditAjuan.tglAwal) && k.a(this.lampiran, dataEditAjuan.lampiran) && k.a(this.cutiKategoriId, dataEditAjuan.cutiKategoriId) && k.a(this.kStatus, dataEditAjuan.kStatus) && k.a(this.tingkat, dataEditAjuan.tingkat);
    }

    public final Integer getCutiId() {
        return this.cutiId;
    }

    public final Integer getCutiKategoriId() {
        return this.cutiKategoriId;
    }

    public final Integer getJumlah() {
        return this.jumlah;
    }

    public final Integer getKStatus() {
        return this.kStatus;
    }

    public final String getKeterangan() {
        return this.keterangan;
    }

    public final Object getLampiran() {
        return this.lampiran;
    }

    public final String getTglAkhir() {
        return this.tglAkhir;
    }

    public final String getTglAwal() {
        return this.tglAwal;
    }

    public final Object getTingkat() {
        return this.tingkat;
    }

    public final Integer getUserId() {
        return this.userId;
    }

    public int hashCode() {
        Integer num = this.cutiId;
        int i6 = 0;
        int hashCode = (num == null ? 0 : num.hashCode()) * 31;
        String str = this.tglAkhir;
        int hashCode2 = (hashCode + (str == null ? 0 : str.hashCode())) * 31;
        String str2 = this.keterangan;
        int hashCode3 = (hashCode2 + (str2 == null ? 0 : str2.hashCode())) * 31;
        Integer num2 = this.jumlah;
        int hashCode4 = (hashCode3 + (num2 == null ? 0 : num2.hashCode())) * 31;
        Integer num3 = this.userId;
        int hashCode5 = (hashCode4 + (num3 == null ? 0 : num3.hashCode())) * 31;
        String str3 = this.tglAwal;
        int hashCode6 = (hashCode5 + (str3 == null ? 0 : str3.hashCode())) * 31;
        Object obj = this.lampiran;
        int hashCode7 = (hashCode6 + (obj == null ? 0 : obj.hashCode())) * 31;
        Integer num4 = this.cutiKategoriId;
        int hashCode8 = (hashCode7 + (num4 == null ? 0 : num4.hashCode())) * 31;
        Integer num5 = this.kStatus;
        int hashCode9 = (hashCode8 + (num5 == null ? 0 : num5.hashCode())) * 31;
        Object obj2 = this.tingkat;
        if (obj2 != null) {
            i6 = obj2.hashCode();
        }
        return hashCode9 + i6;
    }

    public String toString() {
        Integer num = this.cutiId;
        String str = this.tglAkhir;
        String str2 = this.keterangan;
        Integer num2 = this.jumlah;
        Integer num3 = this.userId;
        String str3 = this.tglAwal;
        Object obj = this.lampiran;
        Integer num4 = this.cutiKategoriId;
        Integer num5 = this.kStatus;
        Object obj2 = this.tingkat;
        return "DataEditAjuan(cutiId=" + num + ", tglAkhir=" + str + ", keterangan=" + str2 + ", jumlah=" + num2 + ", userId=" + num3 + ", tglAwal=" + str3 + ", lampiran=" + obj + ", cutiKategoriId=" + num4 + ", kStatus=" + num5 + ", tingkat=" + obj2 + ")";
    }

    public DataEditAjuan(Integer num, String str, String str2, Integer num2, Integer num3, String str3, Object obj, Integer num4, Integer num5, Object obj2) {
        this.cutiId = num;
        this.tglAkhir = str;
        this.keterangan = str2;
        this.jumlah = num2;
        this.userId = num3;
        this.tglAwal = str3;
        this.lampiran = obj;
        this.cutiKategoriId = num4;
        this.kStatus = num5;
        this.tingkat = obj2;
    }

    /* JADX WARNING: Illegal instructions before constructor call */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public /* synthetic */ DataEditAjuan(java.lang.Integer r12, java.lang.String r13, java.lang.String r14, java.lang.Integer r15, java.lang.Integer r16, java.lang.String r17, java.lang.Object r18, java.lang.Integer r19, java.lang.Integer r20, java.lang.Object r21, int r22, kotlin.jvm.internal.e r23) {
        /*
            r11 = this;
            r0 = r22
            r1 = r0 & 1
            r2 = 0
            if (r1 == 0) goto L_0x0009
            r1 = r2
            goto L_0x000a
        L_0x0009:
            r1 = r12
        L_0x000a:
            r3 = r0 & 2
            if (r3 == 0) goto L_0x0010
            r3 = r2
            goto L_0x0011
        L_0x0010:
            r3 = r13
        L_0x0011:
            r4 = r0 & 4
            if (r4 == 0) goto L_0x0017
            r4 = r2
            goto L_0x0018
        L_0x0017:
            r4 = r14
        L_0x0018:
            r5 = r0 & 8
            if (r5 == 0) goto L_0x001e
            r5 = r2
            goto L_0x001f
        L_0x001e:
            r5 = r15
        L_0x001f:
            r6 = r0 & 16
            if (r6 == 0) goto L_0x0025
            r6 = r2
            goto L_0x0027
        L_0x0025:
            r6 = r16
        L_0x0027:
            r7 = r0 & 32
            if (r7 == 0) goto L_0x002d
            r7 = r2
            goto L_0x002f
        L_0x002d:
            r7 = r17
        L_0x002f:
            r8 = r0 & 64
            if (r8 == 0) goto L_0x0035
            r8 = r2
            goto L_0x0037
        L_0x0035:
            r8 = r18
        L_0x0037:
            r9 = r0 & 128(0x80, float:1.794E-43)
            if (r9 == 0) goto L_0x003d
            r9 = r2
            goto L_0x003f
        L_0x003d:
            r9 = r19
        L_0x003f:
            r10 = r0 & 256(0x100, float:3.59E-43)
            if (r10 == 0) goto L_0x0045
            r10 = r2
            goto L_0x0047
        L_0x0045:
            r10 = r20
        L_0x0047:
            r0 = r0 & 512(0x200, float:7.175E-43)
            if (r0 == 0) goto L_0x004c
            goto L_0x004e
        L_0x004c:
            r2 = r21
        L_0x004e:
            r12 = r11
            r13 = r1
            r14 = r3
            r15 = r4
            r16 = r5
            r17 = r6
            r18 = r7
            r19 = r8
            r20 = r9
            r21 = r10
            r22 = r2
            r12.<init>(r13, r14, r15, r16, r17, r18, r19, r20, r21, r22)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: id.masook.masookpersonal.data.remote.responses.DataEditAjuan.<init>(java.lang.Integer, java.lang.String, java.lang.String, java.lang.Integer, java.lang.Integer, java.lang.String, java.lang.Object, java.lang.Integer, java.lang.Integer, java.lang.Object, int, kotlin.jvm.internal.e):void");
    }
}
