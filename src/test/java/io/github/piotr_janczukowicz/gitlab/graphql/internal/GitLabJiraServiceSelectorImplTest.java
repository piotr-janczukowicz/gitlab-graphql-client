package io.github.piotr_janczukowicz.gitlab.graphql.internal;

import static org.assertj.core.api.Assertions.assertThat;

import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabJiraProjectSelector;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabJiraServiceProjectsFilterBuilder;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabServiceType;
import io.github.piotr_janczukowicz.graphql.Connection;
import io.github.piotr_janczukowicz.graphql.Paging;
import io.github.piotr_janczukowicz.graphql.internal.SelectorReads;
import io.github.piotr_janczukowicz.testsupport.UnitTest;
import java.util.ArrayList;
import java.util.List;
import org.junit.jupiter.api.Test;

@UnitTest
class GitLabJiraServiceSelectorImplTest {

    private static final String RESPONSE = "{" + "\"active\":true" + ","
            + "\"projects\":{\"nodes\": [{\"key\": \"x\"}], \"pageInfo\": {\"hasNextPage\": false, \"endCursor\": null}}"
            + "," + "\"serviceType\":\"APPLE_APP_STORE_SERVICE\"" + "," + "\"type\":\"x\"" + "}";

    private static List<Object> readWithArguments(final GitLabJiraServiceSelectorImpl selector) {
        final List<Object> values = new ArrayList<>();
        values.add(selector.active());
        values.add(selector.projects(
                Paging.first(1),
                GitLabJiraServiceProjectsFilterBuilder.builder().name("x").build(),
                GitLabJiraProjectSelector::key));
        values.add(selector.serviceType());
        values.add(selector.type());
        return values;
    }

    private static List<Object> readWithoutArguments(final GitLabJiraServiceSelectorImpl selector) {
        final List<Object> values = new ArrayList<>();
        values.add(selector.projects(Paging.first(1), GitLabJiraProjectSelector::key));
        return values;
    }

    @Test
    void read_shouldMapEveryField_whenTheResponseHasAllValues() {
        final GitLabJiraServiceSelectorImpl selector = SelectorReads.readMapped(
                RESPONSE, GitLabJiraServiceSelectorImpl::new, GitLabJiraServiceSelectorImplTest::readWithArguments);

        final List<Object> values = readWithArguments(selector);

        assertThat(values)
                .containsExactly(
                        true,
                        new Connection<>(List.of("x"), false, null),
                        GitLabServiceType.APPLE_APP_STORE_SERVICE,
                        "x");
    }

    @Test
    void read_shouldMapTheShortForms_whenTheResponseHasAllValues() {
        final GitLabJiraServiceSelectorImpl selector = SelectorReads.readMapped(
                RESPONSE, GitLabJiraServiceSelectorImpl::new, GitLabJiraServiceSelectorImplTest::readWithoutArguments);

        final List<Object> values = readWithoutArguments(selector);

        assertThat(values).containsExactly(new Connection<>(List.of("x"), false, null));
    }
}
