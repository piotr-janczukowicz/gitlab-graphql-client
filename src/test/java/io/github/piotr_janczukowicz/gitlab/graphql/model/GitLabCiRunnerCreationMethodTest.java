package io.github.piotr_janczukowicz.gitlab.graphql.model;

import io.github.piotr_janczukowicz.testsupport.UnitTest;
import io.github.piotr_janczukowicz.testsupport.enums.AbstractOpenStringEnumTest;

@UnitTest
class GitLabCiRunnerCreationMethodTest extends AbstractOpenStringEnumTest<GitLabCiRunnerCreationMethod> {

    GitLabCiRunnerCreationMethodTest() {
        super(
                GitLabCiRunnerCreationMethod.class,
                GitLabCiRunnerCreationMethod::of,
                GitLabCiRunnerCreationMethod::value,
                "unknown-value",
                GitLabCiRunnerCreationMethod.UNRECOGNIZED);
    }
}
