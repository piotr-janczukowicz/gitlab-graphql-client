package io.github.piotr_janczukowicz.gitlab.graphql.model;

import io.github.piotr_janczukowicz.testsupport.UnitTest;
import io.github.piotr_janczukowicz.testsupport.enums.AbstractOpenStringEnumTest;

@UnitTest
class GitLabAnalyzerSourceEnumTest extends AbstractOpenStringEnumTest<GitLabAnalyzerSourceEnum> {

    GitLabAnalyzerSourceEnumTest() {
        super(
                GitLabAnalyzerSourceEnum.class,
                GitLabAnalyzerSourceEnum::of,
                GitLabAnalyzerSourceEnum::value,
                "unknown-value",
                GitLabAnalyzerSourceEnum.UNRECOGNIZED);
    }
}
