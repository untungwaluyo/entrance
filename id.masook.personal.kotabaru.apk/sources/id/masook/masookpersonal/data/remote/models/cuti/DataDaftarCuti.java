package id.masook.masookpersonal.data.remote.models.cuti;

import T4.b;
import java.util.List;
import kotlin.jvm.internal.e;
import kotlin.jvm.internal.k;

public final class DataDaftarCuti {
    @b("current_page")
    private final Integer currentPage;
    @b("data")
    private final List<ItemDaftarCuti> data;
    @b("first_page_url")
    private final String firstPageUrl;
    @b("from")
    private final Integer from;
    @b("next_page_url")
    private final Object nextPageUrl;
    @b("path")
    private final String path;
    @b("per_page")
    private final Integer perPage;
    @b("prev_page_url")
    private final Object prevPageUrl;
    @b("to")
    private final Integer to;
    @b("total")
    private final Integer total;

    public DataDaftarCuti() {
        this((String) null, (String) null, (Integer) null, (List) null, (Object) null, (Integer) null, (Integer) null, (Object) null, (Integer) null, (Integer) null, 1023, (e) null);
    }

    public static /* synthetic */ DataDaftarCuti copy$default(DataDaftarCuti dataDaftarCuti, String str, String str2, Integer num, List list, Object obj, Integer num2, Integer num3, Object obj2, Integer num4, Integer num5, int i6, Object obj3) {
        DataDaftarCuti dataDaftarCuti2 = dataDaftarCuti;
        int i9 = i6;
        return dataDaftarCuti.copy((i9 & 1) != 0 ? dataDaftarCuti2.firstPageUrl : str, (i9 & 2) != 0 ? dataDaftarCuti2.path : str2, (i9 & 4) != 0 ? dataDaftarCuti2.perPage : num, (i9 & 8) != 0 ? dataDaftarCuti2.data : list, (i9 & 16) != 0 ? dataDaftarCuti2.nextPageUrl : obj, (i9 & 32) != 0 ? dataDaftarCuti2.from : num2, (i9 & 64) != 0 ? dataDaftarCuti2.to : num3, (i9 & 128) != 0 ? dataDaftarCuti2.prevPageUrl : obj2, (i9 & 256) != 0 ? dataDaftarCuti2.currentPage : num4, (i9 & 512) != 0 ? dataDaftarCuti2.total : num5);
    }

    public final String component1() {
        return this.firstPageUrl;
    }

    public final Integer component10() {
        return this.total;
    }

    public final String component2() {
        return this.path;
    }

    public final Integer component3() {
        return this.perPage;
    }

    public final List<ItemDaftarCuti> component4() {
        return this.data;
    }

    public final Object component5() {
        return this.nextPageUrl;
    }

    public final Integer component6() {
        return this.from;
    }

    public final Integer component7() {
        return this.to;
    }

    public final Object component8() {
        return this.prevPageUrl;
    }

    public final Integer component9() {
        return this.currentPage;
    }

    public final DataDaftarCuti copy(String str, String str2, Integer num, List<ItemDaftarCuti> list, Object obj, Integer num2, Integer num3, Object obj2, Integer num4, Integer num5) {
        return new DataDaftarCuti(str, str2, num, list, obj, num2, num3, obj2, num4, num5);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof DataDaftarCuti)) {
            return false;
        }
        DataDaftarCuti dataDaftarCuti = (DataDaftarCuti) obj;
        return k.a(this.firstPageUrl, dataDaftarCuti.firstPageUrl) && k.a(this.path, dataDaftarCuti.path) && k.a(this.perPage, dataDaftarCuti.perPage) && k.a(this.data, dataDaftarCuti.data) && k.a(this.nextPageUrl, dataDaftarCuti.nextPageUrl) && k.a(this.from, dataDaftarCuti.from) && k.a(this.to, dataDaftarCuti.to) && k.a(this.prevPageUrl, dataDaftarCuti.prevPageUrl) && k.a(this.currentPage, dataDaftarCuti.currentPage) && k.a(this.total, dataDaftarCuti.total);
    }

    public final Integer getCurrentPage() {
        return this.currentPage;
    }

    public final List<ItemDaftarCuti> getData() {
        return this.data;
    }

    public final String getFirstPageUrl() {
        return this.firstPageUrl;
    }

    public final Integer getFrom() {
        return this.from;
    }

    public final Object getNextPageUrl() {
        return this.nextPageUrl;
    }

    public final String getPath() {
        return this.path;
    }

    public final Integer getPerPage() {
        return this.perPage;
    }

    public final Object getPrevPageUrl() {
        return this.prevPageUrl;
    }

    public final Integer getTo() {
        return this.to;
    }

    public final Integer getTotal() {
        return this.total;
    }

    public int hashCode() {
        String str = this.firstPageUrl;
        int i6 = 0;
        int hashCode = (str == null ? 0 : str.hashCode()) * 31;
        String str2 = this.path;
        int hashCode2 = (hashCode + (str2 == null ? 0 : str2.hashCode())) * 31;
        Integer num = this.perPage;
        int hashCode3 = (hashCode2 + (num == null ? 0 : num.hashCode())) * 31;
        List<ItemDaftarCuti> list = this.data;
        int hashCode4 = (hashCode3 + (list == null ? 0 : list.hashCode())) * 31;
        Object obj = this.nextPageUrl;
        int hashCode5 = (hashCode4 + (obj == null ? 0 : obj.hashCode())) * 31;
        Integer num2 = this.from;
        int hashCode6 = (hashCode5 + (num2 == null ? 0 : num2.hashCode())) * 31;
        Integer num3 = this.to;
        int hashCode7 = (hashCode6 + (num3 == null ? 0 : num3.hashCode())) * 31;
        Object obj2 = this.prevPageUrl;
        int hashCode8 = (hashCode7 + (obj2 == null ? 0 : obj2.hashCode())) * 31;
        Integer num4 = this.currentPage;
        int hashCode9 = (hashCode8 + (num4 == null ? 0 : num4.hashCode())) * 31;
        Integer num5 = this.total;
        if (num5 != null) {
            i6 = num5.hashCode();
        }
        return hashCode9 + i6;
    }

    public String toString() {
        String str = this.firstPageUrl;
        String str2 = this.path;
        Integer num = this.perPage;
        List<ItemDaftarCuti> list = this.data;
        Object obj = this.nextPageUrl;
        Integer num2 = this.from;
        Integer num3 = this.to;
        Object obj2 = this.prevPageUrl;
        Integer num4 = this.currentPage;
        Integer num5 = this.total;
        return "DataDaftarCuti(firstPageUrl=" + str + ", path=" + str2 + ", perPage=" + num + ", data=" + list + ", nextPageUrl=" + obj + ", from=" + num2 + ", to=" + num3 + ", prevPageUrl=" + obj2 + ", currentPage=" + num4 + ", total=" + num5 + ")";
    }

    public DataDaftarCuti(String str, String str2, Integer num, List<ItemDaftarCuti> list, Object obj, Integer num2, Integer num3, Object obj2, Integer num4, Integer num5) {
        this.firstPageUrl = str;
        this.path = str2;
        this.perPage = num;
        this.data = list;
        this.nextPageUrl = obj;
        this.from = num2;
        this.to = num3;
        this.prevPageUrl = obj2;
        this.currentPage = num4;
        this.total = num5;
    }

    /* JADX WARNING: Illegal instructions before constructor call */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public /* synthetic */ DataDaftarCuti(java.lang.String r12, java.lang.String r13, java.lang.Integer r14, java.util.List r15, java.lang.Object r16, java.lang.Integer r17, java.lang.Integer r18, java.lang.Object r19, java.lang.Integer r20, java.lang.Integer r21, int r22, kotlin.jvm.internal.e r23) {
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
        throw new UnsupportedOperationException("Method not decompiled: id.masook.masookpersonal.data.remote.models.cuti.DataDaftarCuti.<init>(java.lang.String, java.lang.String, java.lang.Integer, java.util.List, java.lang.Object, java.lang.Integer, java.lang.Integer, java.lang.Object, java.lang.Integer, java.lang.Integer, int, kotlin.jvm.internal.e):void");
    }
}
