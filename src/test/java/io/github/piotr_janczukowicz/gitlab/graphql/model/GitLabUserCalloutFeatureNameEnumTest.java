package io.github.piotr_janczukowicz.gitlab.graphql.model;

import io.github.piotr_janczukowicz.testsupport.UnitTest;
import io.github.piotr_janczukowicz.testsupport.enums.AbstractOpenStringEnumTest;

@UnitTest
class GitLabUserCalloutFeatureNameEnumTest extends AbstractOpenStringEnumTest<GitLabUserCalloutFeatureNameEnum> {

    GitLabUserCalloutFeatureNameEnumTest() {
        super(
                GitLabUserCalloutFeatureNameEnum.class,
                GitLabUserCalloutFeatureNameEnum::of,
                GitLabUserCalloutFeatureNameEnum::value,
                "unknown-value",
                GitLabUserCalloutFeatureNameEnum.UNRECOGNIZED);
    }
}
