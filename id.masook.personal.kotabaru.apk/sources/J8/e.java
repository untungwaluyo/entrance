package J8;

import I8.C0105e;
import java.io.IOException;
import java.net.Socket;
import java.net.SocketTimeoutException;
import java.util.logging.Level;
import java.util.logging.Logger;

public final class e extends C0105e {

    /* renamed from: m  reason: collision with root package name */
    public final Socket f3234m;

    public e(Socket socket) {
        this.f3234m = socket;
    }

    public final void j() {
        Socket socket = this.f3234m;
        try {
            socket.close();
        } catch (Exception e9) {
            Logger logger = i.f3265a;
            Level level = Level.WARNING;
            logger.log(level, "Failed to close timed out socket " + socket, e9);
        } catch (AssertionError e10) {
            if (i.a(e10)) {
                Logger logger2 = i.f3265a;
                Level level2 = Level.WARNING;
                logger2.log(level2, "Failed to close timed out socket " + socket, e10);
                return;
            }
            throw e10;
        }
    }

    public final IOException k(IOException iOException) {
        SocketTimeoutException socketTimeoutException = new SocketTimeoutException("timeout");
        if (iOException != null) {
            socketTimeoutException.initCause(iOException);
        }
        return socketTimeoutException;
    }
}
