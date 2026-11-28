package ejercicio1.modelo;

import java.util.List;

/** Compra realizada: queda guardada en el historial. */
public record Compra(int numero, List<LineaCarrito> lineas, Resumen resumen) { }
