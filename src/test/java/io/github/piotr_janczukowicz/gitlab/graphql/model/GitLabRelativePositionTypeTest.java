package io.github.piotr_janczukowicz.gitlab.graphql.model;

import io.github.piotr_janczukowicz.testsupport.UnitTest;
import io.github.piotr_janczukowicz.testsupport.enums.AbstractClosedStringEnumTest;

@UnitTest
class GitLabRelativePositionTypeTest extends AbstractClosedStringEnumTest<GitLabRelativePositionType> {

    GitLabRelativePositionTypeTest() {
        super(
                GitLabRelativePositionType.class,
                GitLabRelativePositionType::of,
                GitLabRelativePositionType::value,
                "unknown-value");
    }
}
