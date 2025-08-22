package U6;

import H7.r;
import L7.d;
import M5.b;
import M7.a;
import N7.j;
import V7.p;
import Y5.e;
import com.bumptech.glide.c;
import f8.C0964u;
import id.masook.masookpersonal.data.remote.models.Organisasi;
import id.masook.masookpersonal.ui.upload.UploadToServerWorkManager;
import java.util.List;
import kotlin.jvm.internal.k;

public final class i extends j implements p {

    /* renamed from: e  reason: collision with root package name */
    public int f5752e;

    /* renamed from: f  reason: collision with root package name */
    public final /* synthetic */ List f5753f;

    /* renamed from: g  reason: collision with root package name */
    public final /* synthetic */ UploadToServerWorkManager f5754g;

    /* JADX INFO: super call moved to the top of the method (can break code semantics) */
    public i(List list, UploadToServerWorkManager uploadToServerWorkManager, d dVar) {
        super(2, dVar);
        this.f5753f = list;
        this.f5754g = uploadToServerWorkManager;
    }

    public final d d(d dVar, Object obj) {
        return new i(this.f5753f, this.f5754g, dVar);
    }

    public final Object g(Object obj) {
        a aVar = a.f4149a;
        int i6 = this.f5752e;
        if (i6 == 0) {
            c.p(obj);
            List list = this.f5753f;
            if (list != null) {
                UploadToServerWorkManager uploadToServerWorkManager = this.f5754g;
                e eVar = uploadToServerWorkManager.f17937f;
                String str = null;
                if (eVar != null) {
                    b bVar = uploadToServerWorkManager.f17936e;
                    if (bVar != null) {
                        Organisasi h5 = bVar.h();
                        if (h5 != null) {
                            str = h5.getOrganisasiKode();
                        }
                        String valueOf = String.valueOf(str);
                        this.f5752e = 1;
                        if (eVar.d(valueOf, list, this) == aVar) {
                            return aVar;
                        }
                    } else {
                        k.m("sessionManager");
                        throw null;
                    }
                } else {
                    k.m("manualRepo");
                    throw null;
                }
            }
        } else if (i6 == 1) {
            c.p(obj);
        } else {
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
        return r.f2055a;
    }

    public final Object invoke(Object obj, Object obj2) {
        return ((i) d((d) obj2, (C0964u) obj)).g(r.f2055a);
    }
}
