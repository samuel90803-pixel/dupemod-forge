package com.exemplo.dupemod.client;

import com.mojang.blaze3d.vertex.PoseStack;
import net.minecraft.client.Minecraft;
import net.minecraft.client.gui.components.AbstractSliderButton;
import net.minecraft.client.gui.components.Button;
import net.minecraft.client.gui.screens.Screen;
import net.minecraft.network.chat.Component;
import net.minecraft.network.chat.TextComponent;
import net.minecraft.world.item.ItemStack;

public class DupeScreen extends Screen {
    private static final int COR_FUNDO = -435023342;
    private static final int COR_TITULO = -7258654;
    private static final int COR_BORDA = -14013910;
    private static final int LARGURA = 200;
    private static final int ALTURA = 162;

    private int vezes = 1;
    private int px;
    private int py;
    private SliderQuantidade slider;

    public DupeScreen() {
        super(new TextComponent("DupeMod"));
    }

    @Override
    protected void init() {
        px = (width - LARGURA) / 2;
        py = (height - ALTURA) / 2;

        slider = new SliderQuantidade(px + 10, py + 58, 180, 20);
        addRenderableWidget(slider);

        int[] atalhos = {1, 5, 10, 64};
        for (int i = 0; i < atalhos.length; i++) {
            int n = atalhos[i];
            addRenderableWidget(new BotaoMeteor(px + 10 + i * 46, py + 84, 42, 18,
                new TextComponent(n + "x"), b -> slider.definir(n)));
        }
        addRenderableWidget(new BotaoMeteor(px + 10, py + 110, 180, 20,
            new TextComponent("Duplicar item da mão"), b -> enviarDuplicacao()));
        addRenderableWidget(new BotaoMeteor(px + 10, py + 134, 180, 20,
            new TextComponent("Fechar"), b -> onClose()));
    }

    private void enviarDuplicacao() {
        Minecraft mc = Minecraft.getInstance();
        if (mc.player != null && !mc.player.getMainHandItem().isEmpty()) {
            mc.player.chat("/dupe " + vezes);
        }
    }

    @Override
    public void render(PoseStack pose, int mouseX, int mouseY, float delta) {
        fill(pose, px - 1, py - 1, px + LARGURA + 1, py + ALTURA + 1, COR_BORDA);
        fill(pose, px, py, px + LARGURA, py + ALTURA, COR_FUNDO);
        fill(pose, px, py, px + LARGURA, py + 24, COR_TITULO);
        font.draw(pose, "Duplicação", px + 8, py + 8, -1);

        ItemStack item = minecraft.player != null ? minecraft.player.getMainHandItem() : ItemStack.EMPTY;
        fill(pose, px + 10, py + 30, px + LARGURA - 10, py + 52, -15066598);
        if (item.isEmpty()) {
            font.draw(pose, "Nenhum item na mão", px + 16, py + 37, -7829368);
        } else {
            itemRenderer.renderAndDecorateItem(item, px + 14, py + 32);
            font.draw(pose, item.getHoverName(), px + 36, py + 37, -1);
        }
        super.render(pose, mouseX, mouseY, delta);
    }

    @Override
    public boolean isPauseScreen() {
        return false;
    }

    private static class BotaoMeteor extends Button {
        BotaoMeteor(int x, int y, int w, int h, Component texto, OnPress acao) {
            super(x, y, w, h, texto, acao);
        }

        @Override
        public void renderButton(PoseStack pose, int mouseX, int mouseY, float delta) {
            fill(pose, x, y, x + width, y + height, isHoveredOrFocused() ? -12961222 : -14540254);
            fill(pose, x, y + height - 1, x + width, y + height, COR_TITULO);
            drawCenteredString(pose, Minecraft.getInstance().font, getMessage(),
                x + width / 2, y + (height - 8) / 2, -1);
        }
    }

    private class SliderQuantidade extends AbstractSliderButton {
        SliderQuantidade(int x, int y, int w, int h) {
            super(x, y, w, h, TextComponent.EMPTY, (vezes - 1) / 63.0);
            updateMessage();
        }

        void definir(int n) {
            vezes = Math.max(1, Math.min(64, n));
            value = (vezes - 1) / 63.0;
            updateMessage();
        }

        @Override
        protected void updateMessage() {
            setMessage(new TextComponent("Quantidade: " + vezes));
        }

        @Override
        protected void applyValue() {
            vezes = 1 + (int) Math.round(value * 63.0);
            updateMessage();
        }

        @Override
        public void renderButton(PoseStack pose, int mouseX, int mouseY, float delta) {
            fill(pose, x, y, x + width, y + height, -14540254);
            fill(pose, x, y, x + (int) (width * value), y + height, COR_TITULO);
            drawCenteredString(pose, Minecraft.getInstance().font, getMessage(),
                x + width / 2, y + (height - 8) / 2, -1);
        }
    }
}
