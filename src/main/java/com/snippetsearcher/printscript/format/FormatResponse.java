package com.snippetsearcher.printscript.format;

import com.snippetsearcher.printscript.diagnostic.Diagnostic;
import java.util.List;

// content: el código formateado. Si el formateador falló, el código sin
// cambios, y diagnostics dice por qué.
public record FormatResponse(String content, List<Diagnostic> diagnostics) {}
