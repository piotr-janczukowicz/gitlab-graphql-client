package io.github.piotr_janczukowicz.gitlab.graphql.model;

import io.github.piotr_janczukowicz.testsupport.UnitTest;
import io.github.piotr_janczukowicz.testsupport.enums.AbstractClosedStringEnumTest;

@UnitTest
class GitLabTypeEnumTest extends AbstractClosedStringEnumTest<GitLabTypeEnum> {

    GitLabTypeEnumTest() {
        super(GitLabTypeEnum.class, GitLabTypeEnum::of, GitLabTypeEnum::value, "unknown-value");
    }
}
