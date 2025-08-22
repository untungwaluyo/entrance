package com.facetec.sdk;

import android.os.Process;
import com.facetec.sdk.oc;
import java.io.Closeable;
import java.io.IOException;
import java.io.InterruptedIOException;
import java.util.ArrayList;
import java.util.concurrent.TimeUnit;

final class oj implements no {

    /* renamed from: g  reason: collision with root package name */
    public static int f12257g;
    public static int j;

    /* renamed from: a  reason: collision with root package name */
    final of f12258a;

    /* renamed from: b  reason: collision with root package name */
    final po f12259b;
    /* access modifiers changed from: package-private */

    /* renamed from: c  reason: collision with root package name */
    public nz f12260c;

    /* renamed from: d  reason: collision with root package name */
    final on f12261d;

    /* renamed from: e  reason: collision with root package name */
    final qw f12262e;

    /* renamed from: f  reason: collision with root package name */
    final boolean f12263f;

    /* renamed from: i  reason: collision with root package name */
    private boolean f12264i;

    public final class b extends oq {

        /* renamed from: c  reason: collision with root package name */
        static final /* synthetic */ boolean f12266c = true;

        /* renamed from: e  reason: collision with root package name */
        final nu f12268e;

        public b(nu nuVar) {
            super("OkHttp %s", oj.this.e());
            this.f12268e = nuVar;
        }

        public final String a() {
            return oj.this.f12261d.e().i();
        }

        public final void b() {
            String str;
            String str2;
            ou ouVar;
            oj.this.f12262e.b();
            try {
                oj ojVar = oj.this;
                ArrayList arrayList = new ArrayList();
                arrayList.addAll(ojVar.f12258a.f12166a);
                arrayList.add(ojVar.f12259b);
                arrayList.add(new ph(ojVar.f12258a.b()));
                of ofVar = ojVar.f12258a;
                nl nlVar = ofVar.f12169f;
                if (nlVar != null) {
                    ouVar = nlVar.f11991b;
                } else {
                    ouVar = ofVar.f12172i;
                }
                arrayList.add(new ov(ouVar));
                arrayList.add(new oz(ojVar.f12258a));
                if (!ojVar.f12263f) {
                    arrayList.addAll(ojVar.f12258a.f12168e);
                }
                arrayList.add(new pf(ojVar.f12263f));
                on onVar = ojVar.f12261d;
                nz nzVar = ojVar.f12260c;
                of ofVar2 = ojVar.f12258a;
                oo c9 = new pj(arrayList, (pi) null, (pg) null, (pc) null, 0, onVar, ojVar, nzVar, ofVar2.f12174l, ofVar2.f12177o, ofVar2.f12173k).c(ojVar.f12261d);
                if (!ojVar.f12259b.c()) {
                    this.f12268e.b(c9);
                    oj.this.f12258a.l().c(this);
                    return;
                }
                or.b((Closeable) c9);
                throw new IOException("Canceled");
            } catch (IOException e9) {
                IOException a3 = oj.this.a(e9);
                if (0 != 0) {
                    qp f9 = qp.f();
                    StringBuilder sb = new StringBuilder("Callback failure for ");
                    oj ojVar2 = oj.this;
                    StringBuilder sb2 = new StringBuilder();
                    if (ojVar2.f12259b.c()) {
                        str = "canceled ";
                    } else {
                        str = "";
                    }
                    sb2.append(str);
                    if (ojVar2.f12263f) {
                        str2 = "web socket";
                    } else {
                        str2 = "call";
                    }
                    sb2.append(str2);
                    sb2.append(" to ");
                    sb2.append(ojVar2.e());
                    sb.append(sb2.toString());
                    f9.a(4, sb.toString(), a3);
                } else {
                    nz unused = oj.this.f12260c;
                    this.f12268e.b(a3);
                }
            } catch (Throwable th) {
                oj.this.f12258a.l().c(this);
                throw th;
            }
        }
    }

    private oj(of ofVar, on onVar, boolean z9) {
        this.f12258a = ofVar;
        this.f12261d = onVar;
        this.f12263f = z9;
        this.f12259b = new po(ofVar, z9);
        AnonymousClass4 r42 = new qw() {
            public final void d() {
                oj.this.b();
            }
        };
        this.f12262e = r42;
        r42.d((long) ofVar.f12175m, TimeUnit.MILLISECONDS);
    }

    public final void b() {
        pg pgVar;
        pc pcVar;
        po poVar = this.f12259b;
        poVar.f12527e = true;
        pi piVar = poVar.f12526d;
        if (piVar != null) {
            synchronized (piVar.f12482a) {
                piVar.f12489h = true;
                pgVar = piVar.f12488g;
                pcVar = piVar.f12484c;
            }
            if (pgVar != null) {
                pgVar.b();
            } else if (pcVar != null) {
                pcVar.a();
            }
        }
    }

    public final /* synthetic */ Object clone() {
        return a(this.f12258a, this.f12261d, this.f12263f);
    }

    public final void d(nu nuVar) {
        synchronized (this) {
            if (!this.f12264i) {
                this.f12264i = true;
            } else {
                throw new IllegalStateException("Already Executed");
            }
        }
        this.f12259b.f12525a = qp.f().e("response.body().close()");
        ny l5 = this.f12258a.l();
        b bVar = new b(nuVar);
        synchronized (l5) {
            l5.f12101b.add(bVar);
        }
        l5.e();
    }

    public final String e() {
        oc.e c9 = this.f12261d.e().c("/...");
        c9.f12141d = oc.e("", " \"':;<=>@[]^`{}|/\\?#", false, false, false, true);
        c9.f12138a = oc.e("", " \"':;<=>@[]^`{}|/\\?#", false, false, false, true);
        return c9.a().toString();
    }

    public static oj a(of ofVar, on onVar, boolean z9) {
        oj ojVar = new oj(ofVar, onVar, z9);
        ojVar.f12260c = ofVar.f12167b.c();
        return ojVar;
    }

    public final IOException a(IOException iOException) {
        if (!this.f12262e.a()) {
            return iOException;
        }
        InterruptedIOException interruptedIOException = new InterruptedIOException("timeout");
        if (iOException != null) {
            interruptedIOException.initCause(iOException);
        }
        return interruptedIOException;
    }

    public static int d() {
        int i6 = f12257g;
        int i9 = i6 % 9252152;
        f12257g = i6 + 1;
        if (i9 != 0) {
            return j;
        }
        int myPid = Process.myPid();
        j = myPid;
        return myPid;
    }
}
