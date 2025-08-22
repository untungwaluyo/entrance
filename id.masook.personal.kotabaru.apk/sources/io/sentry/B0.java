package io.sentry;

import io.sentry.internal.a;
import io.sentry.protocol.u;
import java.io.IOException;
import java.net.URL;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Enumeration;
import java.util.concurrent.locks.ReentrantLock;
import java.util.jar.Attributes;
import java.util.jar.Manifest;

public final class B0 implements C1218j0 {

    /* renamed from: a  reason: collision with root package name */
    public final m2 f17977a;

    public /* synthetic */ B0(m2 m2Var) {
        this.f17977a = m2Var;
    }

    /* JADX WARNING: type inference failed for: r1v6, types: [java.lang.Object, io.sentry.internal.a] */
    /* JADX WARNING: type inference failed for: r2v5, types: [java.util.concurrent.locks.ReentrantLock, io.sentry.util.a] */
    public boolean a() {
        C1245q a3;
        if (a.f18989c == null) {
            C1245q a7 = a.f18990d.a();
            try {
                if (a.f18989c == null) {
                    ? obj = new Object();
                    obj.f18991a = false;
                    obj.f18992b = new ReentrantLock();
                    a.f18989c = obj;
                }
                a7.close();
            } catch (Throwable th) {
                th.addSuppressed(th);
            }
        }
        a aVar = a.f18989c;
        if (!aVar.f18991a) {
            try {
                a3 = aVar.f18992b.a();
                if (!aVar.f18991a) {
                    Enumeration<URL> enumeration = ClassLoader.getSystemClassLoader().getResources("META-INF/MANIFEST.MF");
                    while (true) {
                        if (enumeration.hasMoreElements()) {
                            Attributes mainAttributes = new Manifest(enumeration.nextElement().openStream()).getMainAttributes();
                            if (mainAttributes != null) {
                                String value = mainAttributes.getValue("Sentry-Opentelemetry-SDK-Name");
                                String value2 = mainAttributes.getValue("Implementation-Version");
                                String value3 = mainAttributes.getValue("Sentry-SDK-Name");
                                String value4 = mainAttributes.getValue("Sentry-SDK-Package-Name");
                                if (value != null && value2 != null) {
                                    ArrayList arrayList = new ArrayList();
                                    ArrayList arrayList2 = new ArrayList();
                                    arrayList.add(new u("maven:io.sentry:sentry-opentelemetry-agent", value2));
                                    String value5 = mainAttributes.getValue("Sentry-Opentelemetry-Version-Name");
                                    if (value5 != null) {
                                        arrayList.add(new u("maven:io.opentelemetry:opentelemetry-sdk", value5));
                                        arrayList2.add("OpenTelemetry");
                                    }
                                    String value6 = mainAttributes.getValue("Sentry-Opentelemetry-Javaagent-Version-Name");
                                    if (value6 != null) {
                                        arrayList.add(new u("maven:io.opentelemetry.javaagent:opentelemetry-javaagent", value6));
                                        arrayList2.add("OpenTelemetry-Agent");
                                    }
                                } else if (!(value3 == null || value2 == null || value4 == null || !value3.startsWith("sentry.java"))) {
                                    Q1.c().a(value4, value2);
                                }
                            }
                        }
                    }
                    aVar.f18991a = true;
                }
                a3.close();
                break;
            } catch (IOException unused) {
            } catch (Throwable th2) {
                aVar.f18991a = true;
                throw th2;
            }
            aVar.f18991a = true;
        }
        return Q1.c().b(this.f17977a.getFatalLogger());
        throw th;
        throw th;
    }

    /* JADX WARNING: type inference failed for: r5v0, types: [java.lang.Object, io.sentry.protocol.x] */
    public ArrayList b(StackTraceElement[] stackTraceElementArr, boolean z9) {
        if (stackTraceElementArr == null || stackTraceElementArr.length <= 0) {
            return null;
        }
        ArrayList arrayList = new ArrayList();
        for (StackTraceElement stackTraceElement : stackTraceElementArr) {
            if (stackTraceElement != null) {
                String className = stackTraceElement.getClassName();
                if (z9 || !className.startsWith("io.sentry.") || className.startsWith("io.sentry.samples.") || className.startsWith("io.sentry.mobile.")) {
                    ? obj = new Object();
                    obj.j = c(className);
                    obj.f19274e = className;
                    obj.f19273d = stackTraceElement.getMethodName();
                    obj.f19272c = stackTraceElement.getFileName();
                    if (stackTraceElement.getLineNumber() >= 0) {
                        obj.f19275f = Integer.valueOf(stackTraceElement.getLineNumber());
                    }
                    obj.f19280l = Boolean.valueOf(stackTraceElement.isNativeMethod());
                    arrayList.add(obj);
                    if (arrayList.size() >= 100) {
                        break;
                    }
                }
            }
        }
        Collections.reverse(arrayList);
        return arrayList;
    }

    public Boolean c(String str) {
        if (str == null || str.isEmpty()) {
            return Boolean.TRUE;
        }
        m2 m2Var = this.f17977a;
        for (String startsWith : m2Var.getInAppIncludes()) {
            if (str.startsWith(startsWith)) {
                return Boolean.TRUE;
            }
        }
        for (String startsWith2 : m2Var.getInAppExcludes()) {
            if (str.startsWith(startsWith2)) {
                return Boolean.FALSE;
            }
        }
        return null;
    }
}
