package x4;

import com.facebook.stetho.common.Utf8Charset;
import java.io.ByteArrayOutputStream;
import java.io.OutputStream;
import java.lang.annotation.Annotation;
import java.nio.ByteBuffer;
import java.nio.ByteOrder;
import java.nio.charset.Charset;
import java.util.Collection;
import java.util.HashMap;
import java.util.Map;
import kotlin.jvm.internal.j;
import u4.C1764c;
import u4.C1765d;
import u4.C1766e;
import u4.C1767f;
import w4.C1827a;

public final class f implements C1766e {

    /* renamed from: f  reason: collision with root package name */
    public static final Charset f24149f = Charset.forName(Utf8Charset.NAME);

    /* renamed from: g  reason: collision with root package name */
    public static final C1764c f24150g;

    /* renamed from: h  reason: collision with root package name */
    public static final C1764c f24151h;

    /* renamed from: i  reason: collision with root package name */
    public static final C1827a f24152i = new C1827a(1);

    /* renamed from: a  reason: collision with root package name */
    public OutputStream f24153a;

    /* renamed from: b  reason: collision with root package name */
    public final HashMap f24154b;

    /* renamed from: c  reason: collision with root package name */
    public final HashMap f24155c;

    /* renamed from: d  reason: collision with root package name */
    public final C1827a f24156d;

    /* renamed from: e  reason: collision with root package name */
    public final h f24157e = new h(this);

    static {
        Class<e> cls = e.class;
        f24150g = new C1764c("key", j.j(j.i(cls, new C1839a(1))));
        f24151h = new C1764c("value", j.j(j.i(cls, new C1839a(2))));
    }

    public f(ByteArrayOutputStream byteArrayOutputStream, HashMap hashMap, HashMap hashMap2, C1827a aVar) {
        this.f24153a = byteArrayOutputStream;
        this.f24154b = hashMap;
        this.f24155c = hashMap2;
        this.f24156d = aVar;
    }

    public static int j(C1764c cVar) {
        e eVar = (e) ((Annotation) cVar.f23461b.get(e.class));
        if (eVar != null) {
            return ((C1839a) eVar).f24145a;
        }
        throw new RuntimeException("Field has no @Protobuf config");
    }

    public final C1766e a(C1764c cVar, Object obj) {
        h(cVar, obj, true);
        return this;
    }

    public final C1766e b(C1764c cVar, double d9) {
        c(cVar, d9, true);
        return this;
    }

    public final void c(C1764c cVar, double d9, boolean z9) {
        if (!z9 || d9 != 0.0d) {
            k((j(cVar) << 3) | 1);
            this.f24153a.write(ByteBuffer.allocate(8).order(ByteOrder.LITTLE_ENDIAN).putDouble(d9).array());
        }
    }

    public final C1766e d(C1764c cVar, int i6) {
        e(cVar, i6, true);
        return this;
    }

    public final void e(C1764c cVar, int i6, boolean z9) {
        if (!z9 || i6 != 0) {
            e eVar = (e) ((Annotation) cVar.f23461b.get(e.class));
            if (eVar != null) {
                k(((C1839a) eVar).f24145a << 3);
                k(i6);
                return;
            }
            throw new RuntimeException("Field has no @Protobuf config");
        }
    }

    public final C1766e f(C1764c cVar, boolean z9) {
        e(cVar, z9 ? 1 : 0, true);
        return this;
    }

    public final C1766e g(C1764c cVar, long j) {
        if (j != 0) {
            e eVar = (e) ((Annotation) cVar.f23461b.get(e.class));
            if (eVar != null) {
                k(((C1839a) eVar).f24145a << 3);
                l(j);
            } else {
                throw new RuntimeException("Field has no @Protobuf config");
            }
        }
        return this;
    }

    public final void h(C1764c cVar, Object obj, boolean z9) {
        if (obj != null) {
            if (obj instanceof CharSequence) {
                CharSequence charSequence = (CharSequence) obj;
                if (!z9 || charSequence.length() != 0) {
                    k((j(cVar) << 3) | 2);
                    byte[] bytes = charSequence.toString().getBytes(f24149f);
                    k(bytes.length);
                    this.f24153a.write(bytes);
                }
            } else if (obj instanceof Collection) {
                for (Object h5 : (Collection) obj) {
                    h(cVar, h5, false);
                }
            } else if (obj instanceof Map) {
                for (Map.Entry i6 : ((Map) obj).entrySet()) {
                    i(f24152i, cVar, i6, false);
                }
            } else if (obj instanceof Double) {
                c(cVar, ((Double) obj).doubleValue(), z9);
            } else if (obj instanceof Float) {
                float floatValue = ((Float) obj).floatValue();
                if (!z9 || floatValue != 0.0f) {
                    k((j(cVar) << 3) | 5);
                    this.f24153a.write(ByteBuffer.allocate(4).order(ByteOrder.LITTLE_ENDIAN).putFloat(floatValue).array());
                }
            } else if (obj instanceof Number) {
                long longValue = ((Number) obj).longValue();
                if (!z9 || longValue != 0) {
                    e eVar = (e) ((Annotation) cVar.f23461b.get(e.class));
                    if (eVar != null) {
                        k(((C1839a) eVar).f24145a << 3);
                        l(longValue);
                        return;
                    }
                    throw new RuntimeException("Field has no @Protobuf config");
                }
            } else if (obj instanceof Boolean) {
                e(cVar, ((Boolean) obj).booleanValue() ? 1 : 0, z9);
            } else if (obj instanceof byte[]) {
                byte[] bArr = (byte[]) obj;
                if (!z9 || bArr.length != 0) {
                    k((j(cVar) << 3) | 2);
                    k(bArr.length);
                    this.f24153a.write(bArr);
                }
            } else {
                C1765d dVar = (C1765d) this.f24154b.get(obj.getClass());
                if (dVar != null) {
                    i(dVar, cVar, obj, z9);
                    return;
                }
                C1767f fVar = (C1767f) this.f24155c.get(obj.getClass());
                if (fVar != null) {
                    h hVar = this.f24157e;
                    hVar.f24159a = false;
                    hVar.f24161c = cVar;
                    hVar.f24160b = z9;
                    fVar.a(obj, hVar);
                } else if (obj instanceof C1841c) {
                    e(cVar, ((C1841c) obj).getNumber(), true);
                } else if (obj instanceof Enum) {
                    e(cVar, ((Enum) obj).ordinal(), true);
                } else {
                    i(this.f24156d, cVar, obj, z9);
                }
            }
        }
    }

    /* JADX WARNING: type inference failed for: r0v0, types: [java.io.OutputStream, x4.b] */
    public final void i(C1765d dVar, C1764c cVar, Object obj, boolean z9) {
        OutputStream outputStream;
        ? outputStream2 = new OutputStream();
        outputStream2.f24146a = 0;
        try {
            outputStream = this.f24153a;
            this.f24153a = outputStream2;
            dVar.a(obj, this);
            this.f24153a = outputStream;
            long j = outputStream2.f24146a;
            outputStream2.close();
            if (!z9 || j != 0) {
                k((j(cVar) << 3) | 2);
                l(j);
                dVar.a(obj, this);
                return;
            }
            return;
        } catch (Throwable th) {
            th.addSuppressed(th);
        }
        throw th;
    }

    public final void k(int i6) {
        while (((long) (i6 & -128)) != 0) {
            this.f24153a.write((i6 & 127) | 128);
            i6 >>>= 7;
        }
        this.f24153a.write(i6 & 127);
    }

    public final void l(long j) {
        while ((-128 & j) != 0) {
            this.f24153a.write((((int) j) & 127) | 128);
            j >>>= 7;
        }
        this.f24153a.write(((int) j) & 127);
    }
}
