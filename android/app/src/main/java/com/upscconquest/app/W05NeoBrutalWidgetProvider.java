package com.upscconquest.app;

import android.appwidget.AppWidgetManager;
import android.content.Context;
import android.content.SharedPreferences;
import android.widget.RemoteViews;

/** DESIGN 05 — Neo-Brutalist (2×2 Streak + 2×2 Goal + 4×2 Due Revision) */
public class W05NeoBrutalWidgetProvider extends CSEPrepWidgetBase {
    @Override
    public void onUpdate(Context context, AppWidgetManager awm, int[] ids) {
        SharedPreferences p = getPrefs(context);
        int streak = p.getInt("studyStreak", 0);
        int todayMin = p.getInt("todayMinutes", 0);
        int dailyGoalHours = p.getInt("dailyGoalHours", 8);
        int goalMin = Math.max(1, dailyGoalHours * 60);
        int pct = Math.min(100, Math.round(todayMin * 100f / goalMin));
        int revDue = p.getInt("revisionDueCount", 0);
        String nextTopic = p.getString("nextRevisionTopic", "Spaced Recall");
        String todayHours = String.format(java.util.Locale.US, "%.1f", todayMin / 60f);

        for (int id : ids) {
            RemoteViews v = new RemoteViews(context.getPackageName(), R.layout.widget_w05_brutal);
            v.setTextViewText(R.id.w05_streak_num, streak + "d");
            v.setTextViewText(R.id.w05_goal_num, todayHours + "/" + dailyGoalHours + "h");
            v.setTextViewText(R.id.w05_goal_pct, pct + "% LOGGED");
            v.setProgressBar(R.id.w05_goal_bar, 100, pct, false);
            v.setTextViewText(R.id.w05_rev_left, String.valueOf(revDue));
            v.setTextViewText(R.id.w05_rev_topic, nextTopic);
            v.setOnClickPendingIntent(R.id.w05_root, createDeepLinkPendingIntent(context, "revision", 50));
            v.setOnClickPendingIntent(R.id.w05_btn_done, createDeepLinkPendingIntent(context, "revision", 51));
            awm.updateAppWidget(id, v);
        }
    }
}
