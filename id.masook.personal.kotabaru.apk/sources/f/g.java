package f;

import Q2.e;
import android.content.Intent;
import android.support.v4.media.session.i;
import d.j;
import g.C0970a;
import java.util.ArrayList;
import java.util.LinkedHashMap;

public final class g extends e {

    /* renamed from: c  reason: collision with root package name */
    public final /* synthetic */ int f15925c;

    /* renamed from: d  reason: collision with root package name */
    public final /* synthetic */ j f15926d;

    /* renamed from: e  reason: collision with root package name */
    public final /* synthetic */ String f15927e;

    /* renamed from: f  reason: collision with root package name */
    public final /* synthetic */ i f15928f;

    public /* synthetic */ g(j jVar, String str, i iVar, int i6) {
        this.f15925c = i6;
        this.f15926d = jVar;
        this.f15927e = str;
        this.f15928f = iVar;
    }

    public final void V(Intent intent) {
        switch (this.f15925c) {
            case 0:
                j jVar = this.f15926d;
                LinkedHashMap linkedHashMap = jVar.f15488b;
                String str = this.f15927e;
                Object obj = linkedHashMap.get(str);
                C0970a aVar = (C0970a) this.f15928f;
                if (obj != null) {
                    int intValue = ((Number) obj).intValue();
                    ArrayList arrayList = jVar.f15490d;
                    arrayList.add(str);
                    try {
                        jVar.b(intValue, aVar, intent);
                        return;
                    } catch (Exception e9) {
                        arrayList.remove(str);
                        throw e9;
                    }
                } else {
                    throw new IllegalStateException(("Attempting to launch an unregistered ActivityResultLauncher with contract " + aVar + " and input " + intent + ". You must ensure the ActivityResultLauncher is registered before calling launch().").toString());
                }
            default:
                j jVar2 = this.f15926d;
                LinkedHashMap linkedHashMap2 = jVar2.f15488b;
                String str2 = this.f15927e;
                Object obj2 = linkedHashMap2.get(str2);
                i iVar = this.f15928f;
                if (obj2 != null) {
                    int intValue2 = ((Number) obj2).intValue();
                    ArrayList arrayList2 = jVar2.f15490d;
                    arrayList2.add(str2);
                    try {
                        jVar2.b(intValue2, iVar, intent);
                        return;
                    } catch (Exception e10) {
                        arrayList2.remove(str2);
                        throw e10;
                    }
                } else {
                    throw new IllegalStateException(("Attempting to launch an unregistered ActivityResultLauncher with contract " + iVar + " and input " + intent + ". You must ensure the ActivityResultLauncher is registered before calling launch().").toString());
                }
        }
    }
}
