package com.upscconquest.app;

import android.app.PendingIntent;
import android.appwidget.AppWidgetManager;
import android.appwidget.AppWidgetProvider;
import android.content.ComponentName;
import android.content.Context;
import android.content.Intent;
import android.content.SharedPreferences;
import android.net.Uri;
import android.os.Bundle;
import java.util.Locale;

public abstract class CSEPrepWidgetBase extends AppWidgetProvider {

    public static void refreshAllWidgets(Context context) {
        AppWidgetManager manager = AppWidgetManager.getInstance(context);
        Class<?>[] providers = new Class<?>[] {
            CSEPrepCommandWidgetProvider.class,
            CSEPrepQuickWidgetProvider.class,
            CSEPrepMetricWidgetProvider.class,
            W01ImperialWidgetProvider.class,
            W02FrostTimerWidgetProvider.class,
            W03SwissPlanWidgetProvider.class,
            W04BentoWidgetProvider.class,
            W05NeoBrutalWidgetProvider.class,
            W06AuroraWidgetProvider.class,
            W07LuxuryWidgetProvider.class,
            W08NativeLightWidgetProvider.class,
            W09MaterialWidgetProvider.class
        };
        for (Class<?> providerClass : providers) {
            ComponentName cn = new ComponentName(context, providerClass);
            int[] ids = manager.getAppWidgetIds(cn);
            if (ids != null && ids.length > 0) {
                try {
                    AppWidgetProvider provider = (AppWidgetProvider) providerClass.getDeclaredConstructor().newInstance();
                    provider.onUpdate(context, manager, ids);
                } catch (Exception e) {
                    Intent updateIntent = new Intent(context, providerClass);
                    updateIntent.setAction(AppWidgetManager.ACTION_APPWIDGET_UPDATE);
                    updateIntent.putExtra(AppWidgetManager.EXTRA_APPWIDGET_IDS, ids);
                    context.sendBroadcast(updateIntent);
                }
            }
        }
    }

    protected static SharedPreferences getPrefs(Context context) {
        return context.getSharedPreferences(WidgetDataPlugin.PREFS_NAME, Context.MODE_PRIVATE);
    }

    protected static PendingIntent createDeepLinkPendingIntent(Context context, String target, int requestCode) {
        Intent intent = new Intent(context, MainActivity.class);
        intent.setAction(Intent.ACTION_VIEW);
        intent.setData(Uri.parse("upscconquest://widget?target=" + target));
        intent.putExtra("widget_target", target);
        intent.addFlags(Intent.FLAG_ACTIVITY_NEW_TASK | Intent.FLAG_ACTIVITY_CLEAR_TOP | Intent.FLAG_ACTIVITY_SINGLE_TOP);
        return PendingIntent.getActivity(
            context,
            requestCode,
            intent,
            PendingIntent.FLAG_UPDATE_CURRENT | PendingIntent.FLAG_IMMUTABLE
        );
    }

    protected static String formatMinutes(int totalMinutes) {
        if (totalMinutes <= 0) {
            return "0h 0m";
        }
        int hours = totalMinutes / 60;
        int mins = totalMinutes % 60;
        return String.format(Locale.US, "%dh %dm", hours, mins);
    }

    protected static String formatTimer(int totalSeconds) {
        if (totalSeconds <= 0) {
            return "00:00";
        }
        int hours = totalSeconds / 3600;
        int mins = (totalSeconds % 3600) / 60;
        int secs = totalSeconds % 60;
        if (hours > 0) {
            return String.format(Locale.US, "%d:%02d:%02d", hours, mins, secs);
        }
        return String.format(Locale.US, "%02d:%02d", mins, secs);
    }

    @Override
    public void onAppWidgetOptionsChanged(Context context, AppWidgetManager appWidgetManager, int appWidgetId, Bundle newOptions) {
        super.onAppWidgetOptionsChanged(context, appWidgetManager, appWidgetId, newOptions);
        onUpdate(context, appWidgetManager, new int[] { appWidgetId });
    }
}
