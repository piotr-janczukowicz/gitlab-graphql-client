package io.github.piotr_janczukowicz.gitlab.graphql.internal;

import static org.assertj.core.api.Assertions.assertThat;

import io.github.piotr_janczukowicz.graphql.internal.SelectorReads;
import io.github.piotr_janczukowicz.testsupport.UnitTest;
import java.util.ArrayList;
import java.util.List;
import org.junit.jupiter.api.Test;

@UnitTest
class GitLabJiraProjectSelectorImplTest {

    private static final String RESPONSE =
            "{" + "\"key\":\"x\"" + "," + "\"name\":\"x\"" + "," + "\"projectId\":1" + "}";

    private static List<Object> readWithArguments(final GitLabJiraProjectSelectorImpl selector) {
        final List<Object> values = new ArrayList<>();
        values.add(selector.key());
        values.add(selector.name());
        values.add(selector.projectId());
        return values;
    }

    @Test
    void read_shouldMapEveryField_whenTheResponseHasAllValues() {
        final GitLabJiraProjectSelectorImpl selector = SelectorReads.readMapped(
                RESPONSE, GitLabJiraProjectSelectorImpl::new, GitLabJiraProjectSelectorImplTest::readWithArguments);

        final List<Object> values = readWithArguments(selector);

        assertThat(values).containsExactly("x", "x", 1);
    }
}
