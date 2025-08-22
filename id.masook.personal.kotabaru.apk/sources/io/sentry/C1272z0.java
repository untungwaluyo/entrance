package io.sentry;

import com.facebook.stetho.common.Utf8Charset;
import g6.C1006w;
import io.sentry.clientreport.a;
import io.sentry.profilemeasurements.b;
import io.sentry.protocol.A;
import io.sentry.protocol.C1238a;
import io.sentry.protocol.C1239b;
import io.sentry.protocol.C1240c;
import io.sentry.protocol.C1241d;
import io.sentry.protocol.C1242e;
import io.sentry.protocol.C1243f;
import io.sentry.protocol.C1244g;
import io.sentry.protocol.D;
import io.sentry.protocol.DebugImage;
import io.sentry.protocol.E;
import io.sentry.protocol.F;
import io.sentry.protocol.G;
import io.sentry.protocol.h;
import io.sentry.protocol.i;
import io.sentry.protocol.j;
import io.sentry.protocol.k;
import io.sentry.protocol.l;
import io.sentry.protocol.m;
import io.sentry.protocol.n;
import io.sentry.protocol.q;
import io.sentry.protocol.r;
import io.sentry.protocol.s;
import io.sentry.protocol.u;
import io.sentry.protocol.v;
import io.sentry.protocol.w;
import io.sentry.protocol.x;
import io.sentry.protocol.y;
import io.sentry.protocol.z;
import io.sentry.rrweb.c;
import io.sentry.rrweb.g;
import java.io.BufferedInputStream;
import java.io.BufferedOutputStream;
import java.io.BufferedWriter;
import java.io.IOException;
import java.io.OutputStream;
import java.io.OutputStreamWriter;
import java.io.Reader;
import java.io.StringWriter;
import java.io.Writer;
import java.nio.charset.Charset;
import java.util.Collection;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;
import k4.u0;

/* renamed from: io.sentry.z0  reason: case insensitive filesystem */
public final class C1272z0 implements C1191c0 {

    /* renamed from: c  reason: collision with root package name */
    public static final Charset f19571c = Charset.forName(Utf8Charset.NAME);

    /* renamed from: a  reason: collision with root package name */
    public final m2 f19572a;

    /* renamed from: b  reason: collision with root package name */
    public final HashMap f19573b;

    public C1272z0(m2 m2Var) {
        this.f19572a = m2Var;
        HashMap hashMap = new HashMap();
        this.f19573b = hashMap;
        hashMap.put(C1238a.class, new a(4));
        hashMap.put(C1198e.class, new C1194d(0));
        hashMap.put(C1239b.class, new a(5));
        hashMap.put(C1240c.class, new a(6));
        hashMap.put(DebugImage.class, new a(7));
        hashMap.put(C1241d.class, new a(8));
        hashMap.put(C1243f.class, new a(9));
        hashMap.put(C1242e.class, new a(10));
        hashMap.put(C1244g.class, new a(11));
        hashMap.put(i.class, new a(13));
        hashMap.put(j.class, new a(14));
        hashMap.put(k.class, new a(15));
        hashMap.put(l.class, new a(16));
        hashMap.put(m.class, new a(17));
        hashMap.put(C1158a1.class, new C1194d(1));
        hashMap.put(C1188b1.class, new C1194d(2));
        hashMap.put(C1196d1.class, new C1194d(3));
        hashMap.put(C1200e1.class, new C1194d(4));
        hashMap.put(io.sentry.profilemeasurements.a.class, new a(2));
        hashMap.put(b.class, new a(3));
        hashMap.put(n.class, new a(18));
        hashMap.put(C1216i1.class, new C1194d(5));
        hashMap.put(io.sentry.rrweb.a.class, new D(3));
        hashMap.put(c.class, new D(4));
        hashMap.put(g.class, new D(6));
        hashMap.put(io.sentry.rrweb.i.class, new D(8));
        hashMap.put(io.sentry.rrweb.j.class, new D(10));
        hashMap.put(io.sentry.rrweb.l.class, new D(11));
        hashMap.put(io.sentry.rrweb.m.class, new D(12));
        hashMap.put(q.class, new a(19));
        hashMap.put(r.class, new a(20));
        hashMap.put(G1.class, new C1194d(7));
        hashMap.put(L1.class, new C1194d(8));
        hashMap.put(M1.class, new C1194d(9));
        hashMap.put(s.class, new a(21));
        hashMap.put(R1.class, new C1194d(10));
        hashMap.put(S1.class, new C1194d(11));
        hashMap.put(T1.class, new C1194d(12));
        hashMap.put(V1.class, new C1194d(15));
        hashMap.put(u.class, new a(23));
        hashMap.put(v.class, new a(24));
        hashMap.put(o2.class, new C1194d(17));
        hashMap.put(w.class, new a(25));
        hashMap.put(x.class, new a(26));
        hashMap.put(y.class, new a(27));
        hashMap.put(C1270y1.class, new C1194d(6));
        hashMap.put(z.class, new a(28));
        hashMap.put(A.class, new a(29));
        hashMap.put(v2.class, new C1194d(19));
        hashMap.put(x2.class, new C1194d(20));
        hashMap.put(z2.class, new C1194d(21));
        hashMap.put(A2.class, new C1194d(22));
        hashMap.put(E.class, new D(0));
        hashMap.put(h.class, new a(12));
        hashMap.put(H2.class, new C1194d(24));
        hashMap.put(io.sentry.clientreport.b.class, new a(0));
        hashMap.put(G.class, new D(2));
        hashMap.put(F.class, new D(1));
    }

    public final Object a(Reader reader, Class cls) {
        C1266x0 x0Var;
        m2 m2Var = this.f19572a;
        try {
            x0Var = new C1266x0(reader);
            C1233o0 o0Var = (C1233o0) this.f19573b.get(cls);
            if (o0Var != null) {
                Object cast = cls.cast(o0Var.a(x0Var, m2Var.getLogger()));
                x0Var.close();
                return cast;
            } else if (cls.isArray() || Collection.class.isAssignableFrom(cls) || String.class.isAssignableFrom(cls) || Map.class.isAssignableFrom(cls)) {
                Object u02 = x0Var.u0();
                x0Var.close();
                return u02;
            } else {
                x0Var.close();
                return null;
            }
        } catch (Exception e9) {
            m2Var.getLogger().q(S1.ERROR, "Error when deserializing", e9);
            return null;
        } catch (Throwable th) {
            th.addSuppressed(th);
        }
        throw th;
    }

    public final void b(C1219j1 j1Var, OutputStream outputStream) {
        m2 m2Var = this.f19572a;
        u0.y(j1Var, "The SentryEnvelope object is required.");
        BufferedWriter bufferedWriter = new BufferedWriter(new OutputStreamWriter(new BufferedOutputStream(outputStream), f19571c));
        try {
            ((G1) j1Var.f19015b).serialize(new V2.n((Writer) bufferedWriter, m2Var.getMaxDepth()), m2Var.getLogger());
            bufferedWriter.write("\n");
            for (K1 k12 : (List) j1Var.f19016c) {
                byte[] f9 = k12.f();
                k12.f18105a.serialize(new V2.n((Writer) bufferedWriter, m2Var.getMaxDepth()), m2Var.getLogger());
                bufferedWriter.write("\n");
                bufferedWriter.flush();
                outputStream.write(f9);
                bufferedWriter.write("\n");
            }
            bufferedWriter.flush();
        } catch (Exception e9) {
            m2Var.getLogger().q(S1.ERROR, "Failed to create envelope item. Dropping it.", e9);
        } catch (Throwable th) {
            bufferedWriter.flush();
            throw th;
        }
    }

    public final String c(ConcurrentHashMap concurrentHashMap) {
        return f(concurrentHashMap, false);
    }

    public final C1219j1 d(BufferedInputStream bufferedInputStream) {
        m2 m2Var = this.f19572a;
        try {
            return m2Var.getEnvelopeReader().a(bufferedInputStream);
        } catch (IOException e9) {
            m2Var.getLogger().q(S1.ERROR, "Error deserializing envelope.", e9);
            return null;
        }
    }

    public final void e(Object obj, BufferedWriter bufferedWriter) {
        u0.y(obj, "The entity is required.");
        m2 m2Var = this.f19572a;
        ILogger logger = m2Var.getLogger();
        S1 s12 = S1.DEBUG;
        if (logger.k(s12)) {
            String f9 = f(obj, m2Var.isEnablePrettySerializationOutput());
            m2Var.getLogger().h(s12, "Serializing object: %s", f9);
        }
        V2.n nVar = new V2.n((Writer) bufferedWriter, m2Var.getMaxDepth());
        ((C1006w) nVar.f5931c).n(nVar, m2Var.getLogger(), obj);
        bufferedWriter.flush();
    }

    public final String f(Object obj, boolean z9) {
        StringWriter stringWriter = new StringWriter();
        m2 m2Var = this.f19572a;
        V2.n nVar = new V2.n((Writer) stringWriter, m2Var.getMaxDepth());
        if (z9) {
            nVar.z("\t");
        }
        ((C1006w) nVar.f5931c).n(nVar, m2Var.getLogger(), obj);
        return stringWriter.toString();
    }
}
