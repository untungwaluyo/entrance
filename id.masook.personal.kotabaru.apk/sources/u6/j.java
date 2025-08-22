package U6;

import H7.r;
import K5.h;
import L7.d;
import M5.b;
import M7.a;
import V7.p;
import c6.e;
import com.bumptech.glide.c;
import f8.C0964u;
import id.masook.masookpersonal.data.remote.models.Organisasi;
import id.masook.masookpersonal.ui.upload.UploadToServerWorkManager;
import java.util.List;
import kotlin.jvm.internal.k;

public final class j extends N7.j implements p {

    /* renamed from: e  reason: collision with root package name */
    public int f5755e;

    /* renamed from: f  reason: collision with root package name */
    public final /* synthetic */ UploadToServerWorkManager f5756f;

    /* JADX INFO: super call moved to the top of the method (can break code semantics) */
    public j(UploadToServerWorkManager uploadToServerWorkManager, d dVar) {
        super(2, dVar);
        this.f5756f = uploadToServerWorkManager;
    }

    public final d d(d dVar, Object obj) {
        return new j(this.f5756f, dVar);
    }

    public final Object g(Object obj) {
        a aVar = a.f4149a;
        int i6 = this.f5755e;
        String str = null;
        UploadToServerWorkManager uploadToServerWorkManager = this.f5756f;
        if (i6 == 0) {
            c.p(obj);
            e eVar = uploadToServerWorkManager.f17938g;
            if (eVar != null) {
                this.f5755e = 1;
                obj = ((h) eVar.f9165c.f3170g).getAllPresensiNonBiometrik(this);
                if (obj == aVar) {
                    return aVar;
                }
            } else {
                k.m("presensiNonBiometrikRepository");
                throw null;
            }
        } else if (i6 == 1) {
            c.p(obj);
        } else if (i6 == 2) {
            c.p(obj);
            return r.f2055a;
        } else {
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
        List list = (List) obj;
        e eVar2 = uploadToServerWorkManager.f17938g;
        if (eVar2 != null) {
            b bVar = uploadToServerWorkManager.f17936e;
            if (bVar != null) {
                Organisasi h5 = bVar.h();
                if (h5 != null) {
                    str = h5.getOrganisasiKode();
                }
                String valueOf = String.valueOf(str);
                this.f5755e = 2;
                if (eVar2.a(valueOf, list, this) == aVar) {
                    return aVar;
                }
                return r.f2055a;
            }
            k.m("sessionManager");
            throw null;
        }
        k.m("presensiNonBiometrikRepository");
        throw null;
    }

    public final Object invoke(Object obj, Object obj2) {
        return ((j) d((d) obj2, (C0964u) obj)).g(r.f2055a);
    }
}
