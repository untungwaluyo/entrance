package H2;

import E4.b;
import android.app.Activity;
import android.app.Fragment;
import android.content.Intent;
import android.os.Bundle;
import java.io.FileDescriptor;
import java.io.PrintWriter;
import java.util.Map;
import java.util.WeakHashMap;

public final class C extends Fragment implements f {

    /* renamed from: b  reason: collision with root package name */
    public static final WeakHashMap f1888b = new WeakHashMap();

    /* renamed from: a  reason: collision with root package name */
    public final b f1889a = new b((byte) 0, 1);

    public final void c(l lVar) {
        this.f1889a.g(lVar);
    }

    public final l d() {
        return l.class.cast(((Map) this.f1889a.f1010c).get("ConnectionlessLifecycleHelper"));
    }

    public final void dump(String str, FileDescriptor fileDescriptor, PrintWriter printWriter, String[] strArr) {
        super.dump(str, fileDescriptor, printWriter, strArr);
        for (l lVar : ((Map) this.f1889a.f1010c).values()) {
            lVar.getClass();
        }
    }

    public final Activity g() {
        return getActivity();
    }

    public final void onActivityResult(int i6, int i9, Intent intent) {
        super.onActivityResult(i6, i9, intent);
        this.f1889a.h(i6, i9, intent);
    }

    public final void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        this.f1889a.i(bundle);
    }

    public final void onDestroy() {
        super.onDestroy();
        b bVar = this.f1889a;
        bVar.f1009b = 5;
        for (l lVar : ((Map) bVar.f1010c).values()) {
            lVar.getClass();
        }
    }

    public final void onResume() {
        super.onResume();
        b bVar = this.f1889a;
        bVar.f1009b = 3;
        for (l d9 : ((Map) bVar.f1010c).values()) {
            d9.d();
        }
    }

    public final void onSaveInstanceState(Bundle bundle) {
        super.onSaveInstanceState(bundle);
        this.f1889a.j(bundle);
    }

    public final void onStart() {
        super.onStart();
        b bVar = this.f1889a;
        bVar.f1009b = 2;
        for (l lVar : ((Map) bVar.f1010c).values()) {
            lVar.f1925b = true;
            lVar.d();
        }
    }

    public final void onStop() {
        super.onStop();
        b bVar = this.f1889a;
        bVar.f1009b = 4;
        for (l c9 : ((Map) bVar.f1010c).values()) {
            c9.c();
        }
    }
}
