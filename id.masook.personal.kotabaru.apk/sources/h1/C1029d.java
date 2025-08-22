package h1;

import H7.r;
import I8.y;
import V7.a;
import java.io.File;
import kotlin.jvm.internal.k;
import kotlin.jvm.internal.l;
import z4.d;

/* renamed from: h1.d  reason: case insensitive filesystem */
public final class C1029d extends l implements a {

    /* renamed from: h  reason: collision with root package name */
    public final /* synthetic */ int f16873h;

    /* renamed from: i  reason: collision with root package name */
    public final /* synthetic */ l f16874i;

    /* JADX INFO: super call moved to the top of the method (can break code semantics) */
    public C1029d(int i6, a aVar) {
        super(0);
        this.f16873h = i6;
        switch (i6) {
            case 1:
                this.f16874i = (l) aVar;
                super(0);
                return;
            case 2:
                this.f16874i = (l) aVar;
                super(0);
                return;
            default:
                this.f16874i = (l) aVar;
                return;
        }
    }

    /* JADX WARNING: type inference failed for: r1v0, types: [V7.a, kotlin.jvm.internal.l] */
    public final Object invoke() {
        r rVar = r.f2055a;
        ? r12 = this.f16874i;
        switch (this.f16873h) {
            case 0:
                r12.invoke();
                return rVar;
            case 1:
                File file = (File) r12.invoke();
                k.f(file, "<this>");
                String name = file.getName();
                k.e(name, "getName(...)");
                if (d8.l.b0('.', name, "").equals("preferences_pb")) {
                    String str = y.f2924b;
                    File absoluteFile = file.getAbsoluteFile();
                    k.e(absoluteFile, "file.absoluteFile");
                    return d.h(absoluteFile);
                }
                throw new IllegalStateException(("File extension for file: " + file + " does not match required extension for Preferences file: preferences_pb").toString());
            default:
                r12.invoke();
                return rVar;
        }
    }
}
