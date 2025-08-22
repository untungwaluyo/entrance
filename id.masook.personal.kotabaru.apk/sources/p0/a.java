package P0;

import H7.g;
import I7.n;
import K5.h;
import android.os.Bundle;
import androidx.appcompat.app.AppCompatActivity;
import com.bumptech.glide.c;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.LinkedHashSet;
import java.util.List;
import kotlin.jvm.internal.k;

public final class a implements d {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ int f4529a = 0;

    /* renamed from: b  reason: collision with root package name */
    public final Object f4530b;

    public a(h hVar) {
        k.f(hVar, "registry");
        this.f4530b = new LinkedHashSet();
        hVar.F("androidx.savedstate.Restarter", this);
    }

    public final Bundle a() {
        ArrayList arrayList;
        switch (this.f4529a) {
            case 0:
                Bundle c9 = c.c((g[]) Arrays.copyOf(new g[0], 0));
                List p02 = n.p0((LinkedHashSet) this.f4530b);
                if (p02 instanceof ArrayList) {
                    arrayList = (ArrayList) p02;
                } else {
                    arrayList = new ArrayList(p02);
                }
                c9.putStringArrayList("classes_to_restore", arrayList);
                return c9;
            default:
                Bundle bundle = new Bundle();
                ((AppCompatActivity) this.f4530b).p().getClass();
                return bundle;
        }
    }

    public a(AppCompatActivity appCompatActivity) {
        this.f4530b = appCompatActivity;
    }
}
