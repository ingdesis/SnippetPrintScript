package com.snippetsearcher.printscript.validation;

import com.snippetsearcher.printscript.diagnostic.Diagnostic;
import java.util.List;

// Lista vacía = el código es válido.
public record ValidateResponse(List<Diagnostic> diagnostics) {}
