package d8;

public final class f extends I7.f {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ h f15793a;

    public f(h hVar) {
        this.f15793a = hVar;
    }

    public final int a() {
        return this.f15793a.f15795a.groupCount() + 1;
    }

    public final /* bridge */ boolean contains(Object obj) {
        if (!(obj instanceof String)) {
            return false;
        }
        return super.contains((String) obj);
    }

    public final Object get(int i6) {
        String group = this.f15793a.f15795a.group(i6);
        if (group == null) {
            return "";
        }
        return group;
    }

    public final /* bridge */ int indexOf(Object obj) {
        if (!(obj instanceof String)) {
            return -1;
        }
        return super.indexOf((String) obj);
    }

    public final /* bridge */ int lastIndexOf(Object obj) {
        if (!(obj instanceof String)) {
            return -1;
        }
        return super.lastIndexOf((String) obj);
    }
}
