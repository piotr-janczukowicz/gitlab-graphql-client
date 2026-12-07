package io.github.piotr_janczukowicz.gitlab.graphql.internal;

import static org.assertj.core.api.Assertions.assertThat;

import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabArtifactRegistryImageManifestSelectionFilterBuilder;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabArtifactRegistryImageManifestsFilterBuilder;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabArtifactRegistryImageMatchingManifestsCountFilterBuilder;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabArtifactRegistryListCountSelector;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabArtifactRegistryManifestSelectionSelector;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabArtifactRegistryManifestSelector;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabArtifactRegistryManifestSort;
import io.github.piotr_janczukowicz.graphql.Connection;
import io.github.piotr_janczukowicz.graphql.Paging;
import io.github.piotr_janczukowicz.graphql.internal.SelectorReads;
import io.github.piotr_janczukowicz.testsupport.UnitTest;
import java.time.Instant;
import java.util.ArrayList;
import java.util.List;
import org.junit.jupiter.api.Test;

@UnitTest
class GitLabArtifactRegistryImageSelectorImplTest {

    private static final String VALUE_2024_05_01_T10_15_30_Z = "2024-05-01T10:15:30Z";

    private static final String RESPONSE = "{" + "\"id\":\"x\"" + "," + "\"lastDownloadedAt\":\"2024-05-01T10:15:30Z\""
            + "," + "\"manifestSelection\":{\"hasMore\": true}" + ","
            + "\"manifests\":{\"nodes\": [{\"architecture\": \"x\"}], \"pageInfo\": {\"hasNextPage\": false, \"endCursor\": null}}"
            + "," + "\"matchingManifestsCount\":{\"count\": 1}" + "," + "\"name\":\"x\"" + "}";

    private static List<Object> readWithArguments(final GitLabArtifactRegistryImageSelectorImpl selector) {
        final List<Object> values = new ArrayList<>();
        values.add(selector.id());
        values.add(selector.lastDownloadedAt());
        values.add(selector.manifestSelection(
                GitLabArtifactRegistryImageManifestSelectionFilterBuilder.builder()
                        .createdAfter(Instant.parse(VALUE_2024_05_01_T10_15_30_Z))
                        .createdBefore(Instant.parse(VALUE_2024_05_01_T10_15_30_Z))
                        .sort(GitLabArtifactRegistryManifestSort.CREATED_AT_ASC)
                        .includeReferrers(true)
                        .build(),
                GitLabArtifactRegistryManifestSelectionSelector::hasMore));
        values.add(selector.manifests(
                Paging.first(1),
                GitLabArtifactRegistryImageManifestsFilterBuilder.builder()
                        .sort(GitLabArtifactRegistryManifestSort.CREATED_AT_ASC)
                        .includeReferrers(true)
                        .build(),
                GitLabArtifactRegistryManifestSelector::architecture));
        values.add(selector.matchingManifestsCount(
                GitLabArtifactRegistryImageMatchingManifestsCountFilterBuilder.builder()
                        .createdAfter(Instant.parse(VALUE_2024_05_01_T10_15_30_Z))
                        .createdBefore(Instant.parse(VALUE_2024_05_01_T10_15_30_Z))
                        .includeReferrers(true)
                        .build(),
                GitLabArtifactRegistryListCountSelector::count));
        values.add(selector.name());
        return values;
    }

    private static List<Object> readWithoutArguments(final GitLabArtifactRegistryImageSelectorImpl selector) {
        final List<Object> values = new ArrayList<>();
        values.add(selector.manifestSelection(GitLabArtifactRegistryManifestSelectionSelector::hasMore));
        values.add(selector.manifests(Paging.first(1), GitLabArtifactRegistryManifestSelector::architecture));
        values.add(selector.matchingManifestsCount(GitLabArtifactRegistryListCountSelector::count));
        return values;
    }

    @Test
    void read_shouldMapEveryField_whenTheResponseHasAllValues() {
        final GitLabArtifactRegistryImageSelectorImpl selector = SelectorReads.readMapped(
                RESPONSE,
                GitLabArtifactRegistryImageSelectorImpl::new,
                GitLabArtifactRegistryImageSelectorImplTest::readWithArguments);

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
        final GitLabArtifactRegistryImageSelectorImpl selector = SelectorReads.readMapped(
                RESPONSE,
                GitLabArtifactRegistryImageSelectorImpl::new,
                GitLabArtifactRegistryImageSelectorImplTest::readWithoutArguments);

        final List<Object> values = readWithoutArguments(selector);

        assertThat(values).containsExactly(true, new Connection<>(List.of("x"), false, null), 1);
    }
}
