package c4;

import B5.d;
import K4.c;
import androidx.work.impl.WorkDatabase;
import d1.C0836c;
import g6.C0994j;
import g6.V;
import io.sentry.C1158a1;
import io.sentry.C1191c0;
import io.sentry.K1;
import io.sentry.vendor.a;
import java.io.BufferedWriter;
import java.io.ByteArrayOutputStream;
import java.io.File;
import java.io.IOException;
import java.io.OutputStreamWriter;
import java.io.UnsupportedEncodingException;
import java.util.ArrayList;
import java.util.concurrent.Callable;

/* renamed from: c4.f  reason: case insensitive filesystem */
public final /* synthetic */ class C0453f implements Callable {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ int f9092a;

    /* renamed from: b  reason: collision with root package name */
    public final /* synthetic */ Object f9093b;

    /* renamed from: c  reason: collision with root package name */
    public final /* synthetic */ Object f9094c;

    /* renamed from: d  reason: collision with root package name */
    public final /* synthetic */ Object f9095d;

    public /* synthetic */ C0453f(Object obj, Object obj2, Object obj3, int i6) {
        this.f9092a = i6;
        this.f9093b = obj;
        this.f9094c = obj2;
        this.f9095d = obj3;
    }

    public final Object call() {
        ByteArrayOutputStream byteArrayOutputStream;
        BufferedWriter bufferedWriter;
        switch (this.f9092a) {
            case 0:
                return ((C0454g) this.f9093b).f9096a.submit(new d((Object) (Callable) this.f9094c, (Object) (c) this.f9095d, 12));
            case 1:
                WorkDatabase workDatabase = ((C0836c) this.f9093b).f15592e;
                String str = (String) this.f9095d;
                ((ArrayList) this.f9094c).addAll(((V) workDatabase.B()).getTagsForWorkSpecId(str));
                return ((C0994j) workDatabase.A()).getWorkSpec(str);
            default:
                C1191c0 c0Var = (C1191c0) this.f9095d;
                File file = (File) this.f9093b;
                if (file.exists()) {
                    try {
                        String str2 = new String(a.a(com.bumptech.glide.d.y(52428800, file.getPath())), "US-ASCII");
                        if (!str2.isEmpty()) {
                            C1158a1 a1Var = (C1158a1) this.f9094c;
                            a1Var.f18209l = str2;
                            try {
                                byteArrayOutputStream = new ByteArrayOutputStream();
                                bufferedWriter = new BufferedWriter(new OutputStreamWriter(byteArrayOutputStream, K1.f18104d));
                                c0Var.e(a1Var, bufferedWriter);
                                byte[] byteArray = byteArrayOutputStream.toByteArray();
                                bufferedWriter.close();
                                byteArrayOutputStream.close();
                                file.delete();
                                return byteArray;
                            } catch (IOException e9) {
                                String message = e9.getMessage();
                                throw new Exception("Failed to serialize profile chunk\n" + message);
                            } catch (Throwable th) {
                                file.delete();
                                throw th;
                            }
                        } else {
                            throw new Exception("Profiling trace file is empty");
                        }
                    } catch (UnsupportedEncodingException e10) {
                        throw new AssertionError(e10);
                    }
                } else {
                    throw new Exception(A1.c.k("Dropping profile chunk, because the file '", file.getName(), "' doesn't exists"));
                }
        }
        throw th;
        throw th;
    }
}
