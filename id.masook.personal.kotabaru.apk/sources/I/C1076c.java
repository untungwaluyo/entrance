package i;

import android.content.DialogInterface;
import android.view.View;
import android.widget.AdapterView;

/* renamed from: i.c  reason: case insensitive filesystem */
public final class C1076c implements AdapterView.OnItemClickListener {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ C1079f f17284a;

    /* renamed from: b  reason: collision with root package name */
    public final /* synthetic */ C1077d f17285b;

    public C1076c(C1077d dVar, C1079f fVar) {
        this.f17285b = dVar;
        this.f17284a = fVar;
    }

    public final void onItemClick(AdapterView adapterView, View view, int i6, long j) {
        C1077d dVar = this.f17285b;
        DialogInterface.OnClickListener onClickListener = dVar.f17293h;
        C1079f fVar = this.f17284a;
        onClickListener.onClick(fVar.f17296b, i6);
        if (!dVar.f17294i) {
            fVar.f17296b.dismiss();
        }
    }
}
