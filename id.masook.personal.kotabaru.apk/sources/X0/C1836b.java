package x0;

import b3.C;
import java.util.LinkedHashMap;
import java.util.LinkedHashSet;

/* renamed from: x0.b  reason: case insensitive filesystem */
public final class C1836b {

    /* renamed from: a  reason: collision with root package name */
    public final C f23955a = new C(29);

    /* renamed from: b  reason: collision with root package name */
    public final LinkedHashMap f23956b = new LinkedHashMap();

    /* renamed from: c  reason: collision with root package name */
    public final LinkedHashSet f23957c = new LinkedHashSet();

    /* renamed from: d  reason: collision with root package name */
    public volatile boolean f23958d;

    public static void a(AutoCloseable autoCloseable) {
        if (autoCloseable != null) {
            try {
                autoCloseable.close();
            } catch (Exception e9) {
                throw new RuntimeException(e9);
            }
        }
    }
}
