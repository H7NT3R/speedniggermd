package dev.sprintbridge.client;

import net.minecraft.client.Minecraft;
import net.minecraft.client.gui.GuiButton;
import net.minecraft.client.gui.GuiScreen;
import net.minecraft.util.MouseHelper;
import org.lwjgl.input.Keyboard;

/** Fabric replacement for the Forge event handlers (ported December 2026). */
public final class Hooks {
    public static void init() {
        ModAssets.register(); // lang file and texture, without any loader API
        SprintBridge.init();
    }
    public static void key() {
        Minecraft mc=Minecraft.getMinecraft();
        if(Keyboard.getEventKey()==Keyboard.KEY_UP && Keyboard.getEventKeyState() && !Keyboard.isRepeatEvent()
                && mc.currentScreen==null && mc.thePlayer!=null) mc.displayGuiScreen(SpeedTellyScreen.notice());
    }
    public static void tickStart() {
        Minecraft mc=Minecraft.getMinecraft();
        SprintBridge.tickLook();
        SprintBridge.queueUse(mc);
        MovementKeys.update(mc);
    }
    public static void tickEnd() {
        Minecraft mc=Minecraft.getMinecraft();
        SprintBridge.finishUse(mc);
        SprintBridge.nextInputs(mc);
        MovementKeys.update(mc);
    }
    public static void beforeMovement(Object player) {
        Minecraft mc=Minecraft.getMinecraft();
        if(player==mc.thePlayer) SprintBridge.finishUse(mc);
    }
    public static GuiButton menuButton() { return new GuiButton(1628, 3, 3, 20, 16, "ST"); }
    public static void openSettings(GuiScreen parent) {
        Minecraft.getMinecraft().displayGuiScreen(new SpeedTellyScreen(parent));
    }
    private static final class ControlledMouse extends MouseHelper {
        private final MouseHelper original;
        ControlledMouse(MouseHelper original) { this.original=original; }
        @Override public void mouseXYChange() {
            original.mouseXYChange();
            boolean held=SprintBridge.controlsLook();
            deltaX=held ? 0 : original.deltaX;
            deltaY=held ? 0 : original.deltaY;
        }
        @Override public void grabMouseCursor() { original.grabMouseCursor(); deltaX=original.deltaX; deltaY=original.deltaY; }
        @Override public void ungrabMouseCursor() { original.ungrabMouseCursor(); }
    }
    public static void frame(float partialTicks) {
        Minecraft mc=Minecraft.getMinecraft();
        SprintBridge.frameLook(mc,partialTicks);
        MovementKeys.update(mc);
        if (SprintBridge.controlsLook()) {
            if (mc.mouseHelper != null && !(mc.mouseHelper instanceof ControlledMouse))
                mc.mouseHelper = new ControlledMouse(mc.mouseHelper);
        } else if (mc.mouseHelper instanceof ControlledMouse) {
            mc.mouseHelper = ((ControlledMouse) mc.mouseHelper).original;
        }
    }
}
