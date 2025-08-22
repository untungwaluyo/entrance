package com.facebook.stetho.common.android;

import android.app.Dialog;
import android.content.res.Resources;
import android.view.View;
import androidx.fragment.app.FragmentActivity;
import com.facebook.stetho.common.android.FragmentCompat;
import s0.C1689E;
import s0.C1705m;
import s0.C1709q;

final class FragmentCompatSupportLib extends FragmentCompat<C1709q, C1705m, C1689E, FragmentActivity> {
    private static final DialogFragmentAccessorSupportLib sDialogFragmentAccessor = new DialogFragmentAccessorSupportLib();
    private static final FragmentAccessorSupportLib sFragmentAccessor = new FragmentAccessorSupportLib();
    private static final FragmentActivityAccessorSupportLib sFragmentActivityAccessor = new FragmentActivityAccessorSupportLib();
    private static final FragmentCompat.FragmentManagerAccessorViaReflection<C1689E, C1709q> sFragmentManagerAccessor = new FragmentCompat.FragmentManagerAccessorViaReflection<>();

    public static class DialogFragmentAccessorSupportLib extends FragmentAccessorSupportLib implements DialogFragmentAccessor<C1705m, C1709q, C1689E> {
        private DialogFragmentAccessorSupportLib() {
            super();
        }

        public Dialog getDialog(C1705m mVar) {
            return mVar.v0;
        }
    }

    public static class FragmentAccessorSupportLib implements FragmentAccessor<C1709q, C1689E> {
        private FragmentAccessorSupportLib() {
        }

        public C1689E getChildFragmentManager(C1709q qVar) {
            return qVar.m();
        }

        public C1689E getFragmentManager(C1709q qVar) {
            return qVar.f23106s;
        }

        public int getId(C1709q qVar) {
            return qVar.f23110w;
        }

        public Resources getResources(C1709q qVar) {
            return qVar.q();
        }

        public String getTag(C1709q qVar) {
            return qVar.f23111y;
        }

        public View getView(C1709q qVar) {
            return qVar.f23076G;
        }
    }

    public static class FragmentActivityAccessorSupportLib implements FragmentActivityAccessor<FragmentActivity, C1689E> {
        private FragmentActivityAccessorSupportLib() {
        }

        public C1689E getFragmentManager(FragmentActivity fragmentActivity) {
            return fragmentActivity.n();
        }
    }

    public FragmentManagerAccessor<C1689E, C1709q> forFragmentManager() {
        return sFragmentManagerAccessor;
    }

    public Class<C1705m> getDialogFragmentClass() {
        return C1705m.class;
    }

    public Class<FragmentActivity> getFragmentActivityClass() {
        return FragmentActivity.class;
    }

    public Class<C1709q> getFragmentClass() {
        return C1709q.class;
    }

    public DialogFragmentAccessorSupportLib forDialogFragment() {
        return sDialogFragmentAccessor;
    }

    public FragmentAccessorSupportLib forFragment() {
        return sFragmentAccessor;
    }

    public FragmentActivityAccessorSupportLib forFragmentActivity() {
        return sFragmentActivityAccessor;
    }
}
