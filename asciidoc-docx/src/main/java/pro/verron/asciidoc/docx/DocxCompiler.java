package pro.verron.asciidoc.docx;

import org.docx4j.openpackaging.packages.WordprocessingMLPackage;
import pro.verron.asciidoc.converters.AsciiDocToText;
import pro.verron.asciidoc.core.AsciiDocModel;
import pro.verron.asciidoc.core.AsciiDocParser;

/// DOCX-flavoured entry points (docx4j-typed), moved here from
/// {@code AsciiDocCompiler} when the compiler became docx4j-free.
///
/// Both flavor artifacts carry this exact fully-qualified name:
/// {@code asciidoc-docx} compiles it against docx4j 11,
/// {@code asciidoc-docx17} against docx4j 17. Depend on exactly one.
public final class DocxCompiler {

    private DocxCompiler() {
        throw new IllegalStateException("Utility class");
    }

    /// Compiles the AsciiDoc source text directly to a WordprocessingMLPackage.
    ///
    /// @param asciidoc source text
    /// @return package with rendered content
    public static WordprocessingMLPackage toDocx(String asciidoc) {
        return toDocx(new AsciiDocParser().apply(asciidoc));
    }

    /// Compiles the parsed model to a WordprocessingMLPackage.
    ///
    /// @param model parsed model
    /// @return package with rendered content
    public static WordprocessingMLPackage toDocx(AsciiDocModel model) {
        return new AsciiDocToDocx().apply(model);
    }

    /// Parses a Word document into an [AsciiDocModel], section properties included.
    ///
    /// @param pkg a Word document package
    /// @return parsed model
    public static AsciiDocModel toModel(WordprocessingMLPackage pkg) {
        return toModel(pkg, true);
    }

    /// Parses a Word document into an [AsciiDocModel].
    ///
    /// @param pkg                   a Word document package
    /// @param emitSectionProperties whether to emit `[section-properties]` blocks
    /// @return parsed model
    public static AsciiDocModel toModel(WordprocessingMLPackage pkg, boolean emitSectionProperties) {
        return new DocxToAsciiDoc(pkg, emitSectionProperties).apply(pkg);
    }

    /// Compiles a WordprocessingMLPackage into textual AsciiDoc (section properties included).
    ///
    /// @param pkg a Word document package
    /// @return textual representation
    public static String toAsciidoc(WordprocessingMLPackage pkg) {
        return toAsciidoc(pkg, false);
    }

    /// Converts the given WordprocessingMLPackage into its textual AsciiDoc representation.
    ///
    /// @param pkg          a Word document package
    /// @param skipComments whether to omit comments from the output
    /// @return the textual AsciiDoc representation of the Word document package
    public static String toAsciidoc(WordprocessingMLPackage pkg, boolean skipComments) {
        return toAsciidoc(pkg, skipComments, true);
    }

    /// Converts the given WordprocessingMLPackage into its textual AsciiDoc representation.
    ///
    /// @param pkg                    a Word document package
    /// @param skipComments           whether to omit comments from the output
    /// @param emitSectionProperties  whether to emit a `[section-properties]`
    ///                               block for each section's layout
    /// @return the textual AsciiDoc representation of the Word document package
    public static String toAsciidoc(WordprocessingMLPackage pkg, boolean skipComments,
            boolean emitSectionProperties) {
        var model = toModel(pkg, emitSectionProperties);
        return new AsciiDocToText(skipComments).apply(model);
    }
}
