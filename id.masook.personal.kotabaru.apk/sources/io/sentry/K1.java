package io.sentry;

import I4.C0095i;
import c4.C0453f;
import com.facebook.stetho.common.Utf8Charset;
import io.sentry.clientreport.b;
import io.sentry.protocol.A;
import java.io.BufferedReader;
import java.io.ByteArrayInputStream;
import java.io.ByteArrayOutputStream;
import java.io.File;
import java.io.InputStreamReader;
import java.nio.ByteBuffer;
import java.nio.ByteOrder;
import java.nio.charset.Charset;
import java.util.LinkedHashMap;
import java.util.Map;
import java.util.concurrent.Callable;
import k4.u0;

public final class K1 {

    /* renamed from: d  reason: collision with root package name */
    public static final Charset f18104d = Charset.forName(Utf8Charset.NAME);

    /* renamed from: a  reason: collision with root package name */
    public final L1 f18105a;

    /* renamed from: b  reason: collision with root package name */
    public final Callable f18106b;

    /* renamed from: c  reason: collision with root package name */
    public byte[] f18107c;

    public K1(L1 l12, byte[] bArr) {
        this.f18105a = l12;
        this.f18107c = bArr;
        this.f18106b = null;
    }

    public static void a(long j, long j5, String str) {
        if (j > j5) {
            throw new Exception(String.format("Dropping attachment with filename '%s', because the size of the passed bytes with %d bytes is bigger than the maximum allowed attachment size of %d bytes.", new Object[]{str, Long.valueOf(j), Long.valueOf(j5)}));
        }
    }

    public static K1 b(C1191c0 c0Var, b bVar) {
        u0.y(c0Var, "ISerializer is required.");
        C1219j1 j1Var = new C1219j1((Object) new C0095i(c0Var, bVar, 4), 3);
        return new K1(new L1(R1.resolve(bVar), new H1(j1Var, 4), "application/json", (String) null, (String) null), (Callable) new H1(j1Var, 5));
    }

    public static K1 c(C1158a1 a1Var, C1191c0 c0Var) {
        File file = a1Var.f18208k;
        C1219j1 j1Var = new C1219j1((Object) new C0453f(file, a1Var, c0Var, 2), 3);
        return new K1(new L1(R1.ProfileChunk, (Callable) new H1(j1Var, 12), "application-json", file.getName(), (String) null, a1Var.f18204f, (Integer) null), (Callable) new H1(j1Var, 13));
    }

    public static K1 d(C1191c0 c0Var, v2 v2Var) {
        u0.y(c0Var, "ISerializer is required.");
        u0.y(v2Var, "Session is required.");
        C1219j1 j1Var = new C1219j1((Object) new C0095i(c0Var, v2Var, 2), 3);
        return new K1(new L1(R1.Session, new H1(j1Var, 7), "application/json", (String) null, (String) null), (Callable) new H1(j1Var, 11));
    }

    public static byte[] h(LinkedHashMap linkedHashMap) {
        ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
        try {
            byteArrayOutputStream.write((byte) (linkedHashMap.size() | 128));
            for (Map.Entry entry : linkedHashMap.entrySet()) {
                byte[] bytes = ((String) entry.getKey()).getBytes(f18104d);
                int length = bytes.length;
                byteArrayOutputStream.write(-39);
                byteArrayOutputStream.write((byte) length);
                byteArrayOutputStream.write(bytes);
                byte[] bArr = (byte[]) entry.getValue();
                int length2 = bArr.length;
                byteArrayOutputStream.write(-58);
                byteArrayOutputStream.write(ByteBuffer.allocate(4).order(ByteOrder.BIG_ENDIAN).putInt(length2).array());
                byteArrayOutputStream.write(bArr);
            }
            byte[] byteArray = byteArrayOutputStream.toByteArray();
            byteArrayOutputStream.close();
            return byteArray;
        } catch (Throwable th) {
            th.addSuppressed(th);
        }
        throw th;
    }

    public final b e(C1191c0 c0Var) {
        L1 l12 = this.f18105a;
        if (l12 == null || l12.f18113e != R1.ClientReport) {
            return null;
        }
        BufferedReader bufferedReader = new BufferedReader(new InputStreamReader(new ByteArrayInputStream(f()), f18104d));
        try {
            b bVar = (b) c0Var.a(bufferedReader, b.class);
            bufferedReader.close();
            return bVar;
        } catch (Throwable th) {
            th.addSuppressed(th);
        }
        throw th;
    }

    public final byte[] f() {
        Callable callable;
        if (this.f18107c == null && (callable = this.f18106b) != null) {
            this.f18107c = (byte[]) callable.call();
        }
        return this.f18107c;
    }

    public final A g(C1191c0 c0Var) {
        L1 l12 = this.f18105a;
        if (l12 == null || l12.f18113e != R1.Transaction) {
            return null;
        }
        BufferedReader bufferedReader = new BufferedReader(new InputStreamReader(new ByteArrayInputStream(f()), f18104d));
        try {
            A a3 = (A) c0Var.a(bufferedReader, A.class);
            bufferedReader.close();
            return a3;
        } catch (Throwable th) {
            th.addSuppressed(th);
        }
        throw th;
    }

    public K1(L1 l12, Callable callable) {
        this.f18105a = l12;
        this.f18106b = callable;
        this.f18107c = null;
    }
}
