package io.github.piotr_janczukowicz.gitlab.graphql.internal;

import static org.assertj.core.api.Assertions.assertThat;

import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabCiJobSelector;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabMlCandidateLatestMetricSelector;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabMlCandidateLinksSelector;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabMlCandidateMetadataSelector;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabMlCandidateMetricSelector;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabMlCandidateMetricsFilterBuilder;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabMlCandidateParamSelector;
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
class GitLabMlCandidateSelectorImplTest {

    private static final String RESPONSE = "{" + "\"_links\":{\"artifactPath\": \"x\"}" + ","
            + "\"ciJob\":{\"active\": true}" + "," + "\"createdAt\":\"2024-05-01T10:15:30Z\"" + ","
            + "\"creator\":{\"active\": true}" + "," + "\"eid\":\"x\"" + "," + "\"id\":\"x\"" + "," + "\"iid\":1" + ","
            + "\"latestMetrics\":{\"nodes\": [{\"id\": \"x\"}], \"pageInfo\": {\"hasNextPage\": false, \"endCursor\": null}}"
            + ","
            + "\"metadata\":{\"nodes\": [{\"id\": \"x\"}], \"pageInfo\": {\"hasNextPage\": false, \"endCursor\": null}}"
            + ","
            + "\"metrics\":{\"nodes\": [{\"id\": \"x\"}], \"pageInfo\": {\"hasNextPage\": false, \"endCursor\": null}}"
            + "," + "\"name\":\"x\"" + ","
            + "\"params\":{\"nodes\": [{\"id\": \"x\"}], \"pageInfo\": {\"hasNextPage\": false, \"endCursor\": null}}"
            + "," + "\"status\":\"x\"" + "}";

    private static List<Object> readWithArguments(final GitLabMlCandidateSelectorImpl selector) {
        final List<Object> values = new ArrayList<>();
        values.add(selector.links(GitLabMlCandidateLinksSelector::artifactPath));
        values.add(selector.ciJob(GitLabCiJobSelector::active));
        values.add(selector.createdAt());
        values.add(selector.creator(GitLabUserCoreSelector::active));
        values.add(selector.eid());
        values.add(selector.id());
        values.add(selector.iid());
        values.add(selector.latestMetrics(Paging.first(1), GitLabMlCandidateLatestMetricSelector::id));
        values.add(selector.metadata(Paging.first(1), GitLabMlCandidateMetadataSelector::id));
        values.add(selector.metrics(
                Paging.first(1),
                GitLabMlCandidateMetricsFilterBuilder.builder().name("x").build(),
                GitLabMlCandidateMetricSelector::id));
        values.add(selector.name());
        values.add(selector.params(Paging.first(1), GitLabMlCandidateParamSelector::id));
        values.add(selector.status());
        return values;
    }

    private static List<Object> readWithoutArguments(final GitLabMlCandidateSelectorImpl selector) {
        final List<Object> values = new ArrayList<>();
        values.add(selector.metrics(Paging.first(1), GitLabMlCandidateMetricSelector::id));
        return values;
    }

    @Test
    void read_shouldMapEveryField_whenTheResponseHasAllValues() {
        final GitLabMlCandidateSelectorImpl selector = SelectorReads.readMapped(
                RESPONSE, GitLabMlCandidateSelectorImpl::new, GitLabMlCandidateSelectorImplTest::readWithArguments);

        final List<Object> values = readWithArguments(selector);

        assertThat(values)
                .containsExactly(
                        "x",
                        true,
                        Instant.parse("2024-05-01T10:15:30Z"),
                        true,
                        "x",
                        "x",
                        1,
                        new Connection<>(List.of("x"), false, null),
                        new Connection<>(List.of("x"), false, null),
                        new Connection<>(List.of("x"), false, null),
                        "x",
                        new Connection<>(List.of("x"), false, null),
                        "x");
    }

    @Test
    void read_shouldMapTheShortForms_whenTheResponseHasAllValues() {
        final GitLabMlCandidateSelectorImpl selector = SelectorReads.readMapped(
                RESPONSE, GitLabMlCandidateSelectorImpl::new, GitLabMlCandidateSelectorImplTest::readWithoutArguments);

        final List<Object> values = readWithoutArguments(selector);

        assertThat(values).containsExactly(new Connection<>(List.of("x"), false, null));
    }
}
