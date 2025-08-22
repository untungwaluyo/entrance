package K5;

import H7.r;
import R0.a;
import R0.c;
import V7.l;

public final /* synthetic */ class b implements l {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ int f3546a;

    /* renamed from: b  reason: collision with root package name */
    public final /* synthetic */ long f3547b;

    public /* synthetic */ b(int i6, long j) {
        this.f3546a = i6;
        this.f3547b = j;
    }

    /* JADX INFO: finally extract failed */
    public final Object invoke(Object obj) {
        switch (this.f3546a) {
            case 0:
                long j = this.f3547b;
                c C2 = ((a) obj).C("DELETE FROM aktivitas_manual where id=?");
                try {
                    C2.l(1, j);
                    C2.e0();
                    C2.close();
                    return r.f2055a;
                } catch (Throwable th) {
                    C2.close();
                    throw th;
                }
            case 1:
                long j5 = this.f3547b;
                c C9 = ((a) obj).C("DELETE FROM presensi_manual where id=?");
                try {
                    C9.l(1, j5);
                    C9.e0();
                    C9.close();
                    return r.f2055a;
                } catch (Throwable th2) {
                    C9.close();
                    throw th2;
                }
            default:
                long j9 = this.f3547b;
                c C10 = ((a) obj).C("DELETE FROM presensi_non_biometrik where id=?");
                try {
                    C10.l(1, j9);
                    C10.e0();
                    C10.close();
                    return r.f2055a;
                } catch (Throwable th3) {
                    C10.close();
                    throw th3;
                }
        }
    }
}
