package x8;

import I8.l;
import java.io.IOException;
import java.util.Collections;
import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.jvm.internal.k;

public abstract class g {

    /* renamed from: a  reason: collision with root package name */
    public static final C1848d[] f24237a;

    /* renamed from: b  reason: collision with root package name */
    public static final Map f24238b;

    static {
        C1848d dVar = new C1848d(C1848d.f24218i, "");
        l lVar = C1848d.f24215f;
        C1848d dVar2 = new C1848d(lVar, "GET");
        C1848d dVar3 = new C1848d(lVar, "POST");
        l lVar2 = C1848d.f24216g;
        C1848d dVar4 = new C1848d(lVar2, "/");
        C1848d dVar5 = new C1848d(lVar2, "/index.html");
        l lVar3 = C1848d.f24217h;
        C1848d dVar6 = new C1848d(lVar3, "http");
        C1848d dVar7 = new C1848d(lVar3, "https");
        l lVar4 = C1848d.f24214e;
        C1848d dVar8 = new C1848d(lVar4, "200");
        C1848d dVar9 = new C1848d(lVar4, "204");
        C1848d dVar10 = new C1848d(lVar4, "206");
        C1848d dVar11 = new C1848d(lVar4, "304");
        C1848d dVar12 = new C1848d(lVar4, "400");
        C1848d dVar13 = new C1848d(lVar4, "404");
        C1848d dVar14 = new C1848d(lVar4, "500");
        C1848d dVar15 = dVar14;
        C1848d[] dVarArr = {dVar, dVar2, dVar3, dVar4, dVar5, dVar6, dVar7, dVar8, dVar9, dVar10, dVar11, dVar12, dVar13, dVar15, new C1848d("accept-charset", ""), new C1848d("accept-encoding", "gzip, deflate"), new C1848d("accept-language", ""), new C1848d("accept-ranges", ""), new C1848d("accept", ""), new C1848d("access-control-allow-origin", ""), new C1848d("age", ""), new C1848d("allow", ""), new C1848d("authorization", ""), new C1848d("cache-control", ""), new C1848d("content-disposition", ""), new C1848d("content-encoding", ""), new C1848d("content-language", ""), new C1848d("content-length", ""), new C1848d("content-location", ""), new C1848d("content-range", ""), new C1848d("content-type", ""), new C1848d("cookie", ""), new C1848d("date", ""), new C1848d("etag", ""), new C1848d("expect", ""), new C1848d("expires", ""), new C1848d("from", ""), new C1848d("host", ""), new C1848d("if-match", ""), new C1848d("if-modified-since", ""), new C1848d("if-none-match", ""), new C1848d("if-range", ""), new C1848d("if-unmodified-since", ""), new C1848d("last-modified", ""), new C1848d("link", ""), new C1848d("location", ""), new C1848d("max-forwards", ""), new C1848d("proxy-authenticate", ""), new C1848d("proxy-authorization", ""), new C1848d("range", ""), new C1848d("referer", ""), new C1848d("refresh", ""), new C1848d("retry-after", ""), new C1848d("server", ""), new C1848d("set-cookie", ""), new C1848d("strict-transport-security", ""), new C1848d("transfer-encoding", ""), new C1848d("user-agent", ""), new C1848d("vary", ""), new C1848d("via", ""), new C1848d("www-authenticate", "")};
        f24237a = dVarArr;
        LinkedHashMap linkedHashMap = new LinkedHashMap(61, 1.0f);
        for (int i6 = 0; i6 < 61; i6++) {
            if (!linkedHashMap.containsKey(dVarArr[i6].f24219a)) {
                linkedHashMap.put(dVarArr[i6].f24219a, Integer.valueOf(i6));
            }
        }
        Map unmodifiableMap = Collections.unmodifiableMap(linkedHashMap);
        k.e(unmodifiableMap, "unmodifiableMap(...)");
        f24238b = unmodifiableMap;
    }

    public static void a(l lVar) {
        k.f(lVar, "name");
        int d9 = lVar.d();
        int i6 = 0;
        while (i6 < d9) {
            byte i9 = lVar.i(i6);
            if (65 > i9 || i9 >= 91) {
                i6++;
            } else {
                throw new IOException("PROTOCOL_ERROR response malformed: mixed case name: ".concat(lVar.r()));
            }
        }
    }
}
