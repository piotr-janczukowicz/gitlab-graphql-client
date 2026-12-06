package io.github.piotr_janczukowicz.gitlab.graphql.model;

import io.github.piotr_janczukowicz.testsupport.UnitTest;
import io.github.piotr_janczukowicz.testsupport.enums.AbstractClosedStringEnumTest;

@UnitTest
class GitLabMutationOperationModeTest extends AbstractClosedStringEnumTest<GitLabMutationOperationMode> {

    GitLabMutationOperationModeTest() {
        super(
                GitLabMutationOperationMode.class,
                GitLabMutationOperationMode::of,
                GitLabMutationOperationMode::value,
                "unknown-value");
    }
}
