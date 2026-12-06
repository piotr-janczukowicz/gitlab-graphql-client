package io.github.piotr_janczukowicz.gitlab.graphql.model;

import io.github.piotr_janczukowicz.testsupport.UnitTest;
import io.github.piotr_janczukowicz.testsupport.enums.AbstractOpenStringEnumTest;

@UnitTest
class GitLabDiffPositionTypeTest extends AbstractOpenStringEnumTest<GitLabDiffPositionType> {

    GitLabDiffPositionTypeTest() {
        super(
                GitLabDiffPositionType.class,
                GitLabDiffPositionType::of,
                GitLabDiffPositionType::value,
                "unknown-value",
                GitLabDiffPositionType.UNRECOGNIZED);
    }
}
