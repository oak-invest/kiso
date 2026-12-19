package com.oakinvest.kiso.core.v0_3;

import com.oakinvest.kiso.core.BaseTest;
import com.oakinvest.kiso.core.loader.KnowledgeBundleLoader;
import com.oakinvest.kiso.core.model.markdown.MarkdownFile;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.io.TempDir;

import java.io.IOException;
import java.nio.file.Path;

import static org.assertj.core.api.Assertions.assertThat;

@DisplayName("OKF 0.3 bundle loading")
class KnowledgeBundleLoadingTest extends BaseTest {

    @Test
    @DisplayName("Skip Markdown files without frontmatter or a non-empty type")
    void skipNonConceptMarkdownFiles(@TempDir Path directory) throws IOException {
        createMarkdownFile(directory, "README.md", "# Readme");
        createMarkdownFile(directory, "AGENTS.md", "---\ntitle: Instructions\n---\n");
        createMarkdownFile(directory, "notes/CONTRIBUTING.md", "---\ntype: ''\n---\n");
        createMarkdownFile(directory, "notes/SKILL.md", "---\ntype: null\n---\n");
        createMarkdownFile(directory, "notes/blank.md", "---\ntype: '  '\n---\n");
        createMarkdownFile(directory, "notes/README.md", "---\ntype: Reference\n---\n");
        createMarkdownFile(directory, "concept.md", "---\ntype: Concept\n---\n");
        createMarkdownFile(directory, "index.md", "# Index");
        createMarkdownFile(directory, "notes/log.md", "# Log");

        var bundle = KnowledgeBundleLoader.load(directory);

        assertThat(bundle.markdownFiles())
                .extracting(MarkdownFile::relativePath)
                .containsExactlyInAnyOrder(Path.of("concept.md"), Path.of("index.md"),
                        Path.of("notes/README.md"), Path.of("notes/log.md"));
    }
}
