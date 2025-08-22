package io.sentry.protocol;

import c1.K;
import io.sentry.C1233o0;
import io.sentry.C1266x0;
import io.sentry.ILogger;
import io.sentry.S1;
import io.sentry.rrweb.a;
import io.sentry.rrweb.c;
import io.sentry.rrweb.d;
import io.sentry.rrweb.f;
import io.sentry.rrweb.g;
import io.sentry.rrweb.i;
import io.sentry.rrweb.j;
import io.sentry.rrweb.l;
import io.sentry.rrweb.m;
import io.sentry.vendor.gson.stream.b;
import java.util.HashMap;
import java.util.Locale;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;
import k4.u0;

public final class D implements C1233o0 {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ int f19093a;

    public /* synthetic */ D(int i6) {
        this.f19093a = i6;
    }

    public static a b(C1266x0 x0Var, ILogger iLogger) {
        C1266x0 x0Var2 = x0Var;
        ILogger iLogger2 = iLogger;
        int i6 = 0;
        x0Var.e();
        a aVar = new a();
        HashMap hashMap = null;
        while (x0Var.A0() == b.NAME) {
            String t02 = x0Var.t0();
            t02.getClass();
            if (t02.equals("data")) {
                x0Var.e();
                ConcurrentHashMap concurrentHashMap = null;
                while (x0Var.A0() == b.NAME) {
                    String t03 = x0Var.t0();
                    t03.getClass();
                    if (t03.equals("payload")) {
                        x0Var.e();
                        ConcurrentHashMap concurrentHashMap2 = null;
                        while (x0Var.A0() == b.NAME) {
                            String t04 = x0Var.t0();
                            t04.getClass();
                            char c9 = 65535;
                            switch (t04.hashCode()) {
                                case 3076010:
                                    if (t04.equals("data")) {
                                        c9 = 0;
                                        break;
                                    }
                                    break;
                                case 3575610:
                                    if (t04.equals("type")) {
                                        c9 = 1;
                                        break;
                                    }
                                    break;
                                case 50511102:
                                    if (t04.equals("category")) {
                                        c9 = 2;
                                        break;
                                    }
                                    break;
                                case 55126294:
                                    if (t04.equals("timestamp")) {
                                        c9 = 3;
                                        break;
                                    }
                                    break;
                                case 102865796:
                                    if (t04.equals("level")) {
                                        c9 = 4;
                                        break;
                                    }
                                    break;
                                case 954925063:
                                    if (t04.equals("message")) {
                                        c9 = 5;
                                        break;
                                    }
                                    break;
                            }
                            switch (c9) {
                                case 0:
                                    ConcurrentHashMap s3 = K.s((Map) x0Var.u0());
                                    if (s3 == null) {
                                        break;
                                    } else {
                                        aVar.f19327i = s3;
                                        break;
                                    }
                                case 1:
                                    aVar.f19323e = x0Var.x0();
                                    break;
                                case 2:
                                    aVar.f19324f = x0Var.x0();
                                    break;
                                case 3:
                                    aVar.f19322d = x0Var.t();
                                    break;
                                case 4:
                                    try {
                                        aVar.f19326h = S1.valueOf(x0Var.w0().toUpperCase(Locale.ROOT));
                                        break;
                                    } catch (Exception e9) {
                                        iLogger2.m(S1.DEBUG, e9, "Error when deserializing SentryLevel", new Object[i6]);
                                        break;
                                    }
                                case 5:
                                    aVar.f19325g = x0Var.x0();
                                    break;
                                default:
                                    if (concurrentHashMap2 == null) {
                                        concurrentHashMap2 = new ConcurrentHashMap();
                                    }
                                    x0Var2.y0(iLogger2, concurrentHashMap2, t04);
                                    break;
                            }
                            i6 = 0;
                        }
                        aVar.f19328k = concurrentHashMap2;
                        x0Var.n();
                    } else if (!t03.equals("tag")) {
                        if (concurrentHashMap == null) {
                            concurrentHashMap = new ConcurrentHashMap();
                        }
                        x0Var2.y0(iLogger2, concurrentHashMap, t03);
                    } else {
                        String x02 = x0Var.x0();
                        if (x02 == null) {
                            x02 = "";
                        }
                        aVar.f19321c = x02;
                    }
                    i6 = 0;
                }
                aVar.f19329l = concurrentHashMap;
                x0Var.n();
            } else if (t02.equals("type")) {
                c cVar = (c) x0Var2.v0(iLogger2, new D(4));
                u0.y(cVar, "");
                aVar.f19330a = cVar;
            } else if (!t02.equals("timestamp")) {
                if (hashMap == null) {
                    hashMap = new HashMap();
                }
                x0Var2.y0(iLogger2, hashMap, t02);
            } else {
                aVar.f19331b = x0Var.q0();
            }
            i6 = 0;
        }
        aVar.j = hashMap;
        x0Var.n();
        return aVar;
    }

    public static g c(C1266x0 x0Var, ILogger iLogger) {
        x0Var.e();
        g gVar = new g();
        HashMap hashMap = null;
        while (x0Var.A0() == b.NAME) {
            String t02 = x0Var.t0();
            t02.getClass();
            if (t02.equals("data")) {
                x0Var.e();
                HashMap hashMap2 = null;
                while (x0Var.A0() == b.NAME) {
                    String t03 = x0Var.t0();
                    t03.getClass();
                    char c9 = 65535;
                    switch (t03.hashCode()) {
                        case 120:
                            if (t03.equals("x")) {
                                c9 = 0;
                                break;
                            }
                            break;
                        case 121:
                            if (t03.equals("y")) {
                                c9 = 1;
                                break;
                            }
                            break;
                        case 3355:
                            if (t03.equals("id")) {
                                c9 = 2;
                                break;
                            }
                            break;
                        case 3575610:
                            if (t03.equals("type")) {
                                c9 = 3;
                                break;
                            }
                            break;
                        case 768858903:
                            if (t03.equals("pointerType")) {
                                c9 = 4;
                                break;
                            }
                            break;
                        case 1565043768:
                            if (t03.equals("pointerId")) {
                                c9 = 5;
                                break;
                            }
                            break;
                    }
                    switch (c9) {
                        case 0:
                            gVar.f19335f = x0Var.w();
                            break;
                        case 1:
                            gVar.f19336g = x0Var.w();
                            break;
                        case 2:
                            gVar.f19334e = x0Var.y();
                            break;
                        case 3:
                            gVar.f19333d = (f) x0Var.v0(iLogger, new D(7));
                            break;
                        case 4:
                            gVar.f19337h = x0Var.y();
                            break;
                        case 5:
                            gVar.f19338i = x0Var.y();
                            break;
                        default:
                            if (!t03.equals("source")) {
                                if (hashMap2 == null) {
                                    hashMap2 = new HashMap();
                                }
                                x0Var.y0(iLogger, hashMap2, t03);
                                break;
                            } else {
                                d dVar = (d) x0Var.v0(iLogger, new D(5));
                                u0.y(dVar, "");
                                gVar.f19332c = dVar;
                                break;
                            }
                    }
                }
                gVar.f19339k = hashMap2;
                x0Var.n();
            } else if (t02.equals("type")) {
                c cVar = (c) x0Var.v0(iLogger, new D(4));
                u0.y(cVar, "");
                gVar.f19330a = cVar;
            } else if (!t02.equals("timestamp")) {
                if (hashMap == null) {
                    hashMap = new HashMap();
                }
                x0Var.y0(iLogger, hashMap, t02);
            } else {
                gVar.f19331b = x0Var.q0();
            }
        }
        gVar.j = hashMap;
        x0Var.n();
        return gVar;
    }

    public static i d(C1266x0 x0Var, ILogger iLogger) {
        x0Var.e();
        i iVar = new i();
        HashMap hashMap = null;
        while (x0Var.A0() == b.NAME) {
            String t02 = x0Var.t0();
            t02.getClass();
            if (t02.equals("data")) {
                x0Var.e();
                HashMap hashMap2 = null;
                while (x0Var.A0() == b.NAME) {
                    String t03 = x0Var.t0();
                    t03.getClass();
                    if (t03.equals("pointerId")) {
                        iVar.f19345d = x0Var.y();
                    } else if (t03.equals("positions")) {
                        iVar.f19346e = x0Var.p0(iLogger, new D(9));
                    } else if (t03.equals("source")) {
                        d dVar = (d) x0Var.v0(iLogger, new D(5));
                        u0.y(dVar, "");
                        iVar.f19332c = dVar;
                    } else {
                        if (hashMap2 == null) {
                            hashMap2 = new HashMap();
                        }
                        x0Var.y0(iLogger, hashMap2, t03);
                    }
                }
                iVar.f19348g = hashMap2;
                x0Var.n();
            } else if (t02.equals("type")) {
                c cVar = (c) x0Var.v0(iLogger, new D(4));
                u0.y(cVar, "");
                iVar.f19330a = cVar;
            } else if (!t02.equals("timestamp")) {
                if (hashMap == null) {
                    hashMap = new HashMap();
                }
                x0Var.y0(iLogger, hashMap, t02);
            } else {
                iVar.f19331b = x0Var.q0();
            }
        }
        iVar.f19347f = hashMap;
        x0Var.n();
        return iVar;
    }

    public static j e(C1266x0 x0Var, ILogger iLogger) {
        int i6;
        int i9;
        x0Var.e();
        j jVar = new j();
        HashMap hashMap = null;
        while (x0Var.A0() == b.NAME) {
            String t02 = x0Var.t0();
            t02.getClass();
            if (t02.equals("data")) {
                x0Var.e();
                ConcurrentHashMap concurrentHashMap = null;
                while (x0Var.A0() == b.NAME) {
                    String t03 = x0Var.t0();
                    t03.getClass();
                    char c9 = 65535;
                    switch (t03.hashCode()) {
                        case -1221029593:
                            if (t03.equals("height")) {
                                c9 = 0;
                                break;
                            }
                            break;
                        case 3211051:
                            if (t03.equals("href")) {
                                c9 = 1;
                                break;
                            }
                            break;
                        case 113126854:
                            if (t03.equals("width")) {
                                c9 = 2;
                                break;
                            }
                            break;
                    }
                    switch (c9) {
                        case 0:
                            Integer n02 = x0Var.n0();
                            if (n02 == null) {
                                i6 = 0;
                            } else {
                                i6 = n02.intValue();
                            }
                            jVar.f19350d = i6;
                            break;
                        case 1:
                            String x02 = x0Var.x0();
                            if (x02 == null) {
                                x02 = "";
                            }
                            jVar.f19349c = x02;
                            break;
                        case 2:
                            Integer n03 = x0Var.n0();
                            if (n03 == null) {
                                i9 = 0;
                            } else {
                                i9 = n03.intValue();
                            }
                            jVar.f19351e = i9;
                            break;
                        default:
                            if (concurrentHashMap == null) {
                                concurrentHashMap = new ConcurrentHashMap();
                            }
                            x0Var.y0(iLogger, concurrentHashMap, t03);
                            break;
                    }
                }
                x0Var.n();
            } else if (t02.equals("type")) {
                c cVar = (c) x0Var.v0(iLogger, new D(4));
                u0.y(cVar, "");
                jVar.f19330a = cVar;
            } else if (!t02.equals("timestamp")) {
                if (hashMap == null) {
                    hashMap = new HashMap();
                }
                x0Var.y0(iLogger, hashMap, t02);
            } else {
                jVar.f19331b = x0Var.q0();
            }
        }
        jVar.f19352f = hashMap;
        x0Var.n();
        return jVar;
    }

    public static l f(C1266x0 x0Var, ILogger iLogger) {
        x0Var.e();
        l lVar = new l();
        HashMap hashMap = null;
        while (x0Var.A0() == b.NAME) {
            String t02 = x0Var.t0();
            t02.getClass();
            if (t02.equals("data")) {
                x0Var.e();
                ConcurrentHashMap concurrentHashMap = null;
                while (x0Var.A0() == b.NAME) {
                    String t03 = x0Var.t0();
                    t03.getClass();
                    if (t03.equals("payload")) {
                        x0Var.e();
                        ConcurrentHashMap concurrentHashMap2 = null;
                        while (x0Var.A0() == b.NAME) {
                            String t04 = x0Var.t0();
                            t04.getClass();
                            char c9 = 65535;
                            switch (t04.hashCode()) {
                                case -1724546052:
                                    if (t04.equals("description")) {
                                        c9 = 0;
                                        break;
                                    }
                                    break;
                                case -356088197:
                                    if (t04.equals("endTimestamp")) {
                                        c9 = 1;
                                        break;
                                    }
                                    break;
                                case -299216172:
                                    if (t04.equals("startTimestamp")) {
                                        c9 = 2;
                                        break;
                                    }
                                    break;
                                case 3553:
                                    if (t04.equals("op")) {
                                        c9 = 3;
                                        break;
                                    }
                                    break;
                                case 3076010:
                                    if (t04.equals("data")) {
                                        c9 = 4;
                                        break;
                                    }
                                    break;
                            }
                            switch (c9) {
                                case 0:
                                    lVar.f19357e = x0Var.x0();
                                    break;
                                case 1:
                                    lVar.f19359g = x0Var.t();
                                    break;
                                case 2:
                                    lVar.f19358f = x0Var.t();
                                    break;
                                case 3:
                                    lVar.f19356d = x0Var.x0();
                                    break;
                                case 4:
                                    ConcurrentHashMap s3 = K.s((Map) x0Var.u0());
                                    if (s3 == null) {
                                        break;
                                    } else {
                                        lVar.f19360h = s3;
                                        break;
                                    }
                                default:
                                    if (concurrentHashMap2 == null) {
                                        concurrentHashMap2 = new ConcurrentHashMap();
                                    }
                                    x0Var.y0(iLogger, concurrentHashMap2, t04);
                                    break;
                            }
                        }
                        lVar.j = concurrentHashMap2;
                        x0Var.n();
                    } else if (!t03.equals("tag")) {
                        if (concurrentHashMap == null) {
                            concurrentHashMap = new ConcurrentHashMap();
                        }
                        x0Var.y0(iLogger, concurrentHashMap, t03);
                    } else {
                        String x02 = x0Var.x0();
                        if (x02 == null) {
                            x02 = "";
                        }
                        lVar.f19355c = x02;
                    }
                }
                lVar.f19362k = concurrentHashMap;
                x0Var.n();
            } else if (t02.equals("type")) {
                c cVar = (c) x0Var.v0(iLogger, new D(4));
                u0.y(cVar, "");
                lVar.f19330a = cVar;
            } else if (!t02.equals("timestamp")) {
                if (hashMap == null) {
                    hashMap = new HashMap();
                }
                x0Var.y0(iLogger, hashMap, t02);
            } else {
                lVar.f19331b = x0Var.q0();
            }
        }
        lVar.f19361i = hashMap;
        x0Var.n();
        return lVar;
    }

    public static m g(C1266x0 x0Var, ILogger iLogger) {
        int i6;
        int i9;
        int i10;
        int i11;
        long j;
        int i12;
        int i13;
        x0Var.e();
        m mVar = new m();
        HashMap hashMap = null;
        while (x0Var.A0() == b.NAME) {
            String t02 = x0Var.t0();
            t02.getClass();
            if (t02.equals("data")) {
                x0Var.e();
                ConcurrentHashMap concurrentHashMap = null;
                while (x0Var.A0() == b.NAME) {
                    String t03 = x0Var.t0();
                    t03.getClass();
                    if (t03.equals("payload")) {
                        x0Var.e();
                        ConcurrentHashMap concurrentHashMap2 = null;
                        while (x0Var.A0() == b.NAME) {
                            String t04 = x0Var.t0();
                            t04.getClass();
                            char c9 = 65535;
                            switch (t04.hashCode()) {
                                case -1992012396:
                                    if (t04.equals("duration")) {
                                        c9 = 0;
                                        break;
                                    }
                                    break;
                                case -1627805778:
                                    if (t04.equals("segmentId")) {
                                        c9 = 1;
                                        break;
                                    }
                                    break;
                                case -1221029593:
                                    if (t04.equals("height")) {
                                        c9 = 2;
                                        break;
                                    }
                                    break;
                                case -410956671:
                                    if (t04.equals("container")) {
                                        c9 = 3;
                                        break;
                                    }
                                    break;
                                case -296512606:
                                    if (t04.equals("frameCount")) {
                                        c9 = 4;
                                        break;
                                    }
                                    break;
                                case 115029:
                                    if (t04.equals("top")) {
                                        c9 = 5;
                                        break;
                                    }
                                    break;
                                case 3317767:
                                    if (t04.equals("left")) {
                                        c9 = 6;
                                        break;
                                    }
                                    break;
                                case 3530753:
                                    if (t04.equals("size")) {
                                        c9 = 7;
                                        break;
                                    }
                                    break;
                                case 113126854:
                                    if (t04.equals("width")) {
                                        c9 = 8;
                                        break;
                                    }
                                    break;
                                case 545057773:
                                    if (t04.equals("frameRate")) {
                                        c9 = 9;
                                        break;
                                    }
                                    break;
                                case 1711222099:
                                    if (t04.equals("encoding")) {
                                        c9 = 10;
                                        break;
                                    }
                                    break;
                                case 2135109831:
                                    if (t04.equals("frameRateType")) {
                                        c9 = 11;
                                        break;
                                    }
                                    break;
                            }
                            switch (c9) {
                                case 0:
                                    mVar.f19366f = x0Var.q0();
                                    break;
                                case 1:
                                    mVar.f19364d = x0Var.y();
                                    break;
                                case 2:
                                    Integer n02 = x0Var.n0();
                                    if (n02 == null) {
                                        i6 = 0;
                                    } else {
                                        i6 = n02.intValue();
                                    }
                                    mVar.f19369i = i6;
                                    break;
                                case 3:
                                    String x02 = x0Var.x0();
                                    if (x02 == null) {
                                        x02 = "";
                                    }
                                    mVar.f19368h = x02;
                                    break;
                                case 4:
                                    Integer n03 = x0Var.n0();
                                    if (n03 == null) {
                                        i9 = 0;
                                    } else {
                                        i9 = n03.intValue();
                                    }
                                    mVar.f19370k = i9;
                                    break;
                                case 5:
                                    Integer n04 = x0Var.n0();
                                    if (n04 == null) {
                                        i10 = 0;
                                    } else {
                                        i10 = n04.intValue();
                                    }
                                    mVar.f19374o = i10;
                                    break;
                                case 6:
                                    Integer n05 = x0Var.n0();
                                    if (n05 == null) {
                                        i11 = 0;
                                    } else {
                                        i11 = n05.intValue();
                                    }
                                    mVar.f19373n = i11;
                                    break;
                                case 7:
                                    Long r02 = x0Var.r0();
                                    if (r02 == null) {
                                        j = 0;
                                    } else {
                                        j = r02.longValue();
                                    }
                                    mVar.f19365e = j;
                                    break;
                                case 8:
                                    Integer n06 = x0Var.n0();
                                    if (n06 == null) {
                                        i12 = 0;
                                    } else {
                                        i12 = n06.intValue();
                                    }
                                    mVar.j = i12;
                                    break;
                                case 9:
                                    Integer n07 = x0Var.n0();
                                    if (n07 == null) {
                                        i13 = 0;
                                    } else {
                                        i13 = n07.intValue();
                                    }
                                    mVar.f19372m = i13;
                                    break;
                                case 10:
                                    String x03 = x0Var.x0();
                                    if (x03 == null) {
                                        x03 = "";
                                    }
                                    mVar.f19367g = x03;
                                    break;
                                case 11:
                                    String x04 = x0Var.x0();
                                    if (x04 == null) {
                                        x04 = "";
                                    }
                                    mVar.f19371l = x04;
                                    break;
                                default:
                                    if (concurrentHashMap2 == null) {
                                        concurrentHashMap2 = new ConcurrentHashMap();
                                    }
                                    x0Var.y0(iLogger, concurrentHashMap2, t04);
                                    break;
                            }
                        }
                        mVar.f19376q = concurrentHashMap2;
                        x0Var.n();
                    } else if (!t03.equals("tag")) {
                        if (concurrentHashMap == null) {
                            concurrentHashMap = new ConcurrentHashMap();
                        }
                        x0Var.y0(iLogger, concurrentHashMap, t03);
                    } else {
                        String x05 = x0Var.x0();
                        if (x05 == null) {
                            x05 = "";
                        }
                        mVar.f19363c = x05;
                    }
                }
                mVar.f19377r = concurrentHashMap;
                x0Var.n();
            } else if (t02.equals("type")) {
                c cVar = (c) x0Var.v0(iLogger, new D(4));
                u0.y(cVar, "");
                mVar.f19330a = cVar;
            } else if (!t02.equals("timestamp")) {
                if (hashMap == null) {
                    hashMap = new HashMap();
                }
                x0Var.y0(iLogger, hashMap, t02);
            } else {
                mVar.f19331b = x0Var.q0();
            }
        }
        mVar.f19375p = hashMap;
        x0Var.n();
        return mVar;
    }

    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r14v1, resolved type: java.lang.String} */
    /* JADX WARNING: type inference failed for: r14v0 */
    /* JADX WARNING: type inference failed for: r3v1, types: [io.sentry.protocol.E, java.lang.Object] */
    /* JADX WARNING: type inference failed for: r6v3, types: [java.lang.Object, io.sentry.protocol.h] */
    /* JADX WARNING: type inference failed for: r3v7, types: [java.lang.Object, io.sentry.protocol.G] */
    /* JADX WARNING: type inference failed for: r14v4, types: [java.util.HashMap] */
    /* JADX WARNING: type inference failed for: r3v8, types: [io.sentry.rrweb.h, java.lang.Object] */
    /* JADX WARNING: type inference failed for: r14v8, types: [java.util.HashMap] */
    /* JADX WARNING: type inference failed for: r14v14 */
    /* JADX WARNING: type inference failed for: r14v27 */
    /* JADX WARNING: type inference failed for: r14v35 */
    /* JADX WARNING: Can't fix incorrect switch cases order */
    /* JADX WARNING: Code restructure failed: missing block: B:100:0x01bc, code lost:
        r3.f19107c = r17.x0();
     */
    /* JADX WARNING: Code restructure failed: missing block: B:101:0x01c4, code lost:
        r3.f19105a = r17.x0();
     */
    /* JADX WARNING: Code restructure failed: missing block: B:183:0x0030, code lost:
        r14 = r14;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:184:0x0030, code lost:
        r14 = r14;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:185:0x0030, code lost:
        r14 = r14;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:186:0x0030, code lost:
        r14 = r14;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:190:0x00d5, code lost:
        r14 = r14;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:191:0x00d5, code lost:
        r14 = r14;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:192:0x00d5, code lost:
        r14 = r14;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:193:0x00d5, code lost:
        r14 = r14;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:194:0x00d5, code lost:
        r14 = r14;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:195:0x00d5, code lost:
        r14 = r14;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:196:0x00d5, code lost:
        r14 = r14;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:197:0x00d5, code lost:
        r14 = r14;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:198:0x00d5, code lost:
        r14 = r14;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:199:0x00d5, code lost:
        r14 = r14;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:200:0x00d5, code lost:
        r14 = r14;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:30:0x007b, code lost:
        r3.f19343d = r17.q0();
     */
    /* JADX WARNING: Code restructure failed: missing block: B:31:0x0082, code lost:
        r3.f19340a = r17.y();
     */
    /* JADX WARNING: Code restructure failed: missing block: B:32:0x0089, code lost:
        r3.f19342c = r17.w();
     */
    /* JADX WARNING: Code restructure failed: missing block: B:33:0x0090, code lost:
        r3.f19341b = r17.w();
     */
    /* JADX WARNING: Code restructure failed: missing block: B:91:0x0174, code lost:
        r3.f19113i = r17.x0();
     */
    /* JADX WARNING: Code restructure failed: missing block: B:92:0x017c, code lost:
        r3.f19114k = r1.p0(r2, r0);
     */
    /* JADX WARNING: Code restructure failed: missing block: B:93:0x0184, code lost:
        r3.f19109e = r17.u();
     */
    /* JADX WARNING: Code restructure failed: missing block: B:94:0x018c, code lost:
        r3.j = r17.u();
     */
    /* JADX WARNING: Code restructure failed: missing block: B:95:0x0194, code lost:
        r3.f19106b = r17.x0();
     */
    /* JADX WARNING: Code restructure failed: missing block: B:96:0x019c, code lost:
        r3.f19108d = r17.x0();
     */
    /* JADX WARNING: Code restructure failed: missing block: B:97:0x01a4, code lost:
        r3.f19112h = r17.u();
     */
    /* JADX WARNING: Code restructure failed: missing block: B:98:0x01ac, code lost:
        r3.f19111g = r17.u();
     */
    /* JADX WARNING: Code restructure failed: missing block: B:99:0x01b4, code lost:
        r3.f19110f = r17.u();
     */
    /* JADX WARNING: Multi-variable type inference failed */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final java.lang.Object a(io.sentry.C1266x0 r17, io.sentry.ILogger r18) {
        /*
            r16 = this;
            r0 = r16
            r1 = r17
            r2 = r18
            java.lang.String r6 = "rendering_system"
            java.lang.String r7 = "id"
            java.lang.String r8 = "y"
            java.lang.String r9 = "x"
            r10 = 3
            r11 = 1
            r12 = 0
            r13 = -1
            r14 = 0
            r15 = 2
            int r3 = r0.f19093a
            switch(r3) {
                case 0: goto L_0x021a;
                case 1: goto L_0x01d2;
                case 2: goto L_0x00cd;
                case 3: goto L_0x00c8;
                case 4: goto L_0x00bd;
                case 5: goto L_0x00b2;
                case 6: goto L_0x00ad;
                case 7: goto L_0x00a2;
                case 8: goto L_0x009d;
                case 9: goto L_0x0028;
                case 10: goto L_0x0023;
                case 11: goto L_0x001e;
                default: goto L_0x0019;
            }
        L_0x0019:
            io.sentry.rrweb.m r1 = g(r17, r18)
            return r1
        L_0x001e:
            io.sentry.rrweb.l r1 = f(r17, r18)
            return r1
        L_0x0023:
            io.sentry.rrweb.j r1 = e(r17, r18)
            return r1
        L_0x0028:
            r17.e()
            io.sentry.rrweb.h r3 = new io.sentry.rrweb.h
            r3.<init>()
        L_0x0030:
            io.sentry.vendor.gson.stream.b r4 = r17.A0()
            io.sentry.vendor.gson.stream.b r5 = io.sentry.vendor.gson.stream.b.NAME
            if (r4 != r5) goto L_0x0097
            java.lang.String r4 = r17.t0()
            r4.getClass()
            int r5 = r4.hashCode()
            switch(r5) {
                case 120: goto L_0x0065;
                case 121: goto L_0x005c;
                case 3355: goto L_0x0053;
                case 665490880: goto L_0x0048;
                default: goto L_0x0046;
            }
        L_0x0046:
            r5 = -1
            goto L_0x006d
        L_0x0048:
            java.lang.String r5 = "timeOffset"
            boolean r5 = r4.equals(r5)
            if (r5 != 0) goto L_0x0051
            goto L_0x0046
        L_0x0051:
            r5 = 3
            goto L_0x006d
        L_0x0053:
            boolean r5 = r4.equals(r7)
            if (r5 != 0) goto L_0x005a
            goto L_0x0046
        L_0x005a:
            r5 = 2
            goto L_0x006d
        L_0x005c:
            boolean r5 = r4.equals(r8)
            if (r5 != 0) goto L_0x0063
            goto L_0x0046
        L_0x0063:
            r5 = 1
            goto L_0x006d
        L_0x0065:
            boolean r5 = r4.equals(r9)
            if (r5 != 0) goto L_0x006c
            goto L_0x0046
        L_0x006c:
            r5 = 0
        L_0x006d:
            switch(r5) {
                case 0: goto L_0x0090;
                case 1: goto L_0x0089;
                case 2: goto L_0x0082;
                case 3: goto L_0x007b;
                default: goto L_0x0070;
            }
        L_0x0070:
            if (r14 != 0) goto L_0x0077
            java.util.HashMap r14 = new java.util.HashMap
            r14.<init>()
        L_0x0077:
            r1.y0(r2, r14, r4)
            goto L_0x0030
        L_0x007b:
            long r4 = r17.q0()
            r3.f19343d = r4
            goto L_0x0030
        L_0x0082:
            int r4 = r17.y()
            r3.f19340a = r4
            goto L_0x0030
        L_0x0089:
            float r4 = r17.w()
            r3.f19342c = r4
            goto L_0x0030
        L_0x0090:
            float r4 = r17.w()
            r3.f19341b = r4
            goto L_0x0030
        L_0x0097:
            r3.f19344e = r14
            r17.n()
            return r3
        L_0x009d:
            io.sentry.rrweb.i r1 = d(r17, r18)
            return r1
        L_0x00a2:
            io.sentry.rrweb.f[] r2 = io.sentry.rrweb.f.values()
            int r1 = r17.y()
            r1 = r2[r1]
            return r1
        L_0x00ad:
            io.sentry.rrweb.g r1 = c(r17, r18)
            return r1
        L_0x00b2:
            io.sentry.rrweb.d[] r2 = io.sentry.rrweb.d.values()
            int r1 = r17.y()
            r1 = r2[r1]
            return r1
        L_0x00bd:
            io.sentry.rrweb.c[] r2 = io.sentry.rrweb.c.values()
            int r1 = r17.y()
            r1 = r2[r1]
            return r1
        L_0x00c8:
            io.sentry.rrweb.a r1 = b(r17, r18)
            return r1
        L_0x00cd:
            io.sentry.protocol.G r3 = new io.sentry.protocol.G
            r3.<init>()
            r17.e()
        L_0x00d5:
            io.sentry.vendor.gson.stream.b r7 = r17.A0()
            io.sentry.vendor.gson.stream.b r4 = io.sentry.vendor.gson.stream.b.NAME
            if (r7 != r4) goto L_0x01cc
            java.lang.String r4 = r17.t0()
            r4.getClass()
            int r7 = r4.hashCode()
            switch(r7) {
                case -1784982718: goto L_0x015d;
                case -1618432855: goto L_0x0152;
                case -1221029593: goto L_0x0147;
                case 120: goto L_0x013e;
                case 121: goto L_0x0135;
                case 114586: goto L_0x012a;
                case 3575610: goto L_0x011f;
                case 92909918: goto L_0x0114;
                case 113126854: goto L_0x0108;
                case 1659526655: goto L_0x00fb;
                case 1941332754: goto L_0x00ee;
                default: goto L_0x00eb;
            }
        L_0x00eb:
            r7 = -1
            goto L_0x0165
        L_0x00ee:
            java.lang.String r7 = "visibility"
            boolean r7 = r4.equals(r7)
            if (r7 != 0) goto L_0x00f7
            goto L_0x00eb
        L_0x00f7:
            r7 = 10
            goto L_0x0165
        L_0x00fb:
            java.lang.String r7 = "children"
            boolean r7 = r4.equals(r7)
            if (r7 != 0) goto L_0x0104
            goto L_0x00eb
        L_0x0104:
            r7 = 9
            goto L_0x0165
        L_0x0108:
            java.lang.String r7 = "width"
            boolean r7 = r4.equals(r7)
            if (r7 != 0) goto L_0x0111
            goto L_0x00eb
        L_0x0111:
            r7 = 8
            goto L_0x0165
        L_0x0114:
            java.lang.String r7 = "alpha"
            boolean r7 = r4.equals(r7)
            if (r7 != 0) goto L_0x011d
            goto L_0x00eb
        L_0x011d:
            r7 = 7
            goto L_0x0165
        L_0x011f:
            java.lang.String r7 = "type"
            boolean r7 = r4.equals(r7)
            if (r7 != 0) goto L_0x0128
            goto L_0x00eb
        L_0x0128:
            r7 = 6
            goto L_0x0165
        L_0x012a:
            java.lang.String r7 = "tag"
            boolean r7 = r4.equals(r7)
            if (r7 != 0) goto L_0x0133
            goto L_0x00eb
        L_0x0133:
            r7 = 5
            goto L_0x0165
        L_0x0135:
            boolean r7 = r4.equals(r8)
            if (r7 != 0) goto L_0x013c
            goto L_0x00eb
        L_0x013c:
            r7 = 4
            goto L_0x0165
        L_0x013e:
            boolean r7 = r4.equals(r9)
            if (r7 != 0) goto L_0x0145
            goto L_0x00eb
        L_0x0145:
            r7 = 3
            goto L_0x0165
        L_0x0147:
            java.lang.String r7 = "height"
            boolean r7 = r4.equals(r7)
            if (r7 != 0) goto L_0x0150
            goto L_0x00eb
        L_0x0150:
            r7 = 2
            goto L_0x0165
        L_0x0152:
            java.lang.String r7 = "identifier"
            boolean r7 = r4.equals(r7)
            if (r7 != 0) goto L_0x015b
            goto L_0x00eb
        L_0x015b:
            r7 = 1
            goto L_0x0165
        L_0x015d:
            boolean r7 = r4.equals(r6)
            if (r7 != 0) goto L_0x0164
            goto L_0x00eb
        L_0x0164:
            r7 = 0
        L_0x0165:
            switch(r7) {
                case 0: goto L_0x01c4;
                case 1: goto L_0x01bc;
                case 2: goto L_0x01b4;
                case 3: goto L_0x01ac;
                case 4: goto L_0x01a4;
                case 5: goto L_0x019c;
                case 6: goto L_0x0194;
                case 7: goto L_0x018c;
                case 8: goto L_0x0184;
                case 9: goto L_0x017c;
                case 10: goto L_0x0174;
                default: goto L_0x0168;
            }
        L_0x0168:
            if (r14 != 0) goto L_0x016f
            java.util.HashMap r14 = new java.util.HashMap
            r14.<init>()
        L_0x016f:
            r1.y0(r2, r14, r4)
            goto L_0x00d5
        L_0x0174:
            java.lang.String r4 = r17.x0()
            r3.f19113i = r4
            goto L_0x00d5
        L_0x017c:
            java.util.ArrayList r4 = r1.p0(r2, r0)
            r3.f19114k = r4
            goto L_0x00d5
        L_0x0184:
            java.lang.Double r4 = r17.u()
            r3.f19109e = r4
            goto L_0x00d5
        L_0x018c:
            java.lang.Double r4 = r17.u()
            r3.j = r4
            goto L_0x00d5
        L_0x0194:
            java.lang.String r4 = r17.x0()
            r3.f19106b = r4
            goto L_0x00d5
        L_0x019c:
            java.lang.String r4 = r17.x0()
            r3.f19108d = r4
            goto L_0x00d5
        L_0x01a4:
            java.lang.Double r4 = r17.u()
            r3.f19112h = r4
            goto L_0x00d5
        L_0x01ac:
            java.lang.Double r4 = r17.u()
            r3.f19111g = r4
            goto L_0x00d5
        L_0x01b4:
            java.lang.Double r4 = r17.u()
            r3.f19110f = r4
            goto L_0x00d5
        L_0x01bc:
            java.lang.String r4 = r17.x0()
            r3.f19107c = r4
            goto L_0x00d5
        L_0x01c4:
            java.lang.String r4 = r17.x0()
            r3.f19105a = r4
            goto L_0x00d5
        L_0x01cc:
            r17.n()
            r3.f19115l = r14
            return r3
        L_0x01d2:
            r17.e()
            r3 = r14
            r4 = r3
        L_0x01d7:
            io.sentry.vendor.gson.stream.b r5 = r17.A0()
            io.sentry.vendor.gson.stream.b r7 = io.sentry.vendor.gson.stream.b.NAME
            if (r5 != r7) goto L_0x020f
            java.lang.String r5 = r17.t0()
            r5.getClass()
            boolean r7 = r5.equals(r6)
            if (r7 != 0) goto L_0x0209
            java.lang.String r7 = "windows"
            boolean r7 = r5.equals(r7)
            if (r7 != 0) goto L_0x01ff
            if (r4 != 0) goto L_0x01fb
            java.util.HashMap r4 = new java.util.HashMap
            r4.<init>()
        L_0x01fb:
            r1.y0(r2, r4, r5)
            goto L_0x01d7
        L_0x01ff:
            io.sentry.protocol.D r3 = new io.sentry.protocol.D
            r3.<init>(r15)
            java.util.ArrayList r3 = r1.p0(r2, r3)
            goto L_0x01d7
        L_0x0209:
            java.lang.String r5 = r17.x0()
            r14 = r5
            goto L_0x01d7
        L_0x020f:
            r17.n()
            io.sentry.protocol.F r1 = new io.sentry.protocol.F
            r1.<init>(r14, r3)
            r1.f19104c = r4
            return r1
        L_0x021a:
            r17.e()
            io.sentry.protocol.E r3 = new io.sentry.protocol.E
            r3.<init>()
            r4 = r14
        L_0x0223:
            io.sentry.vendor.gson.stream.b r6 = r17.A0()
            io.sentry.vendor.gson.stream.b r8 = io.sentry.vendor.gson.stream.b.NAME
            if (r6 != r8) goto L_0x0334
            java.lang.String r6 = r17.t0()
            r6.getClass()
            int r8 = r6.hashCode()
            switch(r8) {
                case -265713450: goto L_0x027b;
                case 3355: goto L_0x0272;
                case 102225: goto L_0x0267;
                case 3076010: goto L_0x025c;
                case 3373707: goto L_0x0251;
                case 96619420: goto L_0x0246;
                case 1480014044: goto L_0x023b;
                default: goto L_0x0239;
            }
        L_0x0239:
            r8 = -1
            goto L_0x0285
        L_0x023b:
            java.lang.String r8 = "ip_address"
            boolean r8 = r6.equals(r8)
            if (r8 != 0) goto L_0x0244
            goto L_0x0239
        L_0x0244:
            r8 = 6
            goto L_0x0285
        L_0x0246:
            java.lang.String r8 = "email"
            boolean r8 = r6.equals(r8)
            if (r8 != 0) goto L_0x024f
            goto L_0x0239
        L_0x024f:
            r8 = 5
            goto L_0x0285
        L_0x0251:
            java.lang.String r8 = "name"
            boolean r8 = r6.equals(r8)
            if (r8 != 0) goto L_0x025a
            goto L_0x0239
        L_0x025a:
            r8 = 4
            goto L_0x0285
        L_0x025c:
            java.lang.String r8 = "data"
            boolean r8 = r6.equals(r8)
            if (r8 != 0) goto L_0x0265
            goto L_0x0239
        L_0x0265:
            r8 = 3
            goto L_0x0285
        L_0x0267:
            java.lang.String r8 = "geo"
            boolean r8 = r6.equals(r8)
            if (r8 != 0) goto L_0x0270
            goto L_0x0239
        L_0x0270:
            r8 = 2
            goto L_0x0285
        L_0x0272:
            boolean r8 = r6.equals(r7)
            if (r8 != 0) goto L_0x0279
            goto L_0x0239
        L_0x0279:
            r8 = 1
            goto L_0x0285
        L_0x027b:
            java.lang.String r8 = "username"
            boolean r8 = r6.equals(r8)
            if (r8 != 0) goto L_0x0284
            goto L_0x0239
        L_0x0284:
            r8 = 0
        L_0x0285:
            switch(r8) {
                case 0: goto L_0x032c;
                case 1: goto L_0x0324;
                case 2: goto L_0x02b7;
                case 3: goto L_0x02a9;
                case 4: goto L_0x02a1;
                case 5: goto L_0x029a;
                case 6: goto L_0x0293;
                default: goto L_0x0288;
            }
        L_0x0288:
            if (r4 != 0) goto L_0x028f
            java.util.concurrent.ConcurrentHashMap r4 = new java.util.concurrent.ConcurrentHashMap
            r4.<init>()
        L_0x028f:
            r1.y0(r2, r4, r6)
            goto L_0x0223
        L_0x0293:
            java.lang.String r6 = r17.x0()
            r3.f19097d = r6
            goto L_0x0223
        L_0x029a:
            java.lang.String r6 = r17.x0()
            r3.f19094a = r6
            goto L_0x0223
        L_0x02a1:
            java.lang.String r6 = r17.x0()
            r3.f19098e = r6
            goto L_0x0223
        L_0x02a9:
            java.lang.Object r6 = r17.u0()
            java.util.Map r6 = (java.util.Map) r6
            java.util.concurrent.ConcurrentHashMap r6 = c1.K.s(r6)
            r3.f19100g = r6
            goto L_0x0223
        L_0x02b7:
            r17.e()
            io.sentry.protocol.h r6 = new io.sentry.protocol.h
            r6.<init>()
            r8 = r14
        L_0x02c0:
            io.sentry.vendor.gson.stream.b r9 = r17.A0()
            io.sentry.vendor.gson.stream.b r5 = io.sentry.vendor.gson.stream.b.NAME
            if (r9 != r5) goto L_0x031b
            java.lang.String r5 = r17.t0()
            r5.getClass()
            int r9 = r5.hashCode()
            switch(r9) {
                case -934795532: goto L_0x02ee;
                case 3053931: goto L_0x02e3;
                case 1481071862: goto L_0x02d8;
                default: goto L_0x02d6;
            }
        L_0x02d6:
            r9 = -1
            goto L_0x02f8
        L_0x02d8:
            java.lang.String r9 = "country_code"
            boolean r9 = r5.equals(r9)
            if (r9 != 0) goto L_0x02e1
            goto L_0x02d6
        L_0x02e1:
            r9 = 2
            goto L_0x02f8
        L_0x02e3:
            java.lang.String r9 = "city"
            boolean r9 = r5.equals(r9)
            if (r9 != 0) goto L_0x02ec
            goto L_0x02d6
        L_0x02ec:
            r9 = 1
            goto L_0x02f8
        L_0x02ee:
            java.lang.String r9 = "region"
            boolean r9 = r5.equals(r9)
            if (r9 != 0) goto L_0x02f7
            goto L_0x02d6
        L_0x02f7:
            r9 = 0
        L_0x02f8:
            switch(r9) {
                case 0: goto L_0x0314;
                case 1: goto L_0x030d;
                case 2: goto L_0x0306;
                default: goto L_0x02fb;
            }
        L_0x02fb:
            if (r8 != 0) goto L_0x0302
            java.util.concurrent.ConcurrentHashMap r8 = new java.util.concurrent.ConcurrentHashMap
            r8.<init>()
        L_0x0302:
            r1.y0(r2, r8, r5)
            goto L_0x02c0
        L_0x0306:
            java.lang.String r5 = r17.x0()
            r6.f19178b = r5
            goto L_0x02c0
        L_0x030d:
            java.lang.String r5 = r17.x0()
            r6.f19177a = r5
            goto L_0x02c0
        L_0x0314:
            java.lang.String r5 = r17.x0()
            r6.f19179c = r5
            goto L_0x02c0
        L_0x031b:
            r6.f19180d = r8
            r17.n()
            r3.f19099f = r6
            goto L_0x0223
        L_0x0324:
            java.lang.String r5 = r17.x0()
            r3.f19095b = r5
            goto L_0x0223
        L_0x032c:
            java.lang.String r5 = r17.x0()
            r3.f19096c = r5
            goto L_0x0223
        L_0x0334:
            r3.f19101h = r4
            r17.n()
            return r3
        */
        throw new UnsupportedOperationException("Method not decompiled: io.sentry.protocol.D.a(io.sentry.x0, io.sentry.ILogger):java.lang.Object");
    }
}
