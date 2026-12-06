package io.github.piotr_janczukowicz.gitlab.graphql.internal;

import static org.assertj.core.api.Assertions.assertThat;

import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabGoogleCloudArtifactRegistryDockerImageDetailsSelector;
import io.github.piotr_janczukowicz.graphql.internal.SelectorReads;
import io.github.piotr_janczukowicz.testsupport.UnitTest;
import java.util.ArrayList;
import java.util.List;
import org.junit.jupiter.api.Test;

@UnitTest
class GitLabGoogleCloudArtifactRegistryArtifactDetailsSelectorImplTest {

    private static final String RESPONSE = "{" + "\"artifactRegistryImageUrl\":\"x\"" + ","
            + "\"__typename\":\"GoogleCloudArtifactRegistryDockerImageDetails\"" + "}";

    private static List<Object> readWithArguments(
            final GitLabGoogleCloudArtifactRegistryArtifactDetailsSelectorImpl selector) {
        final List<Object> values = new ArrayList<>();
        values.add(selector.on(
                GitLabGoogleCloudArtifactRegistryDockerImageDetailsSelector.class,
                GitLabGoogleCloudArtifactRegistryDockerImageDetailsSelector::artifactRegistryImageUrl));
        return values;
    }

    @Test
    void read_shouldMapEveryField_whenTheResponseHasAllValues() {
        final GitLabGoogleCloudArtifactRegistryArtifactDetailsSelectorImpl selector = SelectorReads.readMapped(
                RESPONSE,
                GitLabGoogleCloudArtifactRegistryArtifactDetailsSelectorImpl::new,
                GitLabGoogleCloudArtifactRegistryArtifactDetailsSelectorImplTest::readWithArguments);

        final List<Object> values = readWithArguments(selector);

        assertThat(values).containsExactly("x");
    }
}
