package io.github.piotr_janczukowicz.gitlab.graphql.internal;

import static org.assertj.core.api.Assertions.assertThat;

import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabDesignAtVersionSelector;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabDesignCollectionCopyState;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabDesignCollectionDesignFilterBuilder;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabDesignCollectionDesignsFilterBuilder;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabDesignCollectionVersionFilterBuilder;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabDesignCollectionVersionsFilterBuilder;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabDesignSelector;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabDesignVersionEvent;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabDesignVersionSelector;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabIssueSelector;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabProjectSelector;
import io.github.piotr_janczukowicz.graphql.Connection;
import io.github.piotr_janczukowicz.graphql.Paging;
import io.github.piotr_janczukowicz.graphql.internal.SelectorReads;
import io.github.piotr_janczukowicz.testsupport.UnitTest;
import java.time.Instant;
import java.util.ArrayList;
import java.util.List;
import org.junit.jupiter.api.Test;

@UnitTest
class GitLabDesignCollectionSelectorImplTest {

    private static final String VALUE_2024_05_01_T10_15_30_Z = "2024-05-01T10:15:30Z";

    private static final String RESPONSE = "{" + "\"copyState\":\"READY\"" + "," + "\"design\":{\"description\": \"x\"}"
            + "," + "\"designAtVersion\":{\"event\": \"NONE\"}" + ","
            + "\"designs\":{\"nodes\": [{\"description\": \"x\"}], \"pageInfo\": {\"hasNextPage\": false, \"endCursor\": null}}"
            + "," + "\"issue\":{\"blocked\": true}" + "," + "\"project\":{\"actualRepositorySizeLimit\": 1.5}" + ","
            + "\"version\":{\"createdAt\": \"2024-05-01T10:15:30Z\"}" + ","
            + "\"versions\":{\"nodes\": [{\"createdAt\": \"2024-05-01T10:15:30Z\"}], \"pageInfo\": {\"hasNextPage\": false, \"endCursor\": null}}"
            + "}";

    private static List<Object> readWithArguments(final GitLabDesignCollectionSelectorImpl selector) {
        final List<Object> values = new ArrayList<>();
        values.add(selector.copyState());
        values.add(selector.design(
                GitLabDesignCollectionDesignFilterBuilder.builder()
                        .id("x")
                        .filename("x")
                        .build(),
                GitLabDesignSelector::description));
        values.add(selector.designAtVersion("x", GitLabDesignAtVersionSelector::event));
        values.add(selector.designs(
                Paging.first(1),
                GitLabDesignCollectionDesignsFilterBuilder.builder()
                        .atVersion("x")
                        .filenames(List.of("x"))
                        .ids(List.of("x"))
                        .build(),
                GitLabDesignSelector::description));
        values.add(selector.issue(GitLabIssueSelector::blocked));
        values.add(selector.project(GitLabProjectSelector::actualRepositorySizeLimit));
        values.add(selector.version(
                GitLabDesignCollectionVersionFilterBuilder.builder()
                        .id("x")
                        .sha("x")
                        .build(),
                GitLabDesignVersionSelector::createdAt));
        values.add(selector.versions(
                Paging.first(1),
                GitLabDesignCollectionVersionsFilterBuilder.builder()
                        .earlierOrEqualToSha("x")
                        .earlierOrEqualToId("x")
                        .build(),
                GitLabDesignVersionSelector::createdAt));
        return values;
    }

    private static List<Object> readWithoutArguments(final GitLabDesignCollectionSelectorImpl selector) {
        final List<Object> values = new ArrayList<>();
        values.add(selector.design(GitLabDesignSelector::description));
        values.add(selector.designs(Paging.first(1), GitLabDesignSelector::description));
        values.add(selector.version(GitLabDesignVersionSelector::createdAt));
        values.add(selector.versions(Paging.first(1), GitLabDesignVersionSelector::createdAt));
        return values;
    }

    @Test
    void read_shouldMapEveryField_whenTheResponseHasAllValues() {
        final GitLabDesignCollectionSelectorImpl selector = SelectorReads.readMapped(
                RESPONSE,
                GitLabDesignCollectionSelectorImpl::new,
                GitLabDesignCollectionSelectorImplTest::readWithArguments);

        final List<Object> values = readWithArguments(selector);

        assertThat(values)
                .containsExactly(
                        GitLabDesignCollectionCopyState.READY,
                        "x",
                        GitLabDesignVersionEvent.NONE,
                        new Connection<>(List.of("x"), false, null),
                        true,
                        1.5,
                        Instant.parse(VALUE_2024_05_01_T10_15_30_Z),
                        new Connection<>(List.of(Instant.parse(VALUE_2024_05_01_T10_15_30_Z)), false, null));
    }

    @Test
    void read_shouldMapTheShortForms_whenTheResponseHasAllValues() {
        final GitLabDesignCollectionSelectorImpl selector = SelectorReads.readMapped(
                RESPONSE,
                GitLabDesignCollectionSelectorImpl::new,
                GitLabDesignCollectionSelectorImplTest::readWithoutArguments);

        final List<Object> values = readWithoutArguments(selector);

        assertThat(values)
                .containsExactly(
                        "x",
                        new Connection<>(List.of("x"), false, null),
                        Instant.parse(VALUE_2024_05_01_T10_15_30_Z),
                        new Connection<>(List.of(Instant.parse(VALUE_2024_05_01_T10_15_30_Z)), false, null));
    }
}
