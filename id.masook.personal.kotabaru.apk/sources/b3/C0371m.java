package b3;

import I2.D;
import android.database.Cursor;
import android.database.sqlite.SQLiteException;
import com.google.android.gms.internal.measurement.C0524b1;
import com.google.android.gms.internal.measurement.C0529c1;
import java.io.IOException;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import java.util.Objects;

/* renamed from: b3.m  reason: case insensitive filesystem */
public final class C0371m {

    /* renamed from: a  reason: collision with root package name */
    public final String f8647a;

    /* renamed from: b  reason: collision with root package name */
    public long f8648b;

    /* renamed from: c  reason: collision with root package name */
    public final /* synthetic */ C0377o f8649c;

    public C0371m(C0377o oVar, String str) {
        Objects.requireNonNull(oVar);
        this.f8649c = oVar;
        D.d(str);
        this.f8647a = str;
        this.f8648b = -1;
    }

    public final List a() {
        List list;
        boolean z9;
        C0377o oVar = this.f8649c;
        ArrayList arrayList = new ArrayList();
        String valueOf = String.valueOf(this.f8648b);
        String str = this.f8647a;
        Cursor cursor = null;
        try {
            cursor = oVar.d0().query("raw_events", new String[]{"rowid", "name", "timestamp", "metadata_fingerprint", "data", "realtime"}, "app_id = ? and rowid > ?", new String[]{str, valueOf}, (String) null, (String) null, "rowid", "1000");
            if (cursor.moveToFirst()) {
                do {
                    long j = cursor.getLong(0);
                    long j5 = cursor.getLong(3);
                    if (cursor.getLong(5) == 1) {
                        z9 = true;
                    } else {
                        z9 = false;
                    }
                    byte[] blob = cursor.getBlob(4);
                    if (j > this.f8648b) {
                        this.f8648b = j;
                    }
                    try {
                        C0524b1 b1Var = (C0524b1) C0342c0.Z(C0529c1.z(), blob);
                        String string = cursor.getString(1);
                        if (string == null) {
                            string = "";
                        }
                        b1Var.b();
                        ((C0529c1) b1Var.f13543b).F(string);
                        long j9 = cursor.getLong(2);
                        b1Var.b();
                        ((C0529c1) b1Var.f13543b).G(j9);
                        arrayList.add(new C0368l(j, j5, z9, (C0529c1) b1Var.e()));
                    } catch (IOException e9) {
                        Y y8 = ((C0389s0) oVar.f2148b).f8737f;
                        C0389s0.l(y8);
                        y8.f8421g.c(Y.u(str), e9, "Data loss. Failed to merge raw event. appId");
                    }
                } while (cursor.moveToNext());
                list = arrayList;
            } else {
                list = Collections.emptyList();
            }
        } catch (SQLiteException e10) {
            Y y9 = ((C0389s0) oVar.f2148b).f8737f;
            C0389s0.l(y9);
            y9.f8421g.c(Y.u(str), e10, "Data loss. Error querying raw events batch. appId");
            list = arrayList;
        } catch (Throwable th) {
            if (cursor != null) {
                cursor.close();
            }
            throw th;
        }
        if (cursor != null) {
            cursor.close();
        }
        return list;
    }

    public C0371m(C0377o oVar, String str, long j) {
        Objects.requireNonNull(oVar);
        this.f8649c = oVar;
        D.d(str);
        this.f8647a = str;
        this.f8648b = oVar.J("select rowid from raw_events where app_id = ? and timestamp < ? order by rowid desc limit 1", new String[]{str, String.valueOf(j)}, -1);
    }
}
