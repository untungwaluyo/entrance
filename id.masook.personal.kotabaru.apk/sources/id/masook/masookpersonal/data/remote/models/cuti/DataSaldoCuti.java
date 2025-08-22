package id.masook.masookpersonal.data.remote.models.cuti;

import A1.c;
import T4.b;
import kotlin.jvm.internal.e;
import kotlin.jvm.internal.k;

public final class DataSaldoCuti {
    @b("cuti_kategori_id")
    private final Integer cutiKategoriId;
    @b("digunakan")
    private final Integer digunakan;
    @b("is_saldo")
    private final Integer isSaldo;
    @b("maks_ajuan")
    private final Integer maksAjuan;
    @b("nama")
    private final String nama;
    @b("singkat")
    private final String singkat;
    @b("sisa")
    private final Integer sisa;
    @b("tgl_mulai")
    private final Object tglMulai;
    @b("tgl_selesai")
    private final Object tglSelesai;
    @b("total")
    private final Integer total;

    public DataSaldoCuti() {
        this((Integer) null, (Integer) null, (String) null, (String) null, (Object) null, (Object) null, (Integer) null, (Integer) null, (Integer) null, (Integer) null, 1023, (e) null);
    }

    public static /* synthetic */ DataSaldoCuti copy$default(DataSaldoCuti dataSaldoCuti, Integer num, Integer num2, String str, String str2, Object obj, Object obj2, Integer num3, Integer num4, Integer num5, Integer num6, int i6, Object obj3) {
        DataSaldoCuti dataSaldoCuti2 = dataSaldoCuti;
        int i9 = i6;
        return dataSaldoCuti.copy((i9 & 1) != 0 ? dataSaldoCuti2.sisa : num, (i9 & 2) != 0 ? dataSaldoCuti2.total : num2, (i9 & 4) != 0 ? dataSaldoCuti2.nama : str, (i9 & 8) != 0 ? dataSaldoCuti2.singkat : str2, (i9 & 16) != 0 ? dataSaldoCuti2.tglMulai : obj, (i9 & 32) != 0 ? dataSaldoCuti2.tglSelesai : obj2, (i9 & 64) != 0 ? dataSaldoCuti2.digunakan : num3, (i9 & 128) != 0 ? dataSaldoCuti2.cutiKategoriId : num4, (i9 & 256) != 0 ? dataSaldoCuti2.maksAjuan : num5, (i9 & 512) != 0 ? dataSaldoCuti2.isSaldo : num6);
    }

    public final Integer component1() {
        return this.sisa;
    }

    public final Integer component10() {
        return this.isSaldo;
    }

    public final Integer component2() {
        return this.total;
    }

    public final String component3() {
        return this.nama;
    }

    public final String component4() {
        return this.singkat;
    }

    public final Object component5() {
        return this.tglMulai;
    }

    public final Object component6() {
        return this.tglSelesai;
    }

    public final Integer component7() {
        return this.digunakan;
    }

    public final Integer component8() {
        return this.cutiKategoriId;
    }

    public final Integer component9() {
        return this.maksAjuan;
    }

    public final DataSaldoCuti copy(Integer num, Integer num2, String str, String str2, Object obj, Object obj2, Integer num3, Integer num4, Integer num5, Integer num6) {
        return new DataSaldoCuti(num, num2, str, str2, obj, obj2, num3, num4, num5, num6);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof DataSaldoCuti)) {
            return false;
        }
        DataSaldoCuti dataSaldoCuti = (DataSaldoCuti) obj;
        return k.a(this.sisa, dataSaldoCuti.sisa) && k.a(this.total, dataSaldoCuti.total) && k.a(this.nama, dataSaldoCuti.nama) && k.a(this.singkat, dataSaldoCuti.singkat) && k.a(this.tglMulai, dataSaldoCuti.tglMulai) && k.a(this.tglSelesai, dataSaldoCuti.tglSelesai) && k.a(this.digunakan, dataSaldoCuti.digunakan) && k.a(this.cutiKategoriId, dataSaldoCuti.cutiKategoriId) && k.a(this.maksAjuan, dataSaldoCuti.maksAjuan) && k.a(this.isSaldo, dataSaldoCuti.isSaldo);
    }

    public final Integer getCutiKategoriId() {
        return this.cutiKategoriId;
    }

    public final Integer getDigunakan() {
        return this.digunakan;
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

    public final Integer getSisa() {
        return this.sisa;
    }

    public final Object getTglMulai() {
        return this.tglMulai;
    }

    public final Object getTglSelesai() {
        return this.tglSelesai;
    }

    public final Integer getTotal() {
        return this.total;
    }

    public int hashCode() {
        Integer num = this.sisa;
        int i6 = 0;
        int hashCode = (num == null ? 0 : num.hashCode()) * 31;
        Integer num2 = this.total;
        int hashCode2 = (hashCode + (num2 == null ? 0 : num2.hashCode())) * 31;
        String str = this.nama;
        int hashCode3 = (hashCode2 + (str == null ? 0 : str.hashCode())) * 31;
        String str2 = this.singkat;
        int hashCode4 = (hashCode3 + (str2 == null ? 0 : str2.hashCode())) * 31;
        Object obj = this.tglMulai;
        int hashCode5 = (hashCode4 + (obj == null ? 0 : obj.hashCode())) * 31;
        Object obj2 = this.tglSelesai;
        int hashCode6 = (hashCode5 + (obj2 == null ? 0 : obj2.hashCode())) * 31;
        Integer num3 = this.digunakan;
        int hashCode7 = (hashCode6 + (num3 == null ? 0 : num3.hashCode())) * 31;
        Integer num4 = this.cutiKategoriId;
        int hashCode8 = (hashCode7 + (num4 == null ? 0 : num4.hashCode())) * 31;
        Integer num5 = this.maksAjuan;
        int hashCode9 = (hashCode8 + (num5 == null ? 0 : num5.hashCode())) * 31;
        Integer num6 = this.isSaldo;
        if (num6 != null) {
            i6 = num6.hashCode();
        }
        return hashCode9 + i6;
    }

    public final Integer isSaldo() {
        return this.isSaldo;
    }

    public String toString() {
        Integer num = this.sisa;
        Integer num2 = this.total;
        String str = this.nama;
        String str2 = this.singkat;
        Object obj = this.tglMulai;
        Object obj2 = this.tglSelesai;
        Integer num3 = this.digunakan;
        Integer num4 = this.cutiKategoriId;
        Integer num5 = this.maksAjuan;
        Integer num6 = this.isSaldo;
        StringBuilder sb = new StringBuilder("DataSaldoCuti(sisa=");
        sb.append(num);
        sb.append(", total=");
        sb.append(num2);
        sb.append(", nama=");
        c.p(sb, str, ", singkat=", str2, ", tglMulai=");
        sb.append(obj);
        sb.append(", tglSelesai=");
        sb.append(obj2);
        sb.append(", digunakan=");
        sb.append(num3);
        sb.append(", cutiKategoriId=");
        sb.append(num4);
        sb.append(", maksAjuan=");
        sb.append(num5);
        sb.append(", isSaldo=");
        sb.append(num6);
        sb.append(")");
        return sb.toString();
    }

    public DataSaldoCuti(Integer num, Integer num2, String str, String str2, Object obj, Object obj2, Integer num3, Integer num4, Integer num5, Integer num6) {
        this.sisa = num;
        this.total = num2;
        this.nama = str;
        this.singkat = str2;
        this.tglMulai = obj;
        this.tglSelesai = obj2;
        this.digunakan = num3;
        this.cutiKategoriId = num4;
        this.maksAjuan = num5;
        this.isSaldo = num6;
    }

    /* JADX WARNING: Illegal instructions before constructor call */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public /* synthetic */ DataSaldoCuti(java.lang.Integer r12, java.lang.Integer r13, java.lang.String r14, java.lang.String r15, java.lang.Object r16, java.lang.Object r17, java.lang.Integer r18, java.lang.Integer r19, java.lang.Integer r20, java.lang.Integer r21, int r22, kotlin.jvm.internal.e r23) {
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
        throw new UnsupportedOperationException("Method not decompiled: id.masook.masookpersonal.data.remote.models.cuti.DataSaldoCuti.<init>(java.lang.Integer, java.lang.Integer, java.lang.String, java.lang.String, java.lang.Object, java.lang.Object, java.lang.Integer, java.lang.Integer, java.lang.Integer, java.lang.Integer, int, kotlin.jvm.internal.e):void");
    }
}
