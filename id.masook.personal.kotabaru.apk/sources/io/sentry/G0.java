package io.sentry;

import V2.n;
import io.sentry.protocol.t;
import io.sentry.rrweb.b;
import io.sentry.transport.c;
import io.sentry.transport.f;
import io.sentry.transport.o;
import java.io.PrintStream;
import java.io.PrintWriter;
import java.io.StringWriter;
import java.util.List;
import java.util.concurrent.Future;
import java.util.concurrent.FutureTask;

public final class G0 implements N, C1204f1, C1208g1, C1157a0, C1211h0, C1215i0, ILogger {

    /* renamed from: a  reason: collision with root package name */
    public static final G0 f18057a = new Object();

    /* renamed from: b  reason: collision with root package name */
    public static final G0 f18058b = new Object();

    /* renamed from: c  reason: collision with root package name */
    public static final G0 f18059c = new Object();

    /* renamed from: d  reason: collision with root package name */
    public static final G0 f18060d = new Object();

    /* renamed from: e  reason: collision with root package name */
    public static final G0 f18061e = new Object();

    public C1196d1 c(t2 t2Var, List list, m2 m2Var) {
        return null;
    }

    public f d(m2 m2Var, n nVar) {
        return new c(m2Var, new o(m2Var), m2Var.getTransportGate(), nVar);
    }

    public void f(boolean z9) {
    }

    public void g(C1192c1 c1Var) {
    }

    public void h(S1 s12, String str, Object... objArr) {
        PrintStream printStream = System.out;
        String format = String.format(str, objArr);
        printStream.println(s12 + ": " + format);
    }

    public boolean isClosed() {
        return false;
    }

    public boolean isRunning() {
        return false;
    }

    public void j(C1192c1 c1Var, D2 d22) {
    }

    public boolean k(S1 s12) {
        return true;
    }

    public b l(C1198e eVar) {
        return null;
    }

    public void m(S1 s12, Throwable th, String str, Object... objArr) {
        PrintStream printStream = System.out;
        String format = String.format(str, objArr);
        String th2 = th.toString();
        StringWriter stringWriter = new StringWriter();
        th.printStackTrace(new PrintWriter(stringWriter));
        String stringWriter2 = stringWriter.toString();
        printStream.println(s12 + ": " + format + " \n " + th2 + "\n" + stringWriter2);
    }

    public void o() {
    }

    public Future p(Runnable runnable, long j) {
        return new FutureTask(new G(1));
    }

    public void q(S1 s12, String str, Throwable th) {
        if (th == null) {
            h(s12, str, new Object[0]);
            return;
        }
        PrintStream printStream = System.out;
        String format = String.format(str, new Object[]{th.toString()});
        StringWriter stringWriter = new StringWriter();
        th.printStackTrace(new PrintWriter(stringWriter));
        String stringWriter2 = stringWriter.toString();
        printStream.println(s12 + ": " + format + "\n" + stringWriter2);
    }

    public t r() {
        return t.f19249b;
    }

    public Future submit(Runnable runnable) {
        return new FutureTask(new G(1));
    }

    public C1204f1 t() {
        return f18058b;
    }

    public void b() {
    }

    public void close() {
    }

    public void e() {
    }

    public void n() {
    }

    public void start() {
    }

    public void stop() {
    }

    public void a(Boolean bool) {
    }

    public void i(long j) {
    }

    public void s(C1207g0 g0Var) {
    }
}
