package w4;

import android.util.Base64;
import android.util.JsonWriter;
import java.io.Writer;
import java.util.Collection;
import java.util.HashMap;
import java.util.Map;
import u4.C1764c;
import u4.C1765d;
import u4.C1766e;
import u4.C1767f;
import u4.C1768g;

public final class e implements C1766e, C1768g {

    /* renamed from: a  reason: collision with root package name */
    public final boolean f23920a = true;

    /* renamed from: b  reason: collision with root package name */
    public final JsonWriter f23921b;

    /* renamed from: c  reason: collision with root package name */
    public final HashMap f23922c;

    /* renamed from: d  reason: collision with root package name */
    public final HashMap f23923d;

    /* renamed from: e  reason: collision with root package name */
    public final C1827a f23924e;

    /* renamed from: f  reason: collision with root package name */
    public final boolean f23925f;

    public e(Writer writer, HashMap hashMap, HashMap hashMap2, C1827a aVar, boolean z9) {
        this.f23921b = new JsonWriter(writer);
        this.f23922c = hashMap;
        this.f23923d = hashMap2;
        this.f23924e = aVar;
        this.f23925f = z9;
    }

    public final C1766e a(C1764c cVar, Object obj) {
        i(obj, cVar.f23460a);
        return this;
    }

    public final C1766e b(C1764c cVar, double d9) {
        String str = cVar.f23460a;
        j();
        JsonWriter jsonWriter = this.f23921b;
        jsonWriter.name(str);
        j();
        jsonWriter.value(d9);
        return this;
    }

    public final C1768g c(String str) {
        j();
        this.f23921b.value(str);
        return this;
    }

    public final C1766e d(C1764c cVar, int i6) {
        String str = cVar.f23460a;
        j();
        JsonWriter jsonWriter = this.f23921b;
        jsonWriter.name(str);
        j();
        jsonWriter.value((long) i6);
        return this;
    }

    public final C1768g e(boolean z9) {
        j();
        this.f23921b.value(z9);
        return this;
    }

    public final C1766e f(C1764c cVar, boolean z9) {
        String str = cVar.f23460a;
        j();
        JsonWriter jsonWriter = this.f23921b;
        jsonWriter.name(str);
        j();
        jsonWriter.value(z9);
        return this;
    }

    public final C1766e g(C1764c cVar, long j) {
        String str = cVar.f23460a;
        j();
        JsonWriter jsonWriter = this.f23921b;
        jsonWriter.name(str);
        j();
        jsonWriter.value(j);
        return this;
    }

    public final e h(Object obj) {
        int i6 = 0;
        JsonWriter jsonWriter = this.f23921b;
        if (obj == null) {
            jsonWriter.nullValue();
            return this;
        } else if (obj instanceof Number) {
            jsonWriter.value((Number) obj);
            return this;
        } else if (obj.getClass().isArray()) {
            if (obj instanceof byte[]) {
                j();
                jsonWriter.value(Base64.encodeToString((byte[]) obj, 2));
                return this;
            }
            jsonWriter.beginArray();
            if (obj instanceof int[]) {
                int[] iArr = (int[]) obj;
                int length = iArr.length;
                while (i6 < length) {
                    jsonWriter.value((long) iArr[i6]);
                    i6++;
                }
            } else if (obj instanceof long[]) {
                long[] jArr = (long[]) obj;
                int length2 = jArr.length;
                while (i6 < length2) {
                    long j = jArr[i6];
                    j();
                    jsonWriter.value(j);
                    i6++;
                }
            } else if (obj instanceof double[]) {
                double[] dArr = (double[]) obj;
                int length3 = dArr.length;
                while (i6 < length3) {
                    jsonWriter.value(dArr[i6]);
                    i6++;
                }
            } else if (obj instanceof boolean[]) {
                boolean[] zArr = (boolean[]) obj;
                int length4 = zArr.length;
                while (i6 < length4) {
                    jsonWriter.value(zArr[i6]);
                    i6++;
                }
            } else if (obj instanceof Number[]) {
                Number[] numberArr = (Number[]) obj;
                int length5 = numberArr.length;
                while (i6 < length5) {
                    h(numberArr[i6]);
                    i6++;
                }
            } else {
                Object[] objArr = (Object[]) obj;
                int length6 = objArr.length;
                while (i6 < length6) {
                    h(objArr[i6]);
                    i6++;
                }
            }
            jsonWriter.endArray();
            return this;
        } else if (obj instanceof Collection) {
            jsonWriter.beginArray();
            for (Object h5 : (Collection) obj) {
                h(h5);
            }
            jsonWriter.endArray();
            return this;
        } else if (obj instanceof Map) {
            jsonWriter.beginObject();
            for (Map.Entry entry : ((Map) obj).entrySet()) {
                Object key = entry.getKey();
                try {
                    i(entry.getValue(), (String) key);
                } catch (ClassCastException e9) {
                    throw new RuntimeException(String.format("Only String keys are currently supported in maps, got %s of type %s instead.", new Object[]{key, key.getClass()}), e9);
                }
            }
            jsonWriter.endObject();
            return this;
        } else {
            C1765d dVar = (C1765d) this.f23922c.get(obj.getClass());
            if (dVar != null) {
                jsonWriter.beginObject();
                dVar.a(obj, this);
                jsonWriter.endObject();
                return this;
            }
            C1767f fVar = (C1767f) this.f23923d.get(obj.getClass());
            if (fVar != null) {
                fVar.a(obj, this);
                return this;
            } else if (obj instanceof Enum) {
                if (obj instanceof f) {
                    int number = ((f) obj).getNumber();
                    j();
                    jsonWriter.value((long) number);
                } else {
                    String name = ((Enum) obj).name();
                    j();
                    jsonWriter.value(name);
                }
                return this;
            } else {
                jsonWriter.beginObject();
                this.f23924e.a(obj, this);
                throw null;
            }
        }
    }

    public final e i(Object obj, String str) {
        boolean z9 = this.f23925f;
        JsonWriter jsonWriter = this.f23921b;
        if (z9) {
            if (obj != null) {
                j();
                jsonWriter.name(str);
                h(obj);
            }
            return this;
        }
        j();
        jsonWriter.name(str);
        if (obj == null) {
            jsonWriter.nullValue();
        } else {
            h(obj);
        }
        return this;
    }

    public final void j() {
        if (!this.f23920a) {
            throw new IllegalStateException("Parent context used since this context was created. Cannot use this context anymore.");
        }
    }
}
