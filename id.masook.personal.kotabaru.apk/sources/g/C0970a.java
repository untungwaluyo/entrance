package g;

import H7.g;
import I7.m;
import I7.o;
import I7.t;
import I7.w;
import K.e;
import android.content.Context;
import android.content.Intent;
import android.os.Bundle;
import android.support.v4.media.session.i;
import android.util.Log;
import f.C0882a;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedHashMap;
import kotlin.jvm.internal.k;
import y1.C1868e;

/* renamed from: g.a  reason: case insensitive filesystem */
public final class C0970a extends i {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ int f16293a;

    public /* synthetic */ C0970a(int i6) {
        this.f16293a = i6;
    }

    public final Intent m(Context context, Intent intent) {
        Bundle bundleExtra;
        switch (this.f16293a) {
            case 0:
                String[] strArr = (String[]) intent;
                k.f(strArr, "input");
                Intent putExtra = new Intent("androidx.activity.result.contract.action.REQUEST_PERMISSIONS").putExtra("androidx.activity.result.contract.extra.PERMISSIONS", strArr);
                k.e(putExtra, "Intent(ACTION_REQUEST_PE…EXTRA_PERMISSIONS, input)");
                return putExtra;
            case 1:
                k.f(intent, "input");
                return intent;
            default:
                f.i iVar = (f.i) intent;
                Intent intent2 = new Intent("androidx.activity.result.contract.action.INTENT_SENDER_REQUEST");
                Intent intent3 = iVar.f15930b;
                if (!(intent3 == null || (bundleExtra = intent3.getBundleExtra("androidx.activity.result.contract.extra.ACTIVITY_OPTIONS_BUNDLE")) == null)) {
                    intent2.putExtra("androidx.activity.result.contract.extra.ACTIVITY_OPTIONS_BUNDLE", bundleExtra);
                    intent3.removeExtra("androidx.activity.result.contract.extra.ACTIVITY_OPTIONS_BUNDLE");
                    if (intent3.getBooleanExtra("androidx.fragment.extra.ACTIVITY_OPTIONS_BUNDLE", false)) {
                        iVar = new f.i(iVar.f15929a, (Intent) null, iVar.f15931c, iVar.f15932d);
                    }
                }
                intent2.putExtra("androidx.activity.result.contract.extra.INTENT_SENDER_REQUEST", iVar);
                if (Log.isLoggable("FragmentManager", 2)) {
                    intent2.toString();
                }
                return intent2;
        }
    }

    public C1868e p(Context context, Intent intent) {
        switch (this.f16293a) {
            case 0:
                String[] strArr = (String[]) intent;
                k.f(strArr, "input");
                if (strArr.length == 0) {
                    return new C1868e(t.f2837a, 24);
                }
                for (String a3 : strArr) {
                    if (e.a(context, a3) != 0) {
                        return null;
                    }
                }
                int H8 = w.H(strArr.length);
                if (H8 < 16) {
                    H8 = 16;
                }
                LinkedHashMap linkedHashMap = new LinkedHashMap(H8);
                for (String put : strArr) {
                    linkedHashMap.put(put, Boolean.TRUE);
                }
                return new C1868e(linkedHashMap, 24);
            default:
                return super.p(context, intent);
        }
    }

    public final Object y(Intent intent, int i6) {
        boolean z9;
        switch (this.f16293a) {
            case 0:
                t tVar = t.f2837a;
                if (i6 != -1 || intent == null) {
                    return tVar;
                }
                String[] stringArrayExtra = intent.getStringArrayExtra("androidx.activity.result.contract.extra.PERMISSIONS");
                int[] intArrayExtra = intent.getIntArrayExtra("androidx.activity.result.contract.extra.PERMISSION_GRANT_RESULTS");
                if (intArrayExtra == null || stringArrayExtra == null) {
                    return tVar;
                }
                ArrayList arrayList = new ArrayList(intArrayExtra.length);
                for (int i9 : intArrayExtra) {
                    if (i9 == 0) {
                        z9 = true;
                    } else {
                        z9 = false;
                    }
                    arrayList.add(Boolean.valueOf(z9));
                }
                ArrayList g0 = m.g0(stringArrayExtra);
                Iterator it = g0.iterator();
                Iterator it2 = arrayList.iterator();
                ArrayList arrayList2 = new ArrayList(Math.min(o.L(g0), o.L(arrayList)));
                while (it.hasNext() && it2.hasNext()) {
                    arrayList2.add(new g(it.next(), it2.next()));
                }
                return w.L(arrayList2);
            case 1:
                return new C0882a(intent, i6);
            default:
                return new C0882a(intent, i6);
        }
    }
}
