package N1;

import H1.h;
import I1.a;
import Q1.H;
import android.content.Context;
import android.net.Uri;
import c2.b;
import v7.C1806a;

public final class n implements r {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ int f4232a;

    /* renamed from: b  reason: collision with root package name */
    public final Context f4233b;

    public n(Context context, int i6) {
        this.f4232a = i6;
        switch (i6) {
            case 1:
                this.f4233b = context.getApplicationContext();
                return;
            case 2:
                this.f4233b = context.getApplicationContext();
                return;
            default:
                this.f4233b = context;
                return;
        }
    }

    public final boolean a(Object obj) {
        switch (this.f4232a) {
            case 0:
                return C1806a.i((Uri) obj);
            case 1:
                Uri uri = (Uri) obj;
                if (!C1806a.i(uri) || uri.getPathSegments().contains("video")) {
                    return false;
                }
                return true;
            default:
                Uri uri2 = (Uri) obj;
                if (!C1806a.i(uri2) || !uri2.getPathSegments().contains("video")) {
                    return false;
                }
                return true;
        }
    }

    public final q b(Object obj, int i6, int i9, h hVar) {
        Long l5;
        switch (this.f4232a) {
            case 0:
                Uri uri = (Uri) obj;
                return new q(new b(uri), new m(this.f4233b, uri, 0));
            case 1:
                Uri uri2 = (Uri) obj;
                if (i6 == Integer.MIN_VALUE || i9 == Integer.MIN_VALUE || i6 > 512 || i9 > 384) {
                    return null;
                }
                b bVar = new b(uri2);
                Context context = this.f4233b;
                return new q(bVar, I1.b.c(context, uri2, new a(context.getContentResolver(), 0)));
            default:
                Uri uri3 = (Uri) obj;
                if (i6 == Integer.MIN_VALUE || i9 == Integer.MIN_VALUE || i6 > 512 || i9 > 384 || (l5 = (Long) hVar.c(H.f4682d)) == null || l5.longValue() != -1) {
                    return null;
                }
                b bVar2 = new b(uri3);
                Context context2 = this.f4233b;
                return new q(bVar2, I1.b.c(context2, uri3, new a(context2.getContentResolver(), 1)));
        }
    }
}
