package Q0;

import A6.f;
import P0.e;
import android.os.Bundle;
import androidx.lifecycle.C0316o;
import d.d;
import java.util.LinkedHashMap;

public final class a {

    /* renamed from: a  reason: collision with root package name */
    public final e f4666a;

    /* renamed from: b  reason: collision with root package name */
    public final f f4667b;

    /* renamed from: c  reason: collision with root package name */
    public final F3.e f4668c = new F3.e(10);

    /* renamed from: d  reason: collision with root package name */
    public final LinkedHashMap f4669d = new LinkedHashMap();

    /* renamed from: e  reason: collision with root package name */
    public boolean f4670e;

    /* renamed from: f  reason: collision with root package name */
    public Bundle f4671f;

    /* renamed from: g  reason: collision with root package name */
    public boolean f4672g;

    /* renamed from: h  reason: collision with root package name */
    public boolean f4673h = true;

    public a(e eVar, f fVar) {
        this.f4666a = eVar;
        this.f4667b = fVar;
    }

    public final void a() {
        e eVar = this.f4666a;
        if (eVar.h().f7642d != C0316o.f7627b) {
            throw new IllegalStateException("Restarter must be created only during owner's initialization stage");
        } else if (!this.f4670e) {
            this.f4667b.invoke();
            eVar.h().a(new d(this, 2));
            this.f4670e = true;
        } else {
            throw new IllegalStateException("SavedStateRegistry was already attached.");
        }
    }
}
