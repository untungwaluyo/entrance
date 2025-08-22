package dagger.android.support;

import V3.b;
import android.os.Bundle;
import androidx.appcompat.app.AppCompatActivity;
import com.bumptech.glide.f;
import w5.C1829b;
import w5.C1830c;

public abstract class DaggerAppCompatActivity extends AppCompatActivity implements C1830c {

    /* renamed from: A  reason: collision with root package name */
    public f f15806A;

    public final C1829b b() {
        return this.f15806A;
    }

    public void onCreate(Bundle bundle) {
        b.A(this);
        super.onCreate(bundle);
    }
}
