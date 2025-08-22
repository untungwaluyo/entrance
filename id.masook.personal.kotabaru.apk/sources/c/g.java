package C;

import java.util.ArrayList;
import java.util.Iterator;

public class g implements e {

    /* renamed from: a  reason: collision with root package name */
    public p f477a = null;

    /* renamed from: b  reason: collision with root package name */
    public boolean f478b = false;

    /* renamed from: c  reason: collision with root package name */
    public boolean f479c = false;

    /* renamed from: d  reason: collision with root package name */
    public final p f480d;

    /* renamed from: e  reason: collision with root package name */
    public int f481e = 1;

    /* renamed from: f  reason: collision with root package name */
    public int f482f;

    /* renamed from: g  reason: collision with root package name */
    public int f483g;

    /* renamed from: h  reason: collision with root package name */
    public int f484h = 1;

    /* renamed from: i  reason: collision with root package name */
    public h f485i = null;
    public boolean j = false;

    /* renamed from: k  reason: collision with root package name */
    public final ArrayList f486k = new ArrayList();

    /* renamed from: l  reason: collision with root package name */
    public final ArrayList f487l = new ArrayList();

    public g(p pVar) {
        this.f480d = pVar;
    }

    public final void a(e eVar) {
        ArrayList arrayList = this.f487l;
        Iterator it = arrayList.iterator();
        while (it.hasNext()) {
            if (!((g) it.next()).j) {
                return;
            }
        }
        this.f479c = true;
        p pVar = this.f477a;
        if (pVar != null) {
            pVar.a(this);
        }
        if (this.f478b) {
            this.f480d.a(this);
            return;
        }
        Iterator it2 = arrayList.iterator();
        g gVar = null;
        int i6 = 0;
        while (it2.hasNext()) {
            g gVar2 = (g) it2.next();
            if (!(gVar2 instanceof h)) {
                i6++;
                gVar = gVar2;
            }
        }
        if (gVar != null && i6 == 1 && gVar.j) {
            h hVar = this.f485i;
            if (hVar != null) {
                if (hVar.j) {
                    this.f482f = this.f484h * hVar.f483g;
                } else {
                    return;
                }
            }
            d(gVar.f483g + this.f482f);
        }
        p pVar2 = this.f477a;
        if (pVar2 != null) {
            pVar2.a(this);
        }
    }

    public final void b(p pVar) {
        this.f486k.add(pVar);
        if (this.j) {
            pVar.a(pVar);
        }
    }

    public final void c() {
        this.f487l.clear();
        this.f486k.clear();
        this.j = false;
        this.f483g = 0;
        this.f479c = false;
        this.f478b = false;
    }

    public void d(int i6) {
        if (!this.j) {
            this.j = true;
            this.f483g = i6;
            Iterator it = this.f486k.iterator();
            while (it.hasNext()) {
                e eVar = (e) it.next();
                eVar.a(eVar);
            }
        }
    }

    public final String toString() {
        String str;
        Object obj;
        StringBuilder sb = new StringBuilder();
        sb.append(this.f480d.f502b.f228h0);
        sb.append(":");
        switch (this.f481e) {
            case 1:
                str = "UNKNOWN";
                break;
            case 2:
                str = "HORIZONTAL_DIMENSION";
                break;
            case 3:
                str = "VERTICAL_DIMENSION";
                break;
            case 4:
                str = "LEFT";
                break;
            case 5:
                str = "RIGHT";
                break;
            case 6:
                str = "TOP";
                break;
            case 7:
                str = "BOTTOM";
                break;
            case 8:
                str = "BASELINE";
                break;
            default:
                str = "null";
                break;
        }
        sb.append(str);
        sb.append("(");
        if (this.j) {
            obj = Integer.valueOf(this.f483g);
        } else {
            obj = "unresolved";
        }
        sb.append(obj);
        sb.append(") <t=");
        sb.append(this.f487l.size());
        sb.append(":d=");
        sb.append(this.f486k.size());
        sb.append(">");
        return sb.toString();
    }
}
