package io.github.piotr_janczukowicz.gitlab.graphql.model;

import io.github.piotr_janczukowicz.testsupport.UnitTest;
import io.github.piotr_janczukowicz.testsupport.enums.AbstractOpenStringEnumTest;

@UnitTest
class GitLabDastSiteProfileValidationStatusEnumTest
        extends AbstractOpenStringEnumTest<GitLabDastSiteProfileValidationStatusEnum> {

    GitLabDastSiteProfileValidationStatusEnumTest() {
        super(
                GitLabDastSiteProfileValidationStatusEnum.class,
                GitLabDastSiteProfileValidationStatusEnum::of,
                GitLabDastSiteProfileValidationStatusEnum::value,
                "unknown-value",
                GitLabDastSiteProfileValidationStatusEnum.UNRECOGNIZED);
    }
}
