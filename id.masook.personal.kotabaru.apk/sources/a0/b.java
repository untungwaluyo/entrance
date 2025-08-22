package A0;

import java.io.File;
import java.io.FileFilter;

public final class b implements FileFilter {
    public final boolean accept(File file) {
        return !file.getName().equals("MultiDex.lock");
    }
}
