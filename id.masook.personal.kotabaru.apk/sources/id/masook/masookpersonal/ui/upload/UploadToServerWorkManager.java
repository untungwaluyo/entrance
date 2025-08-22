package id.masook.masookpersonal.ui.upload;

import L7.d;
import L7.i;
import M5.b;
import M5.c;
import Q5.h;
import U6.j;
import U8.a;
import Y5.e;
import android.content.Context;
import androidx.work.Worker;
import androidx.work.WorkerParameters;
import b3.C0403z;
import c1.u;
import f8.C0965v;
import f8.C0966w;
import f8.F;
import java.util.List;
import kotlin.jvm.internal.k;
import y1.C1868e;

public final class UploadToServerWorkManager extends Worker {

    /* renamed from: e  reason: collision with root package name */
    public b f17936e;

    /* renamed from: f  reason: collision with root package name */
    public e f17937f;

    /* renamed from: g  reason: collision with root package name */
    public c6.e f17938g;

    /* JADX INFO: super call moved to the top of the method (can break code semantics) */
    public UploadToServerWorkManager(Context context, WorkerParameters workerParameters) {
        super(context, workerParameters);
        k.f(context, "mContext");
        k.f(workerParameters, "workerParameters");
    }

    /* JADX WARNING: type inference failed for: r4v0, types: [java.lang.Object, W6.f] */
    public final u c() {
        List list;
        Context context = this.f9053a;
        k.e(context, "getApplicationContext(...)");
        this.f17936e = new b(context, new c(context));
        try {
            this.f17937f = new e(C0403z.b(context), new J5.b(context), new Object(), new h(C0403z.b(context), new J5.b(context)));
            b bVar = this.f17936e;
            if (bVar != null) {
                this.f17938g = new c6.e(new J5.b(context), bVar, C0403z.b(context));
                e eVar = this.f17937f;
                if (eVar != null) {
                    try {
                        list = ((K5.h) eVar.f6544b.f3169f).getAllAbsensiManual();
                    } catch (Exception e9) {
                        e9.printStackTrace();
                        list = null;
                    }
                    m8.e eVar2 = F.f16199a;
                    C0966w.q(C0966w.b(eVar2), (i) null, (C0965v) null, new U6.i(list, this, (d) null), 3);
                    C0966w.q(C0966w.b(eVar2), (i) null, (C0965v) null, new j(this, (d) null), 3);
                    a.f5785a.getClass();
                    C1868e.g(new Object[0]);
                    return new u();
                }
                k.m("manualRepo");
                throw null;
            }
            k.m("sessionManager");
            throw null;
        } catch (Exception e10) {
            e10.printStackTrace();
        }
    }
}
