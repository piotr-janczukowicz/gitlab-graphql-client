package io.github.piotr_janczukowicz.gitlab.graphql.model;

import io.github.piotr_janczukowicz.testsupport.UnitTest;
import io.github.piotr_janczukowicz.testsupport.enums.AbstractClosedStringEnumTest;

@UnitTest
class GitLabWorkspaceVariableInputTypeTest extends AbstractClosedStringEnumTest<GitLabWorkspaceVariableInputType> {

    GitLabWorkspaceVariableInputTypeTest() {
        super(
                GitLabWorkspaceVariableInputType.class,
                GitLabWorkspaceVariableInputType::of,
                GitLabWorkspaceVariableInputType::value,
                "unknown-value");
    }
}
