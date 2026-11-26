# gUFO-XSL 1.1

gUFO ontology of the formatting vocabulary in Extensible Stylesheet Language (XSL) Version 1.1, W3C Recommendation 5 December 2006, `https://www.w3.org/TR/2006/REC-xsl11-20061205/`. Namespace `https://hiltonroscoe.com/ns/gufo/xslfo#`. Turtle prefix `xslfo`.

XSL 1.1 is XSLT tree construction plus this formatting vocabulary. Tree construction is the bibliographic XSLT recommendation, which is undated. gufo-xslt30 models XSLT 3.0 of 8 June 2017. Those editions differ, so this ontology cites XSLT 3.0 and does not import it. XSL 1.0 of 15 October 2001 is an earlier edition and is cited, not imported. The alignment of DSSSL areas and flow objects is not stated.

The catalog edges are `gufo-markup` and `gufo-xslt30`. The spine imports gUFO and `https://hiltonroscoe.com/ns/gufo/markup#`.

The gate is `com.hiltonroscoe.gufo:gufo-harness`. Pinned copy: `references/REC-xsl11-20061205.html`. Clause map: `docs/clause-map.md`.

```powershell
.\ci\gate.ps1
```

On JDK 21 the compiler property can be overridden without editing the POM: `-Dmaven.compiler.release=21`.
