package me.aap.fermata.ui.fragment;

import android.content.Context;
import android.graphics.drawable.Drawable;
import androidx.annotation.DrawableRes;
import androidx.annotation.Nullable;
import androidx.core.content.ContextCompat;
import me.aap.fermata.R;

/** SEAT Black Edition: provides dedicated full-color artwork for every dashboard feature. */
public final class DashboardArtwork {
    private DashboardArtwork() {
    }

    @Nullable
    public static Drawable hero(Context context, @Nullable AddonUiMetadata.Role role) {
        @DrawableRes int res;
        if (role == AddonUiMetadata.Role.TV) {
            res = R.drawable.seat_hero_tv;
        } else if (role == AddonUiMetadata.Role.YOUTUBE) {
            res = R.drawable.seat_hero_youtube;
        } else {
            res = R.drawable.seat_hero_mirror;
        }
        return ContextCompat.getDrawable(context, res);
    }

    @Nullable
    public static Drawable icon(Context context, int destination,
            @Nullable AddonUiMetadata.Role role) {
        @DrawableRes int res = 0;
        if (role == AddonUiMetadata.Role.YOUTUBE) res = R.drawable.seat_icon_youtube;
        else if (role == AddonUiMetadata.Role.TV) res = R.drawable.seat_icon_tv;
        else if (role == AddonUiMetadata.Role.RADIO) res = R.drawable.seat_icon_radio;
        else if (role == AddonUiMetadata.Role.PODCAST) res = R.drawable.seat_icon_podcast;
        else if (role == AddonUiMetadata.Role.WEB) res = R.drawable.seat_icon_web;
        else if (role == AddonUiMetadata.Role.AUDIOBOOK) res = R.drawable.seat_icon_audiobook;
        else if (role == AddonUiMetadata.Role.STREMIO) res = R.drawable.seat_icon_stremio;
        else if (destination == R.id.dashboard_mirror_action) res = R.drawable.seat_icon_mirror;
        else if (destination == R.id.dashboard_dem_tv_action) res = R.drawable.seat_icon_live_tv;
        else if (destination == R.id.dashboard_windasist_action) res = R.drawable.seat_icon_web;
        else if (destination == R.id.folders_fragment) res = R.drawable.seat_icon_folders;
        else if (destination == R.id.favorites_fragment) res = R.drawable.seat_icon_favorites;
        else if (destination == R.id.recent_fragment) res = R.drawable.seat_icon_recent;
        else if (destination == R.id.playlists_fragment) res = R.drawable.seat_icon_playlists;
        return res == 0 ? null : ContextCompat.getDrawable(context, res);
    }
}
