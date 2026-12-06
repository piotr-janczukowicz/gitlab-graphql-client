package io.github.piotr_janczukowicz.gitlab.graphql.internal;

import static org.assertj.core.api.Assertions.assertThat;

import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabArtifactRegistryNpmDistTagSelector;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabArtifactRegistryNpmPackageDetailsVersionsFilterBuilder;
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
class GitLabArtifactRegistryNpmPackageDetailsSelectorImplTest {

    private static final String RESPONSE = "{"
            + "\"distTags\":{\"nodes\": [{\"id\": \"x\"}], \"pageInfo\": {\"hasNextPage\": false, \"endCursor\": null}}"
            + "," + "\"id\":\"x\"" + "," + "\"lastDownloadedAt\":\"2024-05-01T10:15:30Z\"" + "," + "\"name\":\"x\""
            + "," + "\"scope\":\"x\"" + ","
            + "\"versions\":{\"nodes\": [{\"commitPath\": \"x\"}], \"pageInfo\": {\"hasNextPage\": false, \"endCursor\": null}}"
            + "," + "\"versionsCount\":1" + "}";

    private static List<Object> readWithArguments(final GitLabArtifactRegistryNpmPackageDetailsSelectorImpl selector) {
        final List<Object> values = new ArrayList<>();
        values.add(selector.distTags(Paging.first(1), GitLabArtifactRegistryNpmDistTagSelector::id));
        values.add(selector.id());
        values.add(selector.lastDownloadedAt());
        values.add(selector.name());
        values.add(selector.scope());
        values.add(selector.versions(
                Paging.first(1),
                GitLabArtifactRegistryNpmPackageDetailsVersionsFilterBuilder.builder()
                        .sort(GitLabArtifactRegistryVersionSort.CREATED_AT_ASC)
                        .build(),
                GitLabArtifactRegistryVersionSelector::commitPath));
        values.add(selector.versionsCount());
        return values;
    }

    private static List<Object> readWithoutArguments(
            final GitLabArtifactRegistryNpmPackageDetailsSelectorImpl selector) {
        final List<Object> values = new ArrayList<>();
        values.add(selector.versions(Paging.first(1), GitLabArtifactRegistryVersionSelector::commitPath));
        return values;
    }

    @Test
    void read_shouldMapEveryField_whenTheResponseHasAllValues() {
        final GitLabArtifactRegistryNpmPackageDetailsSelectorImpl selector = SelectorReads.readMapped(
                RESPONSE,
                GitLabArtifactRegistryNpmPackageDetailsSelectorImpl::new,
                GitLabArtifactRegistryNpmPackageDetailsSelectorImplTest::readWithArguments);

        final List<Object> values = readWithArguments(selector);

        assertThat(values)
                .containsExactly(
                        new Connection<>(List.of("x"), false, null),
                        "x",
                        Instant.parse("2024-05-01T10:15:30Z"),
                        "x",
                        "x",
                        new Connection<>(List.of("x"), false, null),
                        1);
    }

    @Test
    void read_shouldMapTheShortForms_whenTheResponseHasAllValues() {
        final GitLabArtifactRegistryNpmPackageDetailsSelectorImpl selector = SelectorReads.readMapped(
                RESPONSE,
                GitLabArtifactRegistryNpmPackageDetailsSelectorImpl::new,
                GitLabArtifactRegistryNpmPackageDetailsSelectorImplTest::readWithoutArguments);

        final List<Object> values = readWithoutArguments(selector);

        assertThat(values).containsExactly(new Connection<>(List.of("x"), false, null));
    }
}
