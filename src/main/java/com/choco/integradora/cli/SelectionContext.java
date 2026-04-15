package com.choco.integradora.cli;

import lombok.Getter;

@Getter
public class SelectionContext {
    private Long loteId;
    private Long nfId;
    private Long itemId;

    public void useLote(Long loteId) {
        this.loteId = loteId;
        this.nfId = null;
        this.itemId = null;
    }

    public void useNf(Long nfId) {
        this.nfId = nfId;
        this.itemId = null;
    }

    public void useItem(Long itemId) {
        this.itemId = itemId;
    }

    public void clear() {
        this.loteId = null;
        this.nfId = null;
        this.itemId = null;
    }

    public void clearItem() {
        this.itemId = null;
    }

    public void clearNfAndItem() {
        this.nfId = null;
        this.itemId = null;
    }

    public String describe() {
        return "lote=" + loteId + ", nf=" + nfId + ", item=" + itemId;
    }
}