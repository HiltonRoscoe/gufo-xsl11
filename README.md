# gUFO-XSL 1.1

gUFO ontology of the formatting vocabulary in Extensible Stylesheet Language (XSL) Version 1.1, W3C Recommendation 5 December 2006, `https://www.w3.org/TR/2006/REC-xsl11-20061205/`. Namespace `https://hiltonroscoe.com/ns/gufo/xslfo#`. Turtle prefix `xslfo`.

XSL 1.1 is XSLT tree construction plus this formatting vocabulary. Tree construction is the bibliographic XSLT recommendation, which is undated. gufo-xslt30 models XSLT 3.0 of 8 June 2017. Those editions differ, so this ontology cites XSLT 3.0 and does not import it. XSL 1.0 of 15 October 2001 is an earlier edition and is cited, not imported. The alignment of DSSSL areas and flow objects is not stated.

The catalog edges are `gufo-markup` and `gufo-xslt30`. The spine imports gUFO and `https://hiltonroscoe.com/ns/gufo/markup#`.

The gate is `com.hiltonroscoe.gufo:gufo-harness`. Pinned copy: `references/REC-xsl11-20061205.html`. Clause map: `docs/clause-map.md`.

## Event-B

Behavioral transitions of the pinned edition are Camille text under `eventb/`. The closure document is `ontology/formatting.ttl` (`https://hiltonroscoe.com/ns/gufo/xslfo#formatting`), which imports gUFO and markup. A carrier is a class in that closure. Tree construction stays the cited XSLT edition and is not a carrier. The registry imports `https://hiltonroscoe.com/ns/gufo/eventb-coverage#` and is not part of the reasoned ontology. The Event-B workflow discharges the proofs. Rodin saves are not committed.

```powershell
.\ci\gate.ps1
```

On JDK 21 the compiler property can be overridden without editing the POM: `-Dmaven.compiler.release=21`.
