package io.sentry;

import com.bumptech.glide.d;
import java.io.BufferedWriter;
import java.io.ByteArrayOutputStream;
import java.io.File;
import java.io.OutputStreamWriter;
import java.util.LinkedHashMap;
import java.util.concurrent.Callable;

public final /* synthetic */ class I1 implements Callable {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ C1191c0 f18089a;

    /* renamed from: b  reason: collision with root package name */
    public final /* synthetic */ o2 f18090b;

    /* renamed from: c  reason: collision with root package name */
    public final /* synthetic */ C1216i1 f18091c;

    /* renamed from: d  reason: collision with root package name */
    public final /* synthetic */ File f18092d;

    /* renamed from: e  reason: collision with root package name */
    public final /* synthetic */ ILogger f18093e;

    /* renamed from: f  reason: collision with root package name */
    public final /* synthetic */ boolean f18094f;

    public /* synthetic */ I1(C1191c0 c0Var, o2 o2Var, C1216i1 i1Var, File file, ILogger iLogger, boolean z9) {
        this.f18089a = c0Var;
        this.f18090b = o2Var;
        this.f18091c = i1Var;
        this.f18092d = file;
        this.f18093e = iLogger;
        this.f18094f = z9;
    }

    public final Object call() {
        BufferedWriter bufferedWriter;
        C1191c0 c0Var = this.f18089a;
        o2 o2Var = this.f18090b;
        File file = this.f18092d;
        ILogger iLogger = this.f18093e;
        boolean z9 = this.f18094f;
        try {
            ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
            try {
                bufferedWriter = new BufferedWriter(new OutputStreamWriter(byteArrayOutputStream, K1.f18104d));
                LinkedHashMap linkedHashMap = new LinkedHashMap();
                c0Var.e(o2Var, bufferedWriter);
                linkedHashMap.put(R1.ReplayEvent.getItemType(), byteArrayOutputStream.toByteArray());
                byteArrayOutputStream.reset();
                C1216i1 i1Var = this.f18091c;
                if (i1Var != null) {
                    c0Var.e(i1Var, bufferedWriter);
                    linkedHashMap.put(R1.ReplayRecording.getItemType(), byteArrayOutputStream.toByteArray());
                    byteArrayOutputStream.reset();
                }
                if (file != null && file.exists()) {
                    byte[] y8 = d.y(10485760, file.getPath());
                    if (y8.length > 0) {
                        linkedHashMap.put(R1.ReplayVideo.getItemType(), y8);
                    }
                }
                byte[] h5 = K1.h(linkedHashMap);
                bufferedWriter.close();
                byteArrayOutputStream.close();
                if (file == null) {
                    return h5;
                }
                if (z9) {
                    d.h(file.getParentFile());
                    return h5;
                }
                file.delete();
                return h5;
            } catch (Throwable th) {
                byteArrayOutputStream.close();
                throw th;
            }
            throw th;
        } catch (Throwable th2) {
            if (file != null) {
                if (z9) {
                    d.h(file.getParentFile());
                } else {
                    file.delete();
                }
            }
            throw th2;
        }
    }
}
