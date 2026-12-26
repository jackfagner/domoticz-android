package com.google.android.gms.ads.nativead;

import android.content.Context;
import android.util.AttributeSet;
import android.widget.Button;
import android.widget.FrameLayout;
import android.widget.RatingBar;
import android.widget.TextView;

/**
 * Stub of the AdMob NativeAdView. The real class extends FrameLayout and
 * the gnt_*_template_view layouts nest content inside it, so this must be
 * a ViewGroup (FrameLayout) with the XML-inflation constructor.
 */
public class NativeAdView extends FrameLayout {

    public NativeAdView(Context context) {
        super(context);
    }

    public NativeAdView(Context context, AttributeSet attrs) {
        super(context, attrs);
    }

    public void setCallToActionView(Button callToActionView) {
    }

    public void setHeadlineView(TextView primaryView) {
    }

    public void setMediaView(MediaView mediaView) {
    }

    public void setStoreView(TextView secondaryView) {
    }

    public void setAdvertiserView(TextView secondaryView) {
    }

    public void setStarRatingView(RatingBar ratingBar) {
    }

    public void setBodyView(TextView tertiaryView) {
    }

    public void setNativeAd(NativeAd nativeAd) {
    }
}