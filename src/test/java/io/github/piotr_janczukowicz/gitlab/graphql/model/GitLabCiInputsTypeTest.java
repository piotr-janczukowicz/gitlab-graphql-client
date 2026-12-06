package io.github.piotr_janczukowicz.gitlab.graphql.model;

import io.github.piotr_janczukowicz.testsupport.UnitTest;
import io.github.piotr_janczukowicz.testsupport.enums.AbstractOpenStringEnumTest;

@UnitTest
class GitLabCiInputsTypeTest extends AbstractOpenStringEnumTest<GitLabCiInputsType> {

    GitLabCiInputsTypeTest() {
        super(
                GitLabCiInputsType.class,
                GitLabCiInputsType::of,
                GitLabCiInputsType::value,
                "unknown-value",
                GitLabCiInputsType.UNRECOGNIZED);
    }
}
