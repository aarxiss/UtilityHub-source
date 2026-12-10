package com.example.utilityhub.models;

public final class TileItem {
    private final String title;
    private final int iconResId;
    private final Class<?> targetActivity;

    public TileItem(String title, int iconResId, Class<?> targetActivity) {
        this.title = title;
        this.iconResId = iconResId;
        this.targetActivity = targetActivity;
    }

    public String getTitle() { return title; }
    public int getIconResId() { return iconResId; }
    public Class<?> getTargetActivity() { return targetActivity; }
}
