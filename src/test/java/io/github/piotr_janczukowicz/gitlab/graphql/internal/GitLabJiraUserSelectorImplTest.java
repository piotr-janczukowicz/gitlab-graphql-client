package io.github.piotr_janczukowicz.gitlab.graphql.internal;

import static org.assertj.core.api.Assertions.assertThat;

import io.github.piotr_janczukowicz.graphql.internal.SelectorReads;
import io.github.piotr_janczukowicz.testsupport.UnitTest;
import java.util.ArrayList;
import java.util.List;
import org.junit.jupiter.api.Test;

@UnitTest
class GitLabJiraUserSelectorImplTest {

    private static final String RESPONSE =
            "{" + "\"gitlabId\":1" + "," + "\"gitlabName\":\"x\"" + "," + "\"gitlabUsername\":\"x\"" + ","
                    + "\"jiraAccountId\":\"x\"" + "," + "\"jiraDisplayName\":\"x\"" + "," + "\"jiraEmail\":\"x\"" + "}";

    private static List<Object> readWithArguments(final GitLabJiraUserSelectorImpl selector) {
        final List<Object> values = new ArrayList<>();
        values.add(selector.gitlabId());
        values.add(selector.gitlabName());
        values.add(selector.gitlabUsername());
        values.add(selector.jiraAccountId());
        values.add(selector.jiraDisplayName());
        values.add(selector.jiraEmail());
        return values;
    }

    @Test
    void read_shouldMapEveryField_whenTheResponseHasAllValues() {
        final GitLabJiraUserSelectorImpl selector = SelectorReads.readMapped(
                RESPONSE, GitLabJiraUserSelectorImpl::new, GitLabJiraUserSelectorImplTest::readWithArguments);

        final List<Object> values = readWithArguments(selector);

        assertThat(values).containsExactly(1, "x", "x", "x", "x", "x");
    }
}
