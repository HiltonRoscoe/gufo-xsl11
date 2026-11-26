package com.hiltonroscoe.gufo.xsl11;

import com.hiltonroscoe.gufo.harness.Bundled;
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
 * Citation record. It imports the citation vocabulary and markup.
 * It does not import the spine, XSLT 3.0, or XML.
 */
class CitationGateTest {

    private static final String NS = "https://hiltonroscoe.com/ns/gufo/xslfo#";
    private static final String MARKUP = "https://hiltonroscoe.com/ns/gufo/markup#";
    private static final String CITATION = "https://hiltonroscoe.com/ns/gufo/citation#";
    private static final Path ROOT = Path.of(System.getProperty("project.root", ".")).toAbsolutePath();

    @Test
    void citationsPassTheGate() throws Exception {
        var files = List.of(ROOT.resolve("ontology/citations.ttl"));
        assertEquals(0, PublicationTransform.countSpecQuotes(NS + "specQuote", files));
        String text = Files.readString(files.get(0), StandardCharsets.UTF_8);
        assertTrue(text.contains("owl:imports"), text);
        assertTrue(text.contains("<" + CITATION + ">"), text);
        assertTrue(text.contains("<" + MARKUP + ">"), text);
        for (String forbidden : List.of(
                NS,
                "https://hiltonroscoe.com/ns/gufo/xslt30#",
                "https://hiltonroscoe.com/ns/gufo/xml#",
                "https://hiltonroscoe.com/ns/gufo/coverage#")) {
            assertFalse(text.contains("owl:imports <" + forbidden + ">"), forbidden);
        }

        Path markup = ROOT.resolve("..").resolve("gufo-markup").resolve("ontology").resolve("foundational.ttl")
                .normalize();
        Path citation = ROOT.resolve("..").resolve("gufo-citation").resolve("ontology").resolve("gufo-citation.ttl")
                .normalize();
        assertTrue(Files.isRegularFile(markup), markup.toString());
        assertTrue(Files.isRegularFile(citation), citation.toString());

        var cqs = CqCatalog.read(ROOT.resolve("cq/citations-cq.ttl"));
        var gate = new Gate(NS, files, List.of(
                new SupportOntology(Bundled.GUFO_IRI, Bundled.gufoOntology()),
                new SupportOntology(MARKUP, markup),
                new SupportOntology(CITATION, citation)),
                List.of(Bundled.gufoShapes()), cqs, null);
        var result = gate.run();
        assertTrue(result.passed(), result.report());
    }
}
