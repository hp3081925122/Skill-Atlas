package com.hp.skillatlas.client.ui;

public final class Ui {
    private static boolean held(int left, int right) {
        return com.mojang.blaze3d.platform.InputConstants.isKeyDown(left)
                || com.mojang.blaze3d.platform.InputConstants.isKeyDown(right);
    }

    public static boolean hasShiftDown() {
        return held(com.mojang.blaze3d.platform.InputConstants.KEY_LSHIFT, com.mojang.blaze3d.platform.InputConstants.KEY_RSHIFT);
    }

    public static boolean hasAltDown() {
        return held(com.mojang.blaze3d.platform.InputConstants.KEY_LALT, com.mojang.blaze3d.platform.InputConstants.KEY_RALT);
    }

    public static boolean hasControlDown() {
        return net.minecraft.client.input.InputQuirks.REPLACE_CTRL_KEY_WITH_CMD_KEY
                ? held(com.mojang.blaze3d.platform.InputConstants.KEY_LGUI, com.mojang.blaze3d.platform.InputConstants.KEY_RGUI)
                : held(com.mojang.blaze3d.platform.InputConstants.KEY_LCONTROL, com.mojang.blaze3d.platform.InputConstants.KEY_RCONTROL);
    }

    public static Widget focus;
    public static Widget capture;
    public static Widget hoverOwner;
    public static double mouseX;
    public static double mouseY;

    private Ui() {
    }

    public static void focus(Widget w) {
        if (focus == w) {
            return;
        }
        Widget old = focus;
        focus = w;
        if (old != null) {
            old.focusLost();
        }
    }

    public static boolean focused(Widget w) {
        return focus == w;
    }

    public static boolean hoverAllowed(Widget w) {
        return hoverOwner == null || hoverOwner == w || capture == w;
    }

    public static void reset() {
        focus = null;
        capture = null;
        hoverOwner = null;
    }
}
