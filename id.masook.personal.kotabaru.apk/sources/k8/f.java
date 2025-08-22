package K8;

import O3.b;
import java.io.Serializable;
import java.util.ArrayList;
import java.util.HashMap;

public final class f implements Serializable {

    /* renamed from: a  reason: collision with root package name */
    public HashMap f3620a;

    /* renamed from: b  reason: collision with root package name */
    public HashMap f3621b;

    /* renamed from: c  reason: collision with root package name */
    public ArrayList f3622c;

    /* renamed from: d  reason: collision with root package name */
    public HashMap f3623d;

    public final void a(e eVar) {
        String str = eVar.f3615a;
        if (str == null) {
            str = eVar.f3616b;
        }
        String str2 = eVar.f3616b;
        if (str2 != null) {
            this.f3621b.put(str2, eVar);
        }
        this.f3620a.put(str, eVar);
    }

    public final boolean b(String str) {
        String r7 = b.r(str);
        if (this.f3620a.containsKey(r7) || this.f3621b.containsKey(r7)) {
            return true;
        }
        return false;
    }

    public final String toString() {
        StringBuffer stringBuffer = new StringBuffer("[ Options: [ short ");
        stringBuffer.append(this.f3620a.toString());
        stringBuffer.append(" ] [ long ");
        stringBuffer.append(this.f3621b);
        stringBuffer.append(" ]");
        return stringBuffer.toString();
    }
}
