package id.masook.masookpersonal.data.remote.models.cuti;

import T4.b;
import java.util.ArrayList;
import kotlin.jvm.internal.e;
import kotlin.jvm.internal.k;

public final class DataDetailCuti {
    @b("created_at")
    private final String createdAt;
    @b("cuti_id")
    private final Integer cutiId;
    @b("cuti_kategori")
    private final CutiKategori cutiKategori;
    @b("cuti_kategori_id")
    private final Integer cutiKategoriId;
    @b("file_lampiran")
    private final Object fileLampiran;
    @b("is_deleted")
    private final Integer isDeleted;
    @b("jumlah")
    private final Integer jumlah;
    @b("k_status")
    private final Integer kStatus;
    @b("keterangan")
    private final String keterangan;
    @b("lampiran")
    private final Object lampiran;
    @b("petugas_setujus")
    private final ArrayList<PetugasSetujuCutiItem> petugasSetujus;
    @b("tgl_akhir")
    private final String tglAkhir;
    @b("tgl_awal")
    private final String tglAwal;
    @b("tingkat")
    private final Object tingkat;
    @b("updated_at")
    private final String updatedAt;
    @b("user_id")
    private final Integer userId;
    @b("users")
    private final UserDataCuti users;
    @b("wkt_ajuan")
    private final String wktAjuan;

    public DataDetailCuti() {
        this((String) null, (String) null, (String) null, (ArrayList) null, (Object) null, (UserDataCuti) null, (Integer) null, (Object) null, (Integer) null, (CutiKategori) null, (Integer) null, (String) null, (Integer) null, (String) null, (Object) null, (Integer) null, (Integer) null, (String) null, 262143, (e) null);
    }

    public static /* synthetic */ DataDetailCuti copy$default(DataDetailCuti dataDetailCuti, String str, String str2, String str3, ArrayList arrayList, Object obj, UserDataCuti userDataCuti, Integer num, Object obj2, Integer num2, CutiKategori cutiKategori2, Integer num3, String str4, Integer num4, String str5, Object obj3, Integer num5, Integer num6, String str6, int i6, Object obj4) {
        DataDetailCuti dataDetailCuti2 = dataDetailCuti;
        int i9 = i6;
        return dataDetailCuti.copy((i9 & 1) != 0 ? dataDetailCuti2.tglAkhir : str, (i9 & 2) != 0 ? dataDetailCuti2.keterangan : str2, (i9 & 4) != 0 ? dataDetailCuti2.createdAt : str3, (i9 & 8) != 0 ? dataDetailCuti2.petugasSetujus : arrayList, (i9 & 16) != 0 ? dataDetailCuti2.tingkat : obj, (i9 & 32) != 0 ? dataDetailCuti2.users : userDataCuti, (i9 & 64) != 0 ? dataDetailCuti2.cutiId : num, (i9 & 128) != 0 ? dataDetailCuti2.fileLampiran : obj2, (i9 & 256) != 0 ? dataDetailCuti2.isDeleted : num2, (i9 & 512) != 0 ? dataDetailCuti2.cutiKategori : cutiKategori2, (i9 & 1024) != 0 ? dataDetailCuti2.jumlah : num3, (i9 & 2048) != 0 ? dataDetailCuti2.updatedAt : str4, (i9 & 4096) != 0 ? dataDetailCuti2.userId : num4, (i9 & 8192) != 0 ? dataDetailCuti2.tglAwal : str5, (i9 & 16384) != 0 ? dataDetailCuti2.lampiran : obj3, (i9 & 32768) != 0 ? dataDetailCuti2.cutiKategoriId : num5, (i9 & 65536) != 0 ? dataDetailCuti2.kStatus : num6, (i9 & 131072) != 0 ? dataDetailCuti2.wktAjuan : str6);
    }

    public final String component1() {
        return this.tglAkhir;
    }

    public final CutiKategori component10() {
        return this.cutiKategori;
    }

    public final Integer component11() {
        return this.jumlah;
    }

    public final String component12() {
        return this.updatedAt;
    }

    public final Integer component13() {
        return this.userId;
    }

    public final String component14() {
        return this.tglAwal;
    }

    public final Object component15() {
        return this.lampiran;
    }

    public final Integer component16() {
        return this.cutiKategoriId;
    }

    public final Integer component17() {
        return this.kStatus;
    }

    public final String component18() {
        return this.wktAjuan;
    }

    public final String component2() {
        return this.keterangan;
    }

    public final String component3() {
        return this.createdAt;
    }

    public final ArrayList<PetugasSetujuCutiItem> component4() {
        return this.petugasSetujus;
    }

    public final Object component5() {
        return this.tingkat;
    }

    public final UserDataCuti component6() {
        return this.users;
    }

    public final Integer component7() {
        return this.cutiId;
    }

    public final Object component8() {
        return this.fileLampiran;
    }

    public final Integer component9() {
        return this.isDeleted;
    }

    public final DataDetailCuti copy(String str, String str2, String str3, ArrayList<PetugasSetujuCutiItem> arrayList, Object obj, UserDataCuti userDataCuti, Integer num, Object obj2, Integer num2, CutiKategori cutiKategori2, Integer num3, String str4, Integer num4, String str5, Object obj3, Integer num5, Integer num6, String str6) {
        return new DataDetailCuti(str, str2, str3, arrayList, obj, userDataCuti, num, obj2, num2, cutiKategori2, num3, str4, num4, str5, obj3, num5, num6, str6);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof DataDetailCuti)) {
            return false;
        }
        DataDetailCuti dataDetailCuti = (DataDetailCuti) obj;
        return k.a(this.tglAkhir, dataDetailCuti.tglAkhir) && k.a(this.keterangan, dataDetailCuti.keterangan) && k.a(this.createdAt, dataDetailCuti.createdAt) && k.a(this.petugasSetujus, dataDetailCuti.petugasSetujus) && k.a(this.tingkat, dataDetailCuti.tingkat) && k.a(this.users, dataDetailCuti.users) && k.a(this.cutiId, dataDetailCuti.cutiId) && k.a(this.fileLampiran, dataDetailCuti.fileLampiran) && k.a(this.isDeleted, dataDetailCuti.isDeleted) && k.a(this.cutiKategori, dataDetailCuti.cutiKategori) && k.a(this.jumlah, dataDetailCuti.jumlah) && k.a(this.updatedAt, dataDetailCuti.updatedAt) && k.a(this.userId, dataDetailCuti.userId) && k.a(this.tglAwal, dataDetailCuti.tglAwal) && k.a(this.lampiran, dataDetailCuti.lampiran) && k.a(this.cutiKategoriId, dataDetailCuti.cutiKategoriId) && k.a(this.kStatus, dataDetailCuti.kStatus) && k.a(this.wktAjuan, dataDetailCuti.wktAjuan);
    }

    public final String getCreatedAt() {
        return this.createdAt;
    }

    public final Integer getCutiId() {
        return this.cutiId;
    }

    public final CutiKategori getCutiKategori() {
        return this.cutiKategori;
    }

    public final Integer getCutiKategoriId() {
        return this.cutiKategoriId;
    }

    public final Object getFileLampiran() {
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

    public final Object getLampiran() {
        return this.lampiran;
    }

    public final ArrayList<PetugasSetujuCutiItem> getPetugasSetujus() {
        return this.petugasSetujus;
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

    public final String getUpdatedAt() {
        return this.updatedAt;
    }

    public final Integer getUserId() {
        return this.userId;
    }

    public final UserDataCuti getUsers() {
        return this.users;
    }

    public final String getWktAjuan() {
        return this.wktAjuan;
    }

    public int hashCode() {
        String str = this.tglAkhir;
        int i6 = 0;
        int hashCode = (str == null ? 0 : str.hashCode()) * 31;
        String str2 = this.keterangan;
        int hashCode2 = (hashCode + (str2 == null ? 0 : str2.hashCode())) * 31;
        String str3 = this.createdAt;
        int hashCode3 = (hashCode2 + (str3 == null ? 0 : str3.hashCode())) * 31;
        ArrayList<PetugasSetujuCutiItem> arrayList = this.petugasSetujus;
        int hashCode4 = (hashCode3 + (arrayList == null ? 0 : arrayList.hashCode())) * 31;
        Object obj = this.tingkat;
        int hashCode5 = (hashCode4 + (obj == null ? 0 : obj.hashCode())) * 31;
        UserDataCuti userDataCuti = this.users;
        int hashCode6 = (hashCode5 + (userDataCuti == null ? 0 : userDataCuti.hashCode())) * 31;
        Integer num = this.cutiId;
        int hashCode7 = (hashCode6 + (num == null ? 0 : num.hashCode())) * 31;
        Object obj2 = this.fileLampiran;
        int hashCode8 = (hashCode7 + (obj2 == null ? 0 : obj2.hashCode())) * 31;
        Integer num2 = this.isDeleted;
        int hashCode9 = (hashCode8 + (num2 == null ? 0 : num2.hashCode())) * 31;
        CutiKategori cutiKategori2 = this.cutiKategori;
        int hashCode10 = (hashCode9 + (cutiKategori2 == null ? 0 : cutiKategori2.hashCode())) * 31;
        Integer num3 = this.jumlah;
        int hashCode11 = (hashCode10 + (num3 == null ? 0 : num3.hashCode())) * 31;
        String str4 = this.updatedAt;
        int hashCode12 = (hashCode11 + (str4 == null ? 0 : str4.hashCode())) * 31;
        Integer num4 = this.userId;
        int hashCode13 = (hashCode12 + (num4 == null ? 0 : num4.hashCode())) * 31;
        String str5 = this.tglAwal;
        int hashCode14 = (hashCode13 + (str5 == null ? 0 : str5.hashCode())) * 31;
        Object obj3 = this.lampiran;
        int hashCode15 = (hashCode14 + (obj3 == null ? 0 : obj3.hashCode())) * 31;
        Integer num5 = this.cutiKategoriId;
        int hashCode16 = (hashCode15 + (num5 == null ? 0 : num5.hashCode())) * 31;
        Integer num6 = this.kStatus;
        int hashCode17 = (hashCode16 + (num6 == null ? 0 : num6.hashCode())) * 31;
        String str6 = this.wktAjuan;
        if (str6 != null) {
            i6 = str6.hashCode();
        }
        return hashCode17 + i6;
    }

    public final Integer isDeleted() {
        return this.isDeleted;
    }

    public String toString() {
        String str = this.tglAkhir;
        String str2 = this.keterangan;
        String str3 = this.createdAt;
        ArrayList<PetugasSetujuCutiItem> arrayList = this.petugasSetujus;
        Object obj = this.tingkat;
        UserDataCuti userDataCuti = this.users;
        Integer num = this.cutiId;
        Object obj2 = this.fileLampiran;
        Integer num2 = this.isDeleted;
        CutiKategori cutiKategori2 = this.cutiKategori;
        Integer num3 = this.jumlah;
        String str4 = this.updatedAt;
        Integer num4 = this.userId;
        String str5 = this.tglAwal;
        Object obj3 = this.lampiran;
        Integer num5 = this.cutiKategoriId;
        Integer num6 = this.kStatus;
        return "DataDetailCuti(tglAkhir=" + str + ", keterangan=" + str2 + ", createdAt=" + str3 + ", petugasSetujus=" + arrayList + ", tingkat=" + obj + ", users=" + userDataCuti + ", cutiId=" + num + ", fileLampiran=" + obj2 + ", isDeleted=" + num2 + ", cutiKategori=" + cutiKategori2 + ", jumlah=" + num3 + ", updatedAt=" + str4 + ", userId=" + num4 + ", tglAwal=" + str5 + ", lampiran=" + obj3 + ", cutiKategoriId=" + num5 + ", kStatus=" + num6 + ", wktAjuan=" + this.wktAjuan + ")";
    }

    public DataDetailCuti(String str, String str2, String str3, ArrayList<PetugasSetujuCutiItem> arrayList, Object obj, UserDataCuti userDataCuti, Integer num, Object obj2, Integer num2, CutiKategori cutiKategori2, Integer num3, String str4, Integer num4, String str5, Object obj3, Integer num5, Integer num6, String str6) {
        this.tglAkhir = str;
        this.keterangan = str2;
        this.createdAt = str3;
        this.petugasSetujus = arrayList;
        this.tingkat = obj;
        this.users = userDataCuti;
        this.cutiId = num;
        this.fileLampiran = obj2;
        this.isDeleted = num2;
        this.cutiKategori = cutiKategori2;
        this.jumlah = num3;
        this.updatedAt = str4;
        this.userId = num4;
        this.tglAwal = str5;
        this.lampiran = obj3;
        this.cutiKategoriId = num5;
        this.kStatus = num6;
        this.wktAjuan = str6;
    }

    /* JADX WARNING: Illegal instructions before constructor call */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public /* synthetic */ DataDetailCuti(java.lang.String r20, java.lang.String r21, java.lang.String r22, java.util.ArrayList r23, java.lang.Object r24, id.masook.masookpersonal.data.remote.models.cuti.UserDataCuti r25, java.lang.Integer r26, java.lang.Object r27, java.lang.Integer r28, id.masook.masookpersonal.data.remote.models.cuti.CutiKategori r29, java.lang.Integer r30, java.lang.String r31, java.lang.Integer r32, java.lang.String r33, java.lang.Object r34, java.lang.Integer r35, java.lang.Integer r36, java.lang.String r37, int r38, kotlin.jvm.internal.e r39) {
        /*
            r19 = this;
            r0 = r38
            r1 = r0 & 1
            if (r1 == 0) goto L_0x0008
            r1 = 0
            goto L_0x000a
        L_0x0008:
            r1 = r20
        L_0x000a:
            r3 = r0 & 2
            if (r3 == 0) goto L_0x0010
            r3 = 0
            goto L_0x0012
        L_0x0010:
            r3 = r21
        L_0x0012:
            r4 = r0 & 4
            if (r4 == 0) goto L_0x0018
            r4 = 0
            goto L_0x001a
        L_0x0018:
            r4 = r22
        L_0x001a:
            r5 = r0 & 8
            if (r5 == 0) goto L_0x0020
            r5 = 0
            goto L_0x0022
        L_0x0020:
            r5 = r23
        L_0x0022:
            r6 = r0 & 16
            if (r6 == 0) goto L_0x0028
            r6 = 0
            goto L_0x002a
        L_0x0028:
            r6 = r24
        L_0x002a:
            r7 = r0 & 32
            if (r7 == 0) goto L_0x0030
            r7 = 0
            goto L_0x0032
        L_0x0030:
            r7 = r25
        L_0x0032:
            r8 = r0 & 64
            if (r8 == 0) goto L_0x0038
            r8 = 0
            goto L_0x003a
        L_0x0038:
            r8 = r26
        L_0x003a:
            r9 = r0 & 128(0x80, float:1.794E-43)
            if (r9 == 0) goto L_0x0040
            r9 = 0
            goto L_0x0042
        L_0x0040:
            r9 = r27
        L_0x0042:
            r10 = r0 & 256(0x100, float:3.59E-43)
            if (r10 == 0) goto L_0x0048
            r10 = 0
            goto L_0x004a
        L_0x0048:
            r10 = r28
        L_0x004a:
            r11 = r0 & 512(0x200, float:7.175E-43)
            if (r11 == 0) goto L_0x0050
            r11 = 0
            goto L_0x0052
        L_0x0050:
            r11 = r29
        L_0x0052:
            r12 = r0 & 1024(0x400, float:1.435E-42)
            if (r12 == 0) goto L_0x0058
            r12 = 0
            goto L_0x005a
        L_0x0058:
            r12 = r30
        L_0x005a:
            r13 = r0 & 2048(0x800, float:2.87E-42)
            if (r13 == 0) goto L_0x0060
            r13 = 0
            goto L_0x0062
        L_0x0060:
            r13 = r31
        L_0x0062:
            r14 = r0 & 4096(0x1000, float:5.74E-42)
            if (r14 == 0) goto L_0x0068
            r14 = 0
            goto L_0x006a
        L_0x0068:
            r14 = r32
        L_0x006a:
            r15 = r0 & 8192(0x2000, float:1.14794E-41)
            if (r15 == 0) goto L_0x0070
            r15 = 0
            goto L_0x0072
        L_0x0070:
            r15 = r33
        L_0x0072:
            r2 = r0 & 16384(0x4000, float:2.2959E-41)
            if (r2 == 0) goto L_0x0078
            r2 = 0
            goto L_0x007a
        L_0x0078:
            r2 = r34
        L_0x007a:
            r16 = 32768(0x8000, float:4.5918E-41)
            r16 = r0 & r16
            if (r16 == 0) goto L_0x0084
            r16 = 0
            goto L_0x0086
        L_0x0084:
            r16 = r35
        L_0x0086:
            r17 = 65536(0x10000, float:9.18355E-41)
            r17 = r0 & r17
            if (r17 == 0) goto L_0x008f
            r17 = 0
            goto L_0x0091
        L_0x008f:
            r17 = r36
        L_0x0091:
            r18 = 131072(0x20000, float:1.83671E-40)
            r0 = r0 & r18
            if (r0 == 0) goto L_0x0099
            r0 = 0
            goto L_0x009b
        L_0x0099:
            r0 = r37
        L_0x009b:
            r20 = r19
            r21 = r1
            r22 = r3
            r23 = r4
            r24 = r5
            r25 = r6
            r26 = r7
            r27 = r8
            r28 = r9
            r29 = r10
            r30 = r11
            r31 = r12
            r32 = r13
            r33 = r14
            r34 = r15
            r35 = r2
            r36 = r16
            r37 = r17
            r38 = r0
            r20.<init>(r21, r22, r23, r24, r25, r26, r27, r28, r29, r30, r31, r32, r33, r34, r35, r36, r37, r38)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: id.masook.masookpersonal.data.remote.models.cuti.DataDetailCuti.<init>(java.lang.String, java.lang.String, java.lang.String, java.util.ArrayList, java.lang.Object, id.masook.masookpersonal.data.remote.models.cuti.UserDataCuti, java.lang.Integer, java.lang.Object, java.lang.Integer, id.masook.masookpersonal.data.remote.models.cuti.CutiKategori, java.lang.Integer, java.lang.String, java.lang.Integer, java.lang.String, java.lang.Object, java.lang.Integer, java.lang.Integer, java.lang.String, int, kotlin.jvm.internal.e):void");
    }
}
