package o2;

import android.support.v4.media.session.h;
import android.util.JsonReader;
import android.util.JsonToken;
import java.io.BufferedReader;
import java.io.IOException;

public final class u {

    /* renamed from: a  reason: collision with root package name */
    public final long f21254a;

    public u(long j) {
        this.f21254a = j;
    }

    public static u a(BufferedReader bufferedReader) {
        JsonReader jsonReader = new JsonReader(bufferedReader);
        try {
            jsonReader.beginObject();
            while (jsonReader.hasNext()) {
                if (!jsonReader.nextName().equals("nextRequestWaitMillis")) {
                    jsonReader.skipValue();
                } else if (jsonReader.peek() == JsonToken.STRING) {
                    return new u(Long.parseLong(jsonReader.nextString()));
                } else {
                    u uVar = new u(jsonReader.nextLong());
                    jsonReader.close();
                    return uVar;
                }
            }
            throw new IOException("Response is missing nextRequestWaitMillis field.");
        } finally {
            jsonReader.close();
        }
    }

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof u)) {
            return false;
        }
        if (this.f21254a == ((u) obj).f21254a) {
            return true;
        }
        return false;
    }

    public final int hashCode() {
        long j = this.f21254a;
        return 1000003 ^ ((int) ((j >>> 32) ^ j));
    }

    public final String toString() {
        return h.p(new StringBuilder("LogResponse{nextRequestWaitMillis="), this.f21254a, "}");
    }
}
