package io.github.piotr_janczukowicz.gitlab.graphql.model;

import io.github.piotr_janczukowicz.testsupport.UnitTest;
import io.github.piotr_janczukowicz.testsupport.enums.AbstractClosedStringEnumTest;

@UnitTest
class GitLabWorkItemTodoUpdateActionTest extends AbstractClosedStringEnumTest<GitLabWorkItemTodoUpdateAction> {

    GitLabWorkItemTodoUpdateActionTest() {
        super(
                GitLabWorkItemTodoUpdateAction.class,
                GitLabWorkItemTodoUpdateAction::of,
                GitLabWorkItemTodoUpdateAction::value,
                "unknown-value");
    }
}
