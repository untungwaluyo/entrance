package i;

import A3.k;
import E2.j;
import android.content.Context;
import android.content.DialogInterface;
import android.graphics.drawable.Drawable;
import android.os.Build;
import android.os.Bundle;
import android.text.TextUtils;
import android.util.TypedValue;
import android.view.ContextThemeWrapper;
import android.view.KeyEvent;
import android.view.View;
import android.view.ViewGroup;
import android.view.Window;
import android.widget.Button;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.ListAdapter;
import android.widget.TextView;
import androidx.appcompat.app.AlertController$RecycleListView;
import androidx.core.view.ViewCompat;
import androidx.core.widget.NestedScrollView;
import id.masook.personal.kotabaru.R;

/* renamed from: i.g  reason: case insensitive filesystem */
public final class C1080g extends C1099z implements DialogInterface {

    /* renamed from: f  reason: collision with root package name */
    public final C1079f f17317f = new C1079f(getContext(), this, getWindow());

    public C1080g(ContextThemeWrapper contextThemeWrapper, int i6) {
        super(contextThemeWrapper, g(contextThemeWrapper, i6));
    }

    public static int g(Context context, int i6) {
        if (((i6 >>> 24) & 255) >= 1) {
            return i6;
        }
        TypedValue typedValue = new TypedValue();
        context.getTheme().resolveAttribute(R.attr.alertDialogTheme, typedValue, true);
        return typedValue.resourceId;
    }

    public final void onCreate(Bundle bundle) {
        boolean z9;
        boolean z10;
        int i6;
        boolean z11;
        ListAdapter listAdapter;
        View view;
        int i9;
        int i10;
        View view2;
        View findViewById;
        super.onCreate(bundle);
        C1079f fVar = this.f17317f;
        fVar.f17296b.setContentView(fVar.f17310q);
        Window window = fVar.f17297c;
        View findViewById2 = window.findViewById(R.id.parentPanel);
        View findViewById3 = findViewById2.findViewById(R.id.topPanel);
        View findViewById4 = findViewById2.findViewById(R.id.contentPanel);
        View findViewById5 = findViewById2.findViewById(R.id.buttonPanel);
        ViewGroup viewGroup = (ViewGroup) findViewById2.findViewById(R.id.customPanel);
        window.setFlags(131072, 131072);
        viewGroup.setVisibility(8);
        View findViewById6 = viewGroup.findViewById(R.id.topPanel);
        View findViewById7 = viewGroup.findViewById(R.id.contentPanel);
        View findViewById8 = viewGroup.findViewById(R.id.buttonPanel);
        ViewGroup b9 = C1079f.b(findViewById6, findViewById3);
        ViewGroup b10 = C1079f.b(findViewById7, findViewById4);
        ViewGroup b11 = C1079f.b(findViewById8, findViewById5);
        NestedScrollView nestedScrollView = (NestedScrollView) window.findViewById(R.id.scrollView);
        fVar.f17303i = nestedScrollView;
        int i11 = 0;
        nestedScrollView.setFocusable(false);
        fVar.f17303i.setNestedScrollingEnabled(false);
        TextView textView = (TextView) b10.findViewById(16908299);
        fVar.f17306m = textView;
        if (textView != null) {
            textView.setVisibility(8);
            fVar.f17303i.removeView(fVar.f17306m);
            if (fVar.f17299e != null) {
                ViewGroup viewGroup2 = (ViewGroup) fVar.f17303i.getParent();
                int indexOfChild = viewGroup2.indexOfChild(fVar.f17303i);
                viewGroup2.removeViewAt(indexOfChild);
                viewGroup2.addView(fVar.f17299e, indexOfChild, new ViewGroup.LayoutParams(-1, -1));
            } else {
                b10.setVisibility(8);
            }
        }
        Button button = (Button) b11.findViewById(16908313);
        fVar.f17300f = button;
        k kVar = fVar.f17316w;
        button.setOnClickListener(kVar);
        if (TextUtils.isEmpty((CharSequence) null)) {
            fVar.f17300f.setVisibility(8);
            z9 = false;
        } else {
            fVar.f17300f.setText((CharSequence) null);
            fVar.f17300f.setVisibility(0);
            z9 = true;
        }
        Button button2 = (Button) b11.findViewById(16908314);
        fVar.f17301g = button2;
        button2.setOnClickListener(kVar);
        if (TextUtils.isEmpty((CharSequence) null)) {
            fVar.f17301g.setVisibility(8);
        } else {
            fVar.f17301g.setText((CharSequence) null);
            fVar.f17301g.setVisibility(0);
            z9 |= true;
        }
        Button button3 = (Button) b11.findViewById(16908315);
        fVar.f17302h = button3;
        button3.setOnClickListener(kVar);
        if (TextUtils.isEmpty((CharSequence) null)) {
            fVar.f17302h.setVisibility(8);
        } else {
            fVar.f17302h.setText((CharSequence) null);
            fVar.f17302h.setVisibility(0);
            z9 |= true;
        }
        TypedValue typedValue = new TypedValue();
        fVar.f17295a.getTheme().resolveAttribute(R.attr.alertDialogCenterButtons, typedValue, true);
        if (typedValue.data != 0) {
            if (z9) {
                Button button4 = fVar.f17300f;
                LinearLayout.LayoutParams layoutParams = (LinearLayout.LayoutParams) button4.getLayoutParams();
                layoutParams.gravity = 1;
                layoutParams.weight = 0.5f;
                button4.setLayoutParams(layoutParams);
            } else if (z9) {
                Button button5 = fVar.f17301g;
                LinearLayout.LayoutParams layoutParams2 = (LinearLayout.LayoutParams) button5.getLayoutParams();
                layoutParams2.gravity = 1;
                layoutParams2.weight = 0.5f;
                button5.setLayoutParams(layoutParams2);
            } else if (z9) {
                Button button6 = fVar.f17302h;
                LinearLayout.LayoutParams layoutParams3 = (LinearLayout.LayoutParams) button6.getLayoutParams();
                layoutParams3.gravity = 1;
                layoutParams3.weight = 0.5f;
                button6.setLayoutParams(layoutParams3);
            }
        }
        if (!z9) {
            b11.setVisibility(8);
        }
        if (fVar.f17307n != null) {
            b9.addView(fVar.f17307n, 0, new ViewGroup.LayoutParams(-1, -2));
            window.findViewById(R.id.title_template).setVisibility(8);
        } else {
            fVar.f17304k = (ImageView) window.findViewById(16908294);
            if (TextUtils.isEmpty(fVar.f17298d) || !fVar.f17314u) {
                window.findViewById(R.id.title_template).setVisibility(8);
                fVar.f17304k.setVisibility(8);
                b9.setVisibility(8);
            } else {
                TextView textView2 = (TextView) window.findViewById(R.id.alertTitle);
                fVar.f17305l = textView2;
                textView2.setText(fVar.f17298d);
                Drawable drawable = fVar.j;
                if (drawable != null) {
                    fVar.f17304k.setImageDrawable(drawable);
                } else {
                    fVar.f17305l.setPadding(fVar.f17304k.getPaddingLeft(), fVar.f17304k.getPaddingTop(), fVar.f17304k.getPaddingRight(), fVar.f17304k.getPaddingBottom());
                    fVar.f17304k.setVisibility(8);
                }
            }
        }
        if (viewGroup.getVisibility() != 8) {
            z10 = true;
        } else {
            z10 = false;
        }
        if (b9 == null || b9.getVisibility() == 8) {
            i6 = 0;
        } else {
            i6 = 1;
        }
        if (b11.getVisibility() != 8) {
            z11 = true;
        } else {
            z11 = false;
        }
        if (!z11 && (findViewById = b10.findViewById(R.id.textSpacerNoButtons)) != null) {
            findViewById.setVisibility(0);
        }
        if (i6 != 0) {
            NestedScrollView nestedScrollView2 = fVar.f17303i;
            if (nestedScrollView2 != null) {
                nestedScrollView2.setClipToPadding(true);
            }
            if (fVar.f17299e != null) {
                view2 = b9.findViewById(R.id.titleDividerNoCustom);
            } else {
                view2 = null;
            }
            if (view2 != null) {
                view2.setVisibility(0);
            }
        } else {
            View findViewById9 = b10.findViewById(R.id.textSpacerNoTitle);
            if (findViewById9 != null) {
                findViewById9.setVisibility(0);
            }
        }
        AlertController$RecycleListView alertController$RecycleListView = fVar.f17299e;
        if (alertController$RecycleListView instanceof AlertController$RecycleListView) {
            alertController$RecycleListView.getClass();
            if (!z11 || i6 == 0) {
                int paddingLeft = alertController$RecycleListView.getPaddingLeft();
                if (i6 != 0) {
                    i9 = alertController$RecycleListView.getPaddingTop();
                } else {
                    i9 = alertController$RecycleListView.f6841a;
                }
                int paddingRight = alertController$RecycleListView.getPaddingRight();
                if (z11) {
                    i10 = alertController$RecycleListView.getPaddingBottom();
                } else {
                    i10 = alertController$RecycleListView.f6842b;
                }
                alertController$RecycleListView.setPadding(paddingLeft, i9, paddingRight, i10);
            }
        }
        if (!z10) {
            View view3 = fVar.f17299e;
            if (view3 == null) {
                view3 = fVar.f17303i;
            }
            if (view3 != null) {
                if (z11) {
                    i11 = 2;
                }
                int i12 = i6 | i11;
                View findViewById10 = window.findViewById(R.id.scrollIndicatorUp);
                View findViewById11 = window.findViewById(R.id.scrollIndicatorDown);
                if (Build.VERSION.SDK_INT >= 23) {
                    ViewCompat.q0(view3, i12, 3);
                    if (findViewById10 != null) {
                        b10.removeView(findViewById10);
                    }
                    if (findViewById11 != null) {
                        b10.removeView(findViewById11);
                    }
                } else {
                    if (findViewById10 != null && (i12 & 1) == 0) {
                        b10.removeView(findViewById10);
                        findViewById10 = null;
                    }
                    if (findViewById11 == null || (i12 & 2) != 0) {
                        view = findViewById11;
                    } else {
                        b10.removeView(findViewById11);
                        view = null;
                    }
                    if (!(findViewById10 == null && view == null)) {
                        AlertController$RecycleListView alertController$RecycleListView2 = fVar.f17299e;
                        if (alertController$RecycleListView2 != null) {
                            alertController$RecycleListView2.setOnScrollListener(new C1075b(findViewById10, view));
                            fVar.f17299e.post(new j(fVar, findViewById10, view, 12, false));
                        } else {
                            if (findViewById10 != null) {
                                b10.removeView(findViewById10);
                            }
                            if (view != null) {
                                b10.removeView(view);
                            }
                        }
                    }
                }
            }
        }
        AlertController$RecycleListView alertController$RecycleListView3 = fVar.f17299e;
        if (alertController$RecycleListView3 != null && (listAdapter = fVar.f17308o) != null) {
            alertController$RecycleListView3.setAdapter(listAdapter);
            int i13 = fVar.f17309p;
            if (i13 > -1) {
                alertController$RecycleListView3.setItemChecked(i13, true);
                alertController$RecycleListView3.setSelection(i13);
            }
        }
    }

    public final boolean onKeyDown(int i6, KeyEvent keyEvent) {
        NestedScrollView nestedScrollView = this.f17317f.f17303i;
        if (nestedScrollView == null || !nestedScrollView.i(keyEvent)) {
            return super.onKeyDown(i6, keyEvent);
        }
        return true;
    }

    public final boolean onKeyUp(int i6, KeyEvent keyEvent) {
        NestedScrollView nestedScrollView = this.f17317f.f17303i;
        if (nestedScrollView == null || !nestedScrollView.i(keyEvent)) {
            return super.onKeyUp(i6, keyEvent);
        }
        return true;
    }

    public final void setTitle(CharSequence charSequence) {
        super.setTitle(charSequence);
        C1079f fVar = this.f17317f;
        fVar.f17298d = charSequence;
        TextView textView = fVar.f17305l;
        if (textView != null) {
            textView.setText(charSequence);
        }
    }
}
