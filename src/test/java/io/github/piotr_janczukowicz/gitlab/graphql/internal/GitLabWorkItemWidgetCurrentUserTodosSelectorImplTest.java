package io.github.piotr_janczukowicz.gitlab.graphql.internal;

import static org.assertj.core.api.Assertions.assertThat;

import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabTodoActionEnum;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabTodoSelector;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabTodoStateEnum;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabWorkItemWidgetCurrentUserTodosCurrentUserTodosFilterBuilder;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabWorkItemWidgetType;
import io.github.piotr_janczukowicz.graphql.Connection;
import io.github.piotr_janczukowicz.graphql.Paging;
import io.github.piotr_janczukowicz.graphql.internal.SelectorReads;
import io.github.piotr_janczukowicz.testsupport.UnitTest;
import java.util.ArrayList;
import java.util.List;
import org.junit.jupiter.api.Test;

@UnitTest
class GitLabWorkItemWidgetCurrentUserTodosSelectorImplTest {

    private static final String RESPONSE = "{"
            + "\"currentUserTodos\":{\"nodes\": [{\"action\": \"assigned\"}], \"pageInfo\": {\"hasNextPage\": false, \"endCursor\": null}}"
            + "," + "\"type\":\"AGENT_PLAN\"" + "}";

    private static List<Object> readWithArguments(final GitLabWorkItemWidgetCurrentUserTodosSelectorImpl selector) {
        final List<Object> values = new ArrayList<>();
        values.add(selector.currentUserTodos(
                Paging.first(1),
                GitLabWorkItemWidgetCurrentUserTodosCurrentUserTodosFilterBuilder.builder()
                        .state(GitLabTodoStateEnum.PENDING)
                        .noteId("x")
                        .build(),
                GitLabTodoSelector::action));
        values.add(selector.type());
        return values;
    }

    private static List<Object> readWithoutArguments(final GitLabWorkItemWidgetCurrentUserTodosSelectorImpl selector) {
        final List<Object> values = new ArrayList<>();
        values.add(selector.currentUserTodos(Paging.first(1), GitLabTodoSelector::action));
        return values;
    }

    @Test
    void read_shouldMapEveryField_whenTheResponseHasAllValues() {
        final GitLabWorkItemWidgetCurrentUserTodosSelectorImpl selector = SelectorReads.readMapped(
                RESPONSE,
                GitLabWorkItemWidgetCurrentUserTodosSelectorImpl::new,
                GitLabWorkItemWidgetCurrentUserTodosSelectorImplTest::readWithArguments);

        final List<Object> values = readWithArguments(selector);

        assertThat(values)
                .containsExactly(
                        new Connection<>(List.of(GitLabTodoActionEnum.ASSIGNED), false, null),
                        GitLabWorkItemWidgetType.AGENT_PLAN);
    }

    @Test
    void read_shouldMapTheShortForms_whenTheResponseHasAllValues() {
        final GitLabWorkItemWidgetCurrentUserTodosSelectorImpl selector = SelectorReads.readMapped(
                RESPONSE,
                GitLabWorkItemWidgetCurrentUserTodosSelectorImpl::new,
                GitLabWorkItemWidgetCurrentUserTodosSelectorImplTest::readWithoutArguments);

        final List<Object> values = readWithoutArguments(selector);

        assertThat(values).containsExactly(new Connection<>(List.of(GitLabTodoActionEnum.ASSIGNED), false, null));
    }
}
