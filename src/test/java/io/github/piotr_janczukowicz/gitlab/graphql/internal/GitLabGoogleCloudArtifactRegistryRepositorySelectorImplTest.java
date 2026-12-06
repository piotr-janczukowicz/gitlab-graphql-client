package io.github.piotr_janczukowicz.gitlab.graphql.internal;

import static org.assertj.core.api.Assertions.assertThat;

import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabGoogleCloudArtifactRegistryArtifactsSort;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabGoogleCloudArtifactRegistryDockerImageSelector;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabGoogleCloudArtifactRegistryRepositoryArtifactsFilterBuilder;
import io.github.piotr_janczukowicz.graphql.Connection;
import io.github.piotr_janczukowicz.graphql.Paging;
import io.github.piotr_janczukowicz.graphql.internal.SelectorReads;
import io.github.piotr_janczukowicz.testsupport.UnitTest;
import java.util.ArrayList;
import java.util.List;
import org.junit.jupiter.api.Test;

@UnitTest
class GitLabGoogleCloudArtifactRegistryRepositorySelectorImplTest {

    private static final String RESPONSE = "{" + "\"artifactRegistryRepositoryUrl\":\"x\"" + ","
            + "\"artifacts\":{\"nodes\": [{\"__typename\": \"GoogleCloudArtifactRegistryDockerImage\", \"digest\": \"x\"}], \"pageInfo\": {\"hasNextPage\": false, \"endCursor\": null}}"
            + "," + "\"projectId\":\"x\"" + "," + "\"repository\":\"x\"" + "}";

    private static List<Object> readWithArguments(
            final GitLabGoogleCloudArtifactRegistryRepositorySelectorImpl selector) {
        final List<Object> values = new ArrayList<>();
        values.add(selector.artifactRegistryRepositoryUrl());
        values.add(selector.artifacts(
                Paging.first(1),
                GitLabGoogleCloudArtifactRegistryRepositoryArtifactsFilterBuilder.builder()
                        .sort(GitLabGoogleCloudArtifactRegistryArtifactsSort.NAME_ASC)
                        .build(),
                child -> child.on(
                        GitLabGoogleCloudArtifactRegistryDockerImageSelector.class,
                        GitLabGoogleCloudArtifactRegistryDockerImageSelector::digest)));
        values.add(selector.projectId());
        values.add(selector.repository());
        return values;
    }

    private static List<Object> readWithoutArguments(
            final GitLabGoogleCloudArtifactRegistryRepositorySelectorImpl selector) {
        final List<Object> values = new ArrayList<>();
        values.add(selector.artifacts(
                Paging.first(1),
                child -> child.on(
                        GitLabGoogleCloudArtifactRegistryDockerImageSelector.class,
                        GitLabGoogleCloudArtifactRegistryDockerImageSelector::digest)));
        return values;
    }

    @Test
    void read_shouldMapEveryField_whenTheResponseHasAllValues() {
        final GitLabGoogleCloudArtifactRegistryRepositorySelectorImpl selector = SelectorReads.readMapped(
                RESPONSE,
                GitLabGoogleCloudArtifactRegistryRepositorySelectorImpl::new,
                GitLabGoogleCloudArtifactRegistryRepositorySelectorImplTest::readWithArguments);

        final List<Object> values = readWithArguments(selector);

        assertThat(values).containsExactly("x", new Connection<>(List.of("x"), false, null), "x", "x");
    }

    @Test
    void read_shouldMapTheShortForms_whenTheResponseHasAllValues() {
        final GitLabGoogleCloudArtifactRegistryRepositorySelectorImpl selector = SelectorReads.readMapped(
                RESPONSE,
                GitLabGoogleCloudArtifactRegistryRepositorySelectorImpl::new,
                GitLabGoogleCloudArtifactRegistryRepositorySelectorImplTest::readWithoutArguments);

        final List<Object> values = readWithoutArguments(selector);

        assertThat(values).containsExactly(new Connection<>(List.of("x"), false, null));
    }
}
