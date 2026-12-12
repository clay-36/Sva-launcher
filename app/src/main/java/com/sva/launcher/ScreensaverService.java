package com.sva.launcher;

import android.service.dreams.DreamService;

/** Selected by Android TV under its system Screensaver / Ambient settings. */
public final class ScreensaverService extends DreamService {
    @Override protected void attachBaseContext(android.content.Context base) {
        super.attachBaseContext(AppLanguage.wrap(base));
    }
    private ScreensaverContent slideshow;
    private boolean dreaming;
    @Override public void onConfigurationChanged(android.content.res.Configuration config) {
        super.onConfigurationChanged(config);
        if (!dreaming) return;
        if (slideshow != null) slideshow.stop();
        slideshow = new ScreensaverContent(AppLanguage.wrap(this));
        setContentView(slideshow);
        slideshow.start();
    }
    @Override public void onDreamingStarted() {
        super.onDreamingStarted();
        if (((SvaApplication) getApplication()).isIptvPlaybackActive()) {
            finish();
            return;
        }
        dreaming = true;
        setInteractive(false);
        setFullscreen(true);
        setScreenBright(false);
        slideshow = new ScreensaverContent(this);
        setContentView(slideshow);
        slideshow.start();
    }
    @Override public void onDreamingStopped() {
        dreaming = false;
        if (slideshow != null) slideshow.stop();
        slideshow = null;
        super.onDreamingStopped();
    }
    @Override public void onDetachedFromWindow() {
        if (slideshow != null) slideshow.stop();
        slideshow = null;
        super.onDetachedFromWindow();
    }
}
