package h8;

import V7.q;
import c1.K;
import com.bumptech.glide.c;
import f8.C0952h;
import f8.C0966w;
import f8.s0;
import i8.C1138i;
import java.util.concurrent.atomic.AtomicReferenceFieldUpdater;
import k8.s;
import k8.t;
import k8.u;
import kotlin.jvm.internal.k;

public final class e implements s0 {

    /* renamed from: a  reason: collision with root package name */
    public Object f17162a = k.f17197p;

    /* renamed from: b  reason: collision with root package name */
    public C0952h f17163b;

    /* renamed from: c  reason: collision with root package name */
    public final /* synthetic */ i f17164c;

    public e(i iVar) {
        this.f17164c = iVar;
    }

    public final void a(s sVar, int i6) {
        C0952h hVar = this.f17163b;
        if (hVar != null) {
            hVar.a(sVar, i6);
        }
    }

    public final Object b(C1138i iVar) {
        Boolean bool;
        Object obj = this.f17162a;
        boolean z9 = true;
        if (obj == k.f17197p || obj == k.f17193l) {
            AtomicReferenceFieldUpdater atomicReferenceFieldUpdater = i.f17178g;
            i iVar2 = this.f17164c;
            q qVar = (q) atomicReferenceFieldUpdater.get(iVar2);
            while (true) {
                if (iVar2.z()) {
                    this.f17162a = k.f17193l;
                    Throwable s3 = iVar2.s();
                    if (s3 == null) {
                        z9 = false;
                    } else {
                        int i6 = t.f20307a;
                        throw s3;
                    }
                } else {
                    long andIncrement = i.f17174c.getAndIncrement(iVar2);
                    long j = (long) k.f17184b;
                    long j5 = andIncrement / j;
                    int i9 = (int) (andIncrement % j);
                    if (qVar.f20306c != j5) {
                        q r7 = iVar2.r(j5, qVar);
                        if (r7 == null) {
                            continue;
                        } else {
                            qVar = r7;
                        }
                    }
                    Object L9 = iVar2.L(qVar, i9, andIncrement, (Object) null);
                    u uVar = k.f17194m;
                    if (L9 != uVar) {
                        u uVar2 = k.f17196o;
                        if (L9 == uVar2) {
                            if (andIncrement < iVar2.v()) {
                                qVar.a();
                            }
                        } else if (L9 == k.f17195n) {
                            i iVar3 = this.f17164c;
                            C0952h m4 = C0966w.m(K.p(iVar));
                            try {
                                this.f17163b = m4;
                                int i10 = i9;
                                Object L10 = iVar3.L(qVar, i9, andIncrement, this);
                                if (L10 == uVar) {
                                    a(qVar, i10);
                                } else {
                                    if (L10 == uVar2) {
                                        if (andIncrement < iVar3.v()) {
                                            qVar.a();
                                        }
                                        q qVar2 = (q) i.f17178g.get(iVar3);
                                        while (true) {
                                            if (iVar3.z()) {
                                                C0952h hVar = this.f17163b;
                                                k.c(hVar);
                                                this.f17163b = null;
                                                this.f17162a = k.f17193l;
                                                Throwable s9 = iVar2.s();
                                                if (s9 == null) {
                                                    hVar.h(Boolean.FALSE);
                                                } else {
                                                    hVar.h(c.f(s9));
                                                }
                                            } else {
                                                long andIncrement2 = i.f17174c.getAndIncrement(iVar3);
                                                long j9 = (long) k.f17184b;
                                                long j10 = andIncrement2 / j9;
                                                int i11 = (int) (andIncrement2 % j9);
                                                if (qVar2.f20306c != j10) {
                                                    q r9 = iVar3.r(j10, qVar2);
                                                    if (r9 != null) {
                                                        qVar2 = r9;
                                                    }
                                                }
                                                Object L11 = iVar3.L(qVar2, i11, andIncrement2, this);
                                                if (L11 == k.f17194m) {
                                                    a(qVar2, i11);
                                                    break;
                                                } else if (L11 == k.f17196o) {
                                                    if (andIncrement2 < iVar3.v()) {
                                                        qVar2.a();
                                                    }
                                                } else if (L11 != k.f17195n) {
                                                    qVar2.a();
                                                    this.f17162a = L11;
                                                    this.f17163b = null;
                                                    bool = Boolean.TRUE;
                                                } else {
                                                    throw new IllegalStateException("unexpected");
                                                }
                                            }
                                        }
                                    } else {
                                        qVar.a();
                                        this.f17162a = L10;
                                        this.f17163b = null;
                                        bool = Boolean.TRUE;
                                    }
                                    m4.q(bool, (q) null);
                                }
                                return m4.t();
                            } catch (Throwable th) {
                                m4.B();
                                throw th;
                            }
                        } else {
                            qVar.a();
                            this.f17162a = L9;
                        }
                    } else {
                        throw new IllegalStateException("unreachable");
                    }
                }
            }
        }
        return Boolean.valueOf(z9);
    }
}
