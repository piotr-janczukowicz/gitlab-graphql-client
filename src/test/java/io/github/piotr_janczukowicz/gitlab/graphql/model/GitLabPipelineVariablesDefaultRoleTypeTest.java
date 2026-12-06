package io.github.piotr_janczukowicz.gitlab.graphql.model;

import io.github.piotr_janczukowicz.testsupport.UnitTest;
import io.github.piotr_janczukowicz.testsupport.enums.AbstractClosedStringEnumTest;

@UnitTest
class GitLabPipelineVariablesDefaultRoleTypeTest
        extends AbstractClosedStringEnumTest<GitLabPipelineVariablesDefaultRoleType> {

    GitLabPipelineVariablesDefaultRoleTypeTest() {
        super(
                GitLabPipelineVariablesDefaultRoleType.class,
                GitLabPipelineVariablesDefaultRoleType::of,
                GitLabPipelineVariablesDefaultRoleType::value,
                "unknown-value");
    }
}
