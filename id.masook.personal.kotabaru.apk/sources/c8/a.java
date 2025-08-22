package C8;

import V3.b;
import java.io.IOException;
import java.net.Proxy;
import java.net.ProxySelector;
import java.net.SocketAddress;
import java.net.URI;
import java.util.List;

public final class a extends ProxySelector {

    /* renamed from: a  reason: collision with root package name */
    public static final a f593a = new ProxySelector();

    public final List select(URI uri) {
        if (uri != null) {
            return b.F(Proxy.NO_PROXY);
        }
        throw new IllegalArgumentException("uri must not be null");
    }

    public final void connectFailed(URI uri, SocketAddress socketAddress, IOException iOException) {
    }
}
