package S7;

import java.io.File;
import kotlin.jvm.internal.k;

public final class b extends a {

    /* renamed from: b  reason: collision with root package name */
    public boolean f5374b;

    /* renamed from: c  reason: collision with root package name */
    public File[] f5375c;

    /* renamed from: d  reason: collision with root package name */
    public int f5376d;

    /* renamed from: e  reason: collision with root package name */
    public boolean f5377e;

    /* renamed from: f  reason: collision with root package name */
    public final /* synthetic */ e f5378f;

    /* JADX INFO: super call moved to the top of the method (can break code semantics) */
    public b(e eVar, File file) {
        super(file);
        this.f5378f = eVar;
    }

    public final File a() {
        boolean z9 = this.f5377e;
        File file = this.f5386a;
        e eVar = this.f5378f;
        if (!z9 && this.f5375c == null) {
            eVar.f5385d.getClass();
            File[] listFiles = file.listFiles();
            this.f5375c = listFiles;
            if (listFiles == null) {
                eVar.f5385d.getClass();
                this.f5377e = true;
            }
        }
        File[] fileArr = this.f5375c;
        if (fileArr != null && this.f5376d < fileArr.length) {
            k.c(fileArr);
            int i6 = this.f5376d;
            this.f5376d = i6 + 1;
            return fileArr[i6];
        } else if (!this.f5374b) {
            this.f5374b = true;
            return file;
        } else {
            eVar.f5385d.getClass();
            return null;
        }
    }
}
