package io.github.piotr_janczukowicz.gitlab.graphql.model;

import io.github.piotr_janczukowicz.testsupport.UnitTest;
import io.github.piotr_janczukowicz.testsupport.enums.AbstractOpenStringEnumTest;

@UnitTest
class GitLabUserGroupCalloutFeatureNameTest extends AbstractOpenStringEnumTest<GitLabUserGroupCalloutFeatureName> {

    GitLabUserGroupCalloutFeatureNameTest() {
        super(
                GitLabUserGroupCalloutFeatureName.class,
                GitLabUserGroupCalloutFeatureName::of,
                GitLabUserGroupCalloutFeatureName::value,
                "unknown-value",
                GitLabUserGroupCalloutFeatureName.UNRECOGNIZED);
    }
}
