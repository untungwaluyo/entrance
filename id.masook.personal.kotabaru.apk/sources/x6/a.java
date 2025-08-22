package X6;

import H7.r;
import L7.d;
import M5.b;
import N7.j;
import V7.p;
import android.content.SharedPreferences;
import com.bumptech.glide.c;
import f8.C0964u;
import f8.C0966w;
import id.masook.masookpersonal.util.alarm.AlarmBroadcastReceiver;

public final class a extends j implements p {

    /* renamed from: e  reason: collision with root package name */
    public int f6401e;

    /* renamed from: f  reason: collision with root package name */
    public final /* synthetic */ AlarmBroadcastReceiver f6402f;

    /* JADX INFO: super call moved to the top of the method (can break code semantics) */
    public a(AlarmBroadcastReceiver alarmBroadcastReceiver, d dVar) {
        super(2, dVar);
        this.f6402f = alarmBroadcastReceiver;
    }

    public final d d(d dVar, Object obj) {
        return new a(this.f6402f, dVar);
    }

    public final Object g(Object obj) {
        M7.a aVar = M7.a.f4149a;
        int i6 = this.f6401e;
        if (i6 == 0) {
            c.p(obj);
            this.f6401e = 1;
            if (C0966w.g(30000, this) == aVar) {
                return aVar;
            }
        } else if (i6 == 1) {
            c.p(obj);
        } else {
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
        b bVar = this.f6402f.f17949a;
        if (bVar != null) {
            SharedPreferences.Editor edit = bVar.f4130c.edit();
            edit.putBoolean("alarmStatus", false);
            edit.apply();
        }
        return r.f2055a;
    }

    public final Object invoke(Object obj, Object obj2) {
        return ((a) d((d) obj2, (C0964u) obj)).g(r.f2055a);
    }
}
