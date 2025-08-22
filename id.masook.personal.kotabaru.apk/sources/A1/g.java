package a1;

import A1.c;
import A3.r;
import android.os.Parcel;
import android.os.Parcelable;
import b0.C0330b;

public final class g extends C0330b {
    public static final Parcelable.Creator<g> CREATOR = new r(7);

    /* renamed from: c  reason: collision with root package name */
    public int f6687c;

    /* renamed from: d  reason: collision with root package name */
    public Parcelable f6688d;

    public g(Parcel parcel, ClassLoader classLoader) {
        super(parcel, classLoader);
        classLoader = classLoader == null ? g.class.getClassLoader() : classLoader;
        this.f6687c = parcel.readInt();
        this.f6688d = parcel.readParcelable(classLoader);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("FragmentPager.SavedState{");
        sb.append(Integer.toHexString(System.identityHashCode(this)));
        sb.append(" position=");
        return c.l(sb, this.f6687c, "}");
    }

    public final void writeToParcel(Parcel parcel, int i6) {
        super.writeToParcel(parcel, i6);
        parcel.writeInt(this.f6687c);
        parcel.writeParcelable(this.f6688d, i6);
    }
}
