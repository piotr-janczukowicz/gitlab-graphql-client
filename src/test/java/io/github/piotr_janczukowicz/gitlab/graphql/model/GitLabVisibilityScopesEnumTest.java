package io.github.piotr_janczukowicz.gitlab.graphql.model;

import io.github.piotr_janczukowicz.testsupport.UnitTest;
import io.github.piotr_janczukowicz.testsupport.enums.AbstractClosedStringEnumTest;

@UnitTest
class GitLabVisibilityScopesEnumTest extends AbstractClosedStringEnumTest<GitLabVisibilityScopesEnum> {

    GitLabVisibilityScopesEnumTest() {
        super(
                GitLabVisibilityScopesEnum.class,
                GitLabVisibilityScopesEnum::of,
                GitLabVisibilityScopesEnum::value,
                "unknown-value");
    }
}
