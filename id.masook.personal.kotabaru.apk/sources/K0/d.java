package K0;

import H7.r;
import V7.a;
import android.database.SQLException;
import com.google.android.gms.internal.measurement.A1;

public final /* synthetic */ class d implements a {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ h f3279a;

    /* renamed from: b  reason: collision with root package name */
    public final /* synthetic */ boolean f3280b;

    public /* synthetic */ d(h hVar, boolean z9) {
        this.f3279a = hVar;
        this.f3280b = z9;
    }

    public final Object invoke() {
        String str;
        h hVar = this.f3279a;
        hVar.getClass();
        if (this.f3280b) {
            str = "reader";
        } else {
            str = "writer";
        }
        StringBuilder sb = new StringBuilder();
        sb.append("Timed out attempting to acquire a " + str + " connection.");
        sb.append("\n\nWriter pool:\n");
        hVar.f3297b.d(sb);
        sb.append("Reader pool:");
        sb.append(10);
        hVar.f3296a.d(sb);
        try {
            A1.H(5, sb.toString());
            throw null;
        } catch (SQLException e9) {
            e9.printStackTrace();
            return r.f2055a;
        }
    }
}
