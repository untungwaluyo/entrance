package id.masook.masookpersonal.data.remote.responses;

import T4.b;
import kotlin.jvm.internal.e;
import kotlin.jvm.internal.k;

public final class DataStatistikCuti {
    @b("dibatalkan")
    private final Integer dibatalkan;
    @b("disetujui")
    private final Integer disetujui;
    @b("ditolak")
    private final Integer ditolak;
    @b("menunggu")
    private final Integer menunggu;
    @b("semua")
    private final Integer semua;

    public DataStatistikCuti() {
        this((Integer) null, (Integer) null, (Integer) null, (Integer) null, (Integer) null, 31, (e) null);
    }

    public static /* synthetic */ DataStatistikCuti copy$default(DataStatistikCuti dataStatistikCuti, Integer num, Integer num2, Integer num3, Integer num4, Integer num5, int i6, Object obj) {
        if ((i6 & 1) != 0) {
            num = dataStatistikCuti.disetujui;
        }
        if ((i6 & 2) != 0) {
            num2 = dataStatistikCuti.dibatalkan;
        }
        Integer num6 = num2;
        if ((i6 & 4) != 0) {
            num3 = dataStatistikCuti.semua;
        }
        Integer num7 = num3;
        if ((i6 & 8) != 0) {
            num4 = dataStatistikCuti.ditolak;
        }
        Integer num8 = num4;
        if ((i6 & 16) != 0) {
            num5 = dataStatistikCuti.menunggu;
        }
        return dataStatistikCuti.copy(num, num6, num7, num8, num5);
    }

    public final Integer component1() {
        return this.disetujui;
    }

    public final Integer component2() {
        return this.dibatalkan;
    }

    public final Integer component3() {
        return this.semua;
    }

    public final Integer component4() {
        return this.ditolak;
    }

    public final Integer component5() {
        return this.menunggu;
    }

    public final DataStatistikCuti copy(Integer num, Integer num2, Integer num3, Integer num4, Integer num5) {
        return new DataStatistikCuti(num, num2, num3, num4, num5);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof DataStatistikCuti)) {
            return false;
        }
        DataStatistikCuti dataStatistikCuti = (DataStatistikCuti) obj;
        return k.a(this.disetujui, dataStatistikCuti.disetujui) && k.a(this.dibatalkan, dataStatistikCuti.dibatalkan) && k.a(this.semua, dataStatistikCuti.semua) && k.a(this.ditolak, dataStatistikCuti.ditolak) && k.a(this.menunggu, dataStatistikCuti.menunggu);
    }

    public final Integer getDibatalkan() {
        return this.dibatalkan;
    }

    public final Integer getDisetujui() {
        return this.disetujui;
    }

    public final Integer getDitolak() {
        return this.ditolak;
    }

    public final Integer getMenunggu() {
        return this.menunggu;
    }

    public final Integer getSemua() {
        return this.semua;
    }

    public int hashCode() {
        Integer num = this.disetujui;
        int i6 = 0;
        int hashCode = (num == null ? 0 : num.hashCode()) * 31;
        Integer num2 = this.dibatalkan;
        int hashCode2 = (hashCode + (num2 == null ? 0 : num2.hashCode())) * 31;
        Integer num3 = this.semua;
        int hashCode3 = (hashCode2 + (num3 == null ? 0 : num3.hashCode())) * 31;
        Integer num4 = this.ditolak;
        int hashCode4 = (hashCode3 + (num4 == null ? 0 : num4.hashCode())) * 31;
        Integer num5 = this.menunggu;
        if (num5 != null) {
            i6 = num5.hashCode();
        }
        return hashCode4 + i6;
    }

    public String toString() {
        Integer num = this.disetujui;
        Integer num2 = this.dibatalkan;
        Integer num3 = this.semua;
        Integer num4 = this.ditolak;
        Integer num5 = this.menunggu;
        return "DataStatistikCuti(disetujui=" + num + ", dibatalkan=" + num2 + ", semua=" + num3 + ", ditolak=" + num4 + ", menunggu=" + num5 + ")";
    }

    public DataStatistikCuti(Integer num, Integer num2, Integer num3, Integer num4, Integer num5) {
        this.disetujui = num;
        this.dibatalkan = num2;
        this.semua = num3;
        this.ditolak = num4;
        this.menunggu = num5;
    }

    /* JADX WARNING: Illegal instructions before constructor call */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public /* synthetic */ DataStatistikCuti(java.lang.Integer r5, java.lang.Integer r6, java.lang.Integer r7, java.lang.Integer r8, java.lang.Integer r9, int r10, kotlin.jvm.internal.e r11) {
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
        throw new UnsupportedOperationException("Method not decompiled: id.masook.masookpersonal.data.remote.responses.DataStatistikCuti.<init>(java.lang.Integer, java.lang.Integer, java.lang.Integer, java.lang.Integer, java.lang.Integer, int, kotlin.jvm.internal.e):void");
    }
}
