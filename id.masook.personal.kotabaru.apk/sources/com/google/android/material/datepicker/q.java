package com.google.android.material.datepicker;

import B6.a;
import F3.g;
import K5.e;
import M.b;
import V.C0192b;
import android.app.Dialog;
import android.content.Context;
import android.content.DialogInterface;
import android.content.res.ColorStateList;
import android.content.res.Resources;
import android.content.res.TypedArray;
import android.graphics.Rect;
import android.graphics.drawable.InsetDrawable;
import android.graphics.drawable.StateListDrawable;
import android.os.Build;
import android.os.Bundle;
import android.os.Parcelable;
import android.text.TextUtils;
import android.util.AttributeSet;
import android.util.DisplayMetrics;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.Window;
import android.widget.Button;
import android.widget.LinearLayout;
import android.widget.TextView;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsControllerCompat;
import androidx.datastore.preferences.protobuf.i0;
import com.bumptech.glide.c;
import com.bumptech.glide.d;
import com.google.android.material.internal.CheckableImageButton;
import g3.C0975a;
import id.masook.personal.kotabaru.R;
import java.util.Calendar;
import java.util.Iterator;
import java.util.LinkedHashSet;
import s0.C1705m;
import t3.C1740a;
import w.C1807a;

public final class q<S> extends C1705m {

    /* renamed from: A0  reason: collision with root package name */
    public final LinkedHashSet f13993A0 = new LinkedHashSet();

    /* renamed from: B0  reason: collision with root package name */
    public final LinkedHashSet f13994B0 = new LinkedHashSet();

    /* renamed from: C0  reason: collision with root package name */
    public final LinkedHashSet f13995C0 = new LinkedHashSet();

    /* renamed from: D0  reason: collision with root package name */
    public final LinkedHashSet f13996D0 = new LinkedHashSet();

    /* renamed from: E0  reason: collision with root package name */
    public int f13997E0;

    /* renamed from: F0  reason: collision with root package name */
    public z f13998F0;

    /* renamed from: G0  reason: collision with root package name */
    public x f13999G0;

    /* renamed from: H0  reason: collision with root package name */
    public C0647b f14000H0;

    /* renamed from: I0  reason: collision with root package name */
    public l f14001I0;

    /* renamed from: J0  reason: collision with root package name */
    public int f14002J0;

    /* renamed from: K0  reason: collision with root package name */
    public CharSequence f14003K0;

    /* renamed from: L0  reason: collision with root package name */
    public boolean f14004L0;

    /* renamed from: M0  reason: collision with root package name */
    public int f14005M0;

    /* renamed from: N0  reason: collision with root package name */
    public int f14006N0;

    /* renamed from: O0  reason: collision with root package name */
    public CharSequence f14007O0;

    /* renamed from: P0  reason: collision with root package name */
    public int f14008P0;

    /* renamed from: Q0  reason: collision with root package name */
    public CharSequence f14009Q0;

    /* renamed from: R0  reason: collision with root package name */
    public int f14010R0;

    /* renamed from: S0  reason: collision with root package name */
    public CharSequence f14011S0;

    /* renamed from: T0  reason: collision with root package name */
    public int f14012T0;

    /* renamed from: U0  reason: collision with root package name */
    public CharSequence f14013U0;

    /* renamed from: V0  reason: collision with root package name */
    public TextView f14014V0;

    /* renamed from: W0  reason: collision with root package name */
    public TextView f14015W0;

    /* renamed from: X0  reason: collision with root package name */
    public CheckableImageButton f14016X0;

    /* renamed from: Y0  reason: collision with root package name */
    public g f14017Y0;
    public Button Z0;

    /* renamed from: a1  reason: collision with root package name */
    public boolean f14018a1;

    /* renamed from: b1  reason: collision with root package name */
    public CharSequence f14019b1;

    /* renamed from: c1  reason: collision with root package name */
    public CharSequence f14020c1;

    public static int i0(Context context) {
        Resources resources = context.getResources();
        int dimensionPixelOffset = resources.getDimensionPixelOffset(R.dimen.mtrl_calendar_content_padding);
        Calendar f9 = C.f();
        f9.set(5, 1);
        Calendar d9 = C.d(f9);
        d9.get(2);
        d9.get(1);
        int maximum = d9.getMaximum(7);
        d9.getActualMaximum(5);
        d9.getTimeInMillis();
        int dimensionPixelSize = resources.getDimensionPixelSize(R.dimen.mtrl_calendar_day_width) * maximum;
        return ((maximum - 1) * resources.getDimensionPixelOffset(R.dimen.mtrl_calendar_month_horizontal_padding)) + dimensionPixelSize + (dimensionPixelOffset * 2);
    }

    public static boolean k0(Context context, int i6) {
        TypedArray obtainStyledAttributes = context.obtainStyledAttributes(c.o(context, l.class.getCanonicalName(), R.attr.materialCalendarStyle).data, new int[]{i6});
        boolean z9 = obtainStyledAttributes.getBoolean(0, false);
        obtainStyledAttributes.recycle();
        return z9;
    }

    public final void B(Bundle bundle) {
        super.B(bundle);
        if (bundle == null) {
            bundle = this.f23095g;
        }
        this.f13997E0 = bundle.getInt("OVERRIDE_THEME_RES_ID");
        this.f13998F0 = (z) bundle.getParcelable("DATE_SELECTOR_KEY");
        this.f14000H0 = (C0647b) bundle.getParcelable("CALENDAR_CONSTRAINTS_KEY");
        if (bundle.getParcelable("DAY_VIEW_DECORATOR_KEY") == null) {
            this.f14002J0 = bundle.getInt("TITLE_TEXT_RES_ID_KEY");
            this.f14003K0 = bundle.getCharSequence("TITLE_TEXT_KEY");
            this.f14005M0 = bundle.getInt("INPUT_MODE_KEY");
            this.f14006N0 = bundle.getInt("POSITIVE_BUTTON_TEXT_RES_ID_KEY");
            this.f14007O0 = bundle.getCharSequence("POSITIVE_BUTTON_TEXT_KEY");
            this.f14008P0 = bundle.getInt("POSITIVE_BUTTON_CONTENT_DESCRIPTION_RES_ID_KEY");
            this.f14009Q0 = bundle.getCharSequence("POSITIVE_BUTTON_CONTENT_DESCRIPTION_KEY");
            this.f14010R0 = bundle.getInt("NEGATIVE_BUTTON_TEXT_RES_ID_KEY");
            this.f14011S0 = bundle.getCharSequence("NEGATIVE_BUTTON_TEXT_KEY");
            this.f14012T0 = bundle.getInt("NEGATIVE_BUTTON_CONTENT_DESCRIPTION_RES_ID_KEY");
            this.f14013U0 = bundle.getCharSequence("NEGATIVE_BUTTON_CONTENT_DESCRIPTION_KEY");
            CharSequence charSequence = this.f14003K0;
            if (charSequence == null) {
                charSequence = R().getResources().getText(this.f14002J0);
            }
            this.f14019b1 = charSequence;
            if (charSequence != null) {
                CharSequence[] split = TextUtils.split(String.valueOf(charSequence), "\n");
                if (split.length > 1) {
                    charSequence = split[0];
                }
            } else {
                charSequence = null;
            }
            this.f14020c1 = charSequence;
            return;
        }
        throw new ClassCastException();
    }

    public final View C(LayoutInflater layoutInflater, ViewGroup viewGroup) {
        int i6;
        boolean z9;
        if (this.f14004L0) {
            i6 = R.layout.mtrl_picker_fullscreen;
        } else {
            i6 = R.layout.mtrl_picker_dialog;
        }
        View inflate = layoutInflater.inflate(i6, viewGroup);
        Context context = inflate.getContext();
        if (this.f14004L0) {
            inflate.findViewById(R.id.mtrl_calendar_frame).setLayoutParams(new LinearLayout.LayoutParams(i0(context), -2));
        } else {
            inflate.findViewById(R.id.mtrl_calendar_main_pane).setLayoutParams(new LinearLayout.LayoutParams(i0(context), -1));
        }
        TextView textView = (TextView) inflate.findViewById(R.id.mtrl_picker_header_selection_text);
        this.f14015W0 = textView;
        ViewCompat.d0(textView, 1);
        this.f14016X0 = (CheckableImageButton) inflate.findViewById(R.id.mtrl_picker_header_toggle);
        this.f14014V0 = (TextView) inflate.findViewById(R.id.mtrl_picker_title_text);
        this.f14016X0.setTag("TOGGLE_BUTTON_TAG");
        CheckableImageButton checkableImageButton = this.f14016X0;
        StateListDrawable stateListDrawable = new StateListDrawable();
        stateListDrawable.addState(new int[]{16842912}, C1807a.n(context, R.drawable.material_ic_calendar_black_24dp));
        stateListDrawable.addState(new int[0], C1807a.n(context, R.drawable.material_ic_edit_black_24dp));
        checkableImageButton.setImageDrawable(stateListDrawable);
        CheckableImageButton checkableImageButton2 = this.f14016X0;
        if (this.f14005M0 != 0) {
            z9 = true;
        } else {
            z9 = false;
        }
        checkableImageButton2.setChecked(z9);
        ViewCompat.b0(this.f14016X0, (C0192b) null);
        n0(this.f14016X0);
        this.f14016X0.setOnClickListener(new a(this, 17));
        this.Z0 = (Button) inflate.findViewById(R.id.confirm_button);
        if (g0().d()) {
            this.Z0.setEnabled(true);
        } else {
            this.Z0.setEnabled(false);
        }
        this.Z0.setTag("CONFIRM_BUTTON_TAG");
        CharSequence charSequence = this.f14007O0;
        if (charSequence != null) {
            this.Z0.setText(charSequence);
        } else {
            int i9 = this.f14006N0;
            if (i9 != 0) {
                this.Z0.setText(i9);
            }
        }
        CharSequence charSequence2 = this.f14009Q0;
        if (charSequence2 != null) {
            this.Z0.setContentDescription(charSequence2);
        } else if (this.f14008P0 != 0) {
            this.Z0.setContentDescription(n().getResources().getText(this.f14008P0));
        }
        this.Z0.setOnClickListener(new m(this, 0));
        Button button = (Button) inflate.findViewById(R.id.cancel_button);
        button.setTag("CANCEL_BUTTON_TAG");
        CharSequence charSequence3 = this.f14011S0;
        if (charSequence3 != null) {
            button.setText(charSequence3);
        } else {
            int i10 = this.f14010R0;
            if (i10 != 0) {
                button.setText(i10);
            }
        }
        CharSequence charSequence4 = this.f14013U0;
        if (charSequence4 != null) {
            button.setContentDescription(charSequence4);
        } else if (this.f14012T0 != 0) {
            button.setContentDescription(n().getResources().getText(this.f14012T0));
        }
        button.setOnClickListener(new m(this, 1));
        return inflate;
    }

    /* JADX WARNING: type inference failed for: r0v2, types: [java.lang.Object, com.google.android.material.datepicker.a] */
    public final void J(Bundle bundle) {
        s sVar;
        super.J(bundle);
        bundle.putInt("OVERRIDE_THEME_RES_ID", this.f13997E0);
        bundle.putParcelable("DATE_SELECTOR_KEY", this.f13998F0);
        C0647b bVar = this.f14000H0;
        ? obj = new Object();
        obj.f13931a = C0646a.f13929f;
        obj.f13932b = C0646a.f13930g;
        obj.f13935e = new C0650e(Long.MIN_VALUE);
        obj.f13931a = bVar.f13936a.f14029f;
        obj.f13932b = bVar.f13937b.f14029f;
        obj.f13933c = Long.valueOf(bVar.f13939d.f14029f);
        obj.f13934d = bVar.f13940e;
        obj.f13935e = bVar.f13938c;
        l lVar = this.f14001I0;
        if (lVar == null) {
            sVar = null;
        } else {
            sVar = lVar.f13973Z;
        }
        if (sVar != null) {
            obj.f13933c = Long.valueOf(sVar.f14029f);
        }
        bundle.putParcelable("CALENDAR_CONSTRAINTS_KEY", obj.a());
        bundle.putParcelable("DAY_VIEW_DECORATOR_KEY", (Parcelable) null);
        bundle.putInt("TITLE_TEXT_RES_ID_KEY", this.f14002J0);
        bundle.putCharSequence("TITLE_TEXT_KEY", this.f14003K0);
        bundle.putInt("INPUT_MODE_KEY", this.f14005M0);
        bundle.putInt("POSITIVE_BUTTON_TEXT_RES_ID_KEY", this.f14006N0);
        bundle.putCharSequence("POSITIVE_BUTTON_TEXT_KEY", this.f14007O0);
        bundle.putInt("POSITIVE_BUTTON_CONTENT_DESCRIPTION_RES_ID_KEY", this.f14008P0);
        bundle.putCharSequence("POSITIVE_BUTTON_CONTENT_DESCRIPTION_KEY", this.f14009Q0);
        bundle.putInt("NEGATIVE_BUTTON_TEXT_RES_ID_KEY", this.f14010R0);
        bundle.putCharSequence("NEGATIVE_BUTTON_TEXT_KEY", this.f14011S0);
        bundle.putInt("NEGATIVE_BUTTON_CONTENT_DESCRIPTION_RES_ID_KEY", this.f14012T0);
        bundle.putCharSequence("NEGATIVE_BUTTON_CONTENT_DESCRIPTION_KEY", this.f14013U0);
    }

    public final void K() {
        Integer num;
        boolean z9;
        int i6;
        int i9;
        boolean z10;
        super.K();
        Dialog dialog = this.v0;
        if (dialog != null) {
            Window window = dialog.getWindow();
            if (this.f14004L0) {
                window.setLayout(-1, -1);
                window.setBackgroundDrawable(this.f14017Y0);
                if (!this.f14018a1) {
                    View findViewById = S().findViewById(R.id.fullscreen_header);
                    ColorStateList j = i0.j(findViewById.getBackground());
                    if (j != null) {
                        num = Integer.valueOf(j.getDefaultColor());
                    } else {
                        num = null;
                    }
                    int i10 = Build.VERSION.SDK_INT;
                    boolean z11 = false;
                    if (num == null || num.intValue() == 0) {
                        z9 = true;
                    } else {
                        z9 = false;
                    }
                    int n5 = e.n(window.getContext(), 16842801, -16777216);
                    if (z9) {
                        num = Integer.valueOf(n5);
                    }
                    e.w(window, false);
                    Context context = window.getContext();
                    if (i10 < 23) {
                        i6 = b.d(e.n(context, 16843857, -16777216), 128);
                    } else {
                        i6 = 0;
                    }
                    Context context2 = window.getContext();
                    if (i10 < 27) {
                        i9 = b.d(e.n(context2, 16843858, -16777216), 128);
                    } else {
                        i9 = 0;
                    }
                    window.setStatusBarColor(i6);
                    window.setNavigationBarColor(i9);
                    boolean r7 = e.r(num.intValue());
                    if (e.r(i6) || (i6 == 0 && r7)) {
                        z10 = true;
                    } else {
                        z10 = false;
                    }
                    new WindowInsetsControllerCompat(window, window.getDecorView()).c(z10);
                    boolean r9 = e.r(n5);
                    if (e.r(i9) || (i9 == 0 && r9)) {
                        z11 = true;
                    }
                    new WindowInsetsControllerCompat(window, window.getDecorView()).b(z11);
                    ViewCompat.m0(findViewById, new n(findViewById, findViewById.getLayoutParams().height, findViewById.getPaddingTop()));
                    this.f14018a1 = true;
                }
            } else {
                window.setLayout(-2, -2);
                int dimensionPixelOffset = q().getDimensionPixelOffset(R.dimen.mtrl_calendar_dialog_background_inset);
                Rect rect = new Rect(dimensionPixelOffset, dimensionPixelOffset, dimensionPixelOffset, dimensionPixelOffset);
                window.setBackgroundDrawable(new InsetDrawable(this.f14017Y0, dimensionPixelOffset, dimensionPixelOffset, dimensionPixelOffset, dimensionPixelOffset));
                View decorView = window.getDecorView();
                Dialog dialog2 = this.v0;
                if (dialog2 != null) {
                    decorView.setOnTouchListener(new C1740a(dialog2, rect));
                } else {
                    throw new IllegalStateException("DialogFragment " + this + " does not have a Dialog.");
                }
            }
            l0();
            return;
        }
        throw new IllegalStateException("DialogFragment " + this + " does not have a Dialog.");
    }

    public final void L() {
        this.f13999G0.f14046V.clear();
        super.L();
    }

    public final Dialog b0() {
        Dialog dialog = new Dialog(R(), j0(R()));
        Context context = dialog.getContext();
        this.f14004L0 = k0(context, 16843277);
        this.f14017Y0 = new g(context, (AttributeSet) null, R.attr.materialCalendarStyle, 2131887165);
        TypedArray obtainStyledAttributes = context.obtainStyledAttributes((AttributeSet) null, C0975a.f16336s, R.attr.materialCalendarStyle, 2131887165);
        int color = obtainStyledAttributes.getColor(1, 0);
        obtainStyledAttributes.recycle();
        this.f14017Y0.j(context);
        this.f14017Y0.l(ColorStateList.valueOf(color));
        this.f14017Y0.k(ViewCompat.n(dialog.getWindow().getDecorView()));
        return dialog;
    }

    public final z g0() {
        if (this.f13998F0 == null) {
            this.f13998F0 = (z) this.f23095g.getParcelable("DATE_SELECTOR_KEY");
        }
        return this.f13998F0;
    }

    public final String h0() {
        z g0 = g0();
        Context n5 = n();
        g0.getClass();
        Resources resources = n5.getResources();
        Long l5 = g0.f14060b;
        if (l5 == null && g0.f14061c == null) {
            return resources.getString(R.string.mtrl_picker_range_header_unselected);
        }
        Long l7 = g0.f14061c;
        if (l7 == null) {
            return resources.getString(R.string.mtrl_picker_range_header_only_start_selected, new Object[]{d.m(l5.longValue())});
        } else if (l5 == null) {
            return resources.getString(R.string.mtrl_picker_range_header_only_end_selected, new Object[]{d.m(l7.longValue())});
        } else {
            U.b l8 = d.l(l5, l7);
            return resources.getString(R.string.mtrl_picker_range_header_selected, new Object[]{l8.f5512a, l8.f5513b});
        }
    }

    public final int j0(Context context) {
        int i6;
        int i9 = this.f13997E0;
        if (i9 != 0) {
            return i9;
        }
        g0().getClass();
        Resources resources = context.getResources();
        DisplayMetrics displayMetrics = resources.getDisplayMetrics();
        if (Math.min(displayMetrics.widthPixels, displayMetrics.heightPixels) > resources.getDimensionPixelSize(R.dimen.mtrl_calendar_maximum_default_fullscreen_minor_axis)) {
            i6 = R.attr.materialCalendarTheme;
        } else {
            i6 = R.attr.materialCalendarFullscreenTheme;
        }
        return c.o(context, q.class.getCanonicalName(), i6).data;
    }

    /* JADX WARNING: type inference failed for: r6v3, types: [com.google.android.material.datepicker.r, s0.q] */
    /* JADX WARNING: Multi-variable type inference failed */
    /* JADX WARNING: Unknown variable types count: 1 */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final void l0() {
        /*
            r9 = this;
            android.content.Context r0 = r9.R()
            int r0 = r9.j0(r0)
            com.google.android.material.datepicker.z r1 = r9.g0()
            com.google.android.material.datepicker.b r2 = r9.f14000H0
            com.google.android.material.datepicker.l r3 = new com.google.android.material.datepicker.l
            r3.<init>()
            android.os.Bundle r4 = new android.os.Bundle
            r4.<init>()
            java.lang.String r5 = "THEME_RES_ID_KEY"
            r4.putInt(r5, r0)
            java.lang.String r6 = "GRID_SELECTOR_KEY"
            r4.putParcelable(r6, r1)
            java.lang.String r1 = "CALENDAR_CONSTRAINTS_KEY"
            r4.putParcelable(r1, r2)
            java.lang.String r6 = "DAY_VIEW_DECORATOR_KEY"
            r7 = 0
            r4.putParcelable(r6, r7)
            com.google.android.material.datepicker.s r2 = r2.f13939d
            java.lang.String r6 = "CURRENT_MONTH_KEY"
            r4.putParcelable(r6, r2)
            r3.V(r4)
            r9.f14001I0 = r3
            int r2 = r9.f14005M0
            r4 = 1
            if (r2 != r4) goto L_0x005d
            com.google.android.material.datepicker.z r2 = r9.g0()
            com.google.android.material.datepicker.b r3 = r9.f14000H0
            com.google.android.material.datepicker.r r6 = new com.google.android.material.datepicker.r
            r6.<init>()
            android.os.Bundle r8 = new android.os.Bundle
            r8.<init>()
            r8.putInt(r5, r0)
            java.lang.String r0 = "DATE_SELECTOR_KEY"
            r8.putParcelable(r0, r2)
            r8.putParcelable(r1, r3)
            r6.V(r8)
            r3 = r6
        L_0x005d:
            r9.f13999G0 = r3
            android.widget.TextView r0 = r9.f14014V0
            int r1 = r9.f14005M0
            r2 = 2
            if (r1 != r4) goto L_0x0075
            android.content.res.Resources r1 = r9.q()
            android.content.res.Configuration r1 = r1.getConfiguration()
            int r1 = r1.orientation
            if (r1 != r2) goto L_0x0075
            java.lang.CharSequence r1 = r9.f14020c1
            goto L_0x0077
        L_0x0075:
            java.lang.CharSequence r1 = r9.f14019b1
        L_0x0077:
            r0.setText(r1)
            java.lang.String r0 = r9.h0()
            r9.m0(r0)
            s0.E r0 = r9.m()
            r0.getClass()
            s0.a r1 = new s0.a
            r1.<init>(r0)
            com.google.android.material.datepicker.x r0 = r9.f13999G0
            r3 = 2131231607(0x7f080377, float:1.80793E38)
            r1.e(r3, r0, r7, r2)
            boolean r0 = r1.f22995g
            if (r0 != 0) goto L_0x00ab
            s0.E r0 = r1.f23003p
            r2 = 0
            r0.z(r1, r2)
            com.google.android.material.datepicker.x r0 = r9.f13999G0
            com.google.android.material.datepicker.o r1 = new com.google.android.material.datepicker.o
            r2 = 0
            r1.<init>(r2, r9)
            r0.Z(r1)
            return
        L_0x00ab:
            java.lang.IllegalStateException r0 = new java.lang.IllegalStateException
            java.lang.String r1 = "This transaction is already being added to the back stack"
            r0.<init>(r1)
            throw r0
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.android.material.datepicker.q.l0():void");
    }

    public final void m0(String str) {
        String str2;
        String str3;
        TextView textView = this.f14015W0;
        z g0 = g0();
        Context R4 = R();
        g0.getClass();
        Resources resources = R4.getResources();
        U.b l5 = d.l(g0.f14060b, g0.f14061c);
        Object obj = l5.f5512a;
        if (obj == null) {
            str2 = resources.getString(R.string.mtrl_picker_announce_current_selection_none);
        } else {
            str2 = (String) obj;
        }
        Object obj2 = l5.f5513b;
        if (obj2 == null) {
            str3 = resources.getString(R.string.mtrl_picker_announce_current_selection_none);
        } else {
            str3 = (String) obj2;
        }
        textView.setContentDescription(resources.getString(R.string.mtrl_picker_announce_current_range_selection, new Object[]{str2, str3}));
        this.f14015W0.setText(str);
    }

    public final void n0(CheckableImageButton checkableImageButton) {
        String str;
        if (this.f14005M0 == 1) {
            str = checkableImageButton.getContext().getString(R.string.mtrl_picker_toggle_to_calendar_input_mode);
        } else {
            str = checkableImageButton.getContext().getString(R.string.mtrl_picker_toggle_to_text_input_mode);
        }
        this.f14016X0.setContentDescription(str);
    }

    public final void onCancel(DialogInterface dialogInterface) {
        Iterator it = this.f13995C0.iterator();
        while (it.hasNext()) {
            ((DialogInterface.OnCancelListener) it.next()).onCancel(dialogInterface);
        }
    }

    public final void onDismiss(DialogInterface dialogInterface) {
        Iterator it = this.f13996D0.iterator();
        while (it.hasNext()) {
            ((DialogInterface.OnDismissListener) it.next()).onDismiss(dialogInterface);
        }
        ViewGroup viewGroup = (ViewGroup) this.f23076G;
        if (viewGroup != null) {
            viewGroup.removeAllViews();
        }
        super.onDismiss(dialogInterface);
    }
}
