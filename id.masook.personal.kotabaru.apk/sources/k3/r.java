package K3;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.widget.TextView;
import androidx.appcompat.widget.AppCompatTextView;

public final class r extends AnimatorListenerAdapter {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ int f3480a;

    /* renamed from: b  reason: collision with root package name */
    public final /* synthetic */ TextView f3481b;

    /* renamed from: c  reason: collision with root package name */
    public final /* synthetic */ int f3482c;

    /* renamed from: d  reason: collision with root package name */
    public final /* synthetic */ TextView f3483d;

    /* renamed from: e  reason: collision with root package name */
    public final /* synthetic */ t f3484e;

    public r(t tVar, int i6, TextView textView, int i9, TextView textView2) {
        this.f3484e = tVar;
        this.f3480a = i6;
        this.f3481b = textView;
        this.f3482c = i9;
        this.f3483d = textView2;
    }

    public final void onAnimationEnd(Animator animator) {
        AppCompatTextView appCompatTextView;
        int i6 = this.f3480a;
        t tVar = this.f3484e;
        tVar.f3500n = i6;
        tVar.f3498l = null;
        TextView textView = this.f3481b;
        if (textView != null) {
            textView.setVisibility(4);
            if (this.f3482c == 1 && (appCompatTextView = tVar.f3504r) != null) {
                appCompatTextView.setText((CharSequence) null);
            }
        }
        TextView textView2 = this.f3483d;
        if (textView2 != null) {
            textView2.setTranslationY(0.0f);
            textView2.setAlpha(1.0f);
        }
    }

    public final void onAnimationStart(Animator animator) {
        TextView textView = this.f3483d;
        if (textView != null) {
            textView.setVisibility(0);
            textView.setAlpha(0.0f);
        }
    }
}
