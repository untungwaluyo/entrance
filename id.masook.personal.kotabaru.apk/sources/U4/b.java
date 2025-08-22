package U4;

import java.lang.reflect.ParameterizedType;
import java.lang.reflect.Type;
import java.util.EnumMap;
import java.util.EnumSet;

public final /* synthetic */ class b implements o {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ int f5574a;

    /* renamed from: b  reason: collision with root package name */
    public final /* synthetic */ Type f5575b;

    public /* synthetic */ b(int i6, Type type) {
        this.f5574a = i6;
        this.f5575b = type;
    }

    public final Object d() {
        switch (this.f5574a) {
            case 0:
                Type type = this.f5575b;
                if (type instanceof ParameterizedType) {
                    Type type2 = ((ParameterizedType) type).getActualTypeArguments()[0];
                    if (type2 instanceof Class) {
                        return EnumSet.noneOf((Class) type2);
                    }
                    throw new RuntimeException("Invalid EnumSet type: " + type.toString());
                }
                throw new RuntimeException("Invalid EnumSet type: " + type.toString());
            default:
                Type type3 = this.f5575b;
                if (type3 instanceof ParameterizedType) {
                    Type type4 = ((ParameterizedType) type3).getActualTypeArguments()[0];
                    if (type4 instanceof Class) {
                        return new EnumMap((Class) type4);
                    }
                    throw new RuntimeException("Invalid EnumMap type: " + type3.toString());
                }
                throw new RuntimeException("Invalid EnumMap type: " + type3.toString());
        }
    }
}
