package Y0;

import android.os.Parcel;
import android.os.Parcelable;
import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Method;
import u.e;

public abstract class a {

    /* renamed from: a  reason: collision with root package name */
    public final e f6436a;

    /* renamed from: b  reason: collision with root package name */
    public final e f6437b;

    /* renamed from: c  reason: collision with root package name */
    public final e f6438c;

    public a(e eVar, e eVar2, e eVar3) {
        this.f6436a = eVar;
        this.f6437b = eVar2;
        this.f6438c = eVar3;
    }

    public abstract b a();

    public final Class b(Class cls) {
        String name = cls.getName();
        e eVar = this.f6438c;
        Class cls2 = (Class) eVar.get(name);
        if (cls2 != null) {
            return cls2;
        }
        String name2 = cls.getPackage().getName();
        String simpleName = cls.getSimpleName();
        Class<?> cls3 = Class.forName(name2 + "." + simpleName + "Parcelizer", false, cls.getClassLoader());
        eVar.put(cls.getName(), cls3);
        return cls3;
    }

    public final Method c(String str) {
        e eVar = this.f6436a;
        Method method = (Method) eVar.get(str);
        if (method != null) {
            return method;
        }
        System.currentTimeMillis();
        Class<a> cls = a.class;
        Method declaredMethod = Class.forName(str, true, cls.getClassLoader()).getDeclaredMethod("read", new Class[]{cls});
        eVar.put(str, declaredMethod);
        return declaredMethod;
    }

    public final Method d(Class cls) {
        String name = cls.getName();
        e eVar = this.f6437b;
        Method method = (Method) eVar.get(name);
        if (method != null) {
            return method;
        }
        Class b9 = b(cls);
        System.currentTimeMillis();
        Method declaredMethod = b9.getDeclaredMethod("write", new Class[]{cls, a.class});
        eVar.put(cls.getName(), declaredMethod);
        return declaredMethod;
    }

    public abstract boolean e(int i6);

    public final int f(int i6, int i9) {
        if (!e(i9)) {
            return i6;
        }
        return ((b) this).f6440e.readInt();
    }

    public final Parcelable g(Parcelable parcelable, int i6) {
        if (!e(i6)) {
            return parcelable;
        }
        return ((b) this).f6440e.readParcelable(b.class.getClassLoader());
    }

    public final c h() {
        String readString = ((b) this).f6440e.readString();
        if (readString == null) {
            return null;
        }
        b a3 = a();
        try {
            return (c) c(readString).invoke((Object) null, new Object[]{a3});
        } catch (IllegalAccessException e9) {
            throw new RuntimeException("VersionedParcel encountered IllegalAccessException", e9);
        } catch (InvocationTargetException e10) {
            if (e10.getCause() instanceof RuntimeException) {
                throw ((RuntimeException) e10.getCause());
            }
            throw new RuntimeException("VersionedParcel encountered InvocationTargetException", e10);
        } catch (NoSuchMethodException e11) {
            throw new RuntimeException("VersionedParcel encountered NoSuchMethodException", e11);
        } catch (ClassNotFoundException e12) {
            throw new RuntimeException("VersionedParcel encountered ClassNotFoundException", e12);
        }
    }

    public abstract void i(int i6);

    public final void j(int i6, int i9) {
        i(i9);
        ((b) this).f6440e.writeInt(i6);
    }

    public final void k(c cVar) {
        if (cVar == null) {
            ((b) this).f6440e.writeString((String) null);
            return;
        }
        try {
            ((b) this).f6440e.writeString(b(cVar.getClass()).getName());
            b a3 = a();
            try {
                d(cVar.getClass()).invoke((Object) null, new Object[]{cVar, a3});
                int i6 = a3.f6444i;
                if (i6 >= 0) {
                    int i9 = a3.f6439d.get(i6);
                    Parcel parcel = a3.f6440e;
                    int dataPosition = parcel.dataPosition();
                    parcel.setDataPosition(i9);
                    parcel.writeInt(dataPosition - i9);
                    parcel.setDataPosition(dataPosition);
                }
            } catch (IllegalAccessException e9) {
                throw new RuntimeException("VersionedParcel encountered IllegalAccessException", e9);
            } catch (InvocationTargetException e10) {
                if (e10.getCause() instanceof RuntimeException) {
                    throw ((RuntimeException) e10.getCause());
                }
                throw new RuntimeException("VersionedParcel encountered InvocationTargetException", e10);
            } catch (NoSuchMethodException e11) {
                throw new RuntimeException("VersionedParcel encountered NoSuchMethodException", e11);
            } catch (ClassNotFoundException e12) {
                throw new RuntimeException("VersionedParcel encountered ClassNotFoundException", e12);
            }
        } catch (ClassNotFoundException e13) {
            throw new RuntimeException(cVar.getClass().getSimpleName().concat(" does not have a Parcelizer"), e13);
        }
    }
}
