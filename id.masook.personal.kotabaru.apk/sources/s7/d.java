package S7;

import java.io.File;
import kotlin.jvm.internal.k;

public final class d extends a {

    /* renamed from: b  reason: collision with root package name */
    public boolean f5380b;

    /* renamed from: c  reason: collision with root package name */
    public File[] f5381c;

    /* renamed from: d  reason: collision with root package name */
    public int f5382d;

    /* renamed from: e  reason: collision with root package name */
    public final /* synthetic */ e f5383e;

    /* JADX INFO: super call moved to the top of the method (can break code semantics) */
    public d(e eVar, File file) {
        super(file);
        this.f5383e = eVar;
    }

    public final File a() {
        boolean z9 = this.f5380b;
        File file = this.f5386a;
        e eVar = this.f5383e;
        if (!z9) {
            eVar.f5385d.getClass();
            this.f5380b = true;
            return file;
        }
        File[] fileArr = this.f5381c;
        if (fileArr == null || this.f5382d < fileArr.length) {
            if (fileArr == null) {
                File[] listFiles = file.listFiles();
                this.f5381c = listFiles;
                if (listFiles == null) {
                    eVar.f5385d.getClass();
                }
                File[] fileArr2 = this.f5381c;
                if (fileArr2 == null || fileArr2.length == 0) {
                    eVar.f5385d.getClass();
                    return null;
                }
            }
            File[] fileArr3 = this.f5381c;
            k.c(fileArr3);
            int i6 = this.f5382d;
            this.f5382d = i6 + 1;
            return fileArr3[i6];
        }
        eVar.f5385d.getClass();
        return null;
    }
}
