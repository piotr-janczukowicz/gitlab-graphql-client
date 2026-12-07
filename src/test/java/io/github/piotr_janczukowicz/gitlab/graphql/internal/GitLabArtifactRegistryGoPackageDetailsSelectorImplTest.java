package io.github.piotr_janczukowicz.gitlab.graphql.internal;

import static org.assertj.core.api.Assertions.assertThat;

import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabArtifactRegistryGoPackageDetailsVersionsFilterBuilder;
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
class GitLabArtifactRegistryGoPackageDetailsSelectorImplTest {

    private static final String RESPONSE =
            "{" + "\"id\":\"x\"" + "," + "\"lastDownloadedAt\":\"2024-05-01T10:15:30Z\"" + "," + "\"path\":\"x\"" + ","
                    + "\"versions\":{\"nodes\": [{\"architecture\": \"x\"}], \"pageInfo\": {\"hasNextPage\": false, \"endCursor\": null}}"
                    + "}";

    private static List<Object> readWithArguments(final GitLabArtifactRegistryGoPackageDetailsSelectorImpl selector) {
        final List<Object> values = new ArrayList<>();
        values.add(selector.id());
        values.add(selector.lastDownloadedAt());
        values.add(selector.path());
        values.add(selector.versions(
                Paging.first(1),
                GitLabArtifactRegistryGoPackageDetailsVersionsFilterBuilder.builder()
                        .sort(GitLabArtifactRegistryVersionSort.CREATED_AT_ASC)
                        .build(),
                GitLabArtifactRegistryVersionSelector::architecture));
        return values;
    }

    private static List<Object> readWithoutArguments(
            final GitLabArtifactRegistryGoPackageDetailsSelectorImpl selector) {
        final List<Object> values = new ArrayList<>();
        values.add(selector.versions(Paging.first(1), GitLabArtifactRegistryVersionSelector::architecture));
        return values;
    }

    @Test
    void read_shouldMapEveryField_whenTheResponseHasAllValues() {
        final GitLabArtifactRegistryGoPackageDetailsSelectorImpl selector = SelectorReads.readMapped(
                RESPONSE,
                GitLabArtifactRegistryGoPackageDetailsSelectorImpl::new,
                GitLabArtifactRegistryGoPackageDetailsSelectorImplTest::readWithArguments);

        final List<Object> values = readWithArguments(selector);

        assertThat(values)
                .containsExactly(
                        "x", Instant.parse("2024-05-01T10:15:30Z"), "x", new Connection<>(List.of("x"), false, null));
    }

    @Test
    void read_shouldMapTheShortForms_whenTheResponseHasAllValues() {
        final GitLabArtifactRegistryGoPackageDetailsSelectorImpl selector = SelectorReads.readMapped(
                RESPONSE,
                GitLabArtifactRegistryGoPackageDetailsSelectorImpl::new,
                GitLabArtifactRegistryGoPackageDetailsSelectorImplTest::readWithoutArguments);

        final List<Object> values = readWithoutArguments(selector);

        assertThat(values).containsExactly(new Connection<>(List.of("x"), false, null));
    }
}
