package io.github.piotr_janczukowicz.gitlab.graphql.internal;

import static org.assertj.core.api.Assertions.assertThat;

import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabDapFactoryTriggersBuildSelector;
import io.github.piotr_janczukowicz.graphql.internal.SelectorReads;
import io.github.piotr_janczukowicz.testsupport.UnitTest;
import java.time.Instant;
import java.util.ArrayList;
import java.util.List;
import org.junit.jupiter.api.Test;

@UnitTest
class GitLabAiCatalogItemConsumerSoftwareFactorySelectorImplTest {

    private static final String RESPONSE = "{" + "\"definitionUpdateAvailable\":true" + ","
            + "\"lastTriggersBuild\":{\"finishedAt\": \"2024-05-01T10:15:30Z\"}" + "," + "\"mustUpdate\":true" + ","
            + "\"newerVersionAvailable\":true" + "}";

    private static List<Object> readWithArguments(
            final GitLabAiCatalogItemConsumerSoftwareFactorySelectorImpl selector) {
        final List<Object> values = new ArrayList<>();
        values.add(selector.definitionUpdateAvailable());
        values.add(selector.lastTriggersBuild(GitLabDapFactoryTriggersBuildSelector::finishedAt));
        values.add(selector.mustUpdate());
        values.add(selector.newerVersionAvailable());
        return values;
    }

    @Test
    void read_shouldMapEveryField_whenTheResponseHasAllValues() {
        final GitLabAiCatalogItemConsumerSoftwareFactorySelectorImpl selector = SelectorReads.readMapped(
                RESPONSE,
                GitLabAiCatalogItemConsumerSoftwareFactorySelectorImpl::new,
                GitLabAiCatalogItemConsumerSoftwareFactorySelectorImplTest::readWithArguments);

        final List<Object> values = readWithArguments(selector);

        assertThat(values).containsExactly(true, Instant.parse("2024-05-01T10:15:30Z"), true, true);
    }
}
