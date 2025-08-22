package E1;

import K4.c;
import android.os.Build;
import android.os.StrictMode;
import java.io.BufferedWriter;
import java.io.Closeable;
import java.io.File;
import java.io.IOException;
import java.io.PrintStream;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.Map;
import java.util.concurrent.LinkedBlockingQueue;
import java.util.concurrent.ThreadPoolExecutor;
import java.util.concurrent.TimeUnit;

public final class e implements Closeable {

    /* renamed from: a  reason: collision with root package name */
    public final File f917a;

    /* renamed from: b  reason: collision with root package name */
    public final File f918b;

    /* renamed from: c  reason: collision with root package name */
    public final File f919c;

    /* renamed from: d  reason: collision with root package name */
    public final File f920d;

    /* renamed from: e  reason: collision with root package name */
    public final int f921e;

    /* renamed from: f  reason: collision with root package name */
    public final long f922f;

    /* renamed from: g  reason: collision with root package name */
    public final int f923g;

    /* renamed from: h  reason: collision with root package name */
    public long f924h = 0;

    /* renamed from: i  reason: collision with root package name */
    public BufferedWriter f925i;
    public final LinkedHashMap j = new LinkedHashMap(0, 0.75f, true);

    /* renamed from: k  reason: collision with root package name */
    public int f926k;

    /* renamed from: l  reason: collision with root package name */
    public long f927l = 0;

    /* renamed from: m  reason: collision with root package name */
    public final ThreadPoolExecutor f928m = new ThreadPoolExecutor(0, 1, 60, TimeUnit.SECONDS, new LinkedBlockingQueue(), new Object());

    /* renamed from: n  reason: collision with root package name */
    public final a f929n = new a(this, 0);

    /* JADX WARNING: type inference failed for: r15v0, types: [java.lang.Object, java.util.concurrent.ThreadFactory] */
    public e(File file, long j5) {
        File file2 = file;
        this.f917a = file2;
        this.f921e = 1;
        this.f918b = new File(file2, "journal");
        this.f919c = new File(file2, "journal.tmp");
        this.f920d = new File(file2, "journal.bkp");
        this.f923g = 1;
        this.f922f = j5;
    }

    /* JADX WARNING: Code restructure failed: missing block: B:55:?, code lost:
        return;
     */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public static void a(E1.e r9, E1.c r10, boolean r11) {
        /*
            monitor-enter(r9)
            java.lang.Object r0 = r10.f908d     // Catch:{ all -> 0x002d }
            E1.d r0 = (E1.d) r0     // Catch:{ all -> 0x002d }
            E1.c r1 = r0.f915f     // Catch:{ all -> 0x002d }
            if (r1 != r10) goto L_0x00f7
            r1 = 0
            if (r11 == 0) goto L_0x004d
            boolean r2 = r0.f914e     // Catch:{ all -> 0x002d }
            if (r2 != 0) goto L_0x004d
            r2 = 0
        L_0x0011:
            int r3 = r9.f923g     // Catch:{ all -> 0x002d }
            if (r2 >= r3) goto L_0x004d
            java.lang.Object r3 = r10.f906b     // Catch:{ all -> 0x002d }
            boolean[] r3 = (boolean[]) r3     // Catch:{ all -> 0x002d }
            boolean r3 = r3[r2]     // Catch:{ all -> 0x002d }
            if (r3 == 0) goto L_0x0033
            java.io.File[] r3 = r0.f913d     // Catch:{ all -> 0x002d }
            r3 = r3[r2]     // Catch:{ all -> 0x002d }
            boolean r3 = r3.exists()     // Catch:{ all -> 0x002d }
            if (r3 != 0) goto L_0x0030
            r10.c()     // Catch:{ all -> 0x002d }
            monitor-exit(r9)
            goto L_0x00f6
        L_0x002d:
            r10 = move-exception
            goto L_0x00fd
        L_0x0030:
            int r2 = r2 + 1
            goto L_0x0011
        L_0x0033:
            r10.c()     // Catch:{ all -> 0x002d }
            java.lang.IllegalStateException r10 = new java.lang.IllegalStateException     // Catch:{ all -> 0x002d }
            java.lang.StringBuilder r11 = new java.lang.StringBuilder     // Catch:{ all -> 0x002d }
            r11.<init>()     // Catch:{ all -> 0x002d }
            java.lang.String r0 = "Newly created entry didn't create value for index "
            r11.append(r0)     // Catch:{ all -> 0x002d }
            r11.append(r2)     // Catch:{ all -> 0x002d }
            java.lang.String r11 = r11.toString()     // Catch:{ all -> 0x002d }
            r10.<init>(r11)     // Catch:{ all -> 0x002d }
            throw r10     // Catch:{ all -> 0x002d }
        L_0x004d:
            int r10 = r9.f923g     // Catch:{ all -> 0x002d }
            if (r1 >= r10) goto L_0x007d
            java.io.File[] r10 = r0.f913d     // Catch:{ all -> 0x002d }
            r10 = r10[r1]     // Catch:{ all -> 0x002d }
            if (r11 == 0) goto L_0x0077
            boolean r2 = r10.exists()     // Catch:{ all -> 0x002d }
            if (r2 == 0) goto L_0x007a
            java.io.File[] r2 = r0.f912c     // Catch:{ all -> 0x002d }
            r2 = r2[r1]     // Catch:{ all -> 0x002d }
            r10.renameTo(r2)     // Catch:{ all -> 0x002d }
            long[] r10 = r0.f911b     // Catch:{ all -> 0x002d }
            r3 = r10[r1]     // Catch:{ all -> 0x002d }
            long r5 = r2.length()     // Catch:{ all -> 0x002d }
            long[] r10 = r0.f911b     // Catch:{ all -> 0x002d }
            r10[r1] = r5     // Catch:{ all -> 0x002d }
            long r7 = r9.f924h     // Catch:{ all -> 0x002d }
            long r7 = r7 - r3
            long r7 = r7 + r5
            r9.f924h = r7     // Catch:{ all -> 0x002d }
            goto L_0x007a
        L_0x0077:
            c(r10)     // Catch:{ all -> 0x002d }
        L_0x007a:
            int r1 = r1 + 1
            goto L_0x004d
        L_0x007d:
            int r10 = r9.f926k     // Catch:{ all -> 0x002d }
            r1 = 1
            int r10 = r10 + r1
            r9.f926k = r10     // Catch:{ all -> 0x002d }
            r10 = 0
            r0.f915f = r10     // Catch:{ all -> 0x002d }
            boolean r10 = r0.f914e     // Catch:{ all -> 0x002d }
            r10 = r10 | r11
            r2 = 10
            r3 = 32
            if (r10 == 0) goto L_0x00bc
            r0.f914e = r1     // Catch:{ all -> 0x002d }
            java.io.BufferedWriter r10 = r9.f925i     // Catch:{ all -> 0x002d }
            java.lang.String r1 = "CLEAN"
            r10.append(r1)     // Catch:{ all -> 0x002d }
            java.io.BufferedWriter r10 = r9.f925i     // Catch:{ all -> 0x002d }
            r10.append(r3)     // Catch:{ all -> 0x002d }
            java.io.BufferedWriter r10 = r9.f925i     // Catch:{ all -> 0x002d }
            java.lang.String r1 = r0.f910a     // Catch:{ all -> 0x002d }
            r10.append(r1)     // Catch:{ all -> 0x002d }
            java.io.BufferedWriter r10 = r9.f925i     // Catch:{ all -> 0x002d }
            java.lang.String r0 = r0.a()     // Catch:{ all -> 0x002d }
            r10.append(r0)     // Catch:{ all -> 0x002d }
            java.io.BufferedWriter r10 = r9.f925i     // Catch:{ all -> 0x002d }
            r10.append(r2)     // Catch:{ all -> 0x002d }
            if (r11 == 0) goto L_0x00db
            long r10 = r9.f927l     // Catch:{ all -> 0x002d }
            r0 = 1
            long r10 = r10 + r0
            r9.f927l = r10     // Catch:{ all -> 0x002d }
            goto L_0x00db
        L_0x00bc:
            java.util.LinkedHashMap r10 = r9.j     // Catch:{ all -> 0x002d }
            java.lang.String r11 = r0.f910a     // Catch:{ all -> 0x002d }
            r10.remove(r11)     // Catch:{ all -> 0x002d }
            java.io.BufferedWriter r10 = r9.f925i     // Catch:{ all -> 0x002d }
            java.lang.String r11 = "REMOVE"
            r10.append(r11)     // Catch:{ all -> 0x002d }
            java.io.BufferedWriter r10 = r9.f925i     // Catch:{ all -> 0x002d }
            r10.append(r3)     // Catch:{ all -> 0x002d }
            java.io.BufferedWriter r10 = r9.f925i     // Catch:{ all -> 0x002d }
            java.lang.String r11 = r0.f910a     // Catch:{ all -> 0x002d }
            r10.append(r11)     // Catch:{ all -> 0x002d }
            java.io.BufferedWriter r10 = r9.f925i     // Catch:{ all -> 0x002d }
            r10.append(r2)     // Catch:{ all -> 0x002d }
        L_0x00db:
            java.io.BufferedWriter r10 = r9.f925i     // Catch:{ all -> 0x002d }
            e(r10)     // Catch:{ all -> 0x002d }
            long r10 = r9.f924h     // Catch:{ all -> 0x002d }
            long r0 = r9.f922f     // Catch:{ all -> 0x002d }
            int r2 = (r10 > r0 ? 1 : (r10 == r0 ? 0 : -1))
            if (r2 > 0) goto L_0x00ee
            boolean r10 = r9.p()     // Catch:{ all -> 0x002d }
            if (r10 == 0) goto L_0x00f5
        L_0x00ee:
            java.util.concurrent.ThreadPoolExecutor r10 = r9.f928m     // Catch:{ all -> 0x002d }
            E1.a r11 = r9.f929n     // Catch:{ all -> 0x002d }
            r10.submit(r11)     // Catch:{ all -> 0x002d }
        L_0x00f5:
            monitor-exit(r9)
        L_0x00f6:
            return
        L_0x00f7:
            java.lang.IllegalStateException r10 = new java.lang.IllegalStateException     // Catch:{ all -> 0x002d }
            r10.<init>()     // Catch:{ all -> 0x002d }
            throw r10     // Catch:{ all -> 0x002d }
        L_0x00fd:
            monitor-exit(r9)     // Catch:{ all -> 0x002d }
            throw r10
        */
        throw new UnsupportedOperationException("Method not decompiled: E1.e.a(E1.e, E1.c, boolean):void");
    }

    public static void b(BufferedWriter bufferedWriter) {
        if (Build.VERSION.SDK_INT < 26) {
            bufferedWriter.close();
            return;
        }
        StrictMode.ThreadPolicy threadPolicy = StrictMode.getThreadPolicy();
        StrictMode.setThreadPolicy(new StrictMode.ThreadPolicy.Builder(threadPolicy).permitUnbufferedIo().build());
        try {
            bufferedWriter.close();
        } finally {
            StrictMode.setThreadPolicy(threadPolicy);
        }
    }

    public static void c(File file) {
        if (file.exists() && !file.delete()) {
            throw new IOException();
        }
    }

    public static void e(BufferedWriter bufferedWriter) {
        if (Build.VERSION.SDK_INT < 26) {
            bufferedWriter.flush();
            return;
        }
        StrictMode.ThreadPolicy threadPolicy = StrictMode.getThreadPolicy();
        StrictMode.setThreadPolicy(new StrictMode.ThreadPolicy.Builder(threadPolicy).permitUnbufferedIo().build());
        try {
            bufferedWriter.flush();
        } finally {
            StrictMode.setThreadPolicy(threadPolicy);
        }
    }

    public static e r(File file, long j5) {
        if (j5 > 0) {
            File file2 = new File(file, "journal.bkp");
            if (file2.exists()) {
                File file3 = new File(file, "journal");
                if (file3.exists()) {
                    file2.delete();
                } else {
                    y(file2, file3, false);
                }
            }
            e eVar = new e(file, j5);
            if (eVar.f918b.exists()) {
                try {
                    eVar.u();
                    eVar.t();
                    return eVar;
                } catch (IOException e9) {
                    PrintStream printStream = System.out;
                    printStream.println("DiskLruCache " + file + " is corrupt: " + e9.getMessage() + ", removing");
                    eVar.close();
                    h.a(eVar.f917a);
                }
            }
            file.mkdirs();
            e eVar2 = new e(file, j5);
            eVar2.x();
            return eVar2;
        }
        throw new IllegalArgumentException("maxSize <= 0");
    }

    public static void y(File file, File file2, boolean z9) {
        if (z9) {
            c(file2);
        }
        if (!file.renameTo(file2)) {
            throw new IOException();
        }
    }

    public final synchronized void close() {
        try {
            if (this.f925i != null) {
                Iterator it = new ArrayList(this.j.values()).iterator();
                while (it.hasNext()) {
                    c cVar = ((d) it.next()).f915f;
                    if (cVar != null) {
                        cVar.c();
                    }
                }
                n0();
                b(this.f925i);
                this.f925i = null;
            }
        } finally {
            while (true) {
            }
        }
    }

    public final c d(String str) {
        synchronized (this) {
            try {
                if (this.f925i != null) {
                    d dVar = (d) this.j.get(str);
                    if (dVar == null) {
                        dVar = new d(this, str);
                        this.j.put(str, dVar);
                    } else if (dVar.f915f != null) {
                        return null;
                    }
                    c cVar = new c(this, dVar);
                    dVar.f915f = cVar;
                    this.f925i.append("DIRTY");
                    this.f925i.append(' ');
                    this.f925i.append(str);
                    this.f925i.append(10);
                    e(this.f925i);
                    return cVar;
                }
                throw new IllegalStateException("cache is closed");
            } finally {
            }
        }
    }

    public final synchronized c n(String str) {
        if (this.f925i != null) {
            d dVar = (d) this.j.get(str);
            if (dVar == null) {
                return null;
            }
            if (!dVar.f914e) {
                return null;
            }
            for (File exists : dVar.f912c) {
                if (!exists.exists()) {
                    return null;
                }
            }
            this.f926k++;
            this.f925i.append("READ");
            this.f925i.append(' ');
            this.f925i.append(str);
            this.f925i.append(10);
            if (p()) {
                this.f928m.submit(this.f929n);
            }
            return new c((Object) dVar.f912c, 2);
        }
        throw new IllegalStateException("cache is closed");
    }

    public final void n0() {
        while (this.f924h > this.f922f) {
            String str = (String) ((Map.Entry) this.j.entrySet().iterator().next()).getKey();
            synchronized (this) {
                try {
                    if (this.f925i != null) {
                        d dVar = (d) this.j.get(str);
                        if (dVar != null) {
                            if (dVar.f915f == null) {
                                for (int i6 = 0; i6 < this.f923g; i6++) {
                                    File file = dVar.f912c[i6];
                                    if (file.exists()) {
                                        if (!file.delete()) {
                                            throw new IOException("failed to delete " + file);
                                        }
                                    }
                                    long j5 = this.f924h;
                                    long[] jArr = dVar.f911b;
                                    this.f924h = j5 - jArr[i6];
                                    jArr[i6] = 0;
                                }
                                this.f926k++;
                                this.f925i.append("REMOVE");
                                this.f925i.append(' ');
                                this.f925i.append(str);
                                this.f925i.append(10);
                                this.j.remove(str);
                                if (p()) {
                                    this.f928m.submit(this.f929n);
                                }
                            }
                        }
                    } else {
                        throw new IllegalStateException("cache is closed");
                    }
                } finally {
                }
            }
        }
    }

    public final boolean p() {
        int i6 = this.f926k;
        if (i6 < 2000 || i6 < this.j.size()) {
            return false;
        }
        return true;
    }

    public final void t() {
        c(this.f919c);
        Iterator it = this.j.values().iterator();
        while (it.hasNext()) {
            d dVar = (d) it.next();
            c cVar = dVar.f915f;
            int i6 = this.f923g;
            int i9 = 0;
            if (cVar == null) {
                while (i9 < i6) {
                    this.f924h += dVar.f911b[i9];
                    i9++;
                }
            } else {
                dVar.f915f = null;
                while (i9 < i6) {
                    c(dVar.f912c[i9]);
                    c(dVar.f913d[i9]);
                    i9++;
                }
                it.remove();
            }
        }
    }

    /* JADX WARNING: Can't wrap try/catch for region: R(4:17|18|(1:20)(1:21)|(3:22|23|36)) */
    /* JADX WARNING: Code restructure failed: missing block: B:18:?, code lost:
        r10.f926k = r0 - r10.j.size();
     */
    /* JADX WARNING: Code restructure failed: missing block: B:19:0x006f, code lost:
        if (r2.f935e == -1) goto L_0x0071;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:20:0x0071, code lost:
        x();
     */
    /* JADX WARNING: Code restructure failed: missing block: B:21:0x0075, code lost:
        r10.f925i = new java.io.BufferedWriter(new java.io.OutputStreamWriter(new java.io.FileOutputStream(r4, true), E1.h.f936a));
     */
    /* JADX WARNING: Code restructure failed: missing block: B:25:0x008d, code lost:
        r0 = move-exception;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:26:0x008e, code lost:
        throw r0;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:36:?, code lost:
        return;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:37:?, code lost:
        return;
     */
    /* JADX WARNING: Missing exception handler attribute for start block: B:17:0x0063 */
    /* JADX WARNING: Unknown top exception splitter block from list: {B:17:0x0063=Splitter:B:17:0x0063, B:27:0x008f=Splitter:B:27:0x008f} */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final void u() {
        /*
            r10 = this;
            java.lang.String r0 = ", "
            java.lang.String r1 = "unexpected journal header: ["
            E1.g r2 = new E1.g
            java.io.FileInputStream r3 = new java.io.FileInputStream
            java.io.File r4 = r10.f918b
            r3.<init>(r4)
            java.nio.charset.Charset r5 = E1.h.f936a
            r2.<init>(r3, r5)
            java.lang.String r3 = r2.b()     // Catch:{ all -> 0x0061 }
            java.lang.String r5 = r2.b()     // Catch:{ all -> 0x0061 }
            java.lang.String r6 = r2.b()     // Catch:{ all -> 0x0061 }
            java.lang.String r7 = r2.b()     // Catch:{ all -> 0x0061 }
            java.lang.String r8 = r2.b()     // Catch:{ all -> 0x0061 }
            java.lang.String r9 = "libcore.io.DiskLruCache"
            boolean r9 = r9.equals(r3)     // Catch:{ all -> 0x0061 }
            if (r9 == 0) goto L_0x008f
            java.lang.String r9 = "1"
            boolean r9 = r9.equals(r5)     // Catch:{ all -> 0x0061 }
            if (r9 == 0) goto L_0x008f
            int r9 = r10.f921e     // Catch:{ all -> 0x0061 }
            java.lang.String r9 = java.lang.Integer.toString(r9)     // Catch:{ all -> 0x0061 }
            boolean r6 = r9.equals(r6)     // Catch:{ all -> 0x0061 }
            if (r6 == 0) goto L_0x008f
            int r6 = r10.f923g     // Catch:{ all -> 0x0061 }
            java.lang.String r6 = java.lang.Integer.toString(r6)     // Catch:{ all -> 0x0061 }
            boolean r6 = r6.equals(r7)     // Catch:{ all -> 0x0061 }
            if (r6 == 0) goto L_0x008f
            java.lang.String r6 = ""
            boolean r6 = r6.equals(r8)     // Catch:{ all -> 0x0061 }
            if (r6 == 0) goto L_0x008f
            r0 = 0
        L_0x0057:
            java.lang.String r1 = r2.b()     // Catch:{ EOFException -> 0x0063 }
            r10.w(r1)     // Catch:{ EOFException -> 0x0063 }
            int r0 = r0 + 1
            goto L_0x0057
        L_0x0061:
            r0 = move-exception
            goto L_0x00b8
        L_0x0063:
            java.util.LinkedHashMap r1 = r10.j     // Catch:{ all -> 0x0061 }
            int r1 = r1.size()     // Catch:{ all -> 0x0061 }
            int r0 = r0 - r1
            r10.f926k = r0     // Catch:{ all -> 0x0061 }
            int r0 = r2.f935e     // Catch:{ all -> 0x0061 }
            r1 = -1
            if (r0 != r1) goto L_0x0075
            r10.x()     // Catch:{ all -> 0x0061 }
            goto L_0x0089
        L_0x0075:
            java.io.BufferedWriter r0 = new java.io.BufferedWriter     // Catch:{ all -> 0x0061 }
            java.io.OutputStreamWriter r1 = new java.io.OutputStreamWriter     // Catch:{ all -> 0x0061 }
            java.io.FileOutputStream r3 = new java.io.FileOutputStream     // Catch:{ all -> 0x0061 }
            r5 = 1
            r3.<init>(r4, r5)     // Catch:{ all -> 0x0061 }
            java.nio.charset.Charset r4 = E1.h.f936a     // Catch:{ all -> 0x0061 }
            r1.<init>(r3, r4)     // Catch:{ all -> 0x0061 }
            r0.<init>(r1)     // Catch:{ all -> 0x0061 }
            r10.f925i = r0     // Catch:{ all -> 0x0061 }
        L_0x0089:
            r2.close()     // Catch:{ RuntimeException -> 0x008d, Exception -> 0x008c }
        L_0x008c:
            return
        L_0x008d:
            r0 = move-exception
            throw r0
        L_0x008f:
            java.io.IOException r4 = new java.io.IOException     // Catch:{ all -> 0x0061 }
            java.lang.StringBuilder r6 = new java.lang.StringBuilder     // Catch:{ all -> 0x0061 }
            r6.<init>(r1)     // Catch:{ all -> 0x0061 }
            r6.append(r3)     // Catch:{ all -> 0x0061 }
            r6.append(r0)     // Catch:{ all -> 0x0061 }
            r6.append(r5)     // Catch:{ all -> 0x0061 }
            r6.append(r0)     // Catch:{ all -> 0x0061 }
            r6.append(r7)     // Catch:{ all -> 0x0061 }
            r6.append(r0)     // Catch:{ all -> 0x0061 }
            r6.append(r8)     // Catch:{ all -> 0x0061 }
            java.lang.String r0 = "]"
            r6.append(r0)     // Catch:{ all -> 0x0061 }
            java.lang.String r0 = r6.toString()     // Catch:{ all -> 0x0061 }
            r4.<init>(r0)     // Catch:{ all -> 0x0061 }
            throw r4     // Catch:{ all -> 0x0061 }
        L_0x00b8:
            r2.close()     // Catch:{ RuntimeException -> 0x00bc, Exception -> 0x00bb }
        L_0x00bb:
            throw r0
        L_0x00bc:
            r0 = move-exception
            throw r0
        */
        throw new UnsupportedOperationException("Method not decompiled: E1.e.u():void");
    }

    public final void w(String str) {
        String str2;
        int indexOf = str.indexOf(32);
        if (indexOf != -1) {
            int i6 = indexOf + 1;
            int indexOf2 = str.indexOf(32, i6);
            LinkedHashMap linkedHashMap = this.j;
            if (indexOf2 == -1) {
                str2 = str.substring(i6);
                if (indexOf == 6 && str.startsWith("REMOVE")) {
                    linkedHashMap.remove(str2);
                    return;
                }
            } else {
                str2 = str.substring(i6, indexOf2);
            }
            d dVar = (d) linkedHashMap.get(str2);
            if (dVar == null) {
                dVar = new d(this, str2);
                linkedHashMap.put(str2, dVar);
            }
            if (indexOf2 != -1 && indexOf == 5 && str.startsWith("CLEAN")) {
                String[] split = str.substring(indexOf2 + 1).split(" ");
                dVar.f914e = true;
                dVar.f915f = null;
                if (split.length == dVar.f916g.f923g) {
                    int i9 = 0;
                    while (i9 < split.length) {
                        try {
                            dVar.f911b[i9] = Long.parseLong(split[i9]);
                            i9++;
                        } catch (NumberFormatException unused) {
                            throw new IOException("unexpected journal line: " + Arrays.toString(split));
                        }
                    }
                    return;
                }
                throw new IOException("unexpected journal line: " + Arrays.toString(split));
            } else if (indexOf2 == -1 && indexOf == 5 && str.startsWith("DIRTY")) {
                dVar.f915f = new c(this, dVar);
            } else if (indexOf2 != -1 || indexOf != 4 || !str.startsWith("READ")) {
                throw new IOException("unexpected journal line: ".concat(str));
            }
        } else {
            throw new IOException("unexpected journal line: ".concat(str));
        }
    }

    /* JADX WARNING: Code restructure failed: missing block: B:14:0x0086, code lost:
        r1 = move-exception;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:27:?, code lost:
        b(r0);
     */
    /* JADX WARNING: Code restructure failed: missing block: B:28:0x00e6, code lost:
        throw r1;
     */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final synchronized void x() {
        /*
            r6 = this;
            monitor-enter(r6)
            java.io.BufferedWriter r0 = r6.f925i     // Catch:{ all -> 0x00bd }
            if (r0 == 0) goto L_0x0008
            b(r0)     // Catch:{ all -> 0x00bd }
        L_0x0008:
            java.io.BufferedWriter r0 = new java.io.BufferedWriter     // Catch:{ all -> 0x00bd }
            java.io.OutputStreamWriter r1 = new java.io.OutputStreamWriter     // Catch:{ all -> 0x00bd }
            java.io.FileOutputStream r2 = new java.io.FileOutputStream     // Catch:{ all -> 0x00bd }
            java.io.File r3 = r6.f919c     // Catch:{ all -> 0x00bd }
            r2.<init>(r3)     // Catch:{ all -> 0x00bd }
            java.nio.charset.Charset r3 = E1.h.f936a     // Catch:{ all -> 0x00bd }
            r1.<init>(r2, r3)     // Catch:{ all -> 0x00bd }
            r0.<init>(r1)     // Catch:{ all -> 0x00bd }
            java.lang.String r1 = "libcore.io.DiskLruCache"
            r0.write(r1)     // Catch:{ all -> 0x0086 }
            java.lang.String r1 = "\n"
            r0.write(r1)     // Catch:{ all -> 0x0086 }
            java.lang.String r1 = "1"
            r0.write(r1)     // Catch:{ all -> 0x0086 }
            java.lang.String r1 = "\n"
            r0.write(r1)     // Catch:{ all -> 0x0086 }
            int r1 = r6.f921e     // Catch:{ all -> 0x0086 }
            java.lang.String r1 = java.lang.Integer.toString(r1)     // Catch:{ all -> 0x0086 }
            r0.write(r1)     // Catch:{ all -> 0x0086 }
            java.lang.String r1 = "\n"
            r0.write(r1)     // Catch:{ all -> 0x0086 }
            int r1 = r6.f923g     // Catch:{ all -> 0x0086 }
            java.lang.String r1 = java.lang.Integer.toString(r1)     // Catch:{ all -> 0x0086 }
            r0.write(r1)     // Catch:{ all -> 0x0086 }
            java.lang.String r1 = "\n"
            r0.write(r1)     // Catch:{ all -> 0x0086 }
            java.lang.String r1 = "\n"
            r0.write(r1)     // Catch:{ all -> 0x0086 }
            java.util.LinkedHashMap r1 = r6.j     // Catch:{ all -> 0x0086 }
            java.util.Collection r1 = r1.values()     // Catch:{ all -> 0x0086 }
            java.util.Iterator r1 = r1.iterator()     // Catch:{ all -> 0x0086 }
        L_0x005a:
            boolean r2 = r1.hasNext()     // Catch:{ all -> 0x0086 }
            if (r2 == 0) goto L_0x00a9
            java.lang.Object r2 = r1.next()     // Catch:{ all -> 0x0086 }
            E1.d r2 = (E1.d) r2     // Catch:{ all -> 0x0086 }
            E1.c r3 = r2.f915f     // Catch:{ all -> 0x0086 }
            r4 = 10
            if (r3 == 0) goto L_0x0088
            java.lang.StringBuilder r3 = new java.lang.StringBuilder     // Catch:{ all -> 0x0086 }
            r3.<init>()     // Catch:{ all -> 0x0086 }
            java.lang.String r5 = "DIRTY "
            r3.append(r5)     // Catch:{ all -> 0x0086 }
            java.lang.String r2 = r2.f910a     // Catch:{ all -> 0x0086 }
            r3.append(r2)     // Catch:{ all -> 0x0086 }
            r3.append(r4)     // Catch:{ all -> 0x0086 }
            java.lang.String r2 = r3.toString()     // Catch:{ all -> 0x0086 }
            r0.write(r2)     // Catch:{ all -> 0x0086 }
            goto L_0x005a
        L_0x0086:
            r1 = move-exception
            goto L_0x00e3
        L_0x0088:
            java.lang.StringBuilder r3 = new java.lang.StringBuilder     // Catch:{ all -> 0x0086 }
            r3.<init>()     // Catch:{ all -> 0x0086 }
            java.lang.String r5 = "CLEAN "
            r3.append(r5)     // Catch:{ all -> 0x0086 }
            java.lang.String r5 = r2.f910a     // Catch:{ all -> 0x0086 }
            r3.append(r5)     // Catch:{ all -> 0x0086 }
            java.lang.String r2 = r2.a()     // Catch:{ all -> 0x0086 }
            r3.append(r2)     // Catch:{ all -> 0x0086 }
            r3.append(r4)     // Catch:{ all -> 0x0086 }
            java.lang.String r2 = r3.toString()     // Catch:{ all -> 0x0086 }
            r0.write(r2)     // Catch:{ all -> 0x0086 }
            goto L_0x005a
        L_0x00a9:
            b(r0)     // Catch:{ all -> 0x00bd }
            java.io.File r0 = r6.f918b     // Catch:{ all -> 0x00bd }
            boolean r0 = r0.exists()     // Catch:{ all -> 0x00bd }
            r1 = 1
            if (r0 == 0) goto L_0x00bf
            java.io.File r0 = r6.f918b     // Catch:{ all -> 0x00bd }
            java.io.File r2 = r6.f920d     // Catch:{ all -> 0x00bd }
            y(r0, r2, r1)     // Catch:{ all -> 0x00bd }
            goto L_0x00bf
        L_0x00bd:
            r0 = move-exception
            goto L_0x00e7
        L_0x00bf:
            java.io.File r0 = r6.f919c     // Catch:{ all -> 0x00bd }
            java.io.File r2 = r6.f918b     // Catch:{ all -> 0x00bd }
            r3 = 0
            y(r0, r2, r3)     // Catch:{ all -> 0x00bd }
            java.io.File r0 = r6.f920d     // Catch:{ all -> 0x00bd }
            r0.delete()     // Catch:{ all -> 0x00bd }
            java.io.BufferedWriter r0 = new java.io.BufferedWriter     // Catch:{ all -> 0x00bd }
            java.io.OutputStreamWriter r2 = new java.io.OutputStreamWriter     // Catch:{ all -> 0x00bd }
            java.io.FileOutputStream r3 = new java.io.FileOutputStream     // Catch:{ all -> 0x00bd }
            java.io.File r4 = r6.f918b     // Catch:{ all -> 0x00bd }
            r3.<init>(r4, r1)     // Catch:{ all -> 0x00bd }
            java.nio.charset.Charset r1 = E1.h.f936a     // Catch:{ all -> 0x00bd }
            r2.<init>(r3, r1)     // Catch:{ all -> 0x00bd }
            r0.<init>(r2)     // Catch:{ all -> 0x00bd }
            r6.f925i = r0     // Catch:{ all -> 0x00bd }
            monitor-exit(r6)
            return
        L_0x00e3:
            b(r0)     // Catch:{ all -> 0x00bd }
            throw r1     // Catch:{ all -> 0x00bd }
        L_0x00e7:
            monitor-exit(r6)     // Catch:{ all -> 0x00bd }
            throw r0
        */
        throw new UnsupportedOperationException("Method not decompiled: E1.e.x():void");
    }
}
