package H6;

import I6.y;
import J5.b;
import J5.c;
import R5.f;
import T6.d;
import V5.h;
import V5.i;
import Z5.e;
import android.content.Context;
import b3.C0403z;
import d6.C0853c;
import e6.C0875b;
import h6.C1046a;
import id.masook.masookpersonal.BaseApplication;
import java.util.Collections;
import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.jvm.internal.k;
import m6.j;
import p6.C1596h;
import v6.o;
import y5.C1886b;

public final class n implements C1886b {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ int f2036a;

    /* renamed from: b  reason: collision with root package name */
    public final Object f2037b;

    public /* synthetic */ n(Object obj, int i6) {
        this.f2036a = i6;
        this.f2037b = obj;
    }

    public final Object get() {
        switch (this.f2036a) {
            case 0:
                return new m((e) ((f) this.f2037b).get());
            case 1:
                return new y((h) ((i) this.f2037b).get());
            case 2:
                return new d((C0875b) ((P5.d) this.f2037b).get());
            case 3:
                return new C0853c((b) ((c) this.f2037b).get());
            case 4:
                Context applicationContext = ((BaseApplication) ((n) this.f2037b).f2037b).getApplicationContext();
                k.e(applicationContext, "getApplicationContext(...)");
                return applicationContext;
            case 5:
                return new C1046a((Map) ((n) this.f2037b).f2037b);
            case 6:
                return new j((S5.e) ((P5.d) this.f2037b).get());
            case 7:
                return new C1596h((X5.e) ((Q5.i) this.f2037b).get());
            case 8:
                return new o((U5.k) ((Q5.i) this.f2037b).get());
            case 9:
                return (BaseApplication) this.f2037b;
            default:
                return (Map) this.f2037b;
        }
    }

    public n(C0403z zVar, n nVar) {
        this.f2036a = 4;
        this.f2037b = nVar;
    }

    public n(LinkedHashMap linkedHashMap) {
        this.f2036a = 10;
        this.f2037b = Collections.unmodifiableMap(linkedHashMap);
    }
}
