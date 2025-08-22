package N1;

import H1.e;
import H1.h;
import S1.c;
import android.content.Context;
import android.content.res.AssetManager;
import android.content.res.Resources;
import android.net.Uri;
import android.util.Log;
import c2.b;
import com.bumptech.glide.load.data.j;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Iterator;
import java.util.List;
import java.util.Objects;

/* renamed from: N1.b  reason: case insensitive filesystem */
public final class C0145b implements r {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ int f4201a;

    /* renamed from: b  reason: collision with root package name */
    public final Object f4202b;

    /* renamed from: c  reason: collision with root package name */
    public final Object f4203c;

    public /* synthetic */ C0145b(Object obj, Object obj2, int i6) {
        this.f4201a = i6;
        this.f4203c = obj;
        this.f4202b = obj2;
    }

    public final boolean a(Object obj) {
        switch (this.f4201a) {
            case 0:
                Uri uri = (Uri) obj;
                if (!"file".equals(uri.getScheme()) || uri.getPathSegments().isEmpty() || !"android_asset".equals(uri.getPathSegments().get(0))) {
                    return false;
                }
                return true;
            case 1:
                Integer num = (Integer) obj;
                return true;
            case 2:
                Iterator it = ((ArrayList) this.f4203c).iterator();
                while (it.hasNext()) {
                    if (((r) it.next()).a(obj)) {
                        return true;
                    }
                }
                return false;
            case 3:
                Integer num2 = (Integer) obj;
                return true;
            default:
                Uri uri2 = (Uri) obj;
                if (!"android.resource".equals(uri2.getScheme()) || !((Context) this.f4203c).getPackageName().equals(uri2.getAuthority())) {
                    return false;
                }
                return true;
        }
    }

    public final q b(Object obj, int i6, int i9, h hVar) {
        j jVar;
        Resources resources;
        q b9;
        Uri uri;
        switch (this.f4201a) {
            case 0:
                Uri uri2 = (Uri) obj;
                String substring = uri2.toString().substring(22);
                b bVar = new b(uri2);
                Object obj2 = this.f4202b;
                AssetManager assetManager = (AssetManager) this.f4203c;
                switch (((C0144a) obj2).f4199a) {
                    case 0:
                        jVar = new j(assetManager, substring, 0);
                        break;
                    default:
                        jVar = new j(assetManager, substring, 1);
                        break;
                }
                return new q(bVar, jVar);
            case 1:
                Integer num = (Integer) obj;
                Resources.Theme theme = (Resources.Theme) hVar.c(c.f5267b);
                if (theme != null) {
                    resources = theme.getResources();
                } else {
                    resources = ((Context) this.f4203c).getResources();
                }
                return new q(new b(num), new f(theme, resources, (C0148e) this.f4202b, num.intValue()));
            case 2:
                ArrayList arrayList = (ArrayList) this.f4203c;
                int size = arrayList.size();
                ArrayList arrayList2 = new ArrayList(size);
                e eVar = null;
                for (int i10 = 0; i10 < size; i10++) {
                    r rVar = (r) arrayList.get(i10);
                    if (rVar.a(obj) && (b9 = rVar.b(obj, i6, i9, hVar)) != null) {
                        arrayList2.add(b9.f4238c);
                        eVar = b9.f4236a;
                    }
                }
                if (arrayList2.isEmpty() || eVar == null) {
                    return null;
                }
                return new q(eVar, new v(arrayList2, (C.c) this.f4202b));
            case 3:
                Integer num2 = (Integer) obj;
                Resources resources2 = (Resources) this.f4202b;
                try {
                    uri = Uri.parse("android.resource://" + resources2.getResourcePackageName(num2.intValue()) + '/' + resources2.getResourceTypeName(num2.intValue()) + '/' + resources2.getResourceEntryName(num2.intValue()));
                } catch (Resources.NotFoundException unused) {
                    Log.isLoggable("ResourceLoader", 5);
                    uri = null;
                }
                if (uri == null) {
                    return null;
                }
                return ((r) this.f4203c).b(uri, i6, i9, hVar);
            default:
                Uri uri3 = (Uri) obj;
                List<String> pathSegments = uri3.getPathSegments();
                int size2 = pathSegments.size();
                r rVar2 = (r) this.f4202b;
                if (size2 == 1) {
                    try {
                        int parseInt = Integer.parseInt(uri3.getPathSegments().get(0));
                        if (parseInt != 0) {
                            return rVar2.b(Integer.valueOf(parseInt), i6, i9, hVar);
                        }
                        if (!Log.isLoggable("ResourceUriLoader", 5)) {
                            return null;
                        }
                        uri3.toString();
                        return null;
                    } catch (NumberFormatException unused2) {
                        if (!Log.isLoggable("ResourceUriLoader", 5)) {
                            return null;
                        }
                        Objects.toString(uri3);
                        return null;
                    }
                } else if (pathSegments.size() == 2) {
                    List<String> pathSegments2 = uri3.getPathSegments();
                    String str = pathSegments2.get(1);
                    Context context = (Context) this.f4203c;
                    int identifier = context.getResources().getIdentifier(str, pathSegments2.get(0), context.getPackageName());
                    if (identifier != 0) {
                        return rVar2.b(Integer.valueOf(identifier), i6, i9, hVar);
                    }
                    if (!Log.isLoggable("ResourceUriLoader", 5)) {
                        return null;
                    }
                    uri3.toString();
                    return null;
                } else if (!Log.isLoggable("ResourceUriLoader", 5)) {
                    return null;
                } else {
                    uri3.toString();
                    return null;
                }
        }
    }

    public String toString() {
        switch (this.f4201a) {
            case 2:
                return "MultiModelLoader{modelLoaders=" + Arrays.toString(((ArrayList) this.f4203c).toArray()) + '}';
            default:
                return super.toString();
        }
    }

    public C0145b(Resources resources, r rVar) {
        this.f4201a = 3;
        this.f4202b = resources;
        this.f4203c = rVar;
    }

    public C0145b(Context context, C0148e eVar) {
        this.f4201a = 1;
        this.f4203c = context.getApplicationContext();
        this.f4202b = eVar;
    }

    public C0145b(Context context, r rVar) {
        this.f4201a = 4;
        this.f4203c = context.getApplicationContext();
        this.f4202b = rVar;
    }
}
