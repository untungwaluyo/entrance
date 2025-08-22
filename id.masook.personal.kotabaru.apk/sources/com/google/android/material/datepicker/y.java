package com.google.android.material.datepicker;

import B5.d;
import android.text.Editable;
import android.text.TextUtils;
import com.google.android.material.textfield.TextInputLayout;
import id.masook.personal.kotabaru.R;
import java.text.ParseException;
import java.text.SimpleDateFormat;
import java.util.Calendar;
import java.util.Date;
import java.util.Locale;
import y3.C;

public final class y extends C {

    /* renamed from: a  reason: collision with root package name */
    public final TextInputLayout f14047a;

    /* renamed from: b  reason: collision with root package name */
    public final String f14048b;

    /* renamed from: c  reason: collision with root package name */
    public final SimpleDateFormat f14049c;

    /* renamed from: d  reason: collision with root package name */
    public final C0647b f14050d;

    /* renamed from: e  reason: collision with root package name */
    public final String f14051e;

    /* renamed from: f  reason: collision with root package name */
    public final d f14052f;

    /* renamed from: g  reason: collision with root package name */
    public C0649d f14053g;

    /* renamed from: h  reason: collision with root package name */
    public int f14054h = 0;

    /* renamed from: i  reason: collision with root package name */
    public final /* synthetic */ int f14055i;
    public final /* synthetic */ TextInputLayout j;

    /* renamed from: k  reason: collision with root package name */
    public final /* synthetic */ TextInputLayout f14056k;

    /* renamed from: l  reason: collision with root package name */
    public final /* synthetic */ o f14057l;

    /* renamed from: m  reason: collision with root package name */
    public final /* synthetic */ z f14058m;

    public y(z zVar, String str, SimpleDateFormat simpleDateFormat, TextInputLayout textInputLayout, C0647b bVar, TextInputLayout textInputLayout2, TextInputLayout textInputLayout3, o oVar, int i6) {
        this.f14055i = i6;
        this.f14058m = zVar;
        this.j = textInputLayout2;
        this.f14056k = textInputLayout3;
        this.f14057l = oVar;
        this.f14048b = str;
        this.f14049c = simpleDateFormat;
        this.f14047a = textInputLayout;
        this.f14050d = bVar;
        this.f14051e = textInputLayout.getContext().getString(R.string.mtrl_picker_out_of_range);
        this.f14052f = new d((Object) this, (Object) str, 13);
    }

    public final void a() {
        switch (this.f14055i) {
            case 0:
                z zVar = this.f14058m;
                zVar.f14062d = null;
                z.a(zVar, this.j, this.f14056k, this.f14057l);
                return;
            default:
                z zVar2 = this.f14058m;
                zVar2.f14063e = null;
                z.a(zVar2, this.j, this.f14056k, this.f14057l);
                return;
        }
    }

    public final void afterTextChanged(Editable editable) {
        if (!Locale.getDefault().getLanguage().equals(Locale.KOREAN.getLanguage()) && editable.length() != 0) {
            int length = editable.length();
            String str = this.f14048b;
            if (length < str.length() && editable.length() >= this.f14054h) {
                char charAt = str.charAt(editable.length());
                if (!Character.isLetterOrDigit(charAt)) {
                    editable.append(charAt);
                }
            }
        }
    }

    public final void b(Long l5) {
        switch (this.f14055i) {
            case 0:
                z zVar = this.f14058m;
                zVar.f14062d = l5;
                z.a(zVar, this.j, this.f14056k, this.f14057l);
                return;
            default:
                z zVar2 = this.f14058m;
                zVar2.f14063e = l5;
                z.a(zVar2, this.j, this.f14056k, this.f14057l);
                return;
        }
    }

    public final void beforeTextChanged(CharSequence charSequence, int i6, int i9, int i10) {
        this.f14054h = charSequence.length();
    }

    public final void onTextChanged(CharSequence charSequence, int i6, int i9, int i10) {
        boolean z9;
        C0647b bVar = this.f14050d;
        TextInputLayout textInputLayout = this.f14047a;
        d dVar = this.f14052f;
        textInputLayout.removeCallbacks(dVar);
        textInputLayout.removeCallbacks(this.f14053g);
        textInputLayout.setError((CharSequence) null);
        b((Long) null);
        if (!TextUtils.isEmpty(charSequence) && charSequence.length() >= this.f14048b.length()) {
            try {
                Date parse = this.f14049c.parse(charSequence.toString());
                textInputLayout.setError((CharSequence) null);
                long time = parse.getTime();
                if (time >= bVar.f13938c.f13953a) {
                    z9 = true;
                } else {
                    z9 = false;
                }
                if (z9) {
                    Calendar d9 = C.d(bVar.f13936a.f14024a);
                    d9.set(5, 1);
                    if (d9.getTimeInMillis() <= time) {
                        s sVar = bVar.f13937b;
                        int i11 = sVar.f14028e;
                        Calendar d10 = C.d(sVar.f14024a);
                        d10.set(5, i11);
                        if (time <= d10.getTimeInMillis()) {
                            b(Long.valueOf(parse.getTime()));
                            return;
                        }
                    }
                }
                C0649d dVar2 = new C0649d(this, time);
                this.f14053g = dVar2;
                textInputLayout.post(dVar2);
            } catch (ParseException unused) {
                textInputLayout.post(dVar);
            }
        }
    }
}
