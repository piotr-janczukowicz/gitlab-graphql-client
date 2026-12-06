package io.github.piotr_janczukowicz.gitlab.graphql.model;

import io.github.piotr_janczukowicz.testsupport.UnitTest;
import io.github.piotr_janczukowicz.testsupport.enums.AbstractOpenStringEnumTest;

@UnitTest
class GitLabProjectFeatureAccessLevelTest extends AbstractOpenStringEnumTest<GitLabProjectFeatureAccessLevel> {

    GitLabProjectFeatureAccessLevelTest() {
        super(
                GitLabProjectFeatureAccessLevel.class,
                GitLabProjectFeatureAccessLevel::of,
                GitLabProjectFeatureAccessLevel::value,
                "unknown-value",
                GitLabProjectFeatureAccessLevel.UNRECOGNIZED);
    }
}
