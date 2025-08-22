package io.sentry;

import d8.l;
import d8.s;
import io.sentry.android.replay.i;
import io.sentry.android.replay.j;
import java.io.File;
import java.io.FilenameFilter;
import kotlin.jvm.internal.k;

/* renamed from: io.sentry.s  reason: case insensitive filesystem */
public final /* synthetic */ class C1250s implements FilenameFilter {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ int f19378a;

    /* renamed from: b  reason: collision with root package name */
    public final /* synthetic */ Object f19379b;

    public /* synthetic */ C1250s(Object obj, int i6) {
        this.f19378a = i6;
        this.f19379b = obj;
    }

    public final boolean accept(File file, String str) {
        switch (this.f19378a) {
            case 0:
                return ((C1256u) this.f19379b).a(str);
            case 1:
                i iVar = (i) this.f19379b;
                k.e(str, "name");
                if (s.v(str, ".jpg", false)) {
                    File file2 = new File(file, str);
                    String name = file2.getName();
                    k.e(name, "getName(...)");
                    int P9 = l.P(6, name, ".");
                    if (P9 != -1) {
                        name = name.substring(0, P9);
                        k.e(name, "substring(...)");
                    }
                    Long C2 = s.C(name);
                    if (C2 != null) {
                        iVar.f18751h.add(new j(file2, C2.longValue(), (String) null));
                    }
                }
                return false;
            default:
                return str.startsWith((String) this.f19379b);
        }
    }
}
