package io.github.piotr_janczukowicz.gitlab.graphql.internal;

import static org.assertj.core.api.Assertions.assertThat;

import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabArtifactRegistryListCountSelector;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabArtifactRegistryMavenPackageDetailsMatchingVersionsCountFilterBuilder;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabArtifactRegistryMavenPackageDetailsVersionSelectionFilterBuilder;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabArtifactRegistryMavenPackageDetailsVersionsFilterBuilder;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabArtifactRegistryVersionSelectionSelector;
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

    private static final String VALUE_2024_05_01_T10_15_30_Z = "2024-05-01T10:15:30Z";

    private static final String RESPONSE = "{" + "\"artifactId\":\"x\"" + "," + "\"groupId\":\"x\"" + ","
            + "\"id\":\"x\"" + "," + "\"lastDownloadedAt\":\"2024-05-01T10:15:30Z\"" + ","
            + "\"matchingVersionsCount\":{\"count\": 1}" + "," + "\"versionSelection\":{\"hasMore\": true}" + ","
            + "\"versions\":{\"nodes\": [{\"architecture\": \"x\"}], \"pageInfo\": {\"hasNextPage\": false, \"endCursor\": null}}"
            + "}";

    private static List<Object> readWithArguments(
            final GitLabArtifactRegistryMavenPackageDetailsSelectorImpl selector) {
        final List<Object> values = new ArrayList<>();
        values.add(selector.artifactId());
        values.add(selector.groupId());
        values.add(selector.id());
        values.add(selector.lastDownloadedAt());
        values.add(selector.matchingVersionsCount(
                GitLabArtifactRegistryMavenPackageDetailsMatchingVersionsCountFilterBuilder.builder()
                        .createdAfter(Instant.parse(VALUE_2024_05_01_T10_15_30_Z))
                        .createdBefore(Instant.parse(VALUE_2024_05_01_T10_15_30_Z))
                        .search("x")
                        .build(),
                GitLabArtifactRegistryListCountSelector::count));
        values.add(selector.versionSelection(
                GitLabArtifactRegistryMavenPackageDetailsVersionSelectionFilterBuilder.builder()
                        .createdAfter(Instant.parse(VALUE_2024_05_01_T10_15_30_Z))
                        .createdBefore(Instant.parse(VALUE_2024_05_01_T10_15_30_Z))
                        .search("x")
                        .sort(GitLabArtifactRegistryVersionSort.CREATED_AT_ASC)
                        .build(),
                GitLabArtifactRegistryVersionSelectionSelector::hasMore));
        values.add(selector.versions(
                Paging.first(1),
                GitLabArtifactRegistryMavenPackageDetailsVersionsFilterBuilder.builder()
                        .sort(GitLabArtifactRegistryVersionSort.CREATED_AT_ASC)
                        .build(),
                GitLabArtifactRegistryVersionSelector::architecture));
        return values;
    }

    private static List<Object> readWithoutArguments(
            final GitLabArtifactRegistryMavenPackageDetailsSelectorImpl selector) {
        final List<Object> values = new ArrayList<>();
        values.add(selector.matchingVersionsCount(GitLabArtifactRegistryListCountSelector::count));
        values.add(selector.versionSelection(GitLabArtifactRegistryVersionSelectionSelector::hasMore));
        values.add(selector.versions(Paging.first(1), GitLabArtifactRegistryVersionSelector::architecture));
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
                        Instant.parse(VALUE_2024_05_01_T10_15_30_Z),
                        1,
                        true,
                        new Connection<>(List.of("x"), false, null));
    }

    @Test
    void read_shouldMapTheShortForms_whenTheResponseHasAllValues() {
        final GitLabArtifactRegistryMavenPackageDetailsSelectorImpl selector = SelectorReads.readMapped(
                RESPONSE,
                GitLabArtifactRegistryMavenPackageDetailsSelectorImpl::new,
                GitLabArtifactRegistryMavenPackageDetailsSelectorImplTest::readWithoutArguments);

        final List<Object> values = readWithoutArguments(selector);

        assertThat(values).containsExactly(1, true, new Connection<>(List.of("x"), false, null));
    }
}
