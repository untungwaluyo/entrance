package W6;

import V2.C0216a;
import android.app.Activity;
import com.google.android.gms.internal.measurement.A1;
import com.google.android.gms.location.LocationRequest;
import f3.C0928e;
import io.sentry.B2;
import io.sentry.C1226m;
import io.sentry.C1250s;
import io.sentry.C1253t;
import io.sentry.C1256u;
import io.sentry.ILogger;
import io.sentry.S1;
import io.sentry.transport.o;
import java.io.File;

public final /* synthetic */ class c implements C0928e {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ Object f6264a;

    /* renamed from: b  reason: collision with root package name */
    public final /* synthetic */ Object f6265b;

    /* renamed from: c  reason: collision with root package name */
    public final /* synthetic */ Object f6266c;

    /* renamed from: d  reason: collision with root package name */
    public final /* synthetic */ Object f6267d;

    public /* synthetic */ c(Object obj, Object obj2, Object obj3, Object obj4) {
        this.f6264a = obj;
        this.f6265b = obj2;
        this.f6266c = obj3;
        this.f6267d = obj4;
    }

    public void a() {
        char c9;
        File file;
        int i6;
        int i9;
        int i10 = 0;
        File file2 = (File) this.f6267d;
        S1 s12 = S1.DEBUG;
        String str = (String) this.f6265b;
        ILogger iLogger = (ILogger) this.f6264a;
        iLogger.h(s12, "Started processing cached files from %s", str);
        C1256u uVar = (C1256u) this.f6266c;
        ILogger iLogger2 = uVar.f19455b;
        try {
            iLogger2.h(s12, "Processing dir. %s", file2.getAbsolutePath());
            if (file2.exists()) {
                if (file2.isDirectory()) {
                    File[] listFiles = file2.listFiles();
                    if (listFiles != null) {
                        File[] listFiles2 = file2.listFiles(new C1250s(uVar, 0));
                        if (listFiles2 != null) {
                            i6 = listFiles2.length;
                        } else {
                            i6 = 0;
                        }
                        iLogger2.h(s12, "Processing %d items from cache dir %s", Integer.valueOf(i6), file2.getAbsolutePath());
                        int length = listFiles.length;
                        int i11 = 0;
                        while (true) {
                            if (i11 >= length) {
                                break;
                            }
                            File file3 = listFiles[i11];
                            if (file3.isFile()) {
                                String absolutePath = file3.getAbsolutePath();
                                B2 b22 = uVar.f19457d;
                                if (!b22.contains(absolutePath)) {
                                    o A9 = uVar.f19454a.A();
                                    if (A9 != null && A9.b(C1226m.All)) {
                                        iLogger2.h(S1.INFO, "DirectoryProcessor, rate limiting active.", new Object[i10]);
                                        break;
                                    }
                                    S1 s13 = S1.DEBUG;
                                    i9 = length;
                                    Object[] objArr = new Object[1];
                                    objArr[i10] = absolutePath;
                                    iLogger2.h(s13, "Processing file: %s", objArr);
                                    file = file2;
                                    try {
                                        B2 b23 = b22;
                                        uVar.b(file3, A1.e(new C1253t(uVar.f19456c, uVar.f19455b, absolutePath, b23)));
                                        Thread.sleep(100);
                                        i11++;
                                        length = i9;
                                        file2 = file;
                                        i10 = 0;
                                    } catch (Throwable th) {
                                        th = th;
                                    }
                                } else {
                                    S1 s14 = S1.DEBUG;
                                    Object[] objArr2 = new Object[1];
                                    objArr2[i10] = absolutePath;
                                    iLogger2.h(s14, "File '%s' has already been processed so it will not be processed again.", objArr2);
                                }
                            } else {
                                S1 s15 = S1.DEBUG;
                                Object[] objArr3 = new Object[1];
                                objArr3[i10] = file3.getAbsolutePath();
                                iLogger2.h(s15, "File %s is not a File.", objArr3);
                            }
                            i9 = length;
                            file = file2;
                            i11++;
                            length = i9;
                            file2 = file;
                            i10 = 0;
                        }
                    } else {
                        iLogger2.h(S1.ERROR, "Cache dir %s is null.", file2.getAbsolutePath());
                    }
                } else {
                    iLogger2.h(S1.ERROR, "Cache dir %s is not a directory.", file2.getAbsolutePath());
                }
            } else {
                iLogger2.h(S1.WARNING, "Directory '%s' doesn't exist. No cached events to send.", file2.getAbsolutePath());
            }
            c9 = 0;
        } catch (Throwable th2) {
            th = th2;
            file = file2;
            c9 = 0;
            iLogger2.m(S1.ERROR, th, "Failed processing '%s'", file.getAbsolutePath());
            S1 s16 = S1.DEBUG;
            Object[] objArr4 = new Object[1];
            objArr4[c9] = str;
            iLogger.h(s16, "Finished processing cached files from %s", objArr4);
        }
        S1 s162 = S1.DEBUG;
        Object[] objArr42 = new Object[1];
        objArr42[c9] = str;
        iLogger.h(s162, "Finished processing cached files from %s", objArr42);
    }

    public void o(Exception exc) {
        exc.printStackTrace();
        ((d) this.f6264a).a((Activity) this.f6265b, (C0216a) this.f6266c, (LocationRequest) this.f6267d);
    }
}
