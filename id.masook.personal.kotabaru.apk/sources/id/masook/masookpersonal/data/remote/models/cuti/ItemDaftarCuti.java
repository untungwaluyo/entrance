package id.masook.masookpersonal.data.remote.models.cuti;

import A1.c;
import T4.b;
import kotlin.jvm.internal.e;
import kotlin.jvm.internal.k;

public final class ItemDaftarCuti {
    @b("created_at")
    private final String created_at;
    @b("cuti_id")
    private final Integer cutiId;
    @b("file_lampiran")
    private final Object fileLampiran;
    @b("k_status")
    private final Integer kStatus;
    @b("keterangan")
    private final String keterangan;
    @b("lampiran")
    private final Object lampiran;
    @b("m_status")
    private final MStatusDaftarCuti mStatus;
    @b("nama")
    private final String nama;
    @b("tgl_akhir")
    private final String tglAkhir;
    @b("tgl_awal")
    private final String tglAwal;
    @b("tingkat")
    private final Object tingkat;

    public ItemDaftarCuti() {
        this((Integer) null, (String) null, (String) null, (Object) null, (String) null, (String) null, (String) null, (Object) null, (MStatusDaftarCuti) null, (Integer) null, (Object) null, 2047, (e) null);
    }

    public static /* synthetic */ ItemDaftarCuti copy$default(ItemDaftarCuti itemDaftarCuti, Integer num, String str, String str2, Object obj, String str3, String str4, String str5, Object obj2, MStatusDaftarCuti mStatusDaftarCuti, Integer num2, Object obj3, int i6, Object obj4) {
        ItemDaftarCuti itemDaftarCuti2 = itemDaftarCuti;
        int i9 = i6;
        return itemDaftarCuti.copy((i9 & 1) != 0 ? itemDaftarCuti2.cutiId : num, (i9 & 2) != 0 ? itemDaftarCuti2.tglAkhir : str, (i9 & 4) != 0 ? itemDaftarCuti2.keterangan : str2, (i9 & 8) != 0 ? itemDaftarCuti2.fileLampiran : obj, (i9 & 16) != 0 ? itemDaftarCuti2.nama : str3, (i9 & 32) != 0 ? itemDaftarCuti2.tglAwal : str4, (i9 & 64) != 0 ? itemDaftarCuti2.created_at : str5, (i9 & 128) != 0 ? itemDaftarCuti2.lampiran : obj2, (i9 & 256) != 0 ? itemDaftarCuti2.mStatus : mStatusDaftarCuti, (i9 & 512) != 0 ? itemDaftarCuti2.kStatus : num2, (i9 & 1024) != 0 ? itemDaftarCuti2.tingkat : obj3);
    }

    public final Integer component1() {
        return this.cutiId;
    }

    public final Integer component10() {
        return this.kStatus;
    }

    public final Object component11() {
        return this.tingkat;
    }

    public final String component2() {
        return this.tglAkhir;
    }

    public final String component3() {
        return this.keterangan;
    }

    public final Object component4() {
        return this.fileLampiran;
    }

    public final String component5() {
        return this.nama;
    }

    public final String component6() {
        return this.tglAwal;
    }

    public final String component7() {
        return this.created_at;
    }

    public final Object component8() {
        return this.lampiran;
    }

    public final MStatusDaftarCuti component9() {
        return this.mStatus;
    }

    public final ItemDaftarCuti copy(Integer num, String str, String str2, Object obj, String str3, String str4, String str5, Object obj2, MStatusDaftarCuti mStatusDaftarCuti, Integer num2, Object obj3) {
        return new ItemDaftarCuti(num, str, str2, obj, str3, str4, str5, obj2, mStatusDaftarCuti, num2, obj3);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof ItemDaftarCuti)) {
            return false;
        }
        ItemDaftarCuti itemDaftarCuti = (ItemDaftarCuti) obj;
        return k.a(this.cutiId, itemDaftarCuti.cutiId) && k.a(this.tglAkhir, itemDaftarCuti.tglAkhir) && k.a(this.keterangan, itemDaftarCuti.keterangan) && k.a(this.fileLampiran, itemDaftarCuti.fileLampiran) && k.a(this.nama, itemDaftarCuti.nama) && k.a(this.tglAwal, itemDaftarCuti.tglAwal) && k.a(this.created_at, itemDaftarCuti.created_at) && k.a(this.lampiran, itemDaftarCuti.lampiran) && k.a(this.mStatus, itemDaftarCuti.mStatus) && k.a(this.kStatus, itemDaftarCuti.kStatus) && k.a(this.tingkat, itemDaftarCuti.tingkat);
    }

    public final String getCreated_at() {
        return this.created_at;
    }

    public final Integer getCutiId() {
        return this.cutiId;
    }

    public final Object getFileLampiran() {
        return this.fileLampiran;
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

    public final MStatusDaftarCuti getMStatus() {
        return this.mStatus;
    }

    public final String getNama() {
        return this.nama;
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

    public int hashCode() {
        Integer num = this.cutiId;
        int i6 = 0;
        int hashCode = (num == null ? 0 : num.hashCode()) * 31;
        String str = this.tglAkhir;
        int hashCode2 = (hashCode + (str == null ? 0 : str.hashCode())) * 31;
        String str2 = this.keterangan;
        int hashCode3 = (hashCode2 + (str2 == null ? 0 : str2.hashCode())) * 31;
        Object obj = this.fileLampiran;
        int hashCode4 = (hashCode3 + (obj == null ? 0 : obj.hashCode())) * 31;
        String str3 = this.nama;
        int hashCode5 = (hashCode4 + (str3 == null ? 0 : str3.hashCode())) * 31;
        String str4 = this.tglAwal;
        int hashCode6 = (hashCode5 + (str4 == null ? 0 : str4.hashCode())) * 31;
        String str5 = this.created_at;
        int hashCode7 = (hashCode6 + (str5 == null ? 0 : str5.hashCode())) * 31;
        Object obj2 = this.lampiran;
        int hashCode8 = (hashCode7 + (obj2 == null ? 0 : obj2.hashCode())) * 31;
        MStatusDaftarCuti mStatusDaftarCuti = this.mStatus;
        int hashCode9 = (hashCode8 + (mStatusDaftarCuti == null ? 0 : mStatusDaftarCuti.hashCode())) * 31;
        Integer num2 = this.kStatus;
        int hashCode10 = (hashCode9 + (num2 == null ? 0 : num2.hashCode())) * 31;
        Object obj3 = this.tingkat;
        if (obj3 != null) {
            i6 = obj3.hashCode();
        }
        return hashCode10 + i6;
    }

    public String toString() {
        Integer num = this.cutiId;
        String str = this.tglAkhir;
        String str2 = this.keterangan;
        Object obj = this.fileLampiran;
        String str3 = this.nama;
        String str4 = this.tglAwal;
        String str5 = this.created_at;
        Object obj2 = this.lampiran;
        MStatusDaftarCuti mStatusDaftarCuti = this.mStatus;
        Integer num2 = this.kStatus;
        Object obj3 = this.tingkat;
        StringBuilder sb = new StringBuilder("ItemDaftarCuti(cutiId=");
        sb.append(num);
        sb.append(", tglAkhir=");
        sb.append(str);
        sb.append(", keterangan=");
        sb.append(str2);
        sb.append(", fileLampiran=");
        sb.append(obj);
        sb.append(", nama=");
        c.p(sb, str3, ", tglAwal=", str4, ", created_at=");
        sb.append(str5);
        sb.append(", lampiran=");
        sb.append(obj2);
        sb.append(", mStatus=");
        sb.append(mStatusDaftarCuti);
        sb.append(", kStatus=");
        sb.append(num2);
        sb.append(", tingkat=");
        sb.append(obj3);
        sb.append(")");
        return sb.toString();
    }

    public ItemDaftarCuti(Integer num, String str, String str2, Object obj, String str3, String str4, String str5, Object obj2, MStatusDaftarCuti mStatusDaftarCuti, Integer num2, Object obj3) {
        this.cutiId = num;
        this.tglAkhir = str;
        this.keterangan = str2;
        this.fileLampiran = obj;
        this.nama = str3;
        this.tglAwal = str4;
        this.created_at = str5;
        this.lampiran = obj2;
        this.mStatus = mStatusDaftarCuti;
        this.kStatus = num2;
        this.tingkat = obj3;
    }

    /* JADX WARNING: Illegal instructions before constructor call */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public /* synthetic */ ItemDaftarCuti(java.lang.Integer r13, java.lang.String r14, java.lang.String r15, java.lang.Object r16, java.lang.String r17, java.lang.String r18, java.lang.String r19, java.lang.Object r20, id.masook.masookpersonal.data.remote.models.cuti.MStatusDaftarCuti r21, java.lang.Integer r22, java.lang.Object r23, int r24, kotlin.jvm.internal.e r25) {
        /*
            r12 = this;
            r0 = r24
            r1 = r0 & 1
            r2 = 0
            if (r1 == 0) goto L_0x0009
            r1 = r2
            goto L_0x000a
        L_0x0009:
            r1 = r13
        L_0x000a:
            r3 = r0 & 2
            if (r3 == 0) goto L_0x0010
            r3 = r2
            goto L_0x0011
        L_0x0010:
            r3 = r14
        L_0x0011:
            r4 = r0 & 4
            if (r4 == 0) goto L_0x0017
            r4 = r2
            goto L_0x0018
        L_0x0017:
            r4 = r15
        L_0x0018:
            r5 = r0 & 8
            if (r5 == 0) goto L_0x001e
            r5 = r2
            goto L_0x0020
        L_0x001e:
            r5 = r16
        L_0x0020:
            r6 = r0 & 16
            if (r6 == 0) goto L_0x0026
            r6 = r2
            goto L_0x0028
        L_0x0026:
            r6 = r17
        L_0x0028:
            r7 = r0 & 32
            if (r7 == 0) goto L_0x002e
            r7 = r2
            goto L_0x0030
        L_0x002e:
            r7 = r18
        L_0x0030:
            r8 = r0 & 64
            if (r8 == 0) goto L_0x0036
            r8 = r2
            goto L_0x0038
        L_0x0036:
            r8 = r19
        L_0x0038:
            r9 = r0 & 128(0x80, float:1.794E-43)
            if (r9 == 0) goto L_0x003e
            r9 = r2
            goto L_0x0040
        L_0x003e:
            r9 = r20
        L_0x0040:
            r10 = r0 & 256(0x100, float:3.59E-43)
            if (r10 == 0) goto L_0x0046
            r10 = r2
            goto L_0x0048
        L_0x0046:
            r10 = r21
        L_0x0048:
            r11 = r0 & 512(0x200, float:7.175E-43)
            if (r11 == 0) goto L_0x004e
            r11 = r2
            goto L_0x0050
        L_0x004e:
            r11 = r22
        L_0x0050:
            r0 = r0 & 1024(0x400, float:1.435E-42)
            if (r0 == 0) goto L_0x0055
            goto L_0x0057
        L_0x0055:
            r2 = r23
        L_0x0057:
            r13 = r12
            r14 = r1
            r15 = r3
            r16 = r4
            r17 = r5
            r18 = r6
            r19 = r7
            r20 = r8
            r21 = r9
            r22 = r10
            r23 = r11
            r24 = r2
            r13.<init>(r14, r15, r16, r17, r18, r19, r20, r21, r22, r23, r24)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: id.masook.masookpersonal.data.remote.models.cuti.ItemDaftarCuti.<init>(java.lang.Integer, java.lang.String, java.lang.String, java.lang.Object, java.lang.String, java.lang.String, java.lang.String, java.lang.Object, id.masook.masookpersonal.data.remote.models.cuti.MStatusDaftarCuti, java.lang.Integer, java.lang.Object, int, kotlin.jvm.internal.e):void");
    }
}
