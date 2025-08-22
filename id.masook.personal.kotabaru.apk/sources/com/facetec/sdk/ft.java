package com.facetec.sdk;

import android.support.v4.media.session.h;

public final class ft implements ex {

    /* renamed from: b  reason: collision with root package name */
    public static int f11398b;

    /* renamed from: c  reason: collision with root package name */
    public static int f11399c;

    /* renamed from: a  reason: collision with root package name */
    private final fa f11400a;

    public ft(fa faVar) {
        this.f11400a = faVar;
    }

    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r6v14, resolved type: com.facetec.sdk.ey<?>} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r6v15, resolved type: com.facetec.sdk.ey} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r0v6, resolved type: com.facetec.sdk.fz} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r6v16, resolved type: com.facetec.sdk.fz} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r6v17, resolved type: com.facetec.sdk.fz} */
    /* JADX WARNING: type inference failed for: r6v3, types: [com.facetec.sdk.ey<?>, com.facetec.sdk.ey] */
    /* JADX WARNING: Multi-variable type inference failed */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public static com.facetec.sdk.ey<?> e(com.facetec.sdk.fa r6, com.facetec.sdk.ea r7, com.facetec.sdk.gj<?> r8, com.facetec.sdk.ev r9) {
        /*
            java.lang.Class r0 = r9.e()
            com.facetec.sdk.gj r0 = com.facetec.sdk.gj.a(r0)
            com.facetec.sdk.fk r6 = r6.c(r0)
            java.lang.Object r6 = r6.a()
            boolean r5 = r9.c()
            boolean r9 = r6 instanceof com.facetec.sdk.ey
            if (r9 == 0) goto L_0x001b
            com.facetec.sdk.ey r6 = (com.facetec.sdk.ey) r6
            goto L_0x0077
        L_0x001b:
            boolean r9 = r6 instanceof com.facetec.sdk.ex
            if (r9 == 0) goto L_0x0026
            com.facetec.sdk.ex r6 = (com.facetec.sdk.ex) r6
            com.facetec.sdk.ey r6 = r6.a(r7, r8)
            goto L_0x0077
        L_0x0026:
            boolean r9 = r6 instanceof com.facetec.sdk.em
            if (r9 != 0) goto L_0x005c
            boolean r0 = r6 instanceof com.facetec.sdk.ef
            if (r0 == 0) goto L_0x002f
            goto L_0x005c
        L_0x002f:
            java.lang.IllegalArgumentException r7 = new java.lang.IllegalArgumentException
            java.lang.StringBuilder r9 = new java.lang.StringBuilder
            java.lang.String r0 = "Invalid attempt to bind an instance of "
            r9.<init>(r0)
            java.lang.Class r6 = r6.getClass()
            java.lang.String r6 = r6.getName()
            r9.append(r6)
            java.lang.String r6 = " as a @JsonAdapter for "
            r9.append(r6)
            java.lang.String r6 = r8.toString()
            r9.append(r6)
            java.lang.String r6 = ". @JsonAdapter value must be a TypeAdapter, TypeAdapterFactory, JsonSerializer or JsonDeserializer."
            r9.append(r6)
            java.lang.String r6 = r9.toString()
            r7.<init>(r6)
            throw r7
        L_0x005c:
            r0 = 0
            if (r9 == 0) goto L_0x0064
            r9 = r6
            com.facetec.sdk.em r9 = (com.facetec.sdk.em) r9
            r1 = r9
            goto L_0x0065
        L_0x0064:
            r1 = r0
        L_0x0065:
            boolean r9 = r6 instanceof com.facetec.sdk.ef
            if (r9 == 0) goto L_0x006d
            com.facetec.sdk.ef r6 = (com.facetec.sdk.ef) r6
            r2 = r6
            goto L_0x006e
        L_0x006d:
            r2 = r0
        L_0x006e:
            com.facetec.sdk.fz r6 = new com.facetec.sdk.fz
            r0 = r6
            r3 = r7
            r4 = r8
            r0.<init>(r1, r2, r3, r4, r5)
            r5 = 0
        L_0x0077:
            if (r6 == 0) goto L_0x007f
            if (r5 == 0) goto L_0x007f
            com.facetec.sdk.ey r6 = r6.e()
        L_0x007f:
            return r6
        */
        throw new UnsupportedOperationException("Method not decompiled: com.facetec.sdk.ft.e(com.facetec.sdk.fa, com.facetec.sdk.ea, com.facetec.sdk.gj, com.facetec.sdk.ev):com.facetec.sdk.ey");
    }

    public final <T> ey<T> a(ea eaVar, gj<T> gjVar) {
        ev evVar = (ev) gjVar.d().getAnnotation(ev.class);
        if (evVar == null) {
            return null;
        }
        return e(this.f11400a, eaVar, gjVar, evVar);
    }

    public static int a() {
        int i6 = f11399c;
        int i9 = i6 % 8159743;
        f11399c = i6 + 1;
        if (i9 != 0) {
            return f11398b;
        }
        int h5 = h.h();
        f11398b = h5;
        return h5;
    }
}
