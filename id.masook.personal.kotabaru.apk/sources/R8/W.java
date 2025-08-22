package R8;

import java.lang.reflect.Type;
import java.lang.reflect.WildcardType;

public final class W implements WildcardType {

    /* renamed from: a  reason: collision with root package name */
    public final Type f5174a;

    /* renamed from: b  reason: collision with root package name */
    public final Type f5175b;

    public W(Type[] typeArr, Type[] typeArr2) {
        if (typeArr2.length > 1) {
            throw new IllegalArgumentException();
        } else if (typeArr.length != 1) {
            throw new IllegalArgumentException();
        } else if (typeArr2.length == 1) {
            typeArr2[0].getClass();
            X.d(typeArr2[0]);
            Class<Object> cls = Object.class;
            if (typeArr[0] == cls) {
                this.f5175b = typeArr2[0];
                this.f5174a = cls;
                return;
            }
            throw new IllegalArgumentException();
        } else {
            typeArr[0].getClass();
            X.d(typeArr[0]);
            this.f5175b = null;
            this.f5174a = typeArr[0];
        }
    }

    public final boolean equals(Object obj) {
        if (!(obj instanceof WildcardType) || !X.e(this, (WildcardType) obj)) {
            return false;
        }
        return true;
    }

    public final Type[] getLowerBounds() {
        Type type = this.f5175b;
        if (type == null) {
            return X.f5176a;
        }
        return new Type[]{type};
    }

    public final Type[] getUpperBounds() {
        return new Type[]{this.f5174a};
    }

    public final int hashCode() {
        int i6;
        Type type = this.f5175b;
        if (type != null) {
            i6 = type.hashCode() + 31;
        } else {
            i6 = 1;
        }
        return i6 ^ (this.f5174a.hashCode() + 31);
    }

    public final String toString() {
        Type type = this.f5175b;
        if (type != null) {
            return "? super " + X.t(type);
        }
        Class<Object> cls = Object.class;
        Type type2 = this.f5174a;
        if (type2 == cls) {
            return "?";
        }
        return "? extends " + X.t(type2);
    }
}
