package io.github.piotr_janczukowicz.gitlab.graphql.internal;

import static org.assertj.core.api.Assertions.assertThat;

import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabArtifactCentralImageManifestSelectionFilterBuilder;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabArtifactCentralImageManifestsFilterBuilder;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabArtifactCentralImageMatchingManifestsCountFilterBuilder;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabArtifactCentralListCountSelector;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabArtifactCentralManifestSelectionSelector;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabArtifactCentralManifestSelector;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabArtifactCentralManifestSort;
import io.github.piotr_janczukowicz.graphql.Connection;
import io.github.piotr_janczukowicz.graphql.Paging;
import io.github.piotr_janczukowicz.graphql.internal.SelectorReads;
import io.github.piotr_janczukowicz.testsupport.UnitTest;
import java.time.Instant;
import java.util.ArrayList;
import java.util.List;
import org.junit.jupiter.api.Test;

@UnitTest
class GitLabArtifactCentralImageSelectorImplTest {

    private static final String VALUE_2024_05_01_T10_15_30_Z = "2024-05-01T10:15:30Z";

    private static final String RESPONSE = "{" + "\"id\":\"x\"" + "," + "\"lastDownloadedAt\":\"2024-05-01T10:15:30Z\""
            + "," + "\"manifestSelection\":{\"hasMore\": true}" + ","
            + "\"manifests\":{\"nodes\": [{\"architecture\": \"x\"}], \"pageInfo\": {\"hasNextPage\": false, \"endCursor\": null}}"
            + "," + "\"matchingManifestsCount\":{\"count\": 1}" + "," + "\"name\":\"x\"" + "}";

    private static List<Object> readWithArguments(final GitLabArtifactCentralImageSelectorImpl selector) {
        final List<Object> values = new ArrayList<>();
        values.add(selector.id());
        values.add(selector.lastDownloadedAt());
        values.add(selector.manifestSelection(
                GitLabArtifactCentralImageManifestSelectionFilterBuilder.builder()
                        .createdAfter(Instant.parse(VALUE_2024_05_01_T10_15_30_Z))
                        .createdBefore(Instant.parse(VALUE_2024_05_01_T10_15_30_Z))
                        .sort(GitLabArtifactCentralManifestSort.CREATED_AT_ASC)
                        .includeReferrers(true)
                        .includeChildren(true)
                        .build(),
                GitLabArtifactCentralManifestSelectionSelector::hasMore));
        values.add(selector.manifests(
                Paging.first(1),
                GitLabArtifactCentralImageManifestsFilterBuilder.builder()
                        .sort(GitLabArtifactCentralManifestSort.CREATED_AT_ASC)
                        .includeReferrers(true)
                        .includeChildren(true)
                        .createdAfter(Instant.parse(VALUE_2024_05_01_T10_15_30_Z))
                        .createdBefore(Instant.parse(VALUE_2024_05_01_T10_15_30_Z))
                        .build(),
                GitLabArtifactCentralManifestSelector::architecture));
        values.add(selector.matchingManifestsCount(
                GitLabArtifactCentralImageMatchingManifestsCountFilterBuilder.builder()
                        .createdAfter(Instant.parse(VALUE_2024_05_01_T10_15_30_Z))
                        .createdBefore(Instant.parse(VALUE_2024_05_01_T10_15_30_Z))
                        .includeReferrers(true)
                        .includeChildren(true)
                        .build(),
                GitLabArtifactCentralListCountSelector::count));
        values.add(selector.name());
        return values;
    }

    private static List<Object> readWithoutArguments(final GitLabArtifactCentralImageSelectorImpl selector) {
        final List<Object> values = new ArrayList<>();
        values.add(selector.manifestSelection(GitLabArtifactCentralManifestSelectionSelector::hasMore));
        values.add(selector.manifests(Paging.first(1), GitLabArtifactCentralManifestSelector::architecture));
        values.add(selector.matchingManifestsCount(GitLabArtifactCentralListCountSelector::count));
        return values;
    }

    @Test
    void read_shouldMapEveryField_whenTheResponseHasAllValues() {
        final GitLabArtifactCentralImageSelectorImpl selector = SelectorReads.readMapped(
                RESPONSE,
                GitLabArtifactCentralImageSelectorImpl::new,
                GitLabArtifactCentralImageSelectorImplTest::readWithArguments);

        final List<Object> values = readWithArguments(selector);

        assertThat(values)
                .containsExactly(
                        "x",
                        Instant.parse(VALUE_2024_05_01_T10_15_30_Z),
                        true,
                        new Connection<>(List.of("x"), false, null),
                        1,
                        "x");
    }

    @Test
    void read_shouldMapTheShortForms_whenTheResponseHasAllValues() {
        final GitLabArtifactCentralImageSelectorImpl selector = SelectorReads.readMapped(
                RESPONSE,
                GitLabArtifactCentralImageSelectorImpl::new,
                GitLabArtifactCentralImageSelectorImplTest::readWithoutArguments);

        final List<Object> values = readWithoutArguments(selector);

        assertThat(values).containsExactly(true, new Connection<>(List.of("x"), false, null), 1);
    }
}
