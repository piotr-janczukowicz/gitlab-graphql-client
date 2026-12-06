package io.github.piotr_janczukowicz.gitlab.graphql.internal;

import static org.assertj.core.api.Assertions.assertThat;

import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabEpicSelector;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabIssueSelector;
import io.github.piotr_janczukowicz.graphql.internal.SelectorReads;
import io.github.piotr_janczukowicz.testsupport.UnitTest;
import java.util.ArrayList;
import java.util.List;
import org.junit.jupiter.api.Test;

@SuppressWarnings("deprecation")
@UnitTest
class GitLabPromoteToEpicPayloadSelectorImplTest {

    private static final String RESPONSE = "{" + "\"clientMutationId\":\"x\"" + "," + "\"epic\":{\"blocked\": true}"
            + "," + "\"errors\":[\"x\"]" + "," + "\"issue\":{\"blocked\": true}" + "}";

    private static List<Object> readWithArguments(final GitLabPromoteToEpicPayloadSelectorImpl selector) {
        final List<Object> values = new ArrayList<>();
        values.add(selector.clientMutationId());
        values.add(selector.epic(GitLabEpicSelector::blocked));
        values.add(selector.errors());
        values.add(selector.issue(GitLabIssueSelector::blocked));
        return values;
    }

    @Test
    void read_shouldMapEveryField_whenTheResponseHasAllValues() {
        final GitLabPromoteToEpicPayloadSelectorImpl selector = SelectorReads.readMapped(
                RESPONSE,
                GitLabPromoteToEpicPayloadSelectorImpl::new,
                GitLabPromoteToEpicPayloadSelectorImplTest::readWithArguments);

        final List<Object> values = readWithArguments(selector);

        assertThat(values).containsExactly("x", true, List.of("x"), true);
    }
}
