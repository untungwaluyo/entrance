package w4;

import java.util.Map;
import u4.C1765d;
import u4.C1766e;
import x4.f;

/* renamed from: w4.a  reason: case insensitive filesystem */
public final /* synthetic */ class C1827a implements C1765d {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ int f23909a;

    public /* synthetic */ C1827a(int i6) {
        this.f23909a = i6;
    }

    public final void a(Object obj, Object obj2) {
        switch (this.f23909a) {
            case 0:
                throw new RuntimeException("Couldn't find encoder for type " + obj.getClass().getCanonicalName());
            case 1:
                Map.Entry entry = (Map.Entry) obj;
                C1766e eVar = (C1766e) obj2;
                eVar.a(f.f24150g, entry.getKey());
                eVar.a(f.f24151h, entry.getValue());
                return;
            default:
                throw new RuntimeException("Couldn't find encoder for type " + obj.getClass().getCanonicalName());
        }
    }
}
