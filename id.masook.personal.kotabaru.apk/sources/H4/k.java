package h4;

import I2.C0075g;
import I7.t;
import V2.n;
import a.C0252a;
import android.content.Context;
import android.support.v4.media.session.h;
import android.util.Log;
import e4.C0872d;
import f3.C0933j;
import g6.C1000p;
import io.sentry.C1219j1;
import j4.C1295e;
import java.io.File;
import java.io.IOException;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.NavigableSet;
import java.util.Stack;
import java.util.concurrent.Callable;
import java.util.concurrent.atomic.AtomicReference;
import k4.C1326a0;
import k4.D0;
import k4.O;
import k4.P;
import k4.Q;
import k4.S;
import k4.U;
import k4.V;
import k4.W;
import k4.q0;
import n4.C1443a;
import n4.C1444b;
import q4.C1613b;
import y1.C1868e;

public final class k implements Callable {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ long f16955a;

    /* renamed from: b  reason: collision with root package name */
    public final /* synthetic */ Throwable f16956b;

    /* renamed from: c  reason: collision with root package name */
    public final /* synthetic */ Thread f16957c;

    /* renamed from: d  reason: collision with root package name */
    public final /* synthetic */ C1000p f16958d;

    /* renamed from: e  reason: collision with root package name */
    public final /* synthetic */ m f16959e;

    public k(m mVar, long j, Throwable th, Thread thread, C1000p pVar) {
        this.f16959e = mVar;
        this.f16955a = j;
        this.f16956b = th;
        this.f16957c = thread;
        this.f16958d = pVar;
    }

    /* JADX WARNING: type inference failed for: r3v2, types: [java.lang.Object, k4.O] */
    public final Object call() {
        String str;
        C1219j1 j1Var;
        Boolean bool;
        Iterator<Map.Entry<Thread, StackTraceElement[]>> it;
        boolean z9;
        long j = this.f16955a;
        long j5 = j / 1000;
        m mVar = this.f16959e;
        NavigableSet c9 = ((C1443a) mVar.f16975m.f2500b).c();
        if (!c9.isEmpty()) {
            str = (String) c9.first();
        } else {
            str = null;
        }
        if (str == null) {
            return C0252a.q((Object) null);
        }
        n nVar = mVar.f16966c;
        nVar.getClass();
        try {
            C1444b bVar = (C1444b) nVar.f5931c;
            bVar.getClass();
            new File((File) bVar.f20837c, (String) nVar.f5930b).createNewFile();
        } catch (IOException unused) {
        }
        C0075g gVar = mVar.f16975m;
        gVar.getClass();
        Log.isLoggable("FirebaseCrashlytics", 2);
        t tVar = t.f2837a;
        s sVar = (s) gVar.f2499a;
        Context context = sVar.f17006a;
        int i6 = context.getResources().getConfiguration().orientation;
        Stack stack = new Stack();
        for (Throwable th = this.f16956b; th != null; th = th.getCause()) {
            stack.push(th);
        }
        C1613b bVar2 = null;
        while (true) {
            boolean isEmpty = stack.isEmpty();
            j1Var = sVar.f17009d;
            if (isEmpty) {
                break;
            }
            Throwable th2 = (Throwable) stack.pop();
            bVar2 = new C1613b(th2.getLocalizedMessage(), th2.getClass().getName(), j1Var.f(th2.getStackTrace()), bVar2);
            stack = stack;
            j = j;
        }
        long j9 = j;
        ? obj = new Object();
        obj.f19976b = "crash";
        obj.f19975a = j5;
        obj.f19981g = (byte) (obj.f19981g | 1);
        D0 d9 = C0872d.f15876b.d(context);
        int i9 = ((C1326a0) d9).f20038c;
        if (i9 > 0) {
            if (i9 != 100) {
                z9 = true;
            } else {
                z9 = false;
            }
            bool = Boolean.valueOf(z9);
        } else {
            bool = null;
        }
        ArrayList c10 = C0872d.c(context);
        byte b9 = (byte) 1;
        ArrayList arrayList = new ArrayList();
        StackTraceElement[] stackTraceElementArr = (StackTraceElement[]) bVar2.f22363c;
        Thread thread = this.f16957c;
        String name = thread.getName();
        if (name != null) {
            m mVar2 = mVar;
            byte b10 = (byte) 1;
            List d10 = s.d(stackTraceElementArr, 4);
            if (d10 != null) {
                String str2 = str;
                t tVar2 = tVar;
                C0075g gVar2 = gVar;
                if (b10 == 1) {
                    O o5 = obj;
                    arrayList.add(new W(name, 4, d10));
                    Iterator<Map.Entry<Thread, StackTraceElement[]>> it2 = Thread.getAllStackTraces().entrySet().iterator();
                    while (it2.hasNext()) {
                        Map.Entry next = it2.next();
                        Thread thread2 = (Thread) next.getKey();
                        if (!thread2.equals(thread)) {
                            StackTraceElement[] f9 = j1Var.f((StackTraceElement[]) next.getValue());
                            String name2 = thread2.getName();
                            if (name2 != null) {
                                List d11 = s.d(f9, 0);
                                if (d11 == null) {
                                    throw new NullPointerException("Null frames");
                                } else if (b10 == 1) {
                                    it = it2;
                                    arrayList.add(new W(name2, 0, d11));
                                } else {
                                    StringBuilder sb = new StringBuilder();
                                    if (b10 == 0) {
                                        sb.append(" importance");
                                    }
                                    throw new IllegalStateException(h.q(sb, "Missing required properties:"));
                                }
                            } else {
                                throw new NullPointerException("Null name");
                            }
                        } else {
                            it = it2;
                        }
                        it2 = it;
                    }
                    List unmodifiableList = Collections.unmodifiableList(arrayList);
                    U c11 = s.c(bVar2, 0);
                    V e9 = s.e();
                    List a3 = sVar.a();
                    if (a3 != null) {
                        S s3 = new S(unmodifiableList, c11, (q0) null, e9, a3);
                        if (b9 == 1) {
                            O o9 = o5;
                            o9.f19977c = new Q(s3, (List) null, (List) null, bool, d9, c10, i6);
                            o9.f19978d = sVar.b(i6);
                            P a7 = o9.a();
                            C0075g gVar3 = gVar2;
                            C1444b bVar3 = (C1444b) gVar3.f2503e;
                            String str3 = str2;
                            ((C1443a) gVar3.f2500b).d(C0075g.c(C0075g.b(a7, (C1295e) gVar3.f2502d, bVar3, tVar2), bVar3), str3, true);
                            m mVar3 = mVar2;
                            try {
                                C1444b bVar4 = mVar3.f16970g;
                                String str4 = ".ae" + j9;
                                bVar4.getClass();
                                if (!new File((File) bVar4.f20837c, str4).createNewFile()) {
                                    throw new IOException("Create new file failed.");
                                }
                            } catch (IOException unused2) {
                            }
                            C1000p pVar = this.f16958d;
                            mVar3.b(false, pVar, false);
                            mVar3.c(new e().f16942a, Boolean.FALSE);
                            if (!mVar3.f16965b.n()) {
                                return C0252a.q((Object) null);
                            }
                            return ((C0933j) ((AtomicReference) pVar.f16688i).get()).f16151a.k(mVar3.f16968e.f17438a, new C1868e(this, str3, 26));
                        }
                        StringBuilder sb2 = new StringBuilder();
                        if (b9 == 0) {
                            sb2.append(" uiOrientation");
                        }
                        throw new IllegalStateException(h.q(sb2, "Missing required properties:"));
                    }
                    throw new NullPointerException("Null binaries");
                }
                StringBuilder sb3 = new StringBuilder();
                if (b10 == 0) {
                    sb3.append(" importance");
                }
                throw new IllegalStateException(h.q(sb3, "Missing required properties:"));
            }
            throw new NullPointerException("Null frames");
        }
        throw new NullPointerException("Null name");
    }
}
