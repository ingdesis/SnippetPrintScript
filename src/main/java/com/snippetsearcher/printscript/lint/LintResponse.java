package com.snippetsearcher.printscript.lint;

import com.snippetsearcher.printscript.diagnostic.Diagnostic;
import java.util.List;

// Cada regla incumplida. Lista vacía = el código cumple todas las reglas activas.
public record LintResponse(List<Diagnostic> diagnostics) {}
