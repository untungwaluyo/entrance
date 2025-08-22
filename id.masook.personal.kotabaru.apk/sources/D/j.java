package d;

import F0.a;
import S6.e;
import android.content.Intent;
import android.content.IntentSender;
import android.os.Bundle;
import android.os.Handler;
import android.os.Looper;
import android.support.v4.media.session.i;
import androidx.activity.ComponentActivity;
import androidx.core.app.ActivityCompat;
import androidx.lifecycle.C0320t;
import c1.K;
import c8.C0464a;
import c8.h;
import f.C0882a;
import f.b;
import f.d;
import f.f;
import f.g;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.NoSuchElementException;
import java.util.Objects;
import kotlin.jvm.internal.k;
import y1.C1868e;

public final class j {

    /* renamed from: a  reason: collision with root package name */
    public final LinkedHashMap f15487a = new LinkedHashMap();

    /* renamed from: b  reason: collision with root package name */
    public final LinkedHashMap f15488b = new LinkedHashMap();

    /* renamed from: c  reason: collision with root package name */
    public final LinkedHashMap f15489c = new LinkedHashMap();

    /* renamed from: d  reason: collision with root package name */
    public final ArrayList f15490d = new ArrayList();

    /* renamed from: e  reason: collision with root package name */
    public final transient LinkedHashMap f15491e = new LinkedHashMap();

    /* renamed from: f  reason: collision with root package name */
    public final LinkedHashMap f15492f = new LinkedHashMap();

    /* renamed from: g  reason: collision with root package name */
    public final Bundle f15493g = new Bundle();

    /* renamed from: h  reason: collision with root package name */
    public final /* synthetic */ ComponentActivity f15494h;

    public j(ComponentActivity componentActivity) {
        this.f15494h = componentActivity;
    }

    public final boolean a(int i6, int i9, Intent intent) {
        b bVar;
        String str = (String) this.f15487a.get(Integer.valueOf(i6));
        if (str == null) {
            return false;
        }
        d dVar = (d) this.f15491e.get(str);
        if (dVar != null) {
            bVar = dVar.f15920a;
        } else {
            bVar = null;
        }
        if (bVar != null) {
            ArrayList arrayList = this.f15490d;
            if (arrayList.contains(str)) {
                dVar.f15920a.e(dVar.f15921b.y(intent, i9));
                arrayList.remove(str);
                return true;
            }
        }
        this.f15492f.remove(str);
        this.f15493g.putParcelable(str, new C0882a(intent, i9));
        return true;
    }

    public final void b(int i6, i iVar, Intent intent) {
        Bundle bundle;
        ComponentActivity componentActivity = this.f15494h;
        C1868e p5 = iVar.p(componentActivity, intent);
        if (p5 != null) {
            new Handler(Looper.getMainLooper()).post(new a(i6, 1, this, p5));
            return;
        }
        Intent m4 = iVar.m(componentActivity, intent);
        if (m4.getExtras() != null) {
            Bundle extras = m4.getExtras();
            k.c(extras);
            if (extras.getClassLoader() == null) {
                m4.setExtrasClassLoader(componentActivity.getClassLoader());
            }
        }
        if (m4.hasExtra("androidx.activity.result.contract.extra.ACTIVITY_OPTIONS_BUNDLE")) {
            Bundle bundleExtra = m4.getBundleExtra("androidx.activity.result.contract.extra.ACTIVITY_OPTIONS_BUNDLE");
            m4.removeExtra("androidx.activity.result.contract.extra.ACTIVITY_OPTIONS_BUNDLE");
            bundle = bundleExtra;
        } else {
            bundle = null;
        }
        if ("androidx.activity.result.contract.action.REQUEST_PERMISSIONS".equals(m4.getAction())) {
            String[] stringArrayExtra = m4.getStringArrayExtra("androidx.activity.result.contract.extra.PERMISSIONS");
            if (stringArrayExtra == null) {
                stringArrayExtra = new String[0];
            }
            ActivityCompat.s(componentActivity, stringArrayExtra, i6);
        } else if ("androidx.activity.result.contract.action.INTENT_SENDER_REQUEST".equals(m4.getAction())) {
            f.i iVar2 = (f.i) m4.getParcelableExtra("androidx.activity.result.contract.extra.INTENT_SENDER_REQUEST");
            try {
                k.c(iVar2);
                ActivityCompat.v(componentActivity, iVar2.f15929a, i6, iVar2.f15930b, iVar2.f15931c, iVar2.f15932d, 0, bundle);
            } catch (IntentSender.SendIntentException e9) {
                new Handler(Looper.getMainLooper()).post(new a(i6, 2, this, e9));
            }
        } else {
            ActivityCompat.u(componentActivity, m4, i6, bundle);
        }
    }

    public final g c(String str, i iVar, b bVar) {
        k.f(str, "key");
        d(str);
        this.f15491e.put(str, new d(bVar, iVar));
        LinkedHashMap linkedHashMap = this.f15492f;
        if (linkedHashMap.containsKey(str)) {
            Object obj = linkedHashMap.get(str);
            linkedHashMap.remove(str);
            bVar.e(obj);
        }
        Bundle bundle = this.f15493g;
        C0882a aVar = (C0882a) K.m(str, bundle);
        if (aVar != null) {
            bundle.remove(str);
            bVar.e(iVar.y(aVar.f15915b, aVar.f15914a));
        }
        return new g(this, str, iVar, 1);
    }

    public final void d(String str) {
        LinkedHashMap linkedHashMap = this.f15488b;
        if (((Integer) linkedHashMap.get(str)) == null) {
            Iterator it = ((C0464a) h.q(new S7.g(f.f15924h, new e(13), 2))).iterator();
            while (it.hasNext()) {
                Number number = (Number) it.next();
                int intValue = number.intValue();
                LinkedHashMap linkedHashMap2 = this.f15487a;
                if (!linkedHashMap2.containsKey(Integer.valueOf(intValue))) {
                    int intValue2 = number.intValue();
                    linkedHashMap2.put(Integer.valueOf(intValue2), str);
                    linkedHashMap.put(str, Integer.valueOf(intValue2));
                    return;
                }
            }
            throw new NoSuchElementException("Sequence contains no element matching the predicate.");
        }
    }

    public final void e(String str) {
        Integer num;
        k.f(str, "key");
        if (!this.f15490d.contains(str) && (num = (Integer) this.f15488b.remove(str)) != null) {
            this.f15487a.remove(num);
        }
        this.f15491e.remove(str);
        LinkedHashMap linkedHashMap = this.f15492f;
        if (linkedHashMap.containsKey(str)) {
            Objects.toString(linkedHashMap.get(str));
            linkedHashMap.remove(str);
        }
        Bundle bundle = this.f15493g;
        if (bundle.containsKey(str)) {
            Objects.toString((C0882a) K.m(str, bundle));
            bundle.remove(str);
        }
        LinkedHashMap linkedHashMap2 = this.f15489c;
        f.e eVar = (f.e) linkedHashMap2.get(str);
        if (eVar != null) {
            ArrayList arrayList = eVar.f15923b;
            Iterator it = arrayList.iterator();
            while (it.hasNext()) {
                eVar.f15922a.f((C0320t) it.next());
            }
            arrayList.clear();
            linkedHashMap2.remove(str);
        }
    }
}
