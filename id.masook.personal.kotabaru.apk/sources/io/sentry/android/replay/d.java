package io.sentry.android.replay;

import io.sentry.n2;
import java.util.Date;
import java.util.List;
import kotlin.jvm.internal.k;

public final class d {

    /* renamed from: a  reason: collision with root package name */
    public final v f18723a;

    /* renamed from: b  reason: collision with root package name */
    public final i f18724b;

    /* renamed from: c  reason: collision with root package name */
    public final Date f18725c;

    /* renamed from: d  reason: collision with root package name */
    public final int f18726d;

    /* renamed from: e  reason: collision with root package name */
    public final long f18727e;

    /* renamed from: f  reason: collision with root package name */
    public final n2 f18728f;

    /* renamed from: g  reason: collision with root package name */
    public final String f18729g;

    /* renamed from: h  reason: collision with root package name */
    public final List f18730h;

    public d(v vVar, i iVar, Date date, int i6, long j, n2 n2Var, String str, List list) {
        this.f18723a = vVar;
        this.f18724b = iVar;
        this.f18725c = date;
        this.f18726d = i6;
        this.f18727e = j;
        this.f18728f = n2Var;
        this.f18729g = str;
        this.f18730h = list;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof d)) {
            return false;
        }
        d dVar = (d) obj;
        return k.a(this.f18723a, dVar.f18723a) && k.a(this.f18724b, dVar.f18724b) && k.a(this.f18725c, dVar.f18725c) && this.f18726d == dVar.f18726d && this.f18727e == dVar.f18727e && this.f18728f == dVar.f18728f && k.a(this.f18729g, dVar.f18729g) && k.a(this.f18730h, dVar.f18730h);
    }

    public final int hashCode() {
        int i6;
        int hashCode = this.f18724b.hashCode();
        int hashCode2 = this.f18725c.hashCode();
        long j = this.f18727e;
        int hashCode3 = (this.f18728f.hashCode() + ((((((hashCode2 + ((hashCode + (this.f18723a.hashCode() * 31)) * 31)) * 31) + this.f18726d) * 31) + ((int) (j ^ (j >>> 32)))) * 31)) * 31;
        String str = this.f18729g;
        if (str == null) {
            i6 = 0;
        } else {
            i6 = str.hashCode();
        }
        return this.f18730h.hashCode() + ((hashCode3 + i6) * 31);
    }

    public final String toString() {
        return "LastSegmentData(recorderConfig=" + this.f18723a + ", cache=" + this.f18724b + ", timestamp=" + this.f18725c + ", id=" + this.f18726d + ", duration=" + this.f18727e + ", replayType=" + this.f18728f + ", screenAtStart=" + this.f18729g + ", events=" + this.f18730h + ')';
    }
}
