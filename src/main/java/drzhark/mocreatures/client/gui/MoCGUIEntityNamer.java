/*
 * GNU GENERAL PUBLIC LICENSE Version 3
 */
package drzhark.mocreatures.client.gui;

import drzhark.mocreatures.MoCConstants;
import drzhark.mocreatures.entity.IMoCEntity;
import drzhark.mocreatures.entity.tameable.IMoCTameable;
import drzhark.mocreatures.network.MoCMessageHandler;
import drzhark.mocreatures.network.message.MoCMessageUpdatePetName;
import net.minecraft.client.gui.GuiGraphics;
import net.minecraft.client.gui.components.Button;
import net.minecraft.client.gui.components.EditBox;
import net.minecraft.client.gui.screens.Screen;
import net.minecraft.network.chat.Component;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.world.entity.Mob;

public class MoCGUIEntityNamer extends Screen {

    private static final ResourceLocation TEXTURE = ResourceLocation.fromNamespaceAndPath(MoCConstants.MOD_ID, "textures/gui/pet_naming.png");

    private final IMoCEntity namedEntity;
    private final String defaultName;
    private EditBox nameInput;
    private final int imageWidth = 256;
    private final int imageHeight = 181;

    public MoCGUIEntityNamer(IMoCEntity entity, String defaultName) {
        super(Component.literal("Choose your Pet's name:"));
        this.namedEntity = entity;
        this.defaultName = defaultName != null ? defaultName : "";
    }

    @Override
    protected void init() {
        super.init();
        int centerY = (this.height - imageHeight) / 2;

        this.nameInput = new EditBox(this.font, this.width / 2 - 75, centerY + 70, 150, 20, Component.literal("Pet Name"));
        this.nameInput.setMaxLength(30);
        this.nameInput.setValue(this.defaultName);
        this.nameInput.setFocused(true);
        this.addRenderableWidget(this.nameInput);
        this.setInitialFocus(this.nameInput);

        this.addRenderableWidget(
                Button.builder(Component.literal("Done"), btn -> updateName())
                        .bounds(this.width / 2 - 75, centerY + 100, 150, 20)
                        .build()
        );
    }

    private void updateName() {
        String petName = this.nameInput.getValue().trim();
        if (!petName.isEmpty()) {
            this.namedEntity.setPetName(petName);
            if (this.namedEntity instanceof Mob mob) {
                MoCMessageHandler.sendToServer(new MoCMessageUpdatePetName(mob.getId(), petName));
            }
        }
        this.onClose();
    }

    @Override
    public void renderBackground(GuiGraphics guiGraphics, int mouseX, int mouseY, float partialTick) {
        super.renderBackground(guiGraphics, mouseX, mouseY, partialTick);
        int centerX = (this.width - imageWidth) / 2;
        int centerY = (this.height - imageHeight) / 2;
        guiGraphics.blit(TEXTURE, centerX, centerY, 0, 0, imageWidth, imageHeight);
    }

    @Override
    public void render(GuiGraphics guiGraphics, int mouseX, int mouseY, float partialTicks) {
        super.render(guiGraphics, mouseX, mouseY, partialTicks);
        int centerY = (this.height - imageHeight) / 2;
        guiGraphics.drawCenteredString(this.font, this.title, this.width / 2, centerY + 30, 0xFFFFFF);
    }

    @Override
    public boolean keyPressed(int keyCode, int scanCode, int modifiers) {
        if (keyCode == 257 || keyCode == 335) { // Enter or Numpad Enter
            updateName();
            return true;
        }
        return super.keyPressed(keyCode, scanCode, modifiers);
    }

    @Override
    public void onClose() {
        super.onClose();
        if (this.namedEntity instanceof IMoCTameable tamed) {
            tamed.playTameEffect(true);
        }
    }
}
