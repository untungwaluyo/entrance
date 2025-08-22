package io.sentry;

import java.io.BufferedInputStream;
import java.io.BufferedWriter;
import java.io.OutputStream;
import java.io.Reader;
import java.util.concurrent.ConcurrentHashMap;

/* renamed from: io.sentry.c0  reason: case insensitive filesystem */
public interface C1191c0 {
    Object a(Reader reader, Class cls);

    void b(C1219j1 j1Var, OutputStream outputStream);

    String c(ConcurrentHashMap concurrentHashMap);

    C1219j1 d(BufferedInputStream bufferedInputStream);

    void e(Object obj, BufferedWriter bufferedWriter);
}
