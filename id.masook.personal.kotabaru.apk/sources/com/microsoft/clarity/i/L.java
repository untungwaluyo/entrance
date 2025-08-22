package com.microsoft.clarity.i;

import H7.r;
import V7.p;
import com.microsoft.clarity.models.AssetType;
import com.microsoft.clarity.models.LogLevel;
import com.microsoft.clarity.models.SessionMetadata;
import com.microsoft.clarity.n.b;
import com.microsoft.clarity.n.f;
import com.microsoft.clarity.p.c;
import com.microsoft.clarity.p.d;
import com.microsoft.clarity.p.e;
import com.microsoft.clarity.q.l;
import kotlin.jvm.internal.i;
import kotlin.jvm.internal.k;

public final /* synthetic */ class L extends i implements p {
    public L(M m4) {
        super(2, m4, M.class, "processWebAsset", "processWebAsset(Ljava/lang/String;[B)V", 0);
    }

    public final Object invoke(Object obj, Object obj2) {
        String str = (String) obj;
        byte[] bArr = (byte[]) obj2;
        k.f(str, "p0");
        k.f(bArr, "p1");
        M m4 = (M) this.receiver;
        m4.getClass();
        LogLevel logLevel = l.f15423a;
        l.b("Received web asset " + str + '.');
        b bVar = m4.f14957e;
        SessionMetadata sessionMetadata = m4.f14966o;
        k.c(sessionMetadata);
        String sessionId = sessionMetadata.getSessionId();
        AssetType assetType = AssetType.Web;
        f fVar = (f) bVar;
        fVar.getClass();
        k.f(sessionId, "sessionId");
        k.f(assetType, "type");
        l.b("Save session " + sessionId + " asset " + str);
        e a3 = fVar.a(assetType);
        String a7 = f.a(sessionId, str);
        c cVar = (c) a3;
        k.f(a7, "filename");
        if (!d.a(cVar, a7, false, false, 6).exists()) {
            com.microsoft.clarity.p.f fVar2 = com.microsoft.clarity.p.f.OVERWRITE;
            k.f(fVar2, "mode");
            cVar.a(a7, bArr, bArr.length, fVar2);
        }
        return r.f2055a;
    }
}
