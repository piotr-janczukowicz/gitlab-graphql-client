package io.github.piotr_janczukowicz.gitlab.graphql.model;

import io.github.piotr_janczukowicz.testsupport.UnitTest;
import io.github.piotr_janczukowicz.testsupport.enums.AbstractOpenStringEnumTest;

@UnitTest
class GitLabSecurityCategoryEditableStateTest extends AbstractOpenStringEnumTest<GitLabSecurityCategoryEditableState> {

    GitLabSecurityCategoryEditableStateTest() {
        super(
                GitLabSecurityCategoryEditableState.class,
                GitLabSecurityCategoryEditableState::of,
                GitLabSecurityCategoryEditableState::value,
                "unknown-value",
                GitLabSecurityCategoryEditableState.UNRECOGNIZED);
    }
}
