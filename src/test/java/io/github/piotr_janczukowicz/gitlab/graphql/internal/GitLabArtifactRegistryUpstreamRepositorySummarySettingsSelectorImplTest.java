package io.github.piotr_janczukowicz.gitlab.graphql.internal;

import static org.assertj.core.api.Assertions.assertThat;

import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabArtifactRegistryHealthStatus;
import io.github.piotr_janczukowicz.graphql.internal.SelectorReads;
import io.github.piotr_janczukowicz.testsupport.UnitTest;
import java.util.ArrayList;
import java.util.List;
import org.junit.jupiter.api.Test;

@UnitTest
class GitLabArtifactRegistryUpstreamRepositorySummarySettingsSelectorImplTest {

    private static final String RESPONSE = "{" + "\"lastHealthStatus\":\"UNKNOWN\"" + "," + "\"url\":\"x\"" + "}";

    private static List<Object> readWithArguments(
            final GitLabArtifactRegistryUpstreamRepositorySummarySettingsSelectorImpl selector) {
        final List<Object> values = new ArrayList<>();
        values.add(selector.lastHealthStatus());
        values.add(selector.url());
        return values;
    }

    @Test
    void read_shouldMapEveryField_whenTheResponseHasAllValues() {
        final GitLabArtifactRegistryUpstreamRepositorySummarySettingsSelectorImpl selector = SelectorReads.readMapped(
                RESPONSE,
                GitLabArtifactRegistryUpstreamRepositorySummarySettingsSelectorImpl::new,
                GitLabArtifactRegistryUpstreamRepositorySummarySettingsSelectorImplTest::readWithArguments);

        final List<Object> values = readWithArguments(selector);

        assertThat(values).containsExactly(GitLabArtifactRegistryHealthStatus.UNKNOWN, "x");
    }
}
