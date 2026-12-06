package io.github.piotr_janczukowicz.gitlab.graphql.model;

import io.github.piotr_janczukowicz.testsupport.UnitTest;
import io.github.piotr_janczukowicz.testsupport.enums.AbstractClosedStringEnumTest;

@UnitTest
class GitLabDastSiteValidationStatusEnumTest extends AbstractClosedStringEnumTest<GitLabDastSiteValidationStatusEnum> {

    GitLabDastSiteValidationStatusEnumTest() {
        super(
                GitLabDastSiteValidationStatusEnum.class,
                GitLabDastSiteValidationStatusEnum::of,
                GitLabDastSiteValidationStatusEnum::value,
                "unknown-value");
    }
}
