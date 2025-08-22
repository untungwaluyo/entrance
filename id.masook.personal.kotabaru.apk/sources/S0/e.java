package S0;

import java.io.Closeable;

public interface e extends Closeable {
    String getDatabaseName();

    a i0();

    void setWriteAheadLoggingEnabled(boolean z9);
}
