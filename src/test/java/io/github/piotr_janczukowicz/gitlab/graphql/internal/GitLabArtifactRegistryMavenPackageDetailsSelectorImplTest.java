package io.github.piotr_janczukowicz.gitlab.graphql.internal;

import static org.assertj.core.api.Assertions.assertThat;

import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabArtifactRegistryMavenPackageDetailsVersionsFilterBuilder;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabArtifactRegistryVersionSelector;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabArtifactRegistryVersionSort;
import io.github.piotr_janczukowicz.graphql.Connection;
import io.github.piotr_janczukowicz.graphql.Paging;
import io.github.piotr_janczukowicz.graphql.internal.SelectorReads;
import io.github.piotr_janczukowicz.testsupport.UnitTest;
import java.time.Instant;
import java.util.ArrayList;
import java.util.List;
import org.junit.jupiter.api.Test;

@UnitTest
class GitLabArtifactRegistryMavenPackageDetailsSelectorImplTest {

    private static final String RESPONSE = "{" + "\"artifactId\":\"x\"" + "," + "\"groupId\":\"x\"" + ","
            + "\"id\":\"x\"" + "," + "\"lastDownloadedAt\":\"2024-05-01T10:15:30Z\"" + ","
            + "\"versions\":{\"nodes\": [{\"commitPath\": \"x\"}], \"pageInfo\": {\"hasNextPage\": false, \"endCursor\": null}}"
            + "}";

    private static List<Object> readWithArguments(
            final GitLabArtifactRegistryMavenPackageDetailsSelectorImpl selector) {
        final List<Object> values = new ArrayList<>();
        values.add(selector.artifactId());
        values.add(selector.groupId());
        values.add(selector.id());
        values.add(selector.lastDownloadedAt());
        values.add(selector.versions(
                Paging.first(1),
                GitLabArtifactRegistryMavenPackageDetailsVersionsFilterBuilder.builder()
                        .sort(GitLabArtifactRegistryVersionSort.CREATED_AT_ASC)
                        .build(),
                GitLabArtifactRegistryVersionSelector::commitPath));
        return values;
    }

    private static List<Object> readWithoutArguments(
            final GitLabArtifactRegistryMavenPackageDetailsSelectorImpl selector) {
        final List<Object> values = new ArrayList<>();
        values.add(selector.versions(Paging.first(1), GitLabArtifactRegistryVersionSelector::commitPath));
        return values;
    }

    @Test
    void read_shouldMapEveryField_whenTheResponseHasAllValues() {
        final GitLabArtifactRegistryMavenPackageDetailsSelectorImpl selector = SelectorReads.readMapped(
                RESPONSE,
                GitLabArtifactRegistryMavenPackageDetailsSelectorImpl::new,
                GitLabArtifactRegistryMavenPackageDetailsSelectorImplTest::readWithArguments);

        final List<Object> values = readWithArguments(selector);

        assertThat(values)
                .containsExactly(
                        "x",
                        "x",
                        "x",
                        Instant.parse("2024-05-01T10:15:30Z"),
                        new Connection<>(List.of("x"), false, null));
    }

    @Test
    void read_shouldMapTheShortForms_whenTheResponseHasAllValues() {
        final GitLabArtifactRegistryMavenPackageDetailsSelectorImpl selector = SelectorReads.readMapped(
                RESPONSE,
                GitLabArtifactRegistryMavenPackageDetailsSelectorImpl::new,
                GitLabArtifactRegistryMavenPackageDetailsSelectorImplTest::readWithoutArguments);

        final List<Object> values = readWithoutArguments(selector);

        assertThat(values).containsExactly(new Connection<>(List.of("x"), false, null));
    }
}
