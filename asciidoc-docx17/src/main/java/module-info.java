/// Flavor module for docx4j 17. Compiled from the flavor-neutral sources in
/// `asciidoc-docx-sources` (build-helper add-source); exports the same
/// package as `pro.verron.asciidoc.docx` (docx4j 11 flavor) &mdash; the two
/// never coexist, exactly like the docx4j flavors themselves.
///
/// ## Requirements
/// - [pro.verron.asciidoc.core/] &mdash; the AsciiDoc document model
/// - [pro.verron.asciidoc.converters/] &mdash; text conversion utilities
/// - [org.docx4j.core/] &mdash; DOCX reading and writing (transitive)
module pro.verron.asciidoc.docx17 {
    requires org.jspecify;
    requires org.slf4j;

    requires transitive org.docx4j.core;
    requires org.docx4j.generated_objects;
    requires jakarta.xml.bind;

    requires pro.verron.asciidoc.core;
    requires pro.verron.asciidoc.converters;

    exports pro.verron.asciidoc.docx;
    opens pro.verron.asciidoc.docx;
}
