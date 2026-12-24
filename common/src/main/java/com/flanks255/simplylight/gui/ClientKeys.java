package com.flanks255.simplylight.gui;

import net.minecraft.client.Minecraft;

/** Kept apart from the items so a dedicated server never loads client classes. */
public class ClientKeys {
    public static boolean isShiftDown() {
        return Minecraft.getInstance().hasShiftDown();
    }
}
