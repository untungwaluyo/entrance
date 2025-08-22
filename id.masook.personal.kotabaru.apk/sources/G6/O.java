package g6;

import android.view.View;
import android.widget.RadioButton;
import android.widget.RadioGroup;
import androidx.appcompat.widget.AppCompatButton;
import androidx.appcompat.widget.AppCompatImageView;
import androidx.appcompat.widget.AppCompatTextView;
import androidx.appcompat.widget.LinearLayoutCompat;
import com.google.android.material.textfield.TextInputEditText;
import d0.C0828b;
import d0.g;

public abstract class O extends g {

    /* renamed from: D  reason: collision with root package name */
    public static final /* synthetic */ int f16450D = 0;

    /* renamed from: A  reason: collision with root package name */
    public final RadioButton f16451A;

    /* renamed from: B  reason: collision with root package name */
    public final RadioGroup f16452B;

    /* renamed from: C  reason: collision with root package name */
    public final AppCompatTextView f16453C;

    /* renamed from: t  reason: collision with root package name */
    public final AppCompatButton f16454t;

    /* renamed from: u  reason: collision with root package name */
    public final TextInputEditText f16455u;

    /* renamed from: v  reason: collision with root package name */
    public final TextInputEditText f16456v;

    /* renamed from: w  reason: collision with root package name */
    public final AppCompatImageView f16457w;
    public final LinearLayoutCompat x;

    /* renamed from: y  reason: collision with root package name */
    public final RadioButton f16458y;

    /* renamed from: z  reason: collision with root package name */
    public final RadioButton f16459z;

    public O(C0828b bVar, View view, AppCompatButton appCompatButton, TextInputEditText textInputEditText, TextInputEditText textInputEditText2, AppCompatImageView appCompatImageView, LinearLayoutCompat linearLayoutCompat, RadioButton radioButton, RadioButton radioButton2, RadioButton radioButton3, RadioGroup radioGroup, AppCompatTextView appCompatTextView) {
        super(bVar, view, 0);
        this.f16454t = appCompatButton;
        this.f16455u = textInputEditText;
        this.f16456v = textInputEditText2;
        this.f16457w = appCompatImageView;
        this.x = linearLayoutCompat;
        this.f16458y = radioButton;
        this.f16459z = radioButton2;
        this.f16451A = radioButton3;
        this.f16452B = radioGroup;
        this.f16453C = appCompatTextView;
    }
}
