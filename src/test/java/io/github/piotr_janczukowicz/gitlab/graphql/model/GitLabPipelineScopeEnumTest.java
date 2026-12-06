package io.github.piotr_janczukowicz.gitlab.graphql.model;

import io.github.piotr_janczukowicz.testsupport.UnitTest;
import io.github.piotr_janczukowicz.testsupport.enums.AbstractClosedStringEnumTest;

@UnitTest
class GitLabPipelineScopeEnumTest extends AbstractClosedStringEnumTest<GitLabPipelineScopeEnum> {

    GitLabPipelineScopeEnumTest() {
        super(
                GitLabPipelineScopeEnum.class,
                GitLabPipelineScopeEnum::of,
                GitLabPipelineScopeEnum::value,
                "unknown-value");
    }
}
