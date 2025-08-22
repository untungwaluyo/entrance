package g6;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.Button;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.ProgressBar;
import android.widget.TextView;
import androidx.appcompat.widget.AppCompatImageView;
import androidx.appcompat.widget.AppCompatTextView;
import androidx.appcompat.widget.LinearLayoutCompat;
import androidx.appcompat.widget.SearchView;
import androidx.appcompat.widget.Toolbar;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.drawerlayout.widget.DrawerLayout;
import androidx.recyclerview.widget.RecyclerView;
import com.google.android.gms.internal.measurement.C0540e2;
import com.google.android.material.bottomappbar.BottomAppBar;
import com.google.android.material.bottomnavigation.BottomNavigationView;
import com.google.android.material.floatingactionbutton.FloatingActionButton;
import com.google.android.material.navigation.NavigationView;
import id.masook.personal.kotabaru.R;
import y1.C1868e;

/* renamed from: g6.m  reason: case insensitive filesystem */
public final class C0997m {

    /* renamed from: a  reason: collision with root package name */
    public final View f16643a;

    /* renamed from: b  reason: collision with root package name */
    public final TextView f16644b;

    /* renamed from: c  reason: collision with root package name */
    public final View f16645c;

    /* renamed from: d  reason: collision with root package name */
    public final View f16646d;

    /* renamed from: e  reason: collision with root package name */
    public final View f16647e;

    /* renamed from: f  reason: collision with root package name */
    public final View f16648f;

    /* renamed from: g  reason: collision with root package name */
    public final View f16649g;

    /* renamed from: h  reason: collision with root package name */
    public final View f16650h;

    /* renamed from: i  reason: collision with root package name */
    public final View f16651i;
    public final View j;

    /* renamed from: k  reason: collision with root package name */
    public final View f16652k;

    /* renamed from: l  reason: collision with root package name */
    public final Object f16653l;

    /* renamed from: m  reason: collision with root package name */
    public final View f16654m;

    public C0997m(ConstraintLayout constraintLayout, TextView textView, TextView textView2, TextView textView3, Button button, TextView textView4, TextView textView5, TextView textView6, TextView textView7, ImageView imageView, TextView textView8, ConstraintLayout constraintLayout2, TextView textView9) {
        this.f16651i = constraintLayout;
        this.f16644b = textView;
        this.f16645c = textView2;
        this.f16646d = textView3;
        this.f16650h = button;
        this.f16648f = textView4;
        this.f16649g = textView5;
        this.j = textView6;
        this.f16652k = textView7;
        this.f16647e = imageView;
        this.f16643a = textView8;
        this.f16653l = constraintLayout2;
        this.f16654m = textView9;
    }

    public static C0997m a(LayoutInflater layoutInflater) {
        View inflate = layoutInflater.inflate(R.layout.activity_main, (ViewGroup) null, false);
        int i6 = R.id.bgImage;
        ImageView imageView = (ImageView) C0540e2.n(inflate, R.id.bgImage);
        if (imageView != null) {
            i6 = R.id.bottom_navigation;
            BottomNavigationView bottomNavigationView = (BottomNavigationView) C0540e2.n(inflate, R.id.bottom_navigation);
            if (bottomNavigationView != null) {
                i6 = R.id.btn_drawer_logout;
                Button button = (Button) C0540e2.n(inflate, R.id.btn_drawer_logout);
                if (button != null) {
                    i6 = R.id.clStatusLisensiContainer;
                    ConstraintLayout constraintLayout = (ConstraintLayout) C0540e2.n(inflate, R.id.clStatusLisensiContainer);
                    if (constraintLayout != null) {
                        DrawerLayout drawerLayout = (DrawerLayout) inflate;
                        i6 = R.id.fab_nav;
                        FloatingActionButton floatingActionButton = (FloatingActionButton) C0540e2.n(inflate, R.id.fab_nav);
                        if (floatingActionButton != null) {
                            i6 = R.id.fl_container;
                            FrameLayout frameLayout = (FrameLayout) C0540e2.n(inflate, R.id.fl_container);
                            if (frameLayout != null) {
                                i6 = R.id.imgNotifCuti;
                                ImageView imageView2 = (ImageView) C0540e2.n(inflate, R.id.imgNotifCuti);
                                if (imageView2 != null) {
                                    i6 = R.id.ivIconStatusLisensi;
                                    AppCompatImageView appCompatImageView = (AppCompatImageView) C0540e2.n(inflate, R.id.ivIconStatusLisensi);
                                    if (appCompatImageView != null) {
                                        i6 = R.id.line;
                                        if (C0540e2.n(inflate, R.id.line) != null) {
                                            i6 = R.id.mainToolbar;
                                            View n5 = C0540e2.n(inflate, R.id.mainToolbar);
                                            if (n5 != null) {
                                                int i9 = R.id.ivAvatarUser;
                                                if (((ImageView) C0540e2.n(n5, R.id.ivAvatarUser)) != null) {
                                                    i9 = R.id.title;
                                                    if (((TextView) C0540e2.n(n5, R.id.title)) != null) {
                                                        i9 = R.id.titleDesc;
                                                        if (((TextView) C0540e2.n(n5, R.id.titleDesc)) != null) {
                                                            C1868e eVar = new C1868e((Toolbar) n5, 25);
                                                            i6 = R.id.nav_mappbar;
                                                            if (((BottomAppBar) C0540e2.n(inflate, R.id.nav_mappbar)) != null) {
                                                                i6 = R.id.nav_view;
                                                                NavigationView navigationView = (NavigationView) C0540e2.n(inflate, R.id.nav_view);
                                                                if (navigationView != null) {
                                                                    i6 = R.id.tvLabelStatusLisensi;
                                                                    TextView textView = (TextView) C0540e2.n(inflate, R.id.tvLabelStatusLisensi);
                                                                    if (textView != null) {
                                                                        return new C0997m(drawerLayout, imageView, bottomNavigationView, button, constraintLayout, drawerLayout, floatingActionButton, frameLayout, imageView2, appCompatImageView, eVar, navigationView, textView);
                                                                    }
                                                                }
                                                            }
                                                        }
                                                    }
                                                }
                                                throw new NullPointerException("Missing required view with ID: ".concat(n5.getResources().getResourceName(i9)));
                                            }
                                        }
                                    }
                                }
                            }
                        }
                    }
                }
            }
        }
        throw new NullPointerException("Missing required view with ID: ".concat(inflate.getResources().getResourceName(i6)));
    }

    public C0997m(DrawerLayout drawerLayout, ImageView imageView, BottomNavigationView bottomNavigationView, Button button, ConstraintLayout constraintLayout, DrawerLayout drawerLayout2, FloatingActionButton floatingActionButton, FrameLayout frameLayout, ImageView imageView2, AppCompatImageView appCompatImageView, C1868e eVar, NavigationView navigationView, TextView textView) {
        this.f16645c = drawerLayout;
        this.f16647e = imageView;
        this.f16649g = bottomNavigationView;
        this.f16650h = button;
        this.f16651i = constraintLayout;
        this.f16646d = drawerLayout2;
        this.j = floatingActionButton;
        this.f16652k = frameLayout;
        this.f16648f = imageView2;
        this.f16643a = appCompatImageView;
        this.f16653l = eVar;
        this.f16654m = navigationView;
        this.f16644b = textView;
    }

    public C0997m(ConstraintLayout constraintLayout, AppCompatImageView appCompatImageView, AppCompatImageView appCompatImageView2, LinearLayoutCompat linearLayoutCompat, ProgressBar progressBar, RecyclerView recyclerView, SearchView searchView, LinearLayout linearLayout, TextView textView, AppCompatTextView appCompatTextView, AppCompatTextView appCompatTextView2, AppCompatTextView appCompatTextView3, AppCompatTextView appCompatTextView4, TextView textView2) {
        this.f16643a = appCompatImageView;
        this.f16645c = appCompatImageView2;
        this.f16646d = linearLayoutCompat;
        this.f16647e = progressBar;
        this.f16648f = recyclerView;
        this.f16649g = searchView;
        this.f16650h = linearLayout;
        this.f16644b = textView;
        this.f16651i = appCompatTextView;
        this.j = appCompatTextView2;
        this.f16652k = appCompatTextView3;
        this.f16653l = appCompatTextView4;
        this.f16654m = textView2;
    }
}
