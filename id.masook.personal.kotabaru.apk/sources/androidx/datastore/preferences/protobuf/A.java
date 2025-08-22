package androidx.datastore.preferences.protobuf;

public final class A {
    public static void a(long j, Object obj) {
        C0278b bVar = (C0278b) ((C0297v) h0.f7440c.h(j, obj));
        if (bVar.f7409a) {
            bVar.f7409a = false;
        }
    }

    public static C0297v b(long j, Object obj) {
        int i6;
        C0297v vVar = (C0297v) h0.f7440c.h(j, obj);
        if (((C0278b) vVar).f7409a) {
            return vVar;
        }
        S s3 = (S) vVar;
        int i9 = s3.f7385c;
        if (i9 == 0) {
            i6 = 10;
        } else {
            i6 = i9 * 2;
        }
        S c9 = s3.c(i6);
        h0.o(j, obj, c9);
        return c9;
    }
}
