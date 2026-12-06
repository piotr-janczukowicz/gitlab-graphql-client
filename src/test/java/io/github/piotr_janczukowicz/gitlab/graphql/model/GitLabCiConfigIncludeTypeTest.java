package io.github.piotr_janczukowicz.gitlab.graphql.model;

import io.github.piotr_janczukowicz.testsupport.UnitTest;
import io.github.piotr_janczukowicz.testsupport.enums.AbstractOpenStringEnumTest;

@UnitTest
class GitLabCiConfigIncludeTypeTest extends AbstractOpenStringEnumTest<GitLabCiConfigIncludeType> {

    GitLabCiConfigIncludeTypeTest() {
        super(
                GitLabCiConfigIncludeType.class,
                GitLabCiConfigIncludeType::of,
                GitLabCiConfigIncludeType::value,
                "unknown-value",
                GitLabCiConfigIncludeType.UNRECOGNIZED);
    }
}
