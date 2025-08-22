package p1;

public final /* synthetic */ class q implements t {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ u f22040a;

    /* renamed from: b  reason: collision with root package name */
    public final /* synthetic */ int f22041b;

    /* renamed from: c  reason: collision with root package name */
    public final /* synthetic */ int f22042c;

    public /* synthetic */ q(u uVar, int i6, int i9) {
        this.f22040a = uVar;
        this.f22041b = i6;
        this.f22042c = i9;
    }

    public final void run() {
        u uVar = this.f22040a;
        h hVar = uVar.f22067a;
        int i6 = this.f22041b;
        int i9 = this.f22042c;
        if (hVar == null) {
            uVar.f22072f.add(new q(uVar, i6, i9));
            return;
        }
        uVar.f22068b.i((float) i6, ((float) i9) + 0.99f);
    }
}
