package com.sva.launcher;

import android.app.Activity;
import android.app.Application;
import android.os.Bundle;

import java.util.HashSet;
import java.util.Set;

public final class SvaApplication extends Application implements Application.ActivityLifecycleCallbacks {
    private GuideReminders guideReminders;
    private final Set<Activity> activeIptvPlayers = new HashSet<>();

    @Override public void onCreate() {
        super.onCreate();
        AppLanguage.initialize(this);
        guideReminders = new GuideReminders(this);
        registerActivityLifecycleCallbacks(this);
    }

    GuideReminders guideReminders() { return guideReminders; }

    boolean isIptvPlaybackActive() { return !activeIptvPlayers.isEmpty(); }

    void setIptvPlaybackActive(Activity activity, boolean active) {
        if (active) activeIptvPlayers.add(activity);
        else activeIptvPlayers.remove(activity);
    }

    @Override public void onConfigurationChanged(android.content.res.Configuration config) {
        super.onConfigurationChanged(config);
        AppLanguage.invalidate();
        AppLanguage.sync(this);
    }

    @Override public void onActivityResumed(Activity activity) { AppLanguage.sync(this); guideReminders.onResumed(activity); }
    @Override public void onActivityPaused(Activity activity) { guideReminders.onPaused(activity); }
    @Override public void onActivityCreated(Activity activity, Bundle state) { }
    @Override public void onActivityStarted(Activity activity) { }
    @Override public void onActivityStopped(Activity activity) { }
    @Override public void onActivitySaveInstanceState(Activity activity, Bundle state) { }
    @Override public void onActivityDestroyed(Activity activity) { }
}
