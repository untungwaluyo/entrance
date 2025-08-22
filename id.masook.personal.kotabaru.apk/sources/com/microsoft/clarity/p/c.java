package com.microsoft.clarity.p;

import I7.m;
import android.content.Context;
import d8.C0857a;
import java.io.File;
import kotlin.jvm.internal.k;

public final class c implements e {

    /* renamed from: a  reason: collision with root package name */
    public final String f15260a;

    public c(Context context, String str, String str2) {
        k.f(context, "context");
        k.f(str, "directory");
        char c9 = File.separatorChar;
        String i02 = m.i0(String.valueOf(c9), 62, new String[]{"microsoft_clarity", str});
        if (str2 == null) {
            str2 = context.getCacheDir().toString();
            k.e(str2, "context.cacheDir.toString()");
        }
        this.f15260a = m.i0(String.valueOf(c9), 62, new String[]{str2, i02});
    }

    /* JADX WARNING: Code restructure failed: missing block: B:10:0x0025, code lost:
        throw r1;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:8:0x0021, code lost:
        r1 = move-exception;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:9:0x0022, code lost:
        w.C1807a.d(r0, r3);
     */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final java.lang.String a(java.io.File r3) {
        /*
            r2 = this;
            java.lang.String r0 = "file"
            kotlin.jvm.internal.k.f(r3, r0)
            java.io.FileInputStream r0 = new java.io.FileInputStream
            r0.<init>(r3)
            byte[] r3 = v7.C1806a.k(r0)     // Catch:{ all -> 0x001f }
            r1 = 0
            w.C1807a.d(r0, r1)
            java.nio.charset.Charset r0 = java.nio.charset.StandardCharsets.UTF_8
            java.lang.String r1 = "UTF_8"
            kotlin.jvm.internal.k.e(r0, r1)
            java.lang.String r1 = new java.lang.String
            r1.<init>(r3, r0)
            return r1
        L_0x001f:
            r3 = move-exception
            throw r3     // Catch:{ all -> 0x0021 }
        L_0x0021:
            r1 = move-exception
            w.C1807a.d(r0, r3)
            throw r1
        */
        throw new UnsupportedOperationException("Method not decompiled: com.microsoft.clarity.p.c.a(java.io.File):java.lang.String");
    }

    /* JADX WARNING: Code restructure failed: missing block: B:10:0x002b, code lost:
        throw r1;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:8:0x0027, code lost:
        r1 = move-exception;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:9:0x0028, code lost:
        w.C1807a.d(r0, r4);
     */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final java.lang.String b(java.lang.String r4) {
        /*
            r3 = this;
            java.lang.String r0 = "filename"
            kotlin.jvm.internal.k.f(r4, r0)
            java.io.FileInputStream r0 = new java.io.FileInputStream
            r1 = 0
            r2 = 6
            java.io.File r4 = com.microsoft.clarity.p.d.a(r3, r4, r1, r1, r2)
            r0.<init>(r4)
            byte[] r4 = v7.C1806a.k(r0)     // Catch:{ all -> 0x0025 }
            r1 = 0
            w.C1807a.d(r0, r1)
            java.nio.charset.Charset r0 = java.nio.charset.StandardCharsets.UTF_8
            java.lang.String r1 = "UTF_8"
            kotlin.jvm.internal.k.e(r0, r1)
            java.lang.String r1 = new java.lang.String
            r1.<init>(r4, r0)
            return r1
        L_0x0025:
            r4 = move-exception
            throw r4     // Catch:{ all -> 0x0027 }
        L_0x0027:
            r1 = move-exception
            w.C1807a.d(r0, r4)
            throw r1
        */
        throw new UnsupportedOperationException("Method not decompiled: com.microsoft.clarity.p.c.b(java.lang.String):java.lang.String");
    }

    public final void a(String str, String str2, f fVar) {
        k.f(str, "filename");
        k.f(str2, "content");
        k.f(fVar, "mode");
        byte[] bytes = str2.getBytes(C0857a.f15772a);
        k.e(bytes, "this as java.lang.String).getBytes(charset)");
        a(str, bytes, bytes.length, fVar);
    }

    public final String a(String str) {
        k.f(str, "filename");
        return m.i0(String.valueOf(File.separatorChar), 62, new String[]{this.f15260a, str});
    }

    /* JADX WARNING: Code restructure failed: missing block: B:11:0x001c, code lost:
        r6 = move-exception;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:12:0x001d, code lost:
        w.C1807a.d(r0, r5);
     */
    /* JADX WARNING: Code restructure failed: missing block: B:13:0x0020, code lost:
        throw r6;
     */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final void a(java.lang.String r5, byte[] r6, int r7, com.microsoft.clarity.p.f r8) {
        /*
            r4 = this;
            r0 = 2
            r1 = 0
            r2 = 1
            java.io.File r5 = com.microsoft.clarity.p.d.a(r4, r5, r1, r2, r0)
            java.io.FileOutputStream r0 = new java.io.FileOutputStream
            com.microsoft.clarity.p.f r3 = com.microsoft.clarity.p.f.APPEND
            if (r8 != r3) goto L_0x000e
            goto L_0x000f
        L_0x000e:
            r2 = 0
        L_0x000f:
            r0.<init>(r5, r2)
            r0.write(r6, r1, r7)     // Catch:{ all -> 0x001a }
            r5 = 0
            w.C1807a.d(r0, r5)
            return
        L_0x001a:
            r5 = move-exception
            throw r5     // Catch:{ all -> 0x001c }
        L_0x001c:
            r6 = move-exception
            w.C1807a.d(r0, r5)
            throw r6
        */
        throw new UnsupportedOperationException("Method not decompiled: com.microsoft.clarity.p.c.a(java.lang.String, byte[], int, com.microsoft.clarity.p.f):void");
    }
}
