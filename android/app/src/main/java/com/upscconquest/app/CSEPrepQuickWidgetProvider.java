package com.upscconquest.app;

import android.appwidget.AppWidgetManager;
import android.content.Context;
import android.content.SharedPreferences;
import android.widget.RemoteViews;

public class CSEPrepQuickWidgetProvider extends CSEPrepWidgetBase {

    @Override
    public void onUpdate(Context context, AppWidgetManager appWidgetManager, int[] appWidgetIds) {
        SharedPreferences prefs = getPrefs(context);

        int todayMinutes = prefs.getInt("todayMinutes", 0);
        int dailyGoalHours = prefs.getInt("dailyGoalHours", 8);
        boolean timerRunning = prefs.getBoolean("timerRunning", false);
        int timerSeconds = prefs.getInt("timerSeconds", 0);
        String currentSubject = prefs.getString("currentSubject", "General Studies");
        int revisionDueCount = prefs.getInt("revisionDueCount", 0);

        for (int appWidgetId : appWidgetIds) {
            RemoteViews views = new RemoteViews(context.getPackageName(), R.layout.widget_quick_focus);

            String statusTitle = timerRunning
                ? "LIVE • " + formatTimer(timerSeconds)
                : formatMinutes(todayMinutes) + " / " + dailyGoalHours + "h Today";
            String statusSub = timerRunning
                ? currentSubject
                : (revisionDueCount > 0 ? revisionDueCount + " revisions due" : "Tap Focus to begin");

            views.setTextViewText(R.id.widget_quick_title, statusTitle);
            views.setTextViewText(R.id.widget_quick_sub, statusSub);

            views.setOnClickPendingIntent(R.id.widget_quick_root, createDeepLinkPendingIntent(context, "focus", 200));
            views.setOnClickPendingIntent(R.id.widget_quick_btn_focus, createDeepLinkPendingIntent(context, "focus", 201));
            views.setOnClickPendingIntent(R.id.widget_quick_btn_pdfs, createDeepLinkPendingIntent(context, "pdfs", 202));
            views.setOnClickPendingIntent(R.id.widget_quick_btn_mindmaps, createDeepLinkPendingIntent(context, "mindmaps", 203));
            views.setOnClickPendingIntent(R.id.widget_quick_btn_ocr, createDeepLinkPendingIntent(context, "ocr", 204));

            appWidgetManager.updateAppWidget(appWidgetId, views);
        }
    }
}
