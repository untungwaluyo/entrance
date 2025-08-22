package S7;

import I7.C0100b;
import java.io.File;
import java.util.ArrayDeque;

public final class e extends C0100b {

    /* renamed from: c  reason: collision with root package name */
    public final ArrayDeque f5384c;

    /* renamed from: d  reason: collision with root package name */
    public final /* synthetic */ g f5385d;

    public e(g gVar) {
        this.f5385d = gVar;
        ArrayDeque arrayDeque = new ArrayDeque();
        this.f5384c = arrayDeque;
        boolean isDirectory = ((File) gVar.f5388b).isDirectory();
        File file = (File) gVar.f5388b;
        if (isDirectory) {
            arrayDeque.push(b(file));
        } else if (file.isFile()) {
            arrayDeque.push(new f(file));
        } else {
            this.f2815a = 2;
        }
    }

    public final void a() {
        File file;
        File a3;
        while (true) {
            ArrayDeque arrayDeque = this.f5384c;
            f fVar = (f) arrayDeque.peek();
            if (fVar != null) {
                a3 = fVar.a();
                if (a3 != null) {
                    if (a3.equals(fVar.f5386a) || !a3.isDirectory()) {
                        break;
                    }
                    int size = arrayDeque.size();
                    this.f5385d.getClass();
                    if (size >= Integer.MAX_VALUE) {
                        break;
                    }
                    arrayDeque.push(b(a3));
                } else {
                    arrayDeque.pop();
                }
            } else {
                file = null;
                break;
            }
        }
        file = a3;
        if (file != null) {
            this.f2816b = file;
            this.f2815a = 1;
            return;
        }
        this.f2815a = 2;
    }

    public final a b(File file) {
        int ordinal = ((h) this.f5385d.f5389c).ordinal();
        if (ordinal == 0) {
            return new d(this, file);
        }
        if (ordinal == 1) {
            return new b(this, file);
        }
        throw new RuntimeException();
    }
}
