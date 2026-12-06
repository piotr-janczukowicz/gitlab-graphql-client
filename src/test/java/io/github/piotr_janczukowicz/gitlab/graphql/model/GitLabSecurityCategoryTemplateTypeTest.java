package io.github.piotr_janczukowicz.gitlab.graphql.model;

import io.github.piotr_janczukowicz.testsupport.UnitTest;
import io.github.piotr_janczukowicz.testsupport.enums.AbstractOpenStringEnumTest;

@UnitTest
class GitLabSecurityCategoryTemplateTypeTest extends AbstractOpenStringEnumTest<GitLabSecurityCategoryTemplateType> {

    GitLabSecurityCategoryTemplateTypeTest() {
        super(
                GitLabSecurityCategoryTemplateType.class,
                GitLabSecurityCategoryTemplateType::of,
                GitLabSecurityCategoryTemplateType::value,
                "unknown-value",
                GitLabSecurityCategoryTemplateType.UNRECOGNIZED);
    }
}
