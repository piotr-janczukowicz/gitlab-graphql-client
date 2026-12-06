package io.github.piotr_janczukowicz.gitlab.graphql.model;

import io.github.piotr_janczukowicz.testsupport.UnitTest;
import io.github.piotr_janczukowicz.testsupport.enums.AbstractClosedStringEnumTest;

@UnitTest
class GitLabGroupingEnumTest extends AbstractClosedStringEnumTest<GitLabGroupingEnum> {

    GitLabGroupingEnumTest() {
        super(GitLabGroupingEnum.class, GitLabGroupingEnum::of, GitLabGroupingEnum::value, "unknown-value");
    }
}
