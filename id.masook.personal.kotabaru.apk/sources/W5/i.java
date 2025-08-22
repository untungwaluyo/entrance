package W5;

import H7.r;
import L7.d;
import M5.b;
import M7.a;
import N7.j;
import R8.P;
import S4.n;
import V7.p;
import android.content.SharedPreferences;
import androidx.lifecycle.F;
import com.bumptech.glide.c;
import f8.C0964u;
import id.masook.masookpersonal.data.remote.api.APIServices;
import id.masook.masookpersonal.data.remote.models.Lokasi;
import id.masook.masookpersonal.data.remote.models.User;
import id.masook.masookpersonal.data.remote.responses.UserResponse;
import java.util.ArrayList;
import kotlin.jvm.internal.k;
import org.json.JSONObject;
import q8.C1628L;
import q8.C1632P;

public final class i extends j implements p {

    /* renamed from: e  reason: collision with root package name */
    public int f6219e;

    /* renamed from: f  reason: collision with root package name */
    public final /* synthetic */ l f6220f;

    /* renamed from: g  reason: collision with root package name */
    public final /* synthetic */ String f6221g;

    /* JADX INFO: super call moved to the top of the method (can break code semantics) */
    public i(l lVar, String str, d dVar) {
        super(2, dVar);
        this.f6220f = lVar;
        this.f6221g = str;
    }

    public final d d(d dVar, Object obj) {
        return new i(this.f6220f, this.f6221g, dVar);
    }

    public final Object g(Object obj) {
        ArrayList<Lokasi> arrayList;
        User user;
        User user2;
        a aVar = a.f4149a;
        int i6 = this.f6219e;
        l lVar = this.f6220f;
        if (i6 == 0) {
            c.p(obj);
            lVar.f6235d.h(Boolean.TRUE);
            APIServices aPIServices = lVar.f6232a;
            String str = this.f6221g;
            this.f6219e = 1;
            obj = aPIServices.u(str, this);
            if (obj == aVar) {
                return aVar;
            }
        } else if (i6 == 1) {
            c.p(obj);
        } else if (i6 == 2) {
            try {
                c.p(obj);
            } catch (Exception e9) {
                lVar.f6235d.h(Boolean.FALSE);
                lVar.f6239h.h("Jaringan internet Anda terputus, sehingga gagal menghubungi server");
                e9.printStackTrace();
            }
            return new m(lVar.f6236e, lVar.f6237f, lVar.f6238g, lVar.f6240i, lVar.f6239h, lVar.f6235d);
        } else {
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
        P p5 = (P) obj;
        C1628L l5 = p5.f5164a;
        int i9 = l5.f22481d;
        boolean z9 = l5.f22492p;
        Object obj2 = null;
        Object obj3 = p5.f5165b;
        if (z9) {
            lVar.f6235d.h(Boolean.FALSE);
            UserResponse userResponse = (UserResponse) obj3;
            if (!(userResponse == null || (user2 = userResponse.getUser()) == null)) {
                b bVar = lVar.f6234c;
                bVar.getClass();
                String f9 = new n().f(user2);
                SharedPreferences.Editor edit = bVar.f4130c.edit();
                edit.putString("user", f9);
                edit.apply();
                lVar.f6236e.h(user2);
            }
            F f10 = lVar.f6240i;
            UserResponse userResponse2 = (UserResponse) obj3;
            if (userResponse2 != null) {
                obj2 = userResponse2.getCode();
            }
            f10.h(obj2);
            UserResponse userResponse3 = (UserResponse) obj3;
            if (userResponse3 == null || (user = userResponse3.getUser()) == null || (arrayList = user.getLokasiPresensis()) == null) {
                arrayList = new ArrayList<>();
            }
            this.f6219e = 2;
            if (l.a(lVar, arrayList, this) == aVar) {
                return aVar;
            }
            return new m(lVar.f6236e, lVar.f6237f, lVar.f6238g, lVar.f6240i, lVar.f6239h, lVar.f6235d);
        }
        lVar.f6235d.h(Boolean.FALSE);
        int length = String.valueOf(i9).length();
        F f11 = lVar.f6240i;
        if (length > 0) {
            f11.h(new Integer(i9));
        }
        F f12 = lVar.f6236e;
        UserResponse userResponse4 = (UserResponse) obj3;
        if (userResponse4 != null) {
            obj2 = userResponse4.getUser();
        }
        f12.h(obj2);
        f11.h(new Integer(i9));
        C1632P p7 = p5.f5166c;
        k.c(p7);
        lVar.f6239h.h(new JSONObject(p7.string()).getString("message"));
        return new m(lVar.f6236e, lVar.f6237f, lVar.f6238g, lVar.f6240i, lVar.f6239h, lVar.f6235d);
    }

    public final Object invoke(Object obj, Object obj2) {
        return ((i) d((d) obj2, (C0964u) obj)).g(r.f2055a);
    }
}
