package io.github.piotr_janczukowicz.gitlab.graphql.internal;

import static org.assertj.core.api.Assertions.assertThat;

import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabArtifactRegistryRpmPackageDetailsVersionsFilterBuilder;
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
class GitLabArtifactRegistryRpmPackageDetailsSelectorImplTest {

    private static final String RESPONSE =
            "{" + "\"id\":\"x\"" + "," + "\"lastDownloadedAt\":\"2024-05-01T10:15:30Z\"" + "," + "\"name\":\"x\"" + ","
                    + "\"versions\":{\"nodes\": [{\"architecture\": \"x\"}], \"pageInfo\": {\"hasNextPage\": false, \"endCursor\": null}}"
                    + "," + "\"versionsCount\":1" + "}";

    private static List<Object> readWithArguments(final GitLabArtifactRegistryRpmPackageDetailsSelectorImpl selector) {
        final List<Object> values = new ArrayList<>();
        values.add(selector.id());
        values.add(selector.lastDownloadedAt());
        values.add(selector.name());
        values.add(selector.versions(
                Paging.first(1),
                GitLabArtifactRegistryRpmPackageDetailsVersionsFilterBuilder.builder()
                        .sort(GitLabArtifactRegistryVersionSort.CREATED_AT_ASC)
                        .architecture("x")
                        .build(),
                GitLabArtifactRegistryVersionSelector::architecture));
        values.add(selector.versionsCount());
        return values;
    }

    private static List<Object> readWithoutArguments(
            final GitLabArtifactRegistryRpmPackageDetailsSelectorImpl selector) {
        final List<Object> values = new ArrayList<>();
        values.add(selector.versions(Paging.first(1), GitLabArtifactRegistryVersionSelector::architecture));
        return values;
    }

    @Test
    void read_shouldMapEveryField_whenTheResponseHasAllValues() {
        final GitLabArtifactRegistryRpmPackageDetailsSelectorImpl selector = SelectorReads.readMapped(
                RESPONSE,
                GitLabArtifactRegistryRpmPackageDetailsSelectorImpl::new,
                GitLabArtifactRegistryRpmPackageDetailsSelectorImplTest::readWithArguments);

        final List<Object> values = readWithArguments(selector);

        assertThat(values)
                .containsExactly(
                        "x",
                        Instant.parse("2024-05-01T10:15:30Z"),
                        "x",
                        new Connection<>(List.of("x"), false, null),
                        1);
    }

    @Test
    void read_shouldMapTheShortForms_whenTheResponseHasAllValues() {
        final GitLabArtifactRegistryRpmPackageDetailsSelectorImpl selector = SelectorReads.readMapped(
                RESPONSE,
                GitLabArtifactRegistryRpmPackageDetailsSelectorImpl::new,
                GitLabArtifactRegistryRpmPackageDetailsSelectorImplTest::readWithoutArguments);

        final List<Object> values = readWithoutArguments(selector);

        assertThat(values).containsExactly(new Connection<>(List.of("x"), false, null));
    }
}
