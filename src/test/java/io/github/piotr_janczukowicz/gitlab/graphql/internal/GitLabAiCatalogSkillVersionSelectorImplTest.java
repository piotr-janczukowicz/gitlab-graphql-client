package io.github.piotr_janczukowicz.gitlab.graphql.internal;

import static org.assertj.core.api.Assertions.assertThat;

import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabAiCatalogItemSelector;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabUserCoreSelector;
import io.github.piotr_janczukowicz.graphql.internal.SelectorReads;
import io.github.piotr_janczukowicz.testsupport.UnitTest;
import java.time.Instant;
import java.util.ArrayList;
import java.util.List;
import org.junit.jupiter.api.Test;

@UnitTest
class GitLabAiCatalogSkillVersionSelectorImplTest {

    private static final String VALUE_2024_05_01_T10_15_30_Z = "2024-05-01T10:15:30Z";

    private static final String RESPONSE =
            "{" + "\"authorName\":\"x\"" + "," + "\"blobSha\":\"x\"" + "," + "\"commitSha\":\"x\"" + ","
                    + "\"createdAt\":\"2024-05-01T10:15:30Z\"" + "," + "\"createdBy\":{\"active\": true}" + ","
                    + "\"deprecated\":true" + "," + "\"gitRef\":\"x\"" + "," + "\"humanVersionName\":\"x\"" + ","
                    + "\"id\":\"x\"" + "," + "\"item\":{\"createdAt\": \"2024-05-01T10:15:30Z\"}" + ","
                    + "\"path\":\"x\"" + "," + "\"released\":true" + "," + "\"releasedAt\":\"2024-05-01T10:15:30Z\""
                    + "," + "\"updatedAt\":\"2024-05-01T10:15:30Z\"" + "," + "\"versionName\":\"x\"" + "}";

    private static List<Object> readWithArguments(final GitLabAiCatalogSkillVersionSelectorImpl selector) {
        final List<Object> values = new ArrayList<>();
        values.add(selector.authorName());
        values.add(selector.blobSha());
        values.add(selector.commitSha());
        values.add(selector.createdAt());
        values.add(selector.createdBy(GitLabUserCoreSelector::active));
        values.add(selector.deprecated());
        values.add(selector.gitRef());
        values.add(selector.humanVersionName());
        values.add(selector.id());
        values.add(selector.item(GitLabAiCatalogItemSelector::createdAt));
        values.add(selector.path());
        values.add(selector.released());
        values.add(selector.releasedAt());
        values.add(selector.updatedAt());
        values.add(selector.versionName());
        return values;
    }

    @Test
    void read_shouldMapEveryField_whenTheResponseHasAllValues() {
        final GitLabAiCatalogSkillVersionSelectorImpl selector = SelectorReads.readMapped(
                RESPONSE,
                GitLabAiCatalogSkillVersionSelectorImpl::new,
                GitLabAiCatalogSkillVersionSelectorImplTest::readWithArguments);

        final List<Object> values = readWithArguments(selector);

        assertThat(values)
                .containsExactly(
                        "x",
                        "x",
                        "x",
                        Instant.parse(VALUE_2024_05_01_T10_15_30_Z),
                        true,
                        true,
                        "x",
                        "x",
                        "x",
                        Instant.parse(VALUE_2024_05_01_T10_15_30_Z),
                        "x",
                        true,
                        Instant.parse(VALUE_2024_05_01_T10_15_30_Z),
                        Instant.parse(VALUE_2024_05_01_T10_15_30_Z),
                        "x");
    }
}
