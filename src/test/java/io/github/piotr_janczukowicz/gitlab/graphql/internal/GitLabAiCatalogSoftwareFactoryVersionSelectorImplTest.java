package io.github.piotr_janczukowicz.gitlab.graphql.internal;

import static org.assertj.core.api.Assertions.assertThat;

import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabAiCatalogItemSelector;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabAiCatalogSoftwareFactoryConfigurationSelector;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabUserCoreSelector;
import io.github.piotr_janczukowicz.graphql.internal.SelectorReads;
import io.github.piotr_janczukowicz.testsupport.UnitTest;
import java.time.Instant;
import java.util.ArrayList;
import java.util.List;
import org.junit.jupiter.api.Test;

@UnitTest
class GitLabAiCatalogSoftwareFactoryVersionSelectorImplTest {

    private static final String VALUE_2024_05_01_T10_15_30_Z = "2024-05-01T10:15:30Z";

    private static final String RESPONSE = "{" + "\"configuration\":{\"definitionVersion\": 1}" + ","
            + "\"createdAt\":\"2024-05-01T10:15:30Z\"" + "," + "\"createdBy\":{\"active\": true}" + ","
            + "\"definition\":\"x\"" + "," + "\"deprecated\":true" + "," + "\"humanVersionName\":\"x\"" + ","
            + "\"id\":\"x\"" + "," + "\"item\":{\"createdAt\": \"2024-05-01T10:15:30Z\"}" + "," + "\"released\":true"
            + "," + "\"releasedAt\":\"2024-05-01T10:15:30Z\"" + "," + "\"updatedAt\":\"2024-05-01T10:15:30Z\"" + ","
            + "\"versionName\":\"x\"" + "}";

    private static List<Object> readWithArguments(final GitLabAiCatalogSoftwareFactoryVersionSelectorImpl selector) {
        final List<Object> values = new ArrayList<>();
        values.add(selector.configuration(GitLabAiCatalogSoftwareFactoryConfigurationSelector::definitionVersion));
        values.add(selector.createdAt());
        values.add(selector.createdBy(GitLabUserCoreSelector::active));
        values.add(selector.definition());
        values.add(selector.deprecated());
        values.add(selector.humanVersionName());
        values.add(selector.id());
        values.add(selector.item(GitLabAiCatalogItemSelector::createdAt));
        values.add(selector.released());
        values.add(selector.releasedAt());
        values.add(selector.updatedAt());
        values.add(selector.versionName());
        return values;
    }

    @Test
    void read_shouldMapEveryField_whenTheResponseHasAllValues() {
        final GitLabAiCatalogSoftwareFactoryVersionSelectorImpl selector = SelectorReads.readMapped(
                RESPONSE,
                GitLabAiCatalogSoftwareFactoryVersionSelectorImpl::new,
                GitLabAiCatalogSoftwareFactoryVersionSelectorImplTest::readWithArguments);

        final List<Object> values = readWithArguments(selector);

        assertThat(values)
                .containsExactly(
                        1,
                        Instant.parse(VALUE_2024_05_01_T10_15_30_Z),
                        true,
                        "x",
                        true,
                        "x",
                        "x",
                        Instant.parse(VALUE_2024_05_01_T10_15_30_Z),
                        true,
                        Instant.parse(VALUE_2024_05_01_T10_15_30_Z),
                        Instant.parse(VALUE_2024_05_01_T10_15_30_Z),
                        "x");
    }
}
