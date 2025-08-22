package H0;

public final class k0 {

    /* renamed from: a  reason: collision with root package name */
    public int f1688a;

    /* renamed from: b  reason: collision with root package name */
    public int f1689b;

    /* renamed from: c  reason: collision with root package name */
    public int f1690c;

    /* renamed from: d  reason: collision with root package name */
    public int f1691d;

    /* renamed from: e  reason: collision with root package name */
    public int f1692e;

    /* renamed from: f  reason: collision with root package name */
    public boolean f1693f;

    /* renamed from: g  reason: collision with root package name */
    public boolean f1694g;

    /* renamed from: h  reason: collision with root package name */
    public boolean f1695h;

    /* renamed from: i  reason: collision with root package name */
    public boolean f1696i;
    public boolean j;

    /* renamed from: k  reason: collision with root package name */
    public boolean f1697k;

    /* renamed from: l  reason: collision with root package name */
    public int f1698l;

    /* renamed from: m  reason: collision with root package name */
    public long f1699m;

    /* renamed from: n  reason: collision with root package name */
    public int f1700n;

    public final void a(int i6) {
        if ((this.f1691d & i6) == 0) {
            throw new IllegalStateException("Layout state should be one of " + Integer.toBinaryString(i6) + " but it is " + Integer.toBinaryString(this.f1691d));
        }
    }

    public final int b() {
        if (this.f1694g) {
            return this.f1689b - this.f1690c;
        }
        return this.f1692e;
    }

    public final String toString() {
        return "State{mTargetPosition=" + this.f1688a + ", mData=null, mItemCount=" + this.f1692e + ", mIsMeasuring=" + this.f1696i + ", mPreviousLayoutItemCount=" + this.f1689b + ", mDeletedInvisibleItemCountSincePreviousLayout=" + this.f1690c + ", mStructureChanged=" + this.f1693f + ", mInPreLayout=" + this.f1694g + ", mRunSimpleAnimations=" + this.j + ", mRunPredictiveAnimations=" + this.f1697k + '}';
    }
}
