package io.github.piotr_janczukowicz.gitlab.graphql.model;

import io.github.piotr_janczukowicz.testsupport.UnitTest;
import io.github.piotr_janczukowicz.testsupport.enums.AbstractClosedStringEnumTest;

@UnitTest
class GitLabMergeStrategyEnumTest extends AbstractClosedStringEnumTest<GitLabMergeStrategyEnum> {

    GitLabMergeStrategyEnumTest() {
        super(
                GitLabMergeStrategyEnum.class,
                GitLabMergeStrategyEnum::of,
                GitLabMergeStrategyEnum::value,
                "unknown-value");
    }
}
