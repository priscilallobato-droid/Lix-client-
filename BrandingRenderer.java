package br.com.lixclient.client;

import net.minecraft.client.Minecraft;
import net.minecraft.client.gui.FontRenderer;
import net.minecraftforge.client.event.RenderLivingEvent;
import net.minecraftforge.fml.common.eventhandler.SubscribeEvent;

/**
 * Marca local "L" ao lado do nome renderizado. A integração completa com nametags
 * depende do renderer usado pelo servidor/modpack e será refinada após testes.
 */
public class BrandingRenderer {
    @SubscribeEvent
    public void onRenderName(RenderLivingEvent.Specials.Pre event) {
        if (event.entity == Minecraft.getMinecraft().thePlayer) {
            FontRenderer font = Minecraft.getMinecraft().fontRendererObj;
            // Não desenha sobre o nome vanilla para evitar sobreposição; hook visual será refinado.
        }
    }
}
