package S;

import android.util.Base64;
import java.util.List;

public final class e {

    /* renamed from: a  reason: collision with root package name */
    public final String f5233a;

    /* renamed from: b  reason: collision with root package name */
    public final String f5234b;

    /* renamed from: c  reason: collision with root package name */
    public final String f5235c;

    /* renamed from: d  reason: collision with root package name */
    public final List f5236d;

    /* renamed from: e  reason: collision with root package name */
    public final String f5237e;

    public e(String str, String str2, String str3, List list) {
        str.getClass();
        this.f5233a = str;
        str2.getClass();
        this.f5234b = str2;
        this.f5235c = str3;
        list.getClass();
        this.f5236d = list;
        this.f5237e = str + "-" + str2 + "-" + str3;
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder();
        sb.append("FontRequest {mProviderAuthority: " + this.f5233a + ", mProviderPackage: " + this.f5234b + ", mQuery: " + this.f5235c + ", mCertificates:");
        int i6 = 0;
        while (true) {
            List list = this.f5236d;
            if (i6 < list.size()) {
                sb.append(" [");
                List list2 = (List) list.get(i6);
                for (int i9 = 0; i9 < list2.size(); i9++) {
                    sb.append(" \"");
                    sb.append(Base64.encodeToString((byte[]) list2.get(i9), 0));
                    sb.append("\"");
                }
                sb.append(" ]");
                i6++;
            } else {
                sb.append("}mCertificatesArray: 0");
                return sb.toString();
            }
        }
    }
}
