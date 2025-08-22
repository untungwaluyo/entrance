package id.masook.masookpersonal.data.remote.models.cuti;

import A1.c;
import T4.b;
import kotlin.jvm.internal.e;
import kotlin.jvm.internal.k;

public final class DataPostAjukanCuti {
    @b("created_at")
    private String createdAt;
    @b("cuti_id")
    private Integer cutiId;
    @b("cuti_kategori_id")
    private Integer cutiKategoriId;
    @b("file_lampiran")
    private String fileLampiran;
    @b("jumlah")
    private Integer jumlah;
    @b("k_status")
    private Integer kStatus;
    @b("keterangan")
    private String keterangan;
    @b("lampiran")
    private String lampiran;
    @b("tgl_akhir")
    private String tglAkhir;
    @b("tgl_awal")
    private String tglAwal;
    @b("updated_at")
    private String updatedAt;
    @b("user_id")
    private Integer userId;

    public DataPostAjukanCuti() {
        this((Integer) null, (String) null, (String) null, (String) null, (Integer) null, (String) null, (Integer) null, (Integer) null, (String) null, (String) null, (Integer) null, (String) null, 4095, (e) null);
    }

    public static /* synthetic */ DataPostAjukanCuti copy$default(DataPostAjukanCuti dataPostAjukanCuti, Integer num, String str, String str2, String str3, Integer num2, String str4, Integer num3, Integer num4, String str5, String str6, Integer num5, String str7, int i6, Object obj) {
        DataPostAjukanCuti dataPostAjukanCuti2 = dataPostAjukanCuti;
        int i9 = i6;
        return dataPostAjukanCuti.copy((i9 & 1) != 0 ? dataPostAjukanCuti2.cutiKategoriId : num, (i9 & 2) != 0 ? dataPostAjukanCuti2.tglAwal : str, (i9 & 4) != 0 ? dataPostAjukanCuti2.tglAkhir : str2, (i9 & 8) != 0 ? dataPostAjukanCuti2.keterangan : str3, (i9 & 16) != 0 ? dataPostAjukanCuti2.kStatus : num2, (i9 & 32) != 0 ? dataPostAjukanCuti2.lampiran : str4, (i9 & 64) != 0 ? dataPostAjukanCuti2.jumlah : num3, (i9 & 128) != 0 ? dataPostAjukanCuti2.userId : num4, (i9 & 256) != 0 ? dataPostAjukanCuti2.updatedAt : str5, (i9 & 512) != 0 ? dataPostAjukanCuti2.createdAt : str6, (i9 & 1024) != 0 ? dataPostAjukanCuti2.cutiId : num5, (i9 & 2048) != 0 ? dataPostAjukanCuti2.fileLampiran : str7);
    }

    public final Integer component1() {
        return this.cutiKategoriId;
    }

    public final String component10() {
        return this.createdAt;
    }

    public final Integer component11() {
        return this.cutiId;
    }

    public final String component12() {
        return this.fileLampiran;
    }

    public final String component2() {
        return this.tglAwal;
    }

    public final String component3() {
        return this.tglAkhir;
    }

    public final String component4() {
        return this.keterangan;
    }

    public final Integer component5() {
        return this.kStatus;
    }

    public final String component6() {
        return this.lampiran;
    }

    public final Integer component7() {
        return this.jumlah;
    }

    public final Integer component8() {
        return this.userId;
    }

    public final String component9() {
        return this.updatedAt;
    }

    public final DataPostAjukanCuti copy(Integer num, String str, String str2, String str3, Integer num2, String str4, Integer num3, Integer num4, String str5, String str6, Integer num5, String str7) {
        return new DataPostAjukanCuti(num, str, str2, str3, num2, str4, num3, num4, str5, str6, num5, str7);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof DataPostAjukanCuti)) {
            return false;
        }
        DataPostAjukanCuti dataPostAjukanCuti = (DataPostAjukanCuti) obj;
        return k.a(this.cutiKategoriId, dataPostAjukanCuti.cutiKategoriId) && k.a(this.tglAwal, dataPostAjukanCuti.tglAwal) && k.a(this.tglAkhir, dataPostAjukanCuti.tglAkhir) && k.a(this.keterangan, dataPostAjukanCuti.keterangan) && k.a(this.kStatus, dataPostAjukanCuti.kStatus) && k.a(this.lampiran, dataPostAjukanCuti.lampiran) && k.a(this.jumlah, dataPostAjukanCuti.jumlah) && k.a(this.userId, dataPostAjukanCuti.userId) && k.a(this.updatedAt, dataPostAjukanCuti.updatedAt) && k.a(this.createdAt, dataPostAjukanCuti.createdAt) && k.a(this.cutiId, dataPostAjukanCuti.cutiId) && k.a(this.fileLampiran, dataPostAjukanCuti.fileLampiran);
    }

    public final String getCreatedAt() {
        return this.createdAt;
    }

    public final Integer getCutiId() {
        return this.cutiId;
    }

    public final Integer getCutiKategoriId() {
        return this.cutiKategoriId;
    }

    public final String getFileLampiran() {
        return this.fileLampiran;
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

    public final String getLampiran() {
        return this.lampiran;
    }

    public final String getTglAkhir() {
        return this.tglAkhir;
    }

    public final String getTglAwal() {
        return this.tglAwal;
    }

    public final String getUpdatedAt() {
        return this.updatedAt;
    }

    public final Integer getUserId() {
        return this.userId;
    }

    public int hashCode() {
        Integer num = this.cutiKategoriId;
        int i6 = 0;
        int hashCode = (num == null ? 0 : num.hashCode()) * 31;
        String str = this.tglAwal;
        int hashCode2 = (hashCode + (str == null ? 0 : str.hashCode())) * 31;
        String str2 = this.tglAkhir;
        int hashCode3 = (hashCode2 + (str2 == null ? 0 : str2.hashCode())) * 31;
        String str3 = this.keterangan;
        int hashCode4 = (hashCode3 + (str3 == null ? 0 : str3.hashCode())) * 31;
        Integer num2 = this.kStatus;
        int hashCode5 = (hashCode4 + (num2 == null ? 0 : num2.hashCode())) * 31;
        String str4 = this.lampiran;
        int hashCode6 = (hashCode5 + (str4 == null ? 0 : str4.hashCode())) * 31;
        Integer num3 = this.jumlah;
        int hashCode7 = (hashCode6 + (num3 == null ? 0 : num3.hashCode())) * 31;
        Integer num4 = this.userId;
        int hashCode8 = (hashCode7 + (num4 == null ? 0 : num4.hashCode())) * 31;
        String str5 = this.updatedAt;
        int hashCode9 = (hashCode8 + (str5 == null ? 0 : str5.hashCode())) * 31;
        String str6 = this.createdAt;
        int hashCode10 = (hashCode9 + (str6 == null ? 0 : str6.hashCode())) * 31;
        Integer num5 = this.cutiId;
        int hashCode11 = (hashCode10 + (num5 == null ? 0 : num5.hashCode())) * 31;
        String str7 = this.fileLampiran;
        if (str7 != null) {
            i6 = str7.hashCode();
        }
        return hashCode11 + i6;
    }

    public final void setCreatedAt(String str) {
        this.createdAt = str;
    }

    public final void setCutiId(Integer num) {
        this.cutiId = num;
    }

    public final void setCutiKategoriId(Integer num) {
        this.cutiKategoriId = num;
    }

    public final void setFileLampiran(String str) {
        this.fileLampiran = str;
    }

    public final void setJumlah(Integer num) {
        this.jumlah = num;
    }

    public final void setKStatus(Integer num) {
        this.kStatus = num;
    }

    public final void setKeterangan(String str) {
        this.keterangan = str;
    }

    public final void setLampiran(String str) {
        this.lampiran = str;
    }

    public final void setTglAkhir(String str) {
        this.tglAkhir = str;
    }

    public final void setTglAwal(String str) {
        this.tglAwal = str;
    }

    public final void setUpdatedAt(String str) {
        this.updatedAt = str;
    }

    public final void setUserId(Integer num) {
        this.userId = num;
    }

    public String toString() {
        Integer num = this.cutiKategoriId;
        String str = this.tglAwal;
        String str2 = this.tglAkhir;
        String str3 = this.keterangan;
        Integer num2 = this.kStatus;
        String str4 = this.lampiran;
        Integer num3 = this.jumlah;
        Integer num4 = this.userId;
        String str5 = this.updatedAt;
        String str6 = this.createdAt;
        Integer num5 = this.cutiId;
        String str7 = this.fileLampiran;
        StringBuilder sb = new StringBuilder("DataPostAjukanCuti(cutiKategoriId=");
        sb.append(num);
        sb.append(", tglAwal=");
        sb.append(str);
        sb.append(", tglAkhir=");
        c.p(sb, str2, ", keterangan=", str3, ", kStatus=");
        sb.append(num2);
        sb.append(", lampiran=");
        sb.append(str4);
        sb.append(", jumlah=");
        sb.append(num3);
        sb.append(", userId=");
        sb.append(num4);
        sb.append(", updatedAt=");
        c.p(sb, str5, ", createdAt=", str6, ", cutiId=");
        sb.append(num5);
        sb.append(", fileLampiran=");
        sb.append(str7);
        sb.append(")");
        return sb.toString();
    }

    public DataPostAjukanCuti(Integer num, String str, String str2, String str3, Integer num2, String str4, Integer num3, Integer num4, String str5, String str6, Integer num5, String str7) {
        this.cutiKategoriId = num;
        this.tglAwal = str;
        this.tglAkhir = str2;
        this.keterangan = str3;
        this.kStatus = num2;
        this.lampiran = str4;
        this.jumlah = num3;
        this.userId = num4;
        this.updatedAt = str5;
        this.createdAt = str6;
        this.cutiId = num5;
        this.fileLampiran = str7;
    }

    /* JADX WARNING: Illegal instructions before constructor call */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public /* synthetic */ DataPostAjukanCuti(java.lang.Integer r14, java.lang.String r15, java.lang.String r16, java.lang.String r17, java.lang.Integer r18, java.lang.String r19, java.lang.Integer r20, java.lang.Integer r21, java.lang.String r22, java.lang.String r23, java.lang.Integer r24, java.lang.String r25, int r26, kotlin.jvm.internal.e r27) {
        /*
            r13 = this;
            r0 = r26
            r1 = r0 & 1
            r2 = 0
            if (r1 == 0) goto L_0x0009
            r1 = r2
            goto L_0x000a
        L_0x0009:
            r1 = r14
        L_0x000a:
            r3 = r0 & 2
            if (r3 == 0) goto L_0x0010
            r3 = r2
            goto L_0x0011
        L_0x0010:
            r3 = r15
        L_0x0011:
            r4 = r0 & 4
            if (r4 == 0) goto L_0x0017
            r4 = r2
            goto L_0x0019
        L_0x0017:
            r4 = r16
        L_0x0019:
            r5 = r0 & 8
            if (r5 == 0) goto L_0x001f
            r5 = r2
            goto L_0x0021
        L_0x001f:
            r5 = r17
        L_0x0021:
            r6 = r0 & 16
            if (r6 == 0) goto L_0x0027
            r6 = r2
            goto L_0x0029
        L_0x0027:
            r6 = r18
        L_0x0029:
            r7 = r0 & 32
            if (r7 == 0) goto L_0x002f
            r7 = r2
            goto L_0x0031
        L_0x002f:
            r7 = r19
        L_0x0031:
            r8 = r0 & 64
            if (r8 == 0) goto L_0x0037
            r8 = r2
            goto L_0x0039
        L_0x0037:
            r8 = r20
        L_0x0039:
            r9 = r0 & 128(0x80, float:1.794E-43)
            if (r9 == 0) goto L_0x003f
            r9 = r2
            goto L_0x0041
        L_0x003f:
            r9 = r21
        L_0x0041:
            r10 = r0 & 256(0x100, float:3.59E-43)
            if (r10 == 0) goto L_0x0047
            r10 = r2
            goto L_0x0049
        L_0x0047:
            r10 = r22
        L_0x0049:
            r11 = r0 & 512(0x200, float:7.175E-43)
            if (r11 == 0) goto L_0x004f
            r11 = r2
            goto L_0x0051
        L_0x004f:
            r11 = r23
        L_0x0051:
            r12 = r0 & 1024(0x400, float:1.435E-42)
            if (r12 == 0) goto L_0x0057
            r12 = r2
            goto L_0x0059
        L_0x0057:
            r12 = r24
        L_0x0059:
            r0 = r0 & 2048(0x800, float:2.87E-42)
            if (r0 == 0) goto L_0x005e
            goto L_0x0060
        L_0x005e:
            r2 = r25
        L_0x0060:
            r14 = r13
            r15 = r1
            r16 = r3
            r17 = r4
            r18 = r5
            r19 = r6
            r20 = r7
            r21 = r8
            r22 = r9
            r23 = r10
            r24 = r11
            r25 = r12
            r26 = r2
            r14.<init>(r15, r16, r17, r18, r19, r20, r21, r22, r23, r24, r25, r26)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: id.masook.masookpersonal.data.remote.models.cuti.DataPostAjukanCuti.<init>(java.lang.Integer, java.lang.String, java.lang.String, java.lang.String, java.lang.Integer, java.lang.String, java.lang.Integer, java.lang.Integer, java.lang.String, java.lang.String, java.lang.Integer, java.lang.String, int, kotlin.jvm.internal.e):void");
    }
}
