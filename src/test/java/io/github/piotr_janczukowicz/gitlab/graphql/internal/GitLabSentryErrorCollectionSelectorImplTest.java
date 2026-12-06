package io.github.piotr_janczukowicz.gitlab.graphql.internal;

import static org.assertj.core.api.Assertions.assertThat;

import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabSentryDetailedErrorSelector;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabSentryErrorCollectionErrorsFilterBuilder;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabSentryErrorSelector;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabSentryErrorStackTraceSelector;
import io.github.piotr_janczukowicz.graphql.Connection;
import io.github.piotr_janczukowicz.graphql.Paging;
import io.github.piotr_janczukowicz.graphql.internal.SelectorReads;
import io.github.piotr_janczukowicz.testsupport.UnitTest;
import java.util.ArrayList;
import java.util.List;
import org.junit.jupiter.api.Test;

@UnitTest
class GitLabSentryErrorCollectionSelectorImplTest {

    private static final String RESPONSE =
            "{" + "\"detailedError\":{\"count\": 1}" + "," + "\"errorStackTrace\":{\"dateReceived\": \"x\"}" + ","
                    + "\"errors\":{\"nodes\": [{\"count\": 1}], \"pageInfo\": {\"hasNextPage\": false, \"endCursor\": null}}"
                    + "," + "\"externalUrl\":\"x\"" + "}";

    private static List<Object> readWithArguments(final GitLabSentryErrorCollectionSelectorImpl selector) {
        final List<Object> values = new ArrayList<>();
        values.add(selector.detailedError("x", GitLabSentryDetailedErrorSelector::count));
        values.add(selector.errorStackTrace("x", GitLabSentryErrorStackTraceSelector::dateReceived));
        values.add(selector.errors(
                Paging.first(1),
                GitLabSentryErrorCollectionErrorsFilterBuilder.builder()
                        .searchTerm("x")
                        .sort("x")
                        .build(),
                GitLabSentryErrorSelector::count));
        values.add(selector.externalUrl());
        return values;
    }

    private static List<Object> readWithoutArguments(final GitLabSentryErrorCollectionSelectorImpl selector) {
        final List<Object> values = new ArrayList<>();
        values.add(selector.errors(Paging.first(1), GitLabSentryErrorSelector::count));
        return values;
    }

    @Test
    void read_shouldMapEveryField_whenTheResponseHasAllValues() {
        final GitLabSentryErrorCollectionSelectorImpl selector = SelectorReads.readMapped(
                RESPONSE,
                GitLabSentryErrorCollectionSelectorImpl::new,
                GitLabSentryErrorCollectionSelectorImplTest::readWithArguments);

        final List<Object> values = readWithArguments(selector);

        assertThat(values).containsExactly(1, "x", new Connection<>(List.of(1), false, null), "x");
    }

    @Test
    void read_shouldMapTheShortForms_whenTheResponseHasAllValues() {
        final GitLabSentryErrorCollectionSelectorImpl selector = SelectorReads.readMapped(
                RESPONSE,
                GitLabSentryErrorCollectionSelectorImpl::new,
                GitLabSentryErrorCollectionSelectorImplTest::readWithoutArguments);

        final List<Object> values = readWithoutArguments(selector);

        assertThat(values).containsExactly(new Connection<>(List.of(1), false, null));
    }
}
