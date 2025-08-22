package K6;

import H7.r;
import M5.b;
import N7.j;
import V7.p;
import W6.e;
import android.content.SharedPreferences;
import com.bumptech.glide.c;
import f8.C0964u;
import id.masook.masookpersonal.data.remote.models.User;
import kotlin.jvm.internal.k;

public final class d extends j implements p {

    /* renamed from: e  reason: collision with root package name */
    public final /* synthetic */ f f3586e;

    /* renamed from: f  reason: collision with root package name */
    public final /* synthetic */ User f3587f;

    /* JADX INFO: super call moved to the top of the method (can break code semantics) */
    public d(f fVar, User user, L7.d dVar) {
        super(2, dVar);
        this.f3586e = fVar;
        this.f3587f = user;
    }

    public final L7.d d(L7.d dVar, Object obj) {
        return new d(this.f3586e, this.f3587f, dVar);
    }

    public final Object g(Object obj) {
        User user = this.f3587f;
        f fVar = this.f3586e;
        c.p(obj);
        try {
            b g0 = fVar.g0();
            String q5 = e.q(fVar.R(), e.m(fVar.R(), user), user);
            k.f(q5, "path");
            SharedPreferences.Editor edit = g0.f4130c.edit();
            edit.putString("userAvatar", q5);
            edit.apply();
        } catch (Exception unused) {
        }
        return r.f2055a;
    }

    public final Object invoke(Object obj, Object obj2) {
        L7.d dVar = (L7.d) obj2;
        r rVar = r.f2055a;
        ((d) d(dVar, (C0964u) obj)).g(rVar);
        return rVar;
    }
}
