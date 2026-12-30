package io.github.piotr_janczukowicz.gitlab.graphql.model;

import io.github.piotr_janczukowicz.testsupport.UnitTest;
import io.github.piotr_janczukowicz.testsupport.enums.AbstractOpenStringEnumTest;

@UnitTest
class GitLabDapFactoryTriggersBuildStatusTest extends AbstractOpenStringEnumTest<GitLabDapFactoryTriggersBuildStatus> {

    GitLabDapFactoryTriggersBuildStatusTest() {
        super(
                GitLabDapFactoryTriggersBuildStatus.class,
                GitLabDapFactoryTriggersBuildStatus::of,
                GitLabDapFactoryTriggersBuildStatus::value,
                "unknown-value",
                GitLabDapFactoryTriggersBuildStatus.UNRECOGNIZED);
    }
}
