package id.masook.masookpersonal.util.widget;

import android.appwidget.AppWidgetManager;
import android.appwidget.AppWidgetProvider;
import android.content.Context;
import android.widget.RemoteViews;
import id.masook.personal.kotabaru.R;
import kotlin.jvm.internal.k;

public final class JadwalPresensiWidget extends AppWidgetProvider {
    public final void onUpdate(Context context, AppWidgetManager appWidgetManager, int[] iArr) {
        k.f(context, "context");
        k.f(appWidgetManager, "manager");
        k.f(iArr, "ids");
        for (int updateAppWidget : iArr) {
            appWidgetManager.updateAppWidget(updateAppWidget, new RemoteViews(context.getPackageName(), R.layout.widget_status_jadwal_presensi));
        }
    }
}
