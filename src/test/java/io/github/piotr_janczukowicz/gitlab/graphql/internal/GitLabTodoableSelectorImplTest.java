package io.github.piotr_janczukowicz.gitlab.graphql.internal;

import static org.assertj.core.api.Assertions.assertThat;

import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabAddOnUserSelector;
import io.github.piotr_janczukowicz.graphql.internal.SelectorReads;
import io.github.piotr_janczukowicz.testsupport.UnitTest;
import java.util.ArrayList;
import java.util.List;
import org.junit.jupiter.api.Test;

@UnitTest
class GitLabTodoableSelectorImplTest {

    private static final String RESPONSE = "{" + "\"name\":\"x\"" + "," + "\"webUrl\":\"x\"" + "," + "\"active\":true"
            + "," + "\"__typename\":\"AddOnUser\"" + "}";

    private static List<Object> readWithArguments(final GitLabTodoableSelectorImpl selector) {
        final List<Object> values = new ArrayList<>();
        values.add(selector.name());
        values.add(selector.webUrl());
        values.add(selector.on(GitLabAddOnUserSelector.class, GitLabAddOnUserSelector::active));
        return values;
    }

    @Test
    void read_shouldMapEveryField_whenTheResponseHasAllValues() {
        final GitLabTodoableSelectorImpl selector = SelectorReads.readMapped(
                RESPONSE, GitLabTodoableSelectorImpl::new, GitLabTodoableSelectorImplTest::readWithArguments);

        final List<Object> values = readWithArguments(selector);

        assertThat(values).containsExactly("x", "x", true);
    }
}
