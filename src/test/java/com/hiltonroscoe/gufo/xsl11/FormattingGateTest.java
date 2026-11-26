package com.hiltonroscoe.gufo.xsl11;

import com.hiltonroscoe.gufo.harness.Bundled;
import com.hiltonroscoe.gufo.harness.gate.CoverageSpec;
import com.hiltonroscoe.gufo.harness.gate.CqCatalog;
import com.hiltonroscoe.gufo.harness.gate.Gate;
import com.hiltonroscoe.gufo.harness.gate.PublicationTransform;
import com.hiltonroscoe.gufo.harness.gate.SupportOntology;
import org.junit.jupiter.api.Test;

import java.nio.charset.StandardCharsets;
import java.nio.file.Files;
import java.nio.file.Path;
import java.util.List;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertTrue;

/**
 * Formatting vocabulary. The spine is loaded first so its IRI stays the ontology under test.
 * Citations stay out of this closure.
 */
class FormattingGateTest {

    private static final String NS = "https://hiltonroscoe.com/ns/gufo/xslfo#";
    private static final String MARKUP = "https://hiltonroscoe.com/ns/gufo/markup#";
    private static final Path ROOT = Path.of(System.getProperty("project.root", ".")).toAbsolutePath();

    @Test
    void formattingVocabularyPassesTheGate() throws Exception {
        var files = List.of(
                ROOT.resolve("ontology/foundational.ttl"),
                ROOT.resolve("ontology/foundational-abox.ttl"),
                ROOT.resolve("ontology/formatting.ttl"),
                ROOT.resolve("ontology/formatting-abox.ttl"),
                ROOT.resolve("ontology/alignment.ttl"));
        assertEquals(0, PublicationTransform.countSpecQuotes(NS + "specQuote", files));
        for (Path file : files) {
            String text = Files.readString(file, StandardCharsets.UTF_8);
            for (String forbidden : List.of(
                    "https://hiltonroscoe.com/ns/gufo/xslt30#",
                    "https://hiltonroscoe.com/ns/gufo/xml#",
                    "https://hiltonroscoe.com/ns/gufo/citation#",
                    "https://hiltonroscoe.com/ns/gufo/coverage#",
                    "https://hiltonroscoe.com/ns/gufo/xpath10#",
                    "https://hiltonroscoe.com/ns/gufo/xpath31#",
                    "https://hiltonroscoe.com/ns/gufo/xdm#",
                    "https://hiltonroscoe.com/ns/gufo/xpath-functions#",
                    "https://hiltonroscoe.com/ns/gufo/serialization#")) {
                assertFalse(text.contains("owl:imports <" + forbidden + ">"), file + " " + forbidden);
            }
            assertFalse(text.contains("owl:imports <https://hiltonroscoe.com/ns/gufo/coverage#>"), file.toString());
        }

        Path markup = ROOT.resolve("..").resolve("gufo-markup").resolve("ontology").resolve("foundational.ttl")
                .normalize();
        assertTrue(Files.isRegularFile(markup), "sibling markup ontology is required: " + markup);

        var cqs = CqCatalog.read(ROOT.resolve("cq/formatting-cq.ttl"));
        var coverage = new CoverageSpec(
                ROOT.resolve("ontology/clauses.ttl"),
                ROOT.resolve("ontology/coverage.ttl"),
                null, null, null,
                ROOT.resolve("ontology/provisions.tsv"));
        var gate = new Gate(NS, files, List.of(
                new SupportOntology(Bundled.GUFO_IRI, Bundled.gufoOntology()),
                new SupportOntology(MARKUP, markup)),
                List.of(Bundled.gufoShapes()), cqs, coverage);
        var result = gate.run();
        assertTrue(result.passed(), result.report());
    }
}
