package H5;

import G3.f;
import H0.C0022u;
import H0.N;
import android.animation.Animator;
import android.animation.AnimatorSet;
import android.animation.ObjectAnimator;
import android.app.AlertDialog;
import android.os.Bundle;
import android.widget.TextView;
import dagger.android.support.DaggerAppCompatActivity;
import id.jagr.mod.hanggar.spotsDialog.ProgressLayout;
import id.masook.personal.kotabaru.R;

public final class b extends AlertDialog {

    /* renamed from: a  reason: collision with root package name */
    public int f1998a;

    /* renamed from: b  reason: collision with root package name */
    public a[] f1999b;

    /* renamed from: c  reason: collision with root package name */
    public C0022u f2000c;

    /* renamed from: d  reason: collision with root package name */
    public CharSequence f2001d;

    public b(DaggerAppCompatActivity daggerAppCompatActivity, String str) {
        super(daggerAppCompatActivity, R.style.SpotsDialogDefault);
        this.f2001d = str;
        setCancelable(false);
    }

    public final void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        setContentView(R.layout.dmax_spots_dialog);
        setCanceledOnTouchOutside(false);
        CharSequence charSequence = this.f2001d;
        if (charSequence != null && charSequence.length() > 0) {
            ((TextView) findViewById(R.id.dmax_spots_title)).setText(this.f2001d);
        }
        ProgressLayout progressLayout = (ProgressLayout) findViewById(R.id.dmax_spots_progress);
        int spotsCount = progressLayout.getSpotsCount();
        this.f1998a = spotsCount;
        this.f1999b = new a[spotsCount];
        int dimensionPixelSize = getContext().getResources().getDimensionPixelSize(R.dimen.spot_size);
        int dimensionPixelSize2 = getContext().getResources().getDimensionPixelSize(R.dimen.progress_width);
        for (int i6 = 0; i6 < this.f1999b.length; i6++) {
            a aVar = new a(getContext(), 0);
            aVar.setBackgroundResource(R.drawable.dmax_spots_spot);
            aVar.setX(((float) dimensionPixelSize2) * -1.0f);
            aVar.setVisibility(4);
            progressLayout.addView(aVar, dimensionPixelSize, dimensionPixelSize);
            this.f1999b[i6] = aVar;
        }
    }

    public final void onStart() {
        super.onStart();
        for (a visibility : this.f1999b) {
            visibility.setVisibility(0);
        }
        Animator[] animatorArr = new Animator[this.f1998a];
        int i6 = 0;
        while (true) {
            a[] aVarArr = this.f1999b;
            if (i6 < aVarArr.length) {
                a aVar = aVarArr[i6];
                ObjectAnimator ofFloat = ObjectAnimator.ofFloat(aVar, "xFactor", new float[]{0.0f, 1.0f});
                ofFloat.setDuration(1500);
                ofFloat.setInterpolator(new N(1));
                ofFloat.setStartDelay((long) (i6 * 150));
                ofFloat.addListener(new f((Object) aVar, 1));
                animatorArr[i6] = ofFloat;
                i6++;
            } else {
                C0022u uVar = new C0022u();
                uVar.f1792b = false;
                uVar.f1793c = animatorArr;
                this.f2000c = uVar;
                AnimatorSet animatorSet = new AnimatorSet();
                animatorSet.playTogether((Animator[]) uVar.f1793c);
                animatorSet.addListener(uVar);
                animatorSet.start();
                return;
            }
        }
    }

    public final void onStop() {
        super.onStop();
        this.f2000c.f1792b = true;
    }

    public final void setMessage(CharSequence charSequence) {
        CharSequence charSequence2;
        this.f2001d = charSequence;
        if (isShowing() && (charSequence2 = this.f2001d) != null && charSequence2.length() > 0) {
            ((TextView) findViewById(R.id.dmax_spots_title)).setText(this.f2001d);
        }
    }
}
