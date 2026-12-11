package io.github.piotr_janczukowicz.gitlab.graphql.internal;

import static org.assertj.core.api.Assertions.assertThat;

import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabArtifactCentralMavenPackageVersionsFilterBuilder;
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
class GitLabArtifactCentralMavenPackageSelectorImplTest {

    private static final String VALUE_2024_05_01_T10_15_30_Z = "2024-05-01T10:15:30Z";

    private static final String RESPONSE = "{" + "\"artifactId\":\"x\"" + "," + "\"groupId\":\"x\"" + ","
            + "\"id\":\"x\"" + "," + "\"lastDownloadedAt\":\"2024-05-01T10:15:30Z\"" + ","
            + "\"versions\":{\"nodes\": [{\"architecture\": \"x\"}], \"pageInfo\": {\"hasNextPage\": false, \"endCursor\": null}}"
            + "}";

    private static List<Object> readWithArguments(final GitLabArtifactCentralMavenPackageSelectorImpl selector) {
        final List<Object> values = new ArrayList<>();
        values.add(selector.artifactId());
        values.add(selector.groupId());
        values.add(selector.id());
        values.add(selector.lastDownloadedAt());
        values.add(selector.versions(
                Paging.first(1),
                GitLabArtifactCentralMavenPackageVersionsFilterBuilder.builder()
                        .sort(GitLabArtifactCentralVersionSort.CREATED_AT_ASC)
                        .createdAfter(Instant.parse(VALUE_2024_05_01_T10_15_30_Z))
                        .createdBefore(Instant.parse(VALUE_2024_05_01_T10_15_30_Z))
                        .search("x")
                        .build(),
                GitLabArtifactCentralVersionSelector::architecture));
        return values;
    }

    private static List<Object> readWithoutArguments(final GitLabArtifactCentralMavenPackageSelectorImpl selector) {
        final List<Object> values = new ArrayList<>();
        values.add(selector.versions(Paging.first(1), GitLabArtifactCentralVersionSelector::architecture));
        return values;
    }

    @Test
    void read_shouldMapEveryField_whenTheResponseHasAllValues() {
        final GitLabArtifactCentralMavenPackageSelectorImpl selector = SelectorReads.readMapped(
                RESPONSE,
                GitLabArtifactCentralMavenPackageSelectorImpl::new,
                GitLabArtifactCentralMavenPackageSelectorImplTest::readWithArguments);

        final List<Object> values = readWithArguments(selector);

        assertThat(values)
                .containsExactly(
                        "x",
                        "x",
                        "x",
                        Instant.parse(VALUE_2024_05_01_T10_15_30_Z),
                        new Connection<>(List.of("x"), false, null));
    }

    @Test
    void read_shouldMapTheShortForms_whenTheResponseHasAllValues() {
        final GitLabArtifactCentralMavenPackageSelectorImpl selector = SelectorReads.readMapped(
                RESPONSE,
                GitLabArtifactCentralMavenPackageSelectorImpl::new,
                GitLabArtifactCentralMavenPackageSelectorImplTest::readWithoutArguments);

        final List<Object> values = readWithoutArguments(selector);

        assertThat(values).containsExactly(new Connection<>(List.of("x"), false, null));
    }
}
