package id.masook.masookpersonal.data.remote.responses;

import T4.b;
import id.masook.masookpersonal.data.remote.models.cuti.DataDaftarAjuan;
import java.util.ArrayList;
import kotlin.jvm.internal.e;
import kotlin.jvm.internal.k;

public final class ItemDaftarAjuan {
    @b("current_page")
    private final Integer currentPage;
    @b("data")
    private final ArrayList<DataDaftarAjuan> data;
    @b("first_page_url")
    private final String firstPageUrl;
    @b("from")
    private final Integer from;
    @b("last_page")
    private final Integer last_page;
    @b("next_page_url")
    private final String nextPageUrl;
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

    public ItemDaftarAjuan() {
        this((String) null, (String) null, (Integer) null, (ArrayList) null, (String) null, (Integer) null, (Integer) null, (Object) null, (Integer) null, (Integer) null, (Integer) null, 2047, (e) null);
    }

    public static /* synthetic */ ItemDaftarAjuan copy$default(ItemDaftarAjuan itemDaftarAjuan, String str, String str2, Integer num, ArrayList arrayList, String str3, Integer num2, Integer num3, Object obj, Integer num4, Integer num5, Integer num6, int i6, Object obj2) {
        ItemDaftarAjuan itemDaftarAjuan2 = itemDaftarAjuan;
        int i9 = i6;
        return itemDaftarAjuan.copy((i9 & 1) != 0 ? itemDaftarAjuan2.firstPageUrl : str, (i9 & 2) != 0 ? itemDaftarAjuan2.path : str2, (i9 & 4) != 0 ? itemDaftarAjuan2.perPage : num, (i9 & 8) != 0 ? itemDaftarAjuan2.data : arrayList, (i9 & 16) != 0 ? itemDaftarAjuan2.nextPageUrl : str3, (i9 & 32) != 0 ? itemDaftarAjuan2.from : num2, (i9 & 64) != 0 ? itemDaftarAjuan2.to : num3, (i9 & 128) != 0 ? itemDaftarAjuan2.prevPageUrl : obj, (i9 & 256) != 0 ? itemDaftarAjuan2.currentPage : num4, (i9 & 512) != 0 ? itemDaftarAjuan2.last_page : num5, (i9 & 1024) != 0 ? itemDaftarAjuan2.total : num6);
    }

    public final String component1() {
        return this.firstPageUrl;
    }

    public final Integer component10() {
        return this.last_page;
    }

    public final Integer component11() {
        return this.total;
    }

    public final String component2() {
        return this.path;
    }

    public final Integer component3() {
        return this.perPage;
    }

    public final ArrayList<DataDaftarAjuan> component4() {
        return this.data;
    }

    public final String component5() {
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

    public final ItemDaftarAjuan copy(String str, String str2, Integer num, ArrayList<DataDaftarAjuan> arrayList, String str3, Integer num2, Integer num3, Object obj, Integer num4, Integer num5, Integer num6) {
        return new ItemDaftarAjuan(str, str2, num, arrayList, str3, num2, num3, obj, num4, num5, num6);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof ItemDaftarAjuan)) {
            return false;
        }
        ItemDaftarAjuan itemDaftarAjuan = (ItemDaftarAjuan) obj;
        return k.a(this.firstPageUrl, itemDaftarAjuan.firstPageUrl) && k.a(this.path, itemDaftarAjuan.path) && k.a(this.perPage, itemDaftarAjuan.perPage) && k.a(this.data, itemDaftarAjuan.data) && k.a(this.nextPageUrl, itemDaftarAjuan.nextPageUrl) && k.a(this.from, itemDaftarAjuan.from) && k.a(this.to, itemDaftarAjuan.to) && k.a(this.prevPageUrl, itemDaftarAjuan.prevPageUrl) && k.a(this.currentPage, itemDaftarAjuan.currentPage) && k.a(this.last_page, itemDaftarAjuan.last_page) && k.a(this.total, itemDaftarAjuan.total);
    }

    public final Integer getCurrentPage() {
        return this.currentPage;
    }

    public final ArrayList<DataDaftarAjuan> getData() {
        return this.data;
    }

    public final String getFirstPageUrl() {
        return this.firstPageUrl;
    }

    public final Integer getFrom() {
        return this.from;
    }

    public final Integer getLast_page() {
        return this.last_page;
    }

    public final String getNextPageUrl() {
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
        ArrayList<DataDaftarAjuan> arrayList = this.data;
        int hashCode4 = (hashCode3 + (arrayList == null ? 0 : arrayList.hashCode())) * 31;
        String str3 = this.nextPageUrl;
        int hashCode5 = (hashCode4 + (str3 == null ? 0 : str3.hashCode())) * 31;
        Integer num2 = this.from;
        int hashCode6 = (hashCode5 + (num2 == null ? 0 : num2.hashCode())) * 31;
        Integer num3 = this.to;
        int hashCode7 = (hashCode6 + (num3 == null ? 0 : num3.hashCode())) * 31;
        Object obj = this.prevPageUrl;
        int hashCode8 = (hashCode7 + (obj == null ? 0 : obj.hashCode())) * 31;
        Integer num4 = this.currentPage;
        int hashCode9 = (hashCode8 + (num4 == null ? 0 : num4.hashCode())) * 31;
        Integer num5 = this.last_page;
        int hashCode10 = (hashCode9 + (num5 == null ? 0 : num5.hashCode())) * 31;
        Integer num6 = this.total;
        if (num6 != null) {
            i6 = num6.hashCode();
        }
        return hashCode10 + i6;
    }

    public String toString() {
        String str = this.firstPageUrl;
        String str2 = this.path;
        Integer num = this.perPage;
        ArrayList<DataDaftarAjuan> arrayList = this.data;
        String str3 = this.nextPageUrl;
        Integer num2 = this.from;
        Integer num3 = this.to;
        Object obj = this.prevPageUrl;
        Integer num4 = this.currentPage;
        Integer num5 = this.last_page;
        Integer num6 = this.total;
        return "ItemDaftarAjuan(firstPageUrl=" + str + ", path=" + str2 + ", perPage=" + num + ", data=" + arrayList + ", nextPageUrl=" + str3 + ", from=" + num2 + ", to=" + num3 + ", prevPageUrl=" + obj + ", currentPage=" + num4 + ", last_page=" + num5 + ", total=" + num6 + ")";
    }

    public ItemDaftarAjuan(String str, String str2, Integer num, ArrayList<DataDaftarAjuan> arrayList, String str3, Integer num2, Integer num3, Object obj, Integer num4, Integer num5, Integer num6) {
        this.firstPageUrl = str;
        this.path = str2;
        this.perPage = num;
        this.data = arrayList;
        this.nextPageUrl = str3;
        this.from = num2;
        this.to = num3;
        this.prevPageUrl = obj;
        this.currentPage = num4;
        this.last_page = num5;
        this.total = num6;
    }

    /* JADX WARNING: Illegal instructions before constructor call */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public /* synthetic */ ItemDaftarAjuan(java.lang.String r13, java.lang.String r14, java.lang.Integer r15, java.util.ArrayList r16, java.lang.String r17, java.lang.Integer r18, java.lang.Integer r19, java.lang.Object r20, java.lang.Integer r21, java.lang.Integer r22, java.lang.Integer r23, int r24, kotlin.jvm.internal.e r25) {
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
        throw new UnsupportedOperationException("Method not decompiled: id.masook.masookpersonal.data.remote.responses.ItemDaftarAjuan.<init>(java.lang.String, java.lang.String, java.lang.Integer, java.util.ArrayList, java.lang.String, java.lang.Integer, java.lang.Integer, java.lang.Object, java.lang.Integer, java.lang.Integer, java.lang.Integer, int, kotlin.jvm.internal.e):void");
    }
}
