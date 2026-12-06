package io.github.piotr_janczukowicz.gitlab.graphql.model;

import io.github.piotr_janczukowicz.testsupport.UnitTest;
import io.github.piotr_janczukowicz.testsupport.enums.AbstractClosedStringEnumTest;

@UnitTest
class GitLabMoveTypeTest extends AbstractClosedStringEnumTest<GitLabMoveType> {

    GitLabMoveTypeTest() {
        super(GitLabMoveType.class, GitLabMoveType::of, GitLabMoveType::value, "unknown-value");
    }
}
