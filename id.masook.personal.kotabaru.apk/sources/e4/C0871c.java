package e4;

import U.b;
import V2.n;
import android.content.Context;
import android.util.Log;
import h4.g;
import java.io.IOException;
import java.io.InputStream;

/* renamed from: e4.c  reason: case insensitive filesystem */
public final class C0871c {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ int f15872a = 1;

    /* renamed from: b  reason: collision with root package name */
    public String f15873b;

    /* renamed from: c  reason: collision with root package name */
    public String f15874c;

    public /* synthetic */ C0871c() {
    }

    public boolean equals(Object obj) {
        switch (this.f15872a) {
            case 1:
                if (!(obj instanceof b)) {
                    return false;
                }
                b bVar = (b) obj;
                Object obj2 = bVar.f5512a;
                String str = this.f15873b;
                if (obj2 != str && (obj2 == null || !obj2.equals(str))) {
                    return false;
                }
                String str2 = this.f15874c;
                Object obj3 = bVar.f5513b;
                if (obj3 == str2 || (obj3 != null && obj3.equals(str2))) {
                    return true;
                }
                return false;
            default:
                return super.equals(obj);
        }
    }

    public int hashCode() {
        int i6;
        switch (this.f15872a) {
            case 1:
                String str = this.f15873b;
                int i9 = 0;
                if (str == null) {
                    i6 = 0;
                } else {
                    i6 = str.hashCode();
                }
                String str2 = this.f15874c;
                if (str2 != null) {
                    i9 = str2.hashCode();
                }
                return i6 ^ i9;
            default:
                return super.hashCode();
        }
    }

    public String toString() {
        switch (this.f15872a) {
            case 1:
                return "Pair{" + this.f15873b + " " + this.f15874c + "}";
            default:
                return super.toString();
        }
    }

    public C0871c(n nVar) {
        int d9 = g.d((Context) nVar.f5930b, "com.google.firebase.crashlytics.unity_version", "string");
        Context context = (Context) nVar.f5930b;
        if (d9 != 0) {
            this.f15873b = "Unity";
            this.f15874c = context.getResources().getString(d9);
            Log.isLoggable("FirebaseCrashlytics", 2);
            return;
        }
        if (context.getAssets() != null) {
            try {
                InputStream open = context.getAssets().open("flutter_assets/NOTICES.Z");
                if (open != null) {
                    open.close();
                }
                this.f15873b = "Flutter";
                this.f15874c = null;
                Log.isLoggable("FirebaseCrashlytics", 2);
                return;
            } catch (IOException unused) {
            }
        }
        this.f15873b = null;
        this.f15874c = null;
    }
}
