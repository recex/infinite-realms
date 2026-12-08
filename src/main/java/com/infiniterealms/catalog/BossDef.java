package com.infiniterealms.catalog;

/**
 * Chefe. "dimensionId" e a dimensao onde ele vive. O documento nomeia os 8 chefes mas NAO define raridade nem dimensao de cada
 * um: o vinculo aqui e uma proposta por tema (Rei das Chamas -> Reino Infernal, etc.) e pode ser corrigido sem afetar o resto.
 * "phases" so e exigido como minimo: os Supremo Divino (Tempo e Nuclear) tem multiplas fases por regra do documento.
 */
public record BossDef(String id, String name, String title, String dimensionId, int phases, boolean supremeDivine) {}
