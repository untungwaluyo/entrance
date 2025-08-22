package h4;

import java.io.File;
import java.io.FilenameFilter;

public final /* synthetic */ class h implements FilenameFilter {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ int f16947a;

    public /* synthetic */ h(int i6) {
        this.f16947a = i6;
    }

    public final boolean accept(File file, String str) {
        switch (this.f16947a) {
            case 0:
                return str.startsWith("aqs.");
            case 1:
                return str.startsWith(".ae");
            case 2:
                return str.endsWith(".envelope");
            case 3:
                return str.startsWith("event");
            default:
                if (!str.startsWith("event") || str.endsWith("_")) {
                    return false;
                }
                return true;
        }
    }
}
