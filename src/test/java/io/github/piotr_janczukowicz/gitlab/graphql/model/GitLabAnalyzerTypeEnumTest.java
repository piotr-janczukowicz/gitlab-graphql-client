package io.github.piotr_janczukowicz.gitlab.graphql.model;

import io.github.piotr_janczukowicz.testsupport.UnitTest;
import io.github.piotr_janczukowicz.testsupport.enums.AbstractClosedStringEnumTest;

@UnitTest
class GitLabAnalyzerTypeEnumTest extends AbstractClosedStringEnumTest<GitLabAnalyzerTypeEnum> {

    GitLabAnalyzerTypeEnumTest() {
        super(GitLabAnalyzerTypeEnum.class, GitLabAnalyzerTypeEnum::of, GitLabAnalyzerTypeEnum::value, "unknown-value");
    }
}
