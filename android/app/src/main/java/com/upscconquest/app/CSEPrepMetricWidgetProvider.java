package com.upscconquest.app;

import android.appwidget.AppWidgetManager;
import android.content.Context;
import android.content.SharedPreferences;
import android.widget.RemoteViews;

public class CSEPrepMetricWidgetProvider extends CSEPrepWidgetBase {

    @Override
    public void onUpdate(Context context, AppWidgetManager appWidgetManager, int[] appWidgetIds) {
        SharedPreferences prefs = getPrefs(context);

        int studyStreak = prefs.getInt("studyStreak", 0);
        int todayMinutes = prefs.getInt("todayMinutes", 0);
        int dailyGoalHours = prefs.getInt("dailyGoalHours", 8);
        int revisionDueCount = prefs.getInt("revisionDueCount", 0);
        int tasksCompleted = prefs.getInt("tasksCompleted", 0);
        int tasksTotal = prefs.getInt("tasksTotal", 0);
        int daysToPrelims = prefs.getInt("daysToPrelims", 0);

        for (int appWidgetId : appWidgetIds) {
            RemoteViews views = new RemoteViews(context.getPackageName(), R.layout.widget_streak_tile);

            views.setTextViewText(R.id.widget_tile_streak, studyStreak + "d");
            views.setTextViewText(R.id.widget_tile_prelims, daysToPrelims + "d left");
            views.setTextViewText(R.id.widget_tile_hours, formatMinutes(todayMinutes) + " / " + dailyGoalHours + "h");
            views.setTextViewText(R.id.widget_tile_rev_tasks, revisionDueCount + " due • " + tasksCompleted + "/" + tasksTotal + " tasks");

            views.setOnClickPendingIntent(R.id.widget_tile_root, createDeepLinkPendingIntent(context, "revision", 300));

            appWidgetManager.updateAppWidget(appWidgetId, views);
        }
    }
}
