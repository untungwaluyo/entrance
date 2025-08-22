package A8;

import android.os.LocaleList;
import android.view.PointerIcon;
import java.util.Comparator;
import java.util.Optional;
import java.util.PriorityQueue;
import java.util.concurrent.CompletableFuture;

public abstract /* synthetic */ class c {
    public static /* bridge */ /* synthetic */ Class D() {
        return Optional.class;
    }

    public static /* bridge */ /* synthetic */ LocaleList f(Object obj) {
        return (LocaleList) obj;
    }

    public static /* bridge */ /* synthetic */ PointerIcon i(Object obj) {
        return (PointerIcon) obj;
    }

    public static /* bridge */ /* synthetic */ Class k() {
        return CompletableFuture.class;
    }

    public static /* synthetic */ PriorityQueue p(Comparator comparator) {
        return new PriorityQueue(comparator);
    }
}
