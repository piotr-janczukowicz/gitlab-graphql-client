package io.github.piotr_janczukowicz.gitlab.graphql.internal;

import static org.assertj.core.api.Assertions.assertThat;

import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabGoogleCloudArtifactRegistryDockerImageSelector;
import io.github.piotr_janczukowicz.graphql.internal.SelectorReads;
import io.github.piotr_janczukowicz.testsupport.UnitTest;
import java.util.ArrayList;
import java.util.List;
import org.junit.jupiter.api.Test;

@UnitTest
class GitLabGoogleCloudArtifactRegistryArtifactSelectorImplTest {

    private static final String RESPONSE =
            "{" + "\"digest\":\"x\"" + "," + "\"__typename\":\"GoogleCloudArtifactRegistryDockerImage\"" + "}";

    private static List<Object> readWithArguments(
            final GitLabGoogleCloudArtifactRegistryArtifactSelectorImpl selector) {
        final List<Object> values = new ArrayList<>();
        values.add(selector.on(
                GitLabGoogleCloudArtifactRegistryDockerImageSelector.class,
                GitLabGoogleCloudArtifactRegistryDockerImageSelector::digest));
        return values;
    }

    @Test
    void read_shouldMapEveryField_whenTheResponseHasAllValues() {
        final GitLabGoogleCloudArtifactRegistryArtifactSelectorImpl selector = SelectorReads.readMapped(
                RESPONSE,
                GitLabGoogleCloudArtifactRegistryArtifactSelectorImpl::new,
                GitLabGoogleCloudArtifactRegistryArtifactSelectorImplTest::readWithArguments);

        final List<Object> values = readWithArguments(selector);

        assertThat(values).containsExactly("x");
    }
}
