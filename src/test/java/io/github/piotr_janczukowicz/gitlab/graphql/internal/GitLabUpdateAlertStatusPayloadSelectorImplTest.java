package io.github.piotr_janczukowicz.gitlab.graphql.internal;

import static org.assertj.core.api.Assertions.assertThat;

import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabAlertManagementAlertSelector;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabIssueSelector;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabTodoActionEnum;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabTodoSelector;
import io.github.piotr_janczukowicz.graphql.internal.SelectorReads;
import io.github.piotr_janczukowicz.testsupport.UnitTest;
import java.time.Instant;
import java.util.ArrayList;
import java.util.List;
import org.junit.jupiter.api.Test;

@UnitTest
class GitLabUpdateAlertStatusPayloadSelectorImplTest {

    private static final String RESPONSE = "{" + "\"alert\":{\"createdAt\": \"2024-05-01T10:15:30Z\"}" + ","
            + "\"clientMutationId\":\"x\"" + "," + "\"errors\":[\"x\"]" + "," + "\"issue\":{\"blocked\": true}" + ","
            + "\"todo\":{\"action\": \"assigned\"}" + "}";

    private static List<Object> readWithArguments(final GitLabUpdateAlertStatusPayloadSelectorImpl selector) {
        final List<Object> values = new ArrayList<>();
        values.add(selector.alert(GitLabAlertManagementAlertSelector::createdAt));
        values.add(selector.clientMutationId());
        values.add(selector.errors());
        values.add(selector.issue(GitLabIssueSelector::blocked));
        values.add(selector.todo(GitLabTodoSelector::action));
        return values;
    }

    @Test
    void read_shouldMapEveryField_whenTheResponseHasAllValues() {
        final GitLabUpdateAlertStatusPayloadSelectorImpl selector = SelectorReads.readMapped(
                RESPONSE,
                GitLabUpdateAlertStatusPayloadSelectorImpl::new,
                GitLabUpdateAlertStatusPayloadSelectorImplTest::readWithArguments);

        final List<Object> values = readWithArguments(selector);

        assertThat(values)
                .containsExactly(
                        Instant.parse("2024-05-01T10:15:30Z"), "x", List.of("x"), true, GitLabTodoActionEnum.ASSIGNED);
    }
}
