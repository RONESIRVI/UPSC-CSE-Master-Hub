package com.upscconquest.app;

import android.appwidget.AppWidgetManager;
import android.content.Context;
import android.content.SharedPreferences;
import android.widget.RemoteViews;

/** DESIGN 09 — Material You Monet (4×2 Pastel: Revision Due + Weekly Goal + CTA) */
public class W09MaterialWidgetProvider extends CSEPrepWidgetBase {
    @Override
    public void onUpdate(Context context, AppWidgetManager awm, int[] ids) {
        SharedPreferences p = getPrefs(context);
        int revDue = p.getInt("revisionDueCount", 0);
        String nextTopic = p.getString("nextRevisionTopic", "Polity & IR");
        int todayMin = p.getInt("todayMinutes", 0);
        int dailyGoalHours = p.getInt("dailyGoalHours", 8);
        int goalMin = Math.max(1, dailyGoalHours * 60);
        int remaining = Math.max(0, goalMin - todayMin);
        int streak = p.getInt("studyStreak", 0);

        for (int id : ids) {
            RemoteViews v = new RemoteViews(context.getPackageName(), R.layout.widget_w09_material);
            v.setTextViewText(R.id.w09_day_counter, "Day " + streak + "/365");
            v.setTextViewText(R.id.w09_rev_topic, nextTopic);
            v.setTextViewText(R.id.w09_rev_pending, revDue + " Topics Pending");
            v.setTextViewText(R.id.w09_weekly_left, formatMinutes(remaining) + " Left");
            v.setTextViewText(R.id.w09_weekly_done, formatMinutes(todayMin) + " / " + dailyGoalHours + "h Done");
            v.setOnClickPendingIntent(R.id.w09_root, createDeepLinkPendingIntent(context, "revision", 90));
            v.setOnClickPendingIntent(R.id.w09_btn_cta, createDeepLinkPendingIntent(context, "revision", 91));
            awm.updateAppWidget(id, v);
        }
    }
}
