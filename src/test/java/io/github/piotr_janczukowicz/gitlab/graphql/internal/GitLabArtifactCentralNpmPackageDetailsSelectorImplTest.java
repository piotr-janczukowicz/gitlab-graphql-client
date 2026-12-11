package io.github.piotr_janczukowicz.gitlab.graphql.internal;

import static org.assertj.core.api.Assertions.assertThat;

import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabArtifactCentralListCountSelector;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabArtifactCentralNpmDistTagSelector;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabArtifactCentralNpmPackageDetailsMatchingVersionsCountFilterBuilder;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabArtifactCentralNpmPackageDetailsVersionSelectionFilterBuilder;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabArtifactCentralNpmPackageDetailsVersionsFilterBuilder;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabArtifactCentralVersionSelectionSelector;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabArtifactCentralVersionSelector;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabArtifactCentralVersionSort;
import io.github.piotr_janczukowicz.graphql.Connection;
import io.github.piotr_janczukowicz.graphql.Paging;
import io.github.piotr_janczukowicz.graphql.internal.SelectorReads;
import io.github.piotr_janczukowicz.testsupport.UnitTest;
import java.time.Instant;
import java.util.ArrayList;
import java.util.List;
import org.junit.jupiter.api.Test;

@UnitTest
class GitLabArtifactCentralNpmPackageDetailsSelectorImplTest {

    private static final String VALUE_2024_05_01_T10_15_30_Z = "2024-05-01T10:15:30Z";

    private static final String RESPONSE = "{"
            + "\"distTags\":{\"nodes\": [{\"id\": \"x\"}], \"pageInfo\": {\"hasNextPage\": false, \"endCursor\": null}}"
            + "," + "\"id\":\"x\"" + "," + "\"lastDownloadedAt\":\"2024-05-01T10:15:30Z\"" + ","
            + "\"matchingVersionsCount\":{\"count\": 1}" + "," + "\"name\":\"x\"" + "," + "\"scope\":\"x\"" + ","
            + "\"versionSelection\":{\"hasMore\": true}" + ","
            + "\"versions\":{\"nodes\": [{\"architecture\": \"x\"}], \"pageInfo\": {\"hasNextPage\": false, \"endCursor\": null}}"
            + "," + "\"versionsCount\":1" + "}";

    private static List<Object> readWithArguments(final GitLabArtifactCentralNpmPackageDetailsSelectorImpl selector) {
        final List<Object> values = new ArrayList<>();
        values.add(selector.distTags(Paging.first(1), GitLabArtifactCentralNpmDistTagSelector::id));
        values.add(selector.id());
        values.add(selector.lastDownloadedAt());
        values.add(selector.matchingVersionsCount(
                GitLabArtifactCentralNpmPackageDetailsMatchingVersionsCountFilterBuilder.builder()
                        .createdAfter(Instant.parse(VALUE_2024_05_01_T10_15_30_Z))
                        .createdBefore(Instant.parse(VALUE_2024_05_01_T10_15_30_Z))
                        .search("x")
                        .build(),
                GitLabArtifactCentralListCountSelector::count));
        values.add(selector.name());
        values.add(selector.scope());
        values.add(selector.versionSelection(
                GitLabArtifactCentralNpmPackageDetailsVersionSelectionFilterBuilder.builder()
                        .createdAfter(Instant.parse(VALUE_2024_05_01_T10_15_30_Z))
                        .createdBefore(Instant.parse(VALUE_2024_05_01_T10_15_30_Z))
                        .search("x")
                        .sort(GitLabArtifactCentralVersionSort.CREATED_AT_ASC)
                        .build(),
                GitLabArtifactCentralVersionSelectionSelector::hasMore));
        values.add(selector.versions(
                Paging.first(1),
                GitLabArtifactCentralNpmPackageDetailsVersionsFilterBuilder.builder()
                        .sort(GitLabArtifactCentralVersionSort.CREATED_AT_ASC)
                        .createdAfter(Instant.parse(VALUE_2024_05_01_T10_15_30_Z))
                        .createdBefore(Instant.parse(VALUE_2024_05_01_T10_15_30_Z))
                        .search("x")
                        .build(),
                GitLabArtifactCentralVersionSelector::architecture));
        values.add(selector.versionsCount());
        return values;
    }

    private static List<Object> readWithoutArguments(
            final GitLabArtifactCentralNpmPackageDetailsSelectorImpl selector) {
        final List<Object> values = new ArrayList<>();
        values.add(selector.matchingVersionsCount(GitLabArtifactCentralListCountSelector::count));
        values.add(selector.versionSelection(GitLabArtifactCentralVersionSelectionSelector::hasMore));
        values.add(selector.versions(Paging.first(1), GitLabArtifactCentralVersionSelector::architecture));
        return values;
    }

    @Test
    void read_shouldMapEveryField_whenTheResponseHasAllValues() {
        final GitLabArtifactCentralNpmPackageDetailsSelectorImpl selector = SelectorReads.readMapped(
                RESPONSE,
                GitLabArtifactCentralNpmPackageDetailsSelectorImpl::new,
                GitLabArtifactCentralNpmPackageDetailsSelectorImplTest::readWithArguments);

        final List<Object> values = readWithArguments(selector);

        assertThat(values)
                .containsExactly(
                        new Connection<>(List.of("x"), false, null),
                        "x",
                        Instant.parse(VALUE_2024_05_01_T10_15_30_Z),
                        1,
                        "x",
                        "x",
                        true,
                        new Connection<>(List.of("x"), false, null),
                        1);
    }

    @Test
    void read_shouldMapTheShortForms_whenTheResponseHasAllValues() {
        final GitLabArtifactCentralNpmPackageDetailsSelectorImpl selector = SelectorReads.readMapped(
                RESPONSE,
                GitLabArtifactCentralNpmPackageDetailsSelectorImpl::new,
                GitLabArtifactCentralNpmPackageDetailsSelectorImplTest::readWithoutArguments);

        final List<Object> values = readWithoutArguments(selector);

        assertThat(values).containsExactly(1, true, new Connection<>(List.of("x"), false, null));
    }
}
