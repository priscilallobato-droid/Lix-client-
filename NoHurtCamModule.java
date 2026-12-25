package br.com.lixclient.module.impl;

import br.com.lixclient.module.Module;

/**
 * A implementação visual de No Hurt Cam é feita pelo hook de câmera da versão-alvo.
 * Mantido como módulo separado para ligar/desligar pela GUI.
 */
public class NoHurtCamModule extends Module {
    public NoHurtCamModule() { super("No Hurt Cam", "Remove o balanço da câmera ao receber dano"); }
}
