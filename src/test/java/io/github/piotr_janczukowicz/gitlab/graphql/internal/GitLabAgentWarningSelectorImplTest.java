package io.github.piotr_janczukowicz.gitlab.graphql.internal;

import static org.assertj.core.api.Assertions.assertThat;

import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabAgentVersionWarningSelector;
import io.github.piotr_janczukowicz.graphql.internal.SelectorReads;
import io.github.piotr_janczukowicz.testsupport.UnitTest;
import java.util.ArrayList;
import java.util.List;
import org.junit.jupiter.api.Test;

@UnitTest
class GitLabAgentWarningSelectorImplTest {

    private static final String RESPONSE = "{" + "\"version\":{\"message\": \"x\"}" + "}";

    private static List<Object> readWithArguments(final GitLabAgentWarningSelectorImpl selector) {
        final List<Object> values = new ArrayList<>();
        values.add(selector.version(GitLabAgentVersionWarningSelector::message));
        return values;
    }

    @Test
    void read_shouldMapEveryField_whenTheResponseHasAllValues() {
        final GitLabAgentWarningSelectorImpl selector = SelectorReads.readMapped(
                RESPONSE, GitLabAgentWarningSelectorImpl::new, GitLabAgentWarningSelectorImplTest::readWithArguments);

        final List<Object> values = readWithArguments(selector);

        assertThat(values).containsExactly("x");
    }
}
