package androidx.appcompat.view.menu;

import android.content.Context;
import android.content.res.TypedArray;
import android.graphics.Rect;
import android.graphics.drawable.Drawable;
import android.util.AttributeSet;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.AbsListView;
import android.widget.CheckBox;
import android.widget.CompoundButton;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.RadioButton;
import android.widget.TextView;
import g6.V;
import h.C1014a;
import id.masook.personal.kotabaru.R;
import o.m;
import o.x;

public class ListMenuItemView extends LinearLayout implements x, AbsListView.SelectionBoundsAdjuster {

    /* renamed from: a  reason: collision with root package name */
    public m f6857a;

    /* renamed from: b  reason: collision with root package name */
    public ImageView f6858b;

    /* renamed from: c  reason: collision with root package name */
    public RadioButton f6859c;

    /* renamed from: d  reason: collision with root package name */
    public TextView f6860d;

    /* renamed from: e  reason: collision with root package name */
    public CheckBox f6861e;

    /* renamed from: f  reason: collision with root package name */
    public TextView f6862f;

    /* renamed from: g  reason: collision with root package name */
    public ImageView f6863g;

    /* renamed from: h  reason: collision with root package name */
    public ImageView f6864h;

    /* renamed from: i  reason: collision with root package name */
    public LinearLayout f6865i;
    public final Drawable j;

    /* renamed from: k  reason: collision with root package name */
    public final int f6866k;

    /* renamed from: l  reason: collision with root package name */
    public final Context f6867l;

    /* renamed from: m  reason: collision with root package name */
    public boolean f6868m;

    /* renamed from: n  reason: collision with root package name */
    public final Drawable f6869n;

    /* renamed from: o  reason: collision with root package name */
    public final boolean f6870o;

    /* renamed from: p  reason: collision with root package name */
    public LayoutInflater f6871p;

    /* renamed from: q  reason: collision with root package name */
    public boolean f6872q;

    public ListMenuItemView(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        V X2 = V.X(getContext(), attributeSet, C1014a.f16822s, R.attr.listMenuViewStyle);
        this.j = X2.Q(5);
        TypedArray typedArray = (TypedArray) X2.f16483c;
        this.f6866k = typedArray.getResourceId(1, -1);
        this.f6868m = typedArray.getBoolean(7, false);
        this.f6867l = context;
        this.f6869n = X2.Q(8);
        TypedArray obtainStyledAttributes = context.getTheme().obtainStyledAttributes((AttributeSet) null, new int[]{16843049}, R.attr.dropDownListViewStyle, 0);
        this.f6870o = obtainStyledAttributes.hasValue(0);
        X2.Z();
        obtainStyledAttributes.recycle();
    }

    private LayoutInflater getInflater() {
        if (this.f6871p == null) {
            this.f6871p = LayoutInflater.from(getContext());
        }
        return this.f6871p;
    }

    private void setSubMenuArrowVisible(boolean z9) {
        int i6;
        ImageView imageView = this.f6863g;
        if (imageView != null) {
            if (z9) {
                i6 = 0;
            } else {
                i6 = 8;
            }
            imageView.setVisibility(i6);
        }
    }

    /* JADX WARNING: Code restructure failed: missing block: B:24:0x005c, code lost:
        if (r0 == false) goto L_0x005f;
     */
    /* JADX WARNING: Removed duplicated region for block: B:15:0x0040  */
    /* JADX WARNING: Removed duplicated region for block: B:27:0x0063  */
    /* JADX WARNING: Removed duplicated region for block: B:54:0x0127  */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final void a(o.m r11) {
        /*
            r10 = this;
            r10.f6857a = r11
            boolean r0 = r11.isVisible()
            r1 = 8
            r2 = 0
            if (r0 == 0) goto L_0x000d
            r0 = 0
            goto L_0x000f
        L_0x000d:
            r0 = 8
        L_0x000f:
            r10.setVisibility(r0)
            java.lang.CharSequence r0 = r11.f21090e
            r10.setTitle(r0)
            boolean r0 = r11.isCheckable()
            r10.setCheckable(r0)
            o.k r0 = r11.f21098n
            boolean r0 = r0.o()
            r3 = 1
            if (r0 == 0) goto L_0x0038
            o.k r0 = r11.f21098n
            boolean r0 = r0.n()
            if (r0 == 0) goto L_0x0032
            char r0 = r11.j
            goto L_0x0034
        L_0x0032:
            char r0 = r11.f21093h
        L_0x0034:
            if (r0 == 0) goto L_0x0038
            r0 = 1
            goto L_0x0039
        L_0x0038:
            r0 = 0
        L_0x0039:
            o.k r4 = r11.f21098n
            r4.n()
            if (r0 == 0) goto L_0x005f
            o.m r0 = r10.f6857a
            o.k r4 = r0.f21098n
            boolean r4 = r4.o()
            if (r4 == 0) goto L_0x005b
            o.k r4 = r0.f21098n
            boolean r4 = r4.n()
            if (r4 == 0) goto L_0x0055
            char r0 = r0.j
            goto L_0x0057
        L_0x0055:
            char r0 = r0.f21093h
        L_0x0057:
            if (r0 == 0) goto L_0x005b
            r0 = 1
            goto L_0x005c
        L_0x005b:
            r0 = 0
        L_0x005c:
            if (r0 == 0) goto L_0x005f
            goto L_0x0061
        L_0x005f:
            r2 = 8
        L_0x0061:
            if (r2 != 0) goto L_0x011f
            android.widget.TextView r0 = r10.f6862f
            o.m r4 = r10.f6857a
            o.k r5 = r4.f21098n
            boolean r5 = r5.n()
            if (r5 == 0) goto L_0x0072
            char r5 = r4.j
            goto L_0x0074
        L_0x0072:
            char r5 = r4.f21093h
        L_0x0074:
            if (r5 != 0) goto L_0x007a
            java.lang.String r1 = ""
            goto L_0x011c
        L_0x007a:
            o.k r6 = r4.f21098n
            android.content.Context r7 = r6.f21058a
            android.content.res.Resources r7 = r7.getResources()
            java.lang.StringBuilder r8 = new java.lang.StringBuilder
            r8.<init>()
            android.content.Context r9 = r6.f21058a
            android.view.ViewConfiguration r9 = android.view.ViewConfiguration.get(r9)
            boolean r9 = r9.hasPermanentMenuKey()
            if (r9 == 0) goto L_0x009d
            r9 = 2131820680(0x7f110088, float:1.9274082E38)
            java.lang.String r9 = r7.getString(r9)
            r8.append(r9)
        L_0x009d:
            boolean r6 = r6.n()
            if (r6 == 0) goto L_0x00a6
            int r4 = r4.f21095k
            goto L_0x00a8
        L_0x00a6:
            int r4 = r4.f21094i
        L_0x00a8:
            r6 = 2131820676(0x7f110084, float:1.9274074E38)
            java.lang.String r6 = r7.getString(r6)
            r9 = 65536(0x10000, float:9.18355E-41)
            o.m.c(r4, r9, r6, r8)
            r6 = 2131820672(0x7f110080, float:1.9274066E38)
            java.lang.String r6 = r7.getString(r6)
            r9 = 4096(0x1000, float:5.74E-42)
            o.m.c(r4, r9, r6, r8)
            r6 = 2131820671(0x7f11007f, float:1.9274064E38)
            java.lang.String r6 = r7.getString(r6)
            r9 = 2
            o.m.c(r4, r9, r6, r8)
            r6 = 2131820677(0x7f110085, float:1.9274076E38)
            java.lang.String r6 = r7.getString(r6)
            o.m.c(r4, r3, r6, r8)
            r3 = 2131820679(0x7f110087, float:1.927408E38)
            java.lang.String r3 = r7.getString(r3)
            r6 = 4
            o.m.c(r4, r6, r3, r8)
            r3 = 2131820675(0x7f110083, float:1.9274072E38)
            java.lang.String r3 = r7.getString(r3)
            o.m.c(r4, r1, r3, r8)
            if (r5 == r1) goto L_0x010e
            r1 = 10
            if (r5 == r1) goto L_0x0103
            r1 = 32
            if (r5 == r1) goto L_0x00f8
            r8.append(r5)
            goto L_0x0118
        L_0x00f8:
            r1 = 2131820678(0x7f110086, float:1.9274078E38)
            java.lang.String r1 = r7.getString(r1)
            r8.append(r1)
            goto L_0x0118
        L_0x0103:
            r1 = 2131820674(0x7f110082, float:1.927407E38)
            java.lang.String r1 = r7.getString(r1)
            r8.append(r1)
            goto L_0x0118
        L_0x010e:
            r1 = 2131820673(0x7f110081, float:1.9274068E38)
            java.lang.String r1 = r7.getString(r1)
            r8.append(r1)
        L_0x0118:
            java.lang.String r1 = r8.toString()
        L_0x011c:
            r0.setText(r1)
        L_0x011f:
            android.widget.TextView r0 = r10.f6862f
            int r0 = r0.getVisibility()
            if (r0 == r2) goto L_0x012c
            android.widget.TextView r0 = r10.f6862f
            r0.setVisibility(r2)
        L_0x012c:
            android.graphics.drawable.Drawable r0 = r11.getIcon()
            r10.setIcon(r0)
            boolean r0 = r11.isEnabled()
            r10.setEnabled(r0)
            boolean r0 = r11.hasSubMenu()
            r10.setSubMenuArrowVisible(r0)
            java.lang.CharSequence r11 = r11.f21101q
            r10.setContentDescription(r11)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.appcompat.view.menu.ListMenuItemView.a(o.m):void");
    }

    public final void adjustListItemSelectionBounds(Rect rect) {
        ImageView imageView = this.f6864h;
        if (imageView != null && imageView.getVisibility() == 0) {
            LinearLayout.LayoutParams layoutParams = (LinearLayout.LayoutParams) this.f6864h.getLayoutParams();
            rect.top = this.f6864h.getHeight() + layoutParams.topMargin + layoutParams.bottomMargin + rect.top;
        }
    }

    public m getItemData() {
        return this.f6857a;
    }

    public final void onFinishInflate() {
        super.onFinishInflate();
        setBackground(this.j);
        TextView textView = (TextView) findViewById(R.id.title);
        this.f6860d = textView;
        int i6 = this.f6866k;
        if (i6 != -1) {
            textView.setTextAppearance(this.f6867l, i6);
        }
        this.f6862f = (TextView) findViewById(R.id.shortcut);
        ImageView imageView = (ImageView) findViewById(R.id.submenuarrow);
        this.f6863g = imageView;
        if (imageView != null) {
            imageView.setImageDrawable(this.f6869n);
        }
        this.f6864h = (ImageView) findViewById(R.id.group_divider);
        this.f6865i = (LinearLayout) findViewById(R.id.content);
    }

    public final void onMeasure(int i6, int i9) {
        if (this.f6858b != null && this.f6868m) {
            ViewGroup.LayoutParams layoutParams = getLayoutParams();
            LinearLayout.LayoutParams layoutParams2 = (LinearLayout.LayoutParams) this.f6858b.getLayoutParams();
            int i10 = layoutParams.height;
            if (i10 > 0 && layoutParams2.width <= 0) {
                layoutParams2.width = i10;
            }
        }
        super.onMeasure(i6, i9);
    }

    public void setCheckable(boolean z9) {
        View view;
        CompoundButton compoundButton;
        if (z9 || this.f6859c != null || this.f6861e != null) {
            if ((this.f6857a.x & 4) != 0) {
                if (this.f6859c == null) {
                    RadioButton radioButton = (RadioButton) getInflater().inflate(R.layout.abc_list_menu_item_radio, this, false);
                    this.f6859c = radioButton;
                    LinearLayout linearLayout = this.f6865i;
                    if (linearLayout != null) {
                        linearLayout.addView(radioButton, -1);
                    } else {
                        addView(radioButton, -1);
                    }
                }
                compoundButton = this.f6859c;
                view = this.f6861e;
            } else {
                if (this.f6861e == null) {
                    CheckBox checkBox = (CheckBox) getInflater().inflate(R.layout.abc_list_menu_item_checkbox, this, false);
                    this.f6861e = checkBox;
                    LinearLayout linearLayout2 = this.f6865i;
                    if (linearLayout2 != null) {
                        linearLayout2.addView(checkBox, -1);
                    } else {
                        addView(checkBox, -1);
                    }
                }
                compoundButton = this.f6861e;
                view = this.f6859c;
            }
            if (z9) {
                compoundButton.setChecked(this.f6857a.isChecked());
                if (compoundButton.getVisibility() != 0) {
                    compoundButton.setVisibility(0);
                }
                if (view != null && view.getVisibility() != 8) {
                    view.setVisibility(8);
                    return;
                }
                return;
            }
            CheckBox checkBox2 = this.f6861e;
            if (checkBox2 != null) {
                checkBox2.setVisibility(8);
            }
            RadioButton radioButton2 = this.f6859c;
            if (radioButton2 != null) {
                radioButton2.setVisibility(8);
            }
        }
    }

    public void setChecked(boolean z9) {
        CompoundButton compoundButton;
        if ((this.f6857a.x & 4) != 0) {
            if (this.f6859c == null) {
                RadioButton radioButton = (RadioButton) getInflater().inflate(R.layout.abc_list_menu_item_radio, this, false);
                this.f6859c = radioButton;
                LinearLayout linearLayout = this.f6865i;
                if (linearLayout != null) {
                    linearLayout.addView(radioButton, -1);
                } else {
                    addView(radioButton, -1);
                }
            }
            compoundButton = this.f6859c;
        } else {
            if (this.f6861e == null) {
                CheckBox checkBox = (CheckBox) getInflater().inflate(R.layout.abc_list_menu_item_checkbox, this, false);
                this.f6861e = checkBox;
                LinearLayout linearLayout2 = this.f6865i;
                if (linearLayout2 != null) {
                    linearLayout2.addView(checkBox, -1);
                } else {
                    addView(checkBox, -1);
                }
            }
            compoundButton = this.f6861e;
        }
        compoundButton.setChecked(z9);
    }

    public void setForceShowIcon(boolean z9) {
        this.f6872q = z9;
        this.f6868m = z9;
    }

    public void setGroupDividerEnabled(boolean z9) {
        int i6;
        ImageView imageView = this.f6864h;
        if (imageView != null) {
            if (this.f6870o || !z9) {
                i6 = 8;
            } else {
                i6 = 0;
            }
            imageView.setVisibility(i6);
        }
    }

    public void setIcon(Drawable drawable) {
        this.f6857a.f21098n.getClass();
        boolean z9 = this.f6872q;
        if (z9 || this.f6868m) {
            ImageView imageView = this.f6858b;
            if (imageView != null || drawable != null || this.f6868m) {
                if (imageView == null) {
                    ImageView imageView2 = (ImageView) getInflater().inflate(R.layout.abc_list_menu_item_icon, this, false);
                    this.f6858b = imageView2;
                    LinearLayout linearLayout = this.f6865i;
                    if (linearLayout != null) {
                        linearLayout.addView(imageView2, 0);
                    } else {
                        addView(imageView2, 0);
                    }
                }
                if (drawable != null || this.f6868m) {
                    ImageView imageView3 = this.f6858b;
                    if (!z9) {
                        drawable = null;
                    }
                    imageView3.setImageDrawable(drawable);
                    if (this.f6858b.getVisibility() != 0) {
                        this.f6858b.setVisibility(0);
                        return;
                    }
                    return;
                }
                this.f6858b.setVisibility(8);
            }
        }
    }

    public void setTitle(CharSequence charSequence) {
        if (charSequence != null) {
            this.f6860d.setText(charSequence);
            if (this.f6860d.getVisibility() != 0) {
                this.f6860d.setVisibility(0);
            }
        } else if (this.f6860d.getVisibility() != 8) {
            this.f6860d.setVisibility(8);
        }
    }
}
