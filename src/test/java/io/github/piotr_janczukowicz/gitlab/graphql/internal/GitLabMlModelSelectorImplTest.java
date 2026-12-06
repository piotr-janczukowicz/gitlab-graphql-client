package io.github.piotr_janczukowicz.gitlab.graphql.internal;

import static org.assertj.core.api.Assertions.assertThat;

import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabMlCandidateSelector;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabMlModelLinksSelector;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabMlModelVersionFilterBuilder;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabMlModelVersionSelector;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabMlModelVersionsFilterBuilder;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabMlModelVersionsOrderBy;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabSortDirectionEnum;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabUserCoreSelector;
import io.github.piotr_janczukowicz.graphql.Connection;
import io.github.piotr_janczukowicz.graphql.Paging;
import io.github.piotr_janczukowicz.graphql.internal.SelectorReads;
import io.github.piotr_janczukowicz.testsupport.UnitTest;
import java.time.Instant;
import java.util.ArrayList;
import java.util.List;
import org.junit.jupiter.api.Test;

@UnitTest
class GitLabMlModelSelectorImplTest {

    private static final String RESPONSE = "{" + "\"_links\":{\"showPath\": \"x\"}" + ","
            + "\"author\":{\"active\": true}" + "," + "\"candidateCount\":1" + ","
            + "\"candidates\":{\"nodes\": [{\"createdAt\": \"2024-05-01T10:15:30Z\"}], \"pageInfo\": {\"hasNextPage\": false, \"endCursor\": null}}"
            + "," + "\"createdAt\":\"2024-05-01T10:15:30Z\"" + "," + "\"defaultExperimentPath\":\"x\"" + ","
            + "\"description\":\"x\"" + "," + "\"descriptionHtml\":\"x\"" + "," + "\"id\":\"x\"" + ","
            + "\"latestVersion\":{\"artifactsCount\": 1}" + "," + "\"name\":\"x\"" + ","
            + "\"version\":{\"artifactsCount\": 1}" + "," + "\"versionCount\":1" + ","
            + "\"versions\":{\"nodes\": [{\"artifactsCount\": 1}], \"pageInfo\": {\"hasNextPage\": false, \"endCursor\": null}}"
            + "}";

    private static List<Object> readWithArguments(final GitLabMlModelSelectorImpl selector) {
        final List<Object> values = new ArrayList<>();
        values.add(selector.links(GitLabMlModelLinksSelector::showPath));
        values.add(selector.author(GitLabUserCoreSelector::active));
        values.add(selector.candidateCount());
        values.add(selector.candidates(Paging.first(1), GitLabMlCandidateSelector::createdAt));
        values.add(selector.createdAt());
        values.add(selector.defaultExperimentPath());
        values.add(selector.description());
        values.add(selector.descriptionHtml());
        values.add(selector.id());
        values.add(selector.latestVersion(GitLabMlModelVersionSelector::artifactsCount));
        values.add(selector.name());
        values.add(selector.version(
                GitLabMlModelVersionFilterBuilder.builder().modelVersionId("x").build(),
                GitLabMlModelVersionSelector::artifactsCount));
        values.add(selector.versionCount());
        values.add(selector.versions(
                Paging.first(1),
                GitLabMlModelVersionsFilterBuilder.builder()
                        .version("x")
                        .orderBy(GitLabMlModelVersionsOrderBy.VERSION)
                        .sort(GitLabSortDirectionEnum.ASC)
                        .build(),
                GitLabMlModelVersionSelector::artifactsCount));
        return values;
    }

    private static List<Object> readWithoutArguments(final GitLabMlModelSelectorImpl selector) {
        final List<Object> values = new ArrayList<>();
        values.add(selector.version(GitLabMlModelVersionSelector::artifactsCount));
        values.add(selector.versions(Paging.first(1), GitLabMlModelVersionSelector::artifactsCount));
        return values;
    }

    @Test
    void read_shouldMapEveryField_whenTheResponseHasAllValues() {
        final GitLabMlModelSelectorImpl selector = SelectorReads.readMapped(
                RESPONSE, GitLabMlModelSelectorImpl::new, GitLabMlModelSelectorImplTest::readWithArguments);

        final List<Object> values = readWithArguments(selector);

        assertThat(values)
                .containsExactly(
                        "x",
                        true,
                        1,
                        new Connection<>(List.of(Instant.parse("2024-05-01T10:15:30Z")), false, null),
                        Instant.parse("2024-05-01T10:15:30Z"),
                        "x",
                        "x",
                        "x",
                        "x",
                        1,
                        "x",
                        1,
                        1,
                        new Connection<>(List.of(1), false, null));
    }

    @Test
    void read_shouldMapTheShortForms_whenTheResponseHasAllValues() {
        final GitLabMlModelSelectorImpl selector = SelectorReads.readMapped(
                RESPONSE, GitLabMlModelSelectorImpl::new, GitLabMlModelSelectorImplTest::readWithoutArguments);

        final List<Object> values = readWithoutArguments(selector);

        assertThat(values).containsExactly(1, new Connection<>(List.of(1), false, null));
    }
}
