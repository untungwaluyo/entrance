package com.facetec.sdk;

import com.facetec.sdk.od;
import java.io.Closeable;

public final class oo implements Closeable {

    /* renamed from: m  reason: collision with root package name */
    public static int f12304m;

    /* renamed from: o  reason: collision with root package name */
    public static int f12305o;

    /* renamed from: a  reason: collision with root package name */
    public final oe f12306a;

    /* renamed from: b  reason: collision with root package name */
    final int f12307b;

    /* renamed from: c  reason: collision with root package name */
    public final String f12308c;

    /* renamed from: d  reason: collision with root package name */
    final oh f12309d;

    /* renamed from: e  reason: collision with root package name */
    final on f12310e;

    /* renamed from: f  reason: collision with root package name */
    final oo f12311f;

    /* renamed from: g  reason: collision with root package name */
    final od f12312g;

    /* renamed from: h  reason: collision with root package name */
    final oo f12313h;

    /* renamed from: i  reason: collision with root package name */
    public final ok f12314i;
    final oo j;

    /* renamed from: k  reason: collision with root package name */
    final long f12315k;

    /* renamed from: l  reason: collision with root package name */
    final long f12316l;

    /* renamed from: n  reason: collision with root package name */
    private volatile nn f12317n;

    public static class e {

        /* renamed from: k  reason: collision with root package name */
        public static int f12318k;

        /* renamed from: o  reason: collision with root package name */
        public static int f12319o;

        /* renamed from: a  reason: collision with root package name */
        on f12320a;

        /* renamed from: b  reason: collision with root package name */
        int f12321b;

        /* renamed from: c  reason: collision with root package name */
        oe f12322c;

        /* renamed from: d  reason: collision with root package name */
        String f12323d;

        /* renamed from: e  reason: collision with root package name */
        oh f12324e;

        /* renamed from: f  reason: collision with root package name */
        oo f12325f;

        /* renamed from: g  reason: collision with root package name */
        public oo f12326g;

        /* renamed from: h  reason: collision with root package name */
        oo f12327h;

        /* renamed from: i  reason: collision with root package name */
        ok f12328i;
        public od.d j;

        /* renamed from: m  reason: collision with root package name */
        long f12329m;

        /* renamed from: n  reason: collision with root package name */
        long f12330n;

        public e() {
            this.f12321b = -1;
            this.j = new od.d();
        }

        public final e a(ok okVar) {
            this.f12328i = okVar;
            return this;
        }

        public final e c(int i6) {
            this.f12321b = i6;
            return this;
        }

        public final e d(on onVar) {
            this.f12320a = onVar;
            return this;
        }

        public final e e(oh ohVar) {
            this.f12324e = ohVar;
            return this;
        }

        private static void e(String str, oo ooVar) {
            if (ooVar.f12314i != null) {
                StringBuilder sb = new StringBuilder();
                sb.append(str);
                sb.append(".body != null");
                throw new IllegalArgumentException(sb.toString());
            } else if (ooVar.f12311f != null) {
                StringBuilder sb2 = new StringBuilder();
                sb2.append(str);
                sb2.append(".networkResponse != null");
                throw new IllegalArgumentException(sb2.toString());
            } else if (ooVar.f12313h != null) {
                StringBuilder sb3 = new StringBuilder();
                sb3.append(str);
                sb3.append(".cacheResponse != null");
                throw new IllegalArgumentException(sb3.toString());
            } else if (ooVar.j != null) {
                StringBuilder sb4 = new StringBuilder();
                sb4.append(str);
                sb4.append(".priorResponse != null");
                throw new IllegalArgumentException(sb4.toString());
            }
        }

        public final e a(long j5) {
            this.f12330n = j5;
            return this;
        }

        public final e c(String str) {
            this.f12323d = str;
            return this;
        }

        public final e d(od odVar) {
            this.j = odVar.d();
            return this;
        }

        public static int a() {
            int i6 = f12319o;
            int i9 = i6 % 7367436;
            f12319o = i6 + 1;
            if (i9 != 0) {
                return f12318k;
            }
            int id2 = (int) Thread.currentThread().getId();
            f12318k = id2;
            return id2;
        }

        public final e c(oe oeVar) {
            this.f12322c = oeVar;
            return this;
        }

        public final e d(oo ooVar) {
            if (ooVar != null) {
                e("cacheResponse", ooVar);
            }
            this.f12325f = ooVar;
            return this;
        }

        public e(oo ooVar) {
            this.f12321b = -1;
            this.f12320a = ooVar.f12310e;
            this.f12324e = ooVar.f12309d;
            this.f12321b = ooVar.f12307b;
            this.f12323d = ooVar.f12308c;
            this.f12322c = ooVar.f12306a;
            this.j = ooVar.f12312g.d();
            this.f12328i = ooVar.f12314i;
            this.f12327h = ooVar.f12311f;
            this.f12325f = ooVar.f12313h;
            this.f12326g = ooVar.j;
            this.f12330n = ooVar.f12316l;
            this.f12329m = ooVar.f12315k;
        }

        public final e c(String str, String str2) {
            this.j.a(str, str2);
            return this;
        }

        public final e c(oo ooVar) {
            if (ooVar != null) {
                e("networkResponse", ooVar);
            }
            this.f12327h = ooVar;
            return this;
        }

        public final oo c() {
            if (this.f12320a == null) {
                throw new IllegalStateException("request == null");
            } else if (this.f12324e == null) {
                throw new IllegalStateException("protocol == null");
            } else if (this.f12321b < 0) {
                StringBuilder sb = new StringBuilder("code < 0: ");
                sb.append(this.f12321b);
                throw new IllegalStateException(sb.toString());
            } else if (this.f12323d != null) {
                return new oo(this);
            } else {
                throw new IllegalStateException("message == null");
            }
        }

        public final e e(long j5) {
            this.f12329m = j5;
            return this;
        }
    }

    public oo(e eVar) {
        this.f12310e = eVar.f12320a;
        this.f12309d = eVar.f12324e;
        this.f12307b = eVar.f12321b;
        this.f12308c = eVar.f12323d;
        this.f12306a = eVar.f12322c;
        this.f12312g = eVar.j.c();
        this.f12314i = eVar.f12328i;
        this.f12311f = eVar.f12327h;
        this.f12313h = eVar.f12325f;
        this.j = eVar.f12326g;
        this.f12316l = eVar.f12330n;
        this.f12315k = eVar.f12329m;
    }

    public static int o() {
        int i6 = f12304m;
        int i9 = i6 % 9897384;
        f12304m = i6 + 1;
        if (i9 != 0) {
            return f12305o;
        }
        int priority = Thread.currentThread().getPriority();
        f12305o = priority;
        return priority;
    }

    public final boolean a() {
        int i6 = this.f12307b;
        if (i6 < 200 || i6 >= 300) {
            return false;
        }
        return true;
    }

    public final int b() {
        return this.f12307b;
    }

    public final ok c() {
        return this.f12314i;
    }

    public final void close() {
        ok okVar = this.f12314i;
        if (okVar != null) {
            okVar.close();
            return;
        }
        throw new IllegalStateException("response is not eligible for a body and must not be closed");
    }

    public final on d() {
        return this.f12310e;
    }

    public final od e() {
        return this.f12312g;
    }

    public final nn f() {
        nn nnVar = this.f12317n;
        if (nnVar != null) {
            return nnVar;
        }
        nn d9 = nn.d(this.f12312g);
        this.f12317n = d9;
        return d9;
    }

    public final oo g() {
        return this.j;
    }

    public final long h() {
        return this.f12315k;
    }

    public final long i() {
        return this.f12316l;
    }

    public final e j() {
        return new e(this);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("Response{protocol=");
        sb.append(this.f12309d);
        sb.append(", code=");
        sb.append(this.f12307b);
        sb.append(", message=");
        sb.append(this.f12308c);
        sb.append(", url=");
        sb.append(this.f12310e.e());
        sb.append('}');
        return sb.toString();
    }

    public final String e(String str) {
        String b9 = this.f12312g.b(str);
        if (b9 != null) {
            return b9;
        }
        return null;
    }
}
