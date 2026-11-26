# Clause-to-phase map

Extensible Stylesheet Language (XSL) Version 1.1, W3C Recommendation 5 December 2006, `https://www.w3.org/TR/2006/REC-xsl11-20061205/`. Pinned copy: `references/REC-xsl11-20061205.html`. Namespace `https://hiltonroscoe.com/ns/gufo/xslfo#`. Prefix `xslfo`.

The catalog edges are `gufo-markup` and `gufo-xslt30`. An edge is not an import. This ontology encodes the formatting vocabulary. Tree construction is the cited XSLT recommendation. The alignment of DSSSL areas and flow objects is a separate mapping and is not stated.

## Incorporated documents, before any class

| Document | Cited edition | Modeled edition read from the spine | Row |
|---|---|---|---|
| XSLT | XSL Transformations (XSLT). W3C Recommendation. `http://www.w3.org/TR/xslt` | XSL Transformations (XSLT) Version 3.0, W3C Recommendation 8 June 2017. Spine of gufo-xslt30 at `fb3db86aef7b8f7ea6243ddba17ce00bbc6c8b53` | T2. The strings do not name the same edition and date. Citation. Not an import. Not a subclass. No template class is declared |
| XML | XML 1.0, undated `http://www.w3.org/TR/REC-xml/`, or XML 1.1, undated `http://www.w3.org/TR/xml11/` | XML 1.0 (Fifth Edition, 26 November 2008) | T2. Alternative, not one modeled edition. Citation and `markup:alignsWith`. This owner axiom is false: `xml1:Element` has qualified cardinality 1 on `xml1:hasElementType` toward `xml1:ElementType`. Not a subclass |
| Namespaces | Namespaces in XML, undated, or Namespaces in XML 1.1, undated | not a single modeled edition | T2. Citation. Not an import |
| XPath | XML Path Language. W3C Recommendation. `http://www.w3.org/TR/xpath` | not that undated entry | Citation. Property expressions stay here. Not an import |
| XSL 1.0 | Extensible Stylesheet Language (XSL) Version 1.0, 15 October 2001 | no repository | Citation. Earlier edition. Not an import |
| DSSSL | ISO/IEC 10179:1996 | not used | Citation. The area and flow-object alignment is not stated. Not an import |
| CSS2 | CSS2 as amended by the errata of 2001-04-04 | no CSS ontology is imported | Citation. Areas are not CSS boxes |
| markup | middle ontology, no W3C edition string in the spine at `ac634429519e0faaa2694a15ba7a7b34f2f21e51` | the same ontology text as the lock pin `9cd022461ae88ef8bef2cfca6b50bdcbe718b3d5` except upstream pins | Import. No owner axiom is false |

Pins of the generated repository: coverage `19796f63140573fccad9bebe2a8a2bc4ac0a22b3`, harness `56e542d3e188f9cc96c2591f2ba8a86360cf2f1b`, markup `9cd022461ae88ef8bef2cfca6b50bdcbe718b3d5`, citation `09188169fc5d1fd5596756476b2408605254b265`.

## Phases

| Phase | Module | What it holds |
|---|---|---|
| P1 | `ontology/foundational.ttl` | Spine. Imports gUFO and markup. No domain class |
| P2 | `ontology/formatting.ttl` | Formatting vocabulary. 81 formatting objects and 272 properties. Areas, traits, refinement stages, and conformance |

Leaves: 391 encoded, 136 recorded. The enumeration is `ontology/clauses.ttl`. Coverage is `ontology/coverage.ttl`. Every leaf is `owningPhase "P2"`. Parents that only group children are not leaves, except the vocabulary introductions named in the manifest.

A formatting object is an object. A formatting property is a quality of that object. An area is an object produced by a formatting run. The run is an event. The processor is not the event. The recommendation is not the vocabulary.

Section 6.8.1.1.2 names an HTML element in an example. That element is not a formatting property. The strings `merge` and `leave-separate` are lexical values of `merge-pages-across-index-key-references`, `merge-ranges-across-index-key-references`, and `merge-sequential-page-numbers` (7.24.4 through 7.24.6). They are not formatting properties. Sections 7.12.1 through 7.12.4 name the margin properties already encoded in 7.11.1 through 7.11.4. Sections 7.13.1 through 7.13.4 name the edge properties already encoded in 7.6.2 through 7.6.5. One property is one class.

`xslfo:FormattingObjectType` and `xslfo:FormattingPropertyType` and `xslfo:AreaType` are `gufo:Type` classes. Each uses `gufo:categorizes`. Each specific object, property, and area class is an instance of its type and a subclass of the categorized class.

Recorded leaves name an expressivity limit or a missing owner. Tree-construction leaves name the undated XSLT edition. Layout, refinement, and expression evaluation name an OWL 2 DL limit. XSL 1.0 names the missing repository of that earlier edition.
